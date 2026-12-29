package dev.omninet.sdk;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Comparator;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;

/** Launch the packaged SDK check with exactly the same artifact on every runtime. */
public final class CompatibilityCheck {

    private static Path executable(Path home) {
        return home.resolve("bin").resolve(File.separatorChar == '\\' ? "java.exe" : "java");
    }

    private static String version(Path home) {
        var release = new Properties();
        try (var input = Files.newInputStream(home.resolve("release"))) {
            release.load(input);
            return release.getProperty("JAVA_VERSION", "").replace("\"", "");
        } catch (IOException ignored) {
            return "";
        }
    }

    private static Path findJava(int feature) throws IOException {
        String key = "JAVA" + feature + "_HOME";
        String explicit = System.getenv(key);
        if (explicit != null && !explicit.isBlank()) {
            Path java = executable(Path.of(explicit));
            if (!Files.isExecutable(java)) {
                throw new IllegalStateException("Invalid " + key + ": " + java);
            }
            return java;
        }

        if (Runtime.version().feature() == feature) {
            return executable(Path.of(System.getProperty("java.home")));
        }

        Path root = Path.of(System.getProperty("user.home"), ".jdks");
        if (Files.isDirectory(root)) {
            try (Stream<Path> homes = Files.list(root)) {
                return homes.filter(home -> Files.isExecutable(executable(home)))
                        .filter(home -> {
                            String installed = version(home);
                            return installed.equals(Integer.toString(feature))
                                    || installed.startsWith(feature + ".");
                        })
                        .sorted(Comparator.reverseOrder())
                        .map(CompatibilityCheck::executable)
                        .findFirst()
                        .orElseThrow(
                                () -> new IllegalStateException("Missing Java " + feature + ". Set " + key));
            }
        }
        throw new IllegalStateException("Missing Java " + feature + ". Set " + key);
    }

    static String digest(Path jar) throws Exception {
        byte[] bytes = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(jar));
        return Base64.getEncoder().encodeToString(bytes);
    }

    public static void main(String[] args) throws Exception {
        Path jar = Path.of(OmninetClient.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        Path checks = Path
                .of(CompatibilityCheck.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        String hash = digest(jar);
        System.out.println("Checking " + jar + " SHA-256 (Base64) " + hash);

        for (int feature : new int[] { 11, 17, 21, 25 }) {
            Path java = findJava(feature);
            System.out.println("Checking Java " + feature + " using " + java);
            Process process = new ProcessBuilder(java.toString(), "-cp", jar + File.pathSeparator + checks,
                    PackagedSdkCheck.class.getName(), Integer.toString(feature), hash).inheritIO().start();
            if (!process.waitFor(90, TimeUnit.SECONDS)) {
                process.destroyForcibly();
                throw new IllegalStateException("Timed out on Java " + feature);
            }
            if (process.exitValue() != 0) {
                throw new IllegalStateException(
                        "SDK check failed on Java " + feature + ". Check JAVA" + feature + "_HOME");
            }
        }
    }
}
