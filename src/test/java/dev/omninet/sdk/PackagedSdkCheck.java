package dev.omninet.sdk;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.time.OffsetDateTime;
import java.util.jar.JarFile;
import java.nio.file.Path;

/** Executed in a separate JVM with only the packaged SDK and test classes. */
public final class PackagedSdkCheck {

    public static final class Payload {

        public OffsetDateTime timestamp;
    }

    public static void main(String[] args) throws Exception {
        var location = OmninetClient.class.getProtectionDomain().getCodeSource().getLocation();
        Path artifact = Path.of(location.toURI());
        if (args.length > 0) {
            if (Runtime.version().feature() != Integer.parseInt(args[0])) {
                throw new AssertionError("Expected Java " + args[0] + ", got " + Runtime.version());
            }
            if (!args[1].equals(CompatibilityCheck.digest(artifact))) {
                throw new AssertionError("SDK JAR changed during verification");
            }
        }

        try (var jar = new JarFile(artifact.toFile())) {
            if (jar.getEntry("dev/omninet/sdk/internal/jackson/databind/ObjectMapper.class") == null
                    || jar.stream().anyMatch(e -> e.getName().contains("com/fasterxml/jackson/")
                            || e.getName().startsWith("META-INF/services/com.fasterxml.jackson."))) {
                throw new AssertionError("Jackson isolation failed");
            }

            var entries = jar.entries();
            while (entries.hasMoreElements()) {
                String name = entries.nextElement().getName();
                if (name.startsWith("dev/omninet/sdk/") && !name.startsWith("dev/omninet/sdk/internal/")
                        && name.endsWith(".class")) {
                    Class.forName(name.substring(0, name.length() - 6).replace('/', '.'), false,
                            OmninetClient.class.getClassLoader()).getDeclaredMethods();
                }
            }
        }

        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/echo", exchange -> {
            byte[] body = exchange.getRequestBody().readAllBytes();
            exchange.sendResponseHeaders(200, body.length);
            exchange.getResponseBody().write(body);
            exchange.close();
        });
        server.start();

        try {
            var client = OmninetClient.builder()
                    .baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                    .apiKey("local-test").build();
            var value = new Payload();
            value.timestamp = OffsetDateTime.parse("2030-01-01T10:00:00Z");
            var result = client.post("/echo", value, Payload.class);
            if (!value.timestamp.equals(result.timestamp)) {
                throw new AssertionError("Packaged SDK failed JSON round trip");
            }
        } finally {
            server.stop(0);
        }
        System.out.println("SDK check passed on Java " + Runtime.version());
    }
}
