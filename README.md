# Omninet Java SDK

Generated Java SDK for the Omninet API v1.31.1. Requires Java 11 or later.

One `OmninetClient` provides access to all API domains. Each domain has its own Java package
and a matching client method, such as `client.fbs()` or `client.product()`.

## Installation

To install the SDK from source, run `mvn clean install` in the SDK directory.
Then add `dev.omninet:omninet-sdk:1.31.1` to your application's `pom.xml`.

```xml
<dependency>
    <groupId>dev.omninet</groupId>
    <artifactId>omninet-sdk</artifactId>
    <version>1.31.1</version>
</dependency>
```

You can also use `target/omninet-sdk-1.31.1.jar` directly. It includes a private copy of Jackson
and needs no external runtime dependencies.

## Usage

Set `OMNINET_URL` to your Seller API base URL and `OMNINET_API_KEY` to your token without the
`Bearer` prefix. This example fetches the first page of merchant locations.

```java
import dev.omninet.sdk.OmninetClient;
import dev.omninet.sdk.fbs.model.LocationListFilter;
import dev.omninet.sdk.fbs.model.LocationListRequest;

public class Example {
    public static void main(String[] args) {
        var client = OmninetClient.builder()
                .baseUrl(System.getenv("OMNINET_URL"))
                .apiKey(System.getenv("OMNINET_API_KEY"))
                .build();

        var request = LocationListRequest.builder()
                .filter(LocationListFilter.builder().build())
                .limit(10)
                .build();

        var page = client.fbs().merchantLocationList(request);
        if (page != null) {
            System.out.println("Locations on this page: " + page.locations().size());
        }
    }
}
```

Operations with a JSON body accept a typed request. Call operations without a body directly,
for example `client.product().brandsCapabilities()`. Empty responses return `null`.

## Configuring HTTP timeouts

The default connection timeout is 5 seconds and the request timeout is 30 seconds.
Use `java.time.Duration` to override either value when building the client.

```java
var client = OmninetClient.builder()
        .baseUrl(System.getenv("OMNINET_URL"))
        .apiKey(System.getenv("OMNINET_API_KEY"))
        .connectTimeout(java.time.Duration.ofSeconds(3))
        .requestTimeout(java.time.Duration.ofSeconds(15))
        .build();
```

## Documentation

See the [method reference](docs/README.md) for Java examples and HTTP routes by domain.

[fbs](docs/fbs.md), [product](docs/product.md), [dbs](docs/dbs.md), [fbo](docs/fbo.md), [billing](docs/billing.md), [cross-border](docs/cross-border.md), [onboarding](docs/onboarding.md)

See [Omninet Docs](https://docs.omni-net.dev) for the full API reference.

<details>
<summary>Partner onboarding</summary>

Create a client with the onboarding base URL and call `client.onboarding()`.
The SDK omits the Seller token on onboarding routes. Check any separate gateway requirements
with your platform.

1. Call `partnerOfferGet` and submit `partnerOnboardingCreate`.
2. Poll `partnerRequestStatusList` for the matching request ID until `ACTIVE`. Stop on `FAILED`.
3. Call `partnerCredentialsCreate` once. Store `credentials().apiToken()` and the optional
   `credentials().expiresAt()` immediately. The token can only be retrieved once.
4. Use the token to build the Seller client shown above. For a child account, call
   `partnerCabinetCreate` and repeat steps 2 and 3 with the new request ID.

</details>

<details>
<summary>Errors and JSON handling</summary>

- `IllegalArgumentException` indicates invalid input. Seller calls without an API key throw `IllegalStateException`.
- `OmninetClient.ApiException` exposes `getStatusCode()` and `getBody()`. Keep response bodies and credentials out of logs.
- `OmninetClient.TransportException` wraps network and JSON errors. The SDK does not retry failed operations automatically.

Required nullable fields are serialized as `null` when unset. Optional null fields are omitted.
Unknown enum values map to `UNKNOWN_VALUE`. The SDK handles JSON internally. An application's
own Jackson mapper does not interpret the SDK's relocated annotations.

</details>

<details>
<summary>Building and testing the SDK</summary>

Run `mvn clean verify` with a JDK that supports release 11. Distribute the main JAR,
not the intermediate `original-` JAR.

For the Java 11 build, `mvn clean verify -Pcompat` tests the same JAR on Java 11, 17, 21 and 25.
It checks the runtime version, JAR digest, class loading, Jackson isolation and a local HTTP round trip.
Set `JAVA11_HOME`, `JAVA17_HOME`, `JAVA21_HOME` and `JAVA25_HOME` to JDK roots if needed.
These settings take precedence over the Maven JVM and JDKs in the user's `.jdks` directory.

</details>
