

# EvidenceBundle

Signed record of one verification. Verify `signature` over the canonical JSON of every field except `digest` and `signature` (see the evidence docs).

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**_object** | [**ObjectEnum**](#ObjectEnum) |  |  [optional] |
|**version** | **Integer** |  |  [optional] |
|**organization** | **String** |  |  [optional] |
|**verification** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**issuedAt** | **OffsetDateTime** |  |  [optional] |
|**expiresAt** | **OffsetDateTime** |  |  [optional] |
|**submittedAt** | **OffsetDateTime** |  |  [optional] |
|**completedAt** | **OffsetDateTime** |  |  [optional] |
|**subject** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**statement** | **String** |  |  [optional] |
|**proofAsReceived** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**verificationResult** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**failureReason** | **String** |  |  [optional] |
|**serverTime** | **OffsetDateTime** |  |  [optional] |
|**digest** | [**EvidenceBundleDigest**](EvidenceBundleDigest.md) |  |  [optional] |
|**signature** | [**EvidenceBundleSignature**](EvidenceBundleSignature.md) |  |  [optional] |



## Enum: ObjectEnum

| Name | Value |
|---- | -----|
| EVIDENCE_BUNDLE | &quot;evidence_bundle&quot; |



