# Amazon Product Advertising API (PA-API) integration

This document explains how to wire the Amazon Product Advertising API (PA‑API v5) into the Spring Boot app. The repository contains a lightweight scaffold (`AmazonService` + `AmazonController`) that currently returns mock data unless you implement the real PA‑API signing/request logic.

Prerequisites
- An Amazon Associates account and PA‑API access.
- AWS credentials with access key and secret.
- Your Associate Tag (tracking id).

Environment variables
- `AWS_ACCESS_KEY_ID` — your AWS access key
- `AWS_SECRET_ACCESS_KEY` — your AWS secret
- `ASSOCIATE_TAG` — your Amazon Associates tracking id
- `PAAPI_ENABLED=true` — set to enable PA‑API mode (the scaffold returns a doc/error until real signing is implemented)

High level options to implement signing

1) Use an existing Java helper or SDK
- There is no official PA‑API Java SDK published as a Maven artifact by Amazon, but you can:
  - Use AWS SDK SigV4 signer to sign HTTP requests (see `Aws4Signer` in AWS Java SDK v2) and construct the REST call to the PA‑API endpoint.
  - Or reuse community libraries (search for `paapi5` Java wrappers) but verify they are maintained and comply with Amazon policy.

2) Implement SigV4 signing yourself
- Follow the AWS Signature Version 4 documentation:
  https://docs.aws.amazon.com/general/latest/gr/signature-version-4.html
- Steps:
  1. Create the canonical request for PA‑API (method, URI, query, headers, payload hash).
  2. Build the string to sign and compute the signature using your secret key.
  3. Add the `Authorization` header to the request and include required headers (`x-amz-date`, `host`, etc.).

PA‑API endpoints
- SearchItems: `https://webservices.amazon.<tld>/paapi5/searchitems`
- GetItems: `https://webservices.amazon.<tld>/paapi5/getitems`
- Use the correct marketplace TLD for your target (e.g., `amazon.com`, `amazon.co.uk`). See PA‑API docs for exact hostnames.

Caching and rate limits
- PA‑API has strict rate limits. Cache results (we added an in-memory TTL cache in `AmazonService`). For production use a shared cache (Redis).
- Cache search & product details for several minutes (5–30min) to reduce calls and improve UX.

Affiliate links
- Always send users to an Amazon URL containing your Associate tag, for example:
  `https://www.amazon.com/dp/<ASIN>?tag=yourtag-20`
- For marketplaces outside .com, use the marketplace domain and the corresponding tag format required by Amazon.

Security
- Never expose your AWS secret key in client-side code. Keep signing and PA‑API calls on the server.
- Store keys in environment variables or a secrets manager and reference them from CI/CD secrets.

Implementation notes for this repo
- The current `AmazonService` returns mock data for local development. When you implement real PA‑API calls:
  - Replace the mock branches in `searchItems` and `getItem` with signed HTTP requests to PA‑API.
  - Parse PA‑API JSON and return a normalized structure for the frontend and mobile clients.

References
- PA‑API v5 docs: https://webservices.amazon.com/paapi5/documentation/
- AWS Signature v4: https://docs.aws.amazon.com/general/latest/gr/signature-version-4.html
