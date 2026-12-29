package dev.omninet.sdk;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import dev.omninet.sdk.onboarding.model.*;
import dev.omninet.sdk.fbs.model.LocationListRequest;
import dev.omninet.sdk.fbs.model.LocationListFilter;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class OnboardingTest {

    @Test
    void sellerTokenIsRestrictedToSellerOperations() throws Exception {
        var calls = new CopyOnWriteArrayList<String>();
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();
            calls.add(path + " " + exchange.getRequestHeaders().getFirst("Authorization"));
            exchange.getRequestBody().readAllBytes();
            String response = path.endsWith("/credentials/create")
                    ? "{\"credentials\":{\"api_token\":\"issued-test-key\",\"expires_at\":\"2030-01-01T00:00:00Z\"}}"
                    : "{}";
            byte[] data = response.getBytes(UTF_8);
            exchange.sendResponseHeaders(200, data.length);
            exchange.getResponseBody().write(data);
            exchange.close();
        });
        server.start();
        try {
            String url = "http://127.0.0.1:" + server.getAddress().getPort();
            var bootstrap = OmninetClient.builder().baseUrl(url).build();
            var sellerRequest = LocationListRequest.builder().filter(LocationListFilter.builder().build())
                    .limit(1).build();
            assertThrows(IllegalStateException.class,
                    () -> bootstrap.fbs().merchantLocationList(sellerRequest));
            assertTrue(calls.isEmpty());
            var credentials = bootstrap.onboarding().partnerCredentialsCreate(
                    PartnerCredentialsGetRequest.builder().requestId("test").build());
            assertFalse(credentials.toString().contains("issued-test-key"));
            assertNotNull(credentials.credentials().expiresAt());
            var client = OmninetClient.builder().baseUrl(url).apiKey(credentials.credentials().apiToken())
                    .build();
            var service = client.onboarding();
            var json = new ObjectMapper();
            service.partnerOfferGet(PartnerOfferGetRequest.builder().build());
            service.partnerOnboardingCreate(json.readValue(
                    "{\"market\":\"test\",\"legal_entity\":{\"inn\":\"test\",\"tax_system\":\"OSN\"," +
                            "\"bank\":{\"bik\":\"test\",\"account\":\"test\"},\"signer\":{\"full_name\":\"test\",\"phone\":\"test\",\"email\":\"test\"}}}",
                    PartnerOnboardingCreateRequest.class));
            service.partnerRequestStatusList(
                    json.readValue("{\"filter\":{},\"limit\":10}", PartnerRequestStatusListRequest.class));
            service.partnerCabinetCreate(PartnerCabinetCreateRequest.builder()
                    .legalEntityId("entity").brandName("brand").market("test").build());
            service.partnerCredentialsCreate(
                    PartnerCredentialsGetRequest.builder().requestId("second").build());
            client.fbs().merchantLocationList(sellerRequest);
            assertEquals(List.of("/v1/partner/credentials/create null", "/v1/partner/offer/get null",
                    "/v1/partner/onboarding/create null", "/v1/partner/request/status/list null",
                    "/v1/partner/cabinet/create null", "/v1/partner/credentials/create null",
                    "/v1/merchant/location/list Bearer issued-test-key"), calls);
        } finally {
            server.stop(0);
        }
    }
}
