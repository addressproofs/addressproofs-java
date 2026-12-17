

# Verification


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** |  |  |
|**_object** | [**ObjectEnum**](#ObjectEnum) |  |  |
|**status** | **VerificationStatus** |  |  |
|**customerRef** | **String** |  |  |
|**chain** | **String** |  |  [optional] |
|**expectedAddress** | **String** |  |  [optional] |
|**url** | **URI** | The signing link to send to the customer, while pending. Single-use. It points to the shared signing page (verify.addressproofs.com) or to the organization&#39;s own signing domain. |  [optional] |
|**redirectUrl** | **String** |  |  [optional] |
|**metadata** | **Map&lt;String, Object&gt;** |  |  [optional] |
|**createdAt** | **OffsetDateTime** |  |  |
|**expiresAt** | **OffsetDateTime** |  |  |
|**submittedAt** | **OffsetDateTime** |  |  [optional] |
|**completedAt** | **OffsetDateTime** |  |  [optional] |
|**address** | **String** | The proven address, once submitted. |  [optional] |
|**wireChain** | **String** | The chain the proof is for, e.g. BTC-mainnet, ETH-mainnet. |  [optional] |
|**signatureFormat** | **String** | How it was proven, e.g. eip191, bip137, bip322-simple, ton-proof, test-payment, screenshot, declaration. |  [optional] |
|**method** | **String** | How the customer proved it, e.g. wallet, walletconnect, hardware, air-gapped, multisig, xpub, test-payment, screenshot, declaration. |  [optional] |
|**wallet** | **String** | The wallet or device name, as reported. |  [optional] |
|**statement** | **String** | The exact statement the customer signed. |  [optional] |
|**checks** | **List&lt;String&gt;** | What the server verified. |  [optional] |
|**onChainChecks** | **List&lt;String&gt;** | Checks that depend on the chain&#39;s state, for you to confirm where relevant. |  [optional] |
|**xpub** | [**VerificationXpub**](VerificationXpub.md) |  |  [optional] |
|**failureReason** | **String** |  |  [optional] |
|**statementNote** | **String** |  |  [optional] |
|**language** | **String** |  |  [optional] |
|**aiReview** | [**AiReview**](AiReview.md) |  |  [optional] |
|**testPayment** | [**TestPayment**](TestPayment.md) |  |  [optional] |
|**review** | [**Review**](Review.md) |  |  [optional] |



## Enum: ObjectEnum

| Name | Value |
|---- | -----|
| VERIFICATION | &quot;verification&quot; |



