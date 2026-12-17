

# AiReviewFindings


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**walletApp** | **String** |  |  [optional] |
|**appKind** | [**AppKindEnum**](#AppKindEnum) |  |  [optional] |
|**addressesVisible** | **List&lt;String&gt;** |  |  [optional] |
|**declaredAddressShown** | [**DeclaredAddressShownEnum**](#DeclaredAddressShownEnum) |  |  [optional] |
|**codeShown** | **Boolean** |  |  [optional] |
|**editingSigns** | **List&lt;String&gt;** |  |  [optional] |
|**assessment** | [**AssessmentEnum**](#AssessmentEnum) |  |  [optional] |
|**summary** | **String** |  |  [optional] |



## Enum: AppKindEnum

| Name | Value |
|---- | -----|
| SELF_HOSTED_WALLET | &quot;self_hosted_wallet&quot; |
| HARDWARE_WALLET_APP | &quot;hardware_wallet_app&quot; |
| EXCHANGE_OR_CUSTODIAL | &quot;exchange_or_custodial&quot; |
| BLOCK_EXPLORER | &quot;block_explorer&quot; |
| OTHER | &quot;other&quot; |
| UNKNOWN | &quot;unknown&quot; |



## Enum: DeclaredAddressShownEnum

| Name | Value |
|---- | -----|
| EXACT | &quot;exact&quot; |
| PARTIAL | &quot;partial&quot; |
| NOT_SHOWN | &quot;not_shown&quot; |



## Enum: AssessmentEnum

| Name | Value |
|---- | -----|
| CONSISTENT | &quot;consistent&quot; |
| DOUBTFUL | &quot;doubtful&quot; |
| INCONSISTENT | &quot;inconsistent&quot; |



