

# ErrorError


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) |  |  |
|**message** | **String** | What went wrong, for people. |  |
|**param** | **String** | The request field the error is about, when there is one. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| INVALID_REQUEST | &quot;invalid_request&quot; |
| AUTHENTICATION_ERROR | &quot;authentication_error&quot; |
| NOT_FOUND | &quot;not_found&quot; |
| CONFLICT | &quot;conflict&quot; |
| GONE | &quot;gone&quot; |
| UNPROCESSABLE | &quot;unprocessable&quot; |
| RATE_LIMITED | &quot;rate_limited&quot; |
| CREDITS_EXHAUSTED | &quot;credits_exhausted&quot; |
| ACCOUNT_SUSPENDED | &quot;account_suspended&quot; |
| INTERNAL_ERROR | &quot;internal_error&quot; |



