# JSON Web Token (JWT) – Notes

## 1. What is JWT?

**JWT (JSON Web Token)** is an open standard (RFC 7519) used for securely transmitting information between parties as a JSON object.

JWTs are commonly used for:

* Authentication
* Authorization
* Information exchange
* Single Sign-On (SSO)
* API Security

A JWT is digitally signed to ensure the data has not been tampered with.

---

## 2. JWT Structure

A JWT consists of **three parts** separated by dots (`.`):

```
Header.Payload.Signature
```

Example:

```
eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9
.
eyJ1c2VySWQiOjEyMywicm9sZSI6ImFkbWluIn0
.
SflKxwRJSMeKKF2QT4fwpMeJf36POk6yJV_adQssw5c
```

---

## 3. JWT Components

### A. Header

Contains metadata about the token.

Example:

```json
{
  "alg": "HS256",
  "typ": "JWT"
}
```

Where:

* `alg` = Signing algorithm
* `typ` = Token type

Common algorithms:

* HS256 (HMAC SHA-256)
* HS384
* HS512
* RS256 (RSA)
* ES256 (ECDSA)

---

### B. Payload

Contains claims (data).

Example:

```json
{
  "sub": "123456789",
  "name": "John Doe",
  "role": "admin"
}
```

---

### C. Signature

Used to verify token integrity.

For HS256:

```text
HMACSHA256(
    base64UrlEncode(header) + "." +
    base64UrlEncode(payload),
    secret
)
```

If the payload changes, the signature becomes invalid.

---

## 4. JWT Claims

Claims are statements about a user or entity.

### Registered Claims

| Claim | Meaning         |
| ----- | --------------- |
| iss   | Issuer          |
| sub   | Subject         |
| aud   | Audience        |
| exp   | Expiration Time |
| nbf   | Not Before      |
| iat   | Issued At       |
| jti   | JWT ID          |

Example:

```json
{
  "iss": "auth-server",
  "sub": "user123",
  "exp": 1719999999
}
```

---

### Public Claims

Custom claims that are publicly defined.

Example:

```json
{
  "email": "user@example.com"
}
```

---

### Private Claims

Application-specific claims.

Example:

```json
{
  "role": "admin",
  "department": "IT"
}
```

---

## 5. JWT Authentication Flow

### Step 1: User Login

```
User → Username & Password → Server
```

### Step 2: Server Validates

If credentials are correct:

```
Server → JWT Token → User
```

### Step 3: Store Token

Client stores token in:

* HttpOnly Cookie (recommended)
* Local Storage
* Session Storage

### Step 4: Access Protected Resources

```
Authorization: Bearer <JWT>
```

### Step 5: Verification

Server verifies:

* Signature
* Expiry
* Claims

If valid:

```
Access Granted
```

---

## 6. JWT Example

### Payload

```json
{
  "userId": 101,
  "username": "alice",
  "role": "admin",
  "exp": 1719999999
}
```

Encoded JWT:

```text
xxxxx.yyyyy.zzzzz
```

---

## 7. JWT Types

### A. Signed JWT (JWS)

Provides:

* Integrity
* Authentication

Not encrypted.

Anyone can decode the payload.

Example:

```
Header.Payload.Signature
```

---

### B. Encrypted JWT (JWE)

Provides:

* Confidentiality
* Integrity

Payload is encrypted.

---

## 8. Advantages of JWT

### Stateless

No session storage required.

### Scalable

Works well in distributed systems.

### Compact

Small size.

### Cross-Domain Support

Suitable for APIs and microservices.

### Fast Verification

Only signature validation needed.

---

## 9. Disadvantages of JWT

### Cannot Be Revoked Easily

Once issued, it remains valid until expiration.

### Larger Than Session IDs

Contains data and signature.

### Sensitive Data Exposure

Payload is Base64URL encoded, not encrypted.

### Token Theft Risk

Stolen tokens can be reused.

---

## 10. JWT Security Best Practices

### Use HTTPS

Prevent token interception.

### Keep Expiration Short

Example:

```json
{
  "exp": 1719999999
}
```

Use:

* Access Token: 5–15 minutes
* Refresh Token: Days/Weeks

### Use Strong Secrets

Bad:

```text
secret123
```

Good:

```text
a8F!93kLm#2XzP$QwR9
```

### Validate Claims

Always verify:

* exp
* iss
* aud

### Store Securely

Prefer:

* HttpOnly Cookies
* Secure Cookies

Avoid:

* Local Storage (for highly sensitive applications)

### Rotate Refresh Tokens

Generate a new refresh token after each use.

---

## 11. Common JWT Vulnerabilities

### 1. Weak Secret Key

Attackers can brute-force HS256 secrets.

Example:

```text
secret
password
123456
```

Mitigation:

* Use strong random secrets.

---

### 2. Token Disclosure

JWT stored in Local Storage may be stolen through XSS.

Mitigation:

* HttpOnly cookies
* CSP
* XSS protection

---

### 3. Algorithm Confusion

Improper validation may allow attackers to manipulate the algorithm field.

Mitigation:

* Explicitly enforce allowed algorithms.

---

### 4. Missing Signature Verification

Some applications decode JWTs without verifying signatures.

Mitigation:

```text
Verify first, then trust.
```

---

### 5. Long-Lived Tokens

Tokens valid for months increase risk.

Mitigation:

* Short expiration
* Refresh token mechanism

---

## 12. JWT vs Session-Based Authentication

| Feature        | JWT       | Session                  |
| -------------- | --------- | ------------------------ |
| Server Storage | No        | Yes                      |
| Scalability    | High      | Medium                   |
| Revocation     | Difficult | Easy                     |
| Performance    | Fast      | Depends on session store |
| Stateless      | Yes       | No                       |

---

## 13. JWT in HTTP Request

```http
GET /api/profile HTTP/1.1
Host: example.com
Authorization: Bearer eyJhbGciOi...
```

Server:

1. Extract token
2. Verify signature
3. Validate claims
4. Authorize user

---

## 14. JWT Lifecycle

```text
User Login
      ↓
JWT Issued
      ↓
Client Stores Token
      ↓
Requests Sent
      ↓
Server Verifies
      ↓
Access Granted
      ↓
Token Expires
      ↓
Refresh Token Used
      ↓
New JWT Issued
```

---

## Exam/Interview Questions

1. What is JWT and why is it used?
2. Explain the three parts of a JWT.
3. What is the difference between JWS and JWE?
4. What are registered claims in JWT?
5. How does JWT authentication work?
6. Why is JWT considered stateless?
7. What are common JWT security vulnerabilities?
8. How do refresh tokens work?
9. JWT vs Session Authentication?
10. Why should JWTs be transmitted only over HTTPS?

### Key Definition

> **JWT (JSON Web Token)** is a compact, URL-safe token format used for authentication and authorization. It consists of a Header, Payload, and Signature, enabling secure and stateless communication between clients and servers.
