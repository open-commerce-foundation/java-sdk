package dev.omninet.sdk;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import dev.omninet.sdk.billing.model.AccrualEntryCalculation;
import dev.omninet.sdk.crossborder.model.CrossBorderCustomsItem;
import dev.omninet.sdk.dbs.model.LocationArchiveRequest;
import dev.omninet.sdk.dbs.model.ProviderApplyRequest;
import dev.omninet.sdk.fbo.model.LabelFboPackagesGetRequest;
import dev.omninet.sdk.fbo.model.ShipmentFboItem;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DomainTest {

    private final ObjectMapper json = new ObjectMapper();

    @Test
    void billingParameters() throws Exception {
        var row = json.readValue("{\"rate\":1500,\"parameters\":{\"nested\":{\"a\":true}}}",
                AccrualEntryCalculation.class);
        assertEquals(1500L, row.rate());
        assertEquals(java.util.Map.of("a", true), row.parameters().get("nested"));
    }

    @Test
    void crossBorderWeight() {
        var item = CrossBorderCustomsItem.builder().price(100L).quantity(1);
        assertThrows(IllegalArgumentException.class, () -> item.weight(BigDecimal.ZERO).build().validate());
        item.weight(new BigDecimal("0.1")).build().validate();
    }

    @Test
    void fboResponseOnlyFieldsAndDuplicates() throws Exception {
        var item = json.readValue("{\"packed_quantity\":2}", ShipmentFboItem.class);
        assertEquals(2, item.packedQuantity());
        assertFalse(json.valueToTree(item).has("packed_quantity"));
        var labels = LabelFboPackagesGetRequest.builder().shipmentId("s").packageIds(List.of("p", "p"))
                .build();
        assertThrows(IllegalArgumentException.class, labels::validate);
    }

    @Test
    void dbsArchiveRoute() throws Exception {
        var invalid = ProviderApplyRequest.builder().providerId("bad").build();
        assertTrue(assertThrows(IllegalArgumentException.class, invalid::validate).getMessage()
                .contains("pattern"));
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var path = new AtomicReference<String>();
        server.createContext("/", exchange -> {
            path.set(exchange.getRequestURI().getPath());
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
        });
        server.start();
        try {
            var client = OmninetClient.builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                    .apiKey("test").build();
            client.dbs()
                    .locationArchive(LocationArchiveRequest.builder().locationId("id").archive(true).build());
            assertEquals("/v1/location/archive", path.get());
            assertNotNull(client.crossBorder());
            assertNotNull(client.fbo());
            assertNotNull(client.billing());
        } finally {
            server.stop(0);
        }
    }
}
