

# WebhookEvent

The body POSTed to your webhook endpoint. Check the AddressProofs-Signature header before trusting it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The delivery id (whd_…); retries keep it, so use it to ignore duplicates. |  |
|**type** | **WebhookEventType** |  |  |
|**created** | **Integer** | Unix seconds. |  |
|**data** | **WebhookEventData** |  |  |



