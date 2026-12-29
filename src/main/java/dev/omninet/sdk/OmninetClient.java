package dev.omninet.sdk;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dev.omninet.sdk.fbs.FbsService;
import dev.omninet.sdk.product.ProductService;
import dev.omninet.sdk.dbs.DbsService;
import dev.omninet.sdk.fbo.FboService;
import dev.omninet.sdk.billing.BillingService;
import dev.omninet.sdk.crossborder.CrossBorderService;
import dev.omninet.sdk.onboarding.OnboardingService;
import java.io.IOException;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.Set;

public final class OmninetClient {

    private static final java.util.regex.Pattern TRAILING_SLASHES = java.util.regex.Pattern.compile("/+$");
    private static final Set<String> WITHOUT_SELLER_TOKEN = Set.of(
            "/v1/partner/cabinet/create",
            "/v1/partner/credentials/create",
            "/v1/partner/offer/get",
            "/v1/partner/onboarding/create",
            "/v1/partner/request/status/list");

    private final String baseUrl;
    private final String token;
    private final Duration timeout;
    private final HttpClient http;

    private final FbsService fbs = new FbsService(this);
    private final ProductService product = new ProductService(this);
    private final DbsService dbs = new DbsService(this);
    private final FboService fbo = new FboService(this);
    private final BillingService billing = new BillingService(this);
    private final CrossBorderService crossBorder = new CrossBorderService(this);
    private final OnboardingService onboarding = new OnboardingService(this);

    private final ObjectMapper json = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL)
            .enable(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS)
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
            .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
            .enable(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_USING_DEFAULT_VALUE);

    private OmninetClient(Builder b) {
        URI uri = URI.create(b.url);
        if (uri.getHost() == null || uri.getRawQuery() != null || uri.getRawFragment() != null
                || !("https".equals(uri.getScheme()) || "http".equals(uri.getScheme()))) {
            throw new IllegalArgumentException("Invalid base URL");
        }

        baseUrl = TRAILING_SLASHES.matcher(b.url).replaceFirst("");
        token = b.token;
        if (token != null && token.isBlank()) {
            throw new IllegalArgumentException("Empty API key");
        }

        timeout = b.timeout;
        http = HttpClient.newBuilder().connectTimeout(b.connect).build();
    }

    public FbsService fbs() {
        return fbs;
    }

    public ProductService product() {
        return product;
    }

    public DbsService dbs() {
        return dbs;
    }

    public FboService fbo() {
        return fbo;
    }

    public BillingService billing() {
        return billing;
    }

    public CrossBorderService crossBorder() {
        return crossBorder;
    }

    public OnboardingService onboarding() {
        return onboarding;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private String url, token;
        private Duration connect = Duration.ofSeconds(5);
        private Duration timeout = Duration.ofSeconds(30);

        public Builder baseUrl(String url) {
            this.url = url;
            return this;
        }

        public Builder apiKey(String token) {
            this.token = token;
            return this;
        }

        public Builder connectTimeout(Duration value) {
            connect = value;
            return this;
        }

        public Builder requestTimeout(Duration value) {
            timeout = value;
            return this;
        }

        public OmninetClient build() {
            return new OmninetClient(this);
        }
    }

    public static final class ApiException extends RuntimeException {

        private final int status;
        private final String body;

        ApiException(int status, String body) {
            super("Omninet HTTP " + status);
            this.status = status;
            this.body = body;
        }

        public int getStatusCode() {
            return status;
        }

        public String getBody() {
            return body;
        }
    }

    public static final class TransportException extends RuntimeException {

        TransportException(Exception cause) {
            super(cause);
        }
    }

    public <T> T post(String path, Object body, Class<T> result) {
        if (!path.startsWith("/")) {
            throw new IllegalArgumentException("Expected absolute path");
        }

        try {
            var builder = HttpRequest.newBuilder(URI.create(baseUrl + path))
                    .timeout(timeout)
                    .header("Content-Type", "application/json");

            if (!WITHOUT_SELLER_TOKEN.contains(path)) {
                if (token == null) {
                    throw new IllegalStateException("Seller API requires apiKey");
                }
                builder.header("Authorization", "Bearer " + token);
            }

            var request = builder
                    .POST(body == null ? HttpRequest.BodyPublishers.noBody()
                            : HttpRequest.BodyPublishers.ofByteArray(json.writeValueAsBytes(body)))
                    .build();

            var response = http.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() / 100 != 2) {
                throw new ApiException(response.statusCode(), response.body());
            }
            return response.body().isBlank() ? null : json.readValue(response.body(), result);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new TransportException(e);
        } catch (IOException e) {
            throw new TransportException(e);
        }
    }
}
