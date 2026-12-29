package dev.omninet.sdk;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;
import dev.omninet.sdk.product.model.*;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicReference;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private final ObjectMapper json = new ObjectMapper()
            .setDefaultPropertyInclusion(JsonInclude.Include.NON_NULL);

    @Test
    void search() throws Exception {
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var received = new AtomicReference<String>();
        server.createContext("/v1/brands/search", exchange -> {
            received.set(new String(exchange.getRequestBody().readAllBytes(), UTF_8));
            byte[] data = "{\"brands\":[],\"pagination\":{\"next_cursor\":\"ok\",\"has_next\":true}}"
                    .getBytes(UTF_8);
            exchange.sendResponseHeaders(200, data.length);
            exchange.getResponseBody().write(data);
            exchange.close();
        });
        server.start();
        try {
            var service = OmninetClient.builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                    .apiKey("test").build().product();
            var invalid = BrandsSearchRequest.builder().pagination(new BrandsSearchPagination(null, 0L))
                    .build();
            assertThrows(IllegalArgumentException.class, () -> service.brandsSearch(invalid));
            assertNull(received.get());
            var request = BrandsSearchRequest.builder().query("mebel").includeDisabled(false)
                    .pagination(BrandsSearchPagination.builder().limit(20L).build()).build();
            assertEquals("ok", service.brandsSearch(request).pagination().nextCursor());
            assertEquals(
                    json.readTree(
                            "{\"query\":\"mebel\",\"include_disabled\":false,\"pagination\":{\"limit\":20}}"),
                    json.readTree(received.get()));
        } finally {
            server.stop(0);
        }
    }

    @Test
    void nullableAndEnums() throws Exception {
        var request = DictionariesGetRequest.builder().build();
        request.validate();
        assertEquals("{\"filter\":null}", json.writeValueAsString(request));
        assertEquals("\"4\"", json.writeValueAsString(ProductCardPhysicalSetFireHazardClass.VALUE_4));
        assertEquals(CommonCardFieldName.attributes__attribute_id,
                json.readValue("\"attributes#attribute_id\"", CommonCardFieldName.class));
    }
}
