# VerificationsApi

All URIs are relative to *https://addressproofs.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**cancelVerification**](VerificationsApi.md#cancelVerification) | **POST** /verifications/{id}/cancel | Cancel a pending verification |
| [**cancelVerificationWithHttpInfo**](VerificationsApi.md#cancelVerificationWithHttpInfo) | **POST** /verifications/{id}/cancel | Cancel a pending verification |
| [**checkVerificationCoverage**](VerificationsApi.md#checkVerificationCoverage) | **GET** /verifications/{id}/covers | Check whether a verified proof covers an address |
| [**checkVerificationCoverageWithHttpInfo**](VerificationsApi.md#checkVerificationCoverageWithHttpInfo) | **GET** /verifications/{id}/covers | Check whether a verified proof covers an address |
| [**createVerification**](VerificationsApi.md#createVerification) | **POST** /verifications | Create a verification |
| [**createVerificationWithHttpInfo**](VerificationsApi.md#createVerificationWithHttpInfo) | **POST** /verifications | Create a verification |
| [**getVerification**](VerificationsApi.md#getVerification) | **GET** /verifications/{id} | Get a verification |
| [**getVerificationWithHttpInfo**](VerificationsApi.md#getVerificationWithHttpInfo) | **GET** /verifications/{id} | Get a verification |
| [**getVerificationEvidence**](VerificationsApi.md#getVerificationEvidence) | **GET** /verifications/{id}/evidence | Get the signed evidence bundle |
| [**getVerificationEvidenceWithHttpInfo**](VerificationsApi.md#getVerificationEvidenceWithHttpInfo) | **GET** /verifications/{id}/evidence | Get the signed evidence bundle |
| [**getVerificationScreenshot**](VerificationsApi.md#getVerificationScreenshot) | **GET** /verifications/{id}/screenshot | Download the customer&#39;s screenshot |
| [**getVerificationScreenshotWithHttpInfo**](VerificationsApi.md#getVerificationScreenshotWithHttpInfo) | **GET** /verifications/{id}/screenshot | Download the customer&#39;s screenshot |
| [**listVerifications**](VerificationsApi.md#listVerifications) | **GET** /verifications | List verifications |
| [**listVerificationsWithHttpInfo**](VerificationsApi.md#listVerificationsWithHttpInfo) | **GET** /verifications | List verifications |
| [**reviewVerification**](VerificationsApi.md#reviewVerification) | **POST** /verifications/{id}/review | Approve or reject a verification that needs review |
| [**reviewVerificationWithHttpInfo**](VerificationsApi.md#reviewVerificationWithHttpInfo) | **POST** /verifications/{id}/review | Approve or reject a verification that needs review |



## cancelVerification

> Verification cancelVerification(id)

Cancel a pending verification

The link stops working. Only pending verifications can be canceled.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            Verification result = apiInstance.cancelVerification(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#cancelVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **409** | The verification isn&#39;t pending (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## cancelVerificationWithHttpInfo

> ApiResponse<Verification> cancelVerificationWithHttpInfo(id)

Cancel a pending verification

The link stops working. Only pending verifications can be canceled.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            ApiResponse<Verification> response = apiInstance.cancelVerificationWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#cancelVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **409** | The verification isn&#39;t pending (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## checkVerificationCoverage

> Coverage checkVerificationCoverage(id, address, maxIndex)

Check whether a verified proof covers an address

A whole-wallet (xpub) proof covers every receive and change address of the account up to &#x60;max_index&#x60;. Any other proof covers only its own address.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        String address = "address_example"; // String | 
        Integer maxIndex = 1000; // Integer | 
        try {
            Coverage result = apiInstance.checkVerificationCoverage(id, address, maxIndex);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#checkVerificationCoverage");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |
| **address** | **String**|  | |
| **maxIndex** | **Integer**|  | [optional] [default to 1000] |

### Return type

[**Coverage**](Coverage.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## checkVerificationCoverageWithHttpInfo

> ApiResponse<Coverage> checkVerificationCoverageWithHttpInfo(id, address, maxIndex)

Check whether a verified proof covers an address

A whole-wallet (xpub) proof covers every receive and change address of the account up to &#x60;max_index&#x60;. Any other proof covers only its own address.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        String address = "address_example"; // String | 
        Integer maxIndex = 1000; // Integer | 
        try {
            ApiResponse<Coverage> response = apiInstance.checkVerificationCoverageWithHttpInfo(id, address, maxIndex);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#checkVerificationCoverage");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |
| **address** | **String**|  | |
| **maxIndex** | **Integer**|  | [optional] [default to 1000] |

### Return type

ApiResponse<[**Coverage**](Coverage.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## createVerification

> Verification createVerification(createVerificationRequest)

Create a verification

Creates a single-use signing link for one customer. Uses one credit on trial plans.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        CreateVerificationRequest createVerificationRequest = new CreateVerificationRequest(); // CreateVerificationRequest | 
        try {
            Verification result = apiInstance.createVerification(createVerificationRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#createVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createVerificationRequest** | [**CreateVerificationRequest**](CreateVerificationRequest.md)|  | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **402** | Free verifications are used up (credits_exhausted). |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## createVerificationWithHttpInfo

> ApiResponse<Verification> createVerificationWithHttpInfo(createVerificationRequest)

Create a verification

Creates a single-use signing link for one customer. Uses one credit on trial plans.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        CreateVerificationRequest createVerificationRequest = new CreateVerificationRequest(); // CreateVerificationRequest | 
        try {
            ApiResponse<Verification> response = apiInstance.createVerificationWithHttpInfo(createVerificationRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#createVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **createVerificationRequest** | [**CreateVerificationRequest**](CreateVerificationRequest.md)|  | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **201** | Created |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **402** | Free verifications are used up (credits_exhausted). |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## getVerification

> Verification getVerification(id)

Get a verification

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            Verification result = apiInstance.getVerification(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## getVerificationWithHttpInfo

> ApiResponse<Verification> getVerificationWithHttpInfo(id)

Get a verification

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            ApiResponse<Verification> response = apiInstance.getVerificationWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## getVerificationEvidence

> EvidenceBundle getVerificationEvidence(id)

Get the signed evidence bundle

A JSON record of the check, signed with Ed25519. Verify it against the keys at &#x60;/.well-known/jwks.json&#x60; (see the evidence docs).

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            EvidenceBundle result = apiInstance.getVerificationEvidence(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerificationEvidence");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

[**EvidenceBundle**](EvidenceBundle.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## getVerificationEvidenceWithHttpInfo

> ApiResponse<EvidenceBundle> getVerificationEvidenceWithHttpInfo(id)

Get the signed evidence bundle

A JSON record of the check, signed with Ed25519. Verify it against the keys at &#x60;/.well-known/jwks.json&#x60; (see the evidence docs).

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            ApiResponse<EvidenceBundle> response = apiInstance.getVerificationEvidenceWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerificationEvidence");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

ApiResponse<[**EvidenceBundle**](EvidenceBundle.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## getVerificationScreenshot

> File getVerificationScreenshot(id)

Download the customer&#39;s screenshot

For screenshot proofs only. The image as uploaded (JPEG, PNG or WebP); its SHA-256 is in the &#x60;X-Content-SHA256&#x60; header and in the evidence bundle.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            File result = apiInstance.getVerificationScreenshot(id);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerificationScreenshot");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

[**File**](File.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: image/jpeg, image/png, image/webp, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The image. |  * X-Content-SHA256 - Hex SHA-256 of the image. <br>  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## getVerificationScreenshotWithHttpInfo

> ApiResponse<File> getVerificationScreenshotWithHttpInfo(id)

Download the customer&#39;s screenshot

For screenshot proofs only. The image as uploaded (JPEG, PNG or WebP); its SHA-256 is in the &#x60;X-Content-SHA256&#x60; header and in the evidence bundle.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        try {
            ApiResponse<File> response = apiInstance.getVerificationScreenshotWithHttpInfo(id);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#getVerificationScreenshot");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |

### Return type

ApiResponse<[**File**](File.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: image/jpeg, image/png, image/webp, application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | The image. |  * X-Content-SHA256 - Hex SHA-256 of the image. <br>  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## listVerifications

> VerificationList listVerifications(status, customerRef, limit, cursor)

List verifications

Newest first. Use &#x60;next_cursor&#x60; as &#x60;cursor&#x60; for the next page.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        VerificationStatus status = VerificationStatus.fromValue("pending"); // VerificationStatus | 
        String customerRef = "customerRef_example"; // String | 
        Integer limit = 25; // Integer | 
        String cursor = "cursor_example"; // String | 
        try {
            VerificationList result = apiInstance.listVerifications(status, customerRef, limit, cursor);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#listVerifications");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **status** | [**VerificationStatus**](.md)|  | [optional] [enum: pending, awaiting_payment, verified, needs_review, failed, expired, canceled] |
| **customerRef** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **cursor** | **String**|  | [optional] |

### Return type

[**VerificationList**](VerificationList.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## listVerificationsWithHttpInfo

> ApiResponse<VerificationList> listVerificationsWithHttpInfo(status, customerRef, limit, cursor)

List verifications

Newest first. Use &#x60;next_cursor&#x60; as &#x60;cursor&#x60; for the next page.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        VerificationStatus status = VerificationStatus.fromValue("pending"); // VerificationStatus | 
        String customerRef = "customerRef_example"; // String | 
        Integer limit = 25; // Integer | 
        String cursor = "cursor_example"; // String | 
        try {
            ApiResponse<VerificationList> response = apiInstance.listVerificationsWithHttpInfo(status, customerRef, limit, cursor);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#listVerifications");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **status** | [**VerificationStatus**](.md)|  | [optional] [enum: pending, awaiting_payment, verified, needs_review, failed, expired, canceled] |
| **customerRef** | **String**|  | [optional] |
| **limit** | **Integer**|  | [optional] [default to 25] |
| **cursor** | **String**|  | [optional] |

### Return type

ApiResponse<[**VerificationList**](VerificationList.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: Not defined
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## reviewVerification

> Verification reviewVerification(id, reviewRequest)

Approve or reject a verification that needs review

For &#x60;needs_review&#x60; (and &#x60;awaiting_payment&#x60;) verifications: approving makes it &#x60;verified&#x60;, rejecting makes it &#x60;failed&#x60;. A rejection needs a note.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        ReviewRequest reviewRequest = new ReviewRequest(); // ReviewRequest | 
        try {
            Verification result = apiInstance.reviewVerification(id, reviewRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#reviewVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Reason: " + e.getResponseBody());
            System.err.println("Response headers: " + e.getResponseHeaders());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |
| **reviewRequest** | [**ReviewRequest**](ReviewRequest.md)|  | |

### Return type

[**Verification**](Verification.md)


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **409** | The verification can&#39;t be reviewed in its current status (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## reviewVerificationWithHttpInfo

> ApiResponse<Verification> reviewVerificationWithHttpInfo(id, reviewRequest)

Approve or reject a verification that needs review

For &#x60;needs_review&#x60; (and &#x60;awaiting_payment&#x60;) verifications: approving makes it &#x60;verified&#x60;, rejecting makes it &#x60;failed&#x60;. A rejection needs a note.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.VerificationsApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        VerificationsApi apiInstance = new VerificationsApi(defaultClient);
        String id = "ver_3kQ9mT2xLp8VwR4nYc6b"; // String | The verification id (ver_…).
        ReviewRequest reviewRequest = new ReviewRequest(); // ReviewRequest | 
        try {
            ApiResponse<Verification> response = apiInstance.reviewVerificationWithHttpInfo(id, reviewRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling VerificationsApi#reviewVerification");
            System.err.println("Status code: " + e.getCode());
            System.err.println("Response headers: " + e.getResponseHeaders());
            System.err.println("Reason: " + e.getResponseBody());
            e.printStackTrace();
        }
    }
}
```

### Parameters


| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **id** | **String**| The verification id (ver_…). | |
| **reviewRequest** | [**ReviewRequest**](ReviewRequest.md)|  | |

### Return type

ApiResponse<[**Verification**](Verification.md)>


### Authorization

[bearerAuth](../README.md#bearerAuth)

### HTTP request headers

- **Content-Type**: application/json
- **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | OK |  -  |
| **400** | Invalid request: a parameter is missing or wrong (see error.param). |  -  |
| **401** | Missing, malformed or revoked API key. |  -  |
| **403** | The organization is suspended (account_suspended). |  -  |
| **404** | No such verification for this organization. |  -  |
| **409** | The verification can&#39;t be reviewed in its current status (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

