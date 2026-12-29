# Omninet Java SDK — API Reference (v1.31.1)

The SDK bundles the following API domains into a single client.

- [billing](./billing.md) — 12 operations
- [cross-border](./cross-border.md) — 12 operations
- [dbs](./dbs.md) — 39 operations
- [fbo](./fbo.md) — 26 operations
- [fbs](./fbs.md) — 34 operations
- [onboarding](./onboarding.md) — 5 operations
- [product](./product.md) — 39 operations

## Getting started

```java
var client = dev.omninet.sdk.OmninetClient.builder()
        .baseUrl(System.getenv("OMNINET_URL"))
        .apiKey(System.getenv("OMNINET_API_KEY"))
        .build();
```

Each page shows how to call a domain through the client. Import request types from
`dev.omninet.sdk.<domain>.model` and supply the required fields in each builder.
For Cross-Border, use `client.crossBorder()` and the `crossborder` package.

See the [SDK README](../README.md) for installation, authentication and onboarding.
