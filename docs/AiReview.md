

# AiReview

Screenshot proofs: the advisory AI check, when the organization turned it on. It never decides the result.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**model** | **String** |  |  [optional] |
|**at** | **OffsetDateTime** |  |  [optional] |
|**findings** | [**AiReviewFindings**](AiReviewFindings.md) |  |  [optional] |
|**addressMatch** | **Boolean** |  |  [optional] |
|**app** | [**AiReviewApp**](AiReviewApp.md) |  |  [optional] |
|**error** | **String** |  |  [optional] |
|**inferenceGeo** | **String** | Where the Claude API ran the check, as it reported it (requested: us). |  [optional] |



