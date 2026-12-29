package dev.omninet.sdk;

import com.sun.net.httpserver.HttpServer;
import dev.omninet.sdk.fbs.model.*;
import org.junit.jupiter.api.Test;
import java.net.InetSocketAddress;
import java.util.concurrent.atomic.AtomicReference;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.junit.jupiter.api.Assertions.*;

class ClientTest {

    @Test
    void roundTrip() throws Exception {
        var server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        var received = new AtomicReference<String>();
        server.createContext("/", exchange -> {
            String body = new String(exchange.getRequestBody().readAllBytes(), UTF_8);
            received.set(exchange.getRequestMethod() + " " + exchange.getRequestURI() + " " +
                    exchange.getRequestHeaders().getFirst("Authorization") + " " + body);
            byte[] data = "{\"locations\":[],\"next_cursor\":\"ok\",\"extra\":1}".getBytes(UTF_8);
            exchange.sendResponseHeaders(body.isEmpty() ? 429 : 200, data.length);
            exchange.getResponseBody().write(data);
            exchange.close();
        });
        server.start();
        try {
            var service = OmninetClient.builder().baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                    .apiKey("test").build().fbs();
            assertThrows(IllegalArgumentException.class,
                    () -> service.merchantLocationList(LocationListRequest.builder().build()));
            assertNull(received.get());
            var page = service.merchantLocationList(LocationListRequest.builder()
                    .filter(LocationListFilter.builder().build()).limit(10).build());
            assertEquals("ok", page.nextCursor());
            assertEquals("POST /v1/merchant/location/list Bearer test {\"filter\":{},\"limit\":10}",
                    received.get());
            var error = assertThrows(OmninetClient.ApiException.class, service::fbsCancelReasonList);
            assertEquals(429, error.getStatusCode());
            assertEquals("POST /v1/order/fbs/cancel/reason/list Bearer test ", received.get());
        } finally {
            server.stop(0);
        }
    }
}
