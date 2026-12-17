# CustomersApi

All URIs are relative to *https://addressproofs.com/api/v1*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**closeCustomer**](CustomersApi.md#closeCustomer) | **POST** /customers/close | Record that a customer relationship ended |
| [**closeCustomerWithHttpInfo**](CustomersApi.md#closeCustomerWithHttpInfo) | **POST** /customers/close | Record that a customer relationship ended |
| [**eraseCustomer**](CustomersApi.md#eraseCustomer) | **POST** /customers/erase | Erase a customer&#39;s records |
| [**eraseCustomerWithHttpInfo**](CustomersApi.md#eraseCustomerWithHttpInfo) | **POST** /customers/erase | Erase a customer&#39;s records |
| [**reopenCustomer**](CustomersApi.md#reopenCustomer) | **POST** /customers/reopen | Undo a customer closure |
| [**reopenCustomerWithHttpInfo**](CustomersApi.md#reopenCustomerWithHttpInfo) | **POST** /customers/reopen | Undo a customer closure |
| [**restoreCustomer**](CustomersApi.md#restoreCustomer) | **POST** /customers/restore | Restore an erased customer&#39;s records |
| [**restoreCustomerWithHttpInfo**](CustomersApi.md#restoreCustomerWithHttpInfo) | **POST** /customers/restore | Restore an erased customer&#39;s records |



## closeCustomer

> CustomerClosure closeCustomer(closeCustomerRequest)

Record that a customer relationship ended

Starts the retention period for organizations whose rule counts from the end of the relationship.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CloseCustomerRequest closeCustomerRequest = new CloseCustomerRequest(); // CloseCustomerRequest | 
        try {
            CustomerClosure result = apiInstance.closeCustomer(closeCustomerRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#closeCustomer");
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
| **closeCustomerRequest** | [**CloseCustomerRequest**](CloseCustomerRequest.md)|  | |

### Return type

[**CustomerClosure**](CustomerClosure.md)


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## closeCustomerWithHttpInfo

> ApiResponse<CustomerClosure> closeCustomerWithHttpInfo(closeCustomerRequest)

Record that a customer relationship ended

Starts the retention period for organizations whose rule counts from the end of the relationship.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CloseCustomerRequest closeCustomerRequest = new CloseCustomerRequest(); // CloseCustomerRequest | 
        try {
            ApiResponse<CustomerClosure> response = apiInstance.closeCustomerWithHttpInfo(closeCustomerRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#closeCustomer");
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
| **closeCustomerRequest** | [**CloseCustomerRequest**](CloseCustomerRequest.md)|  | |

### Return type

ApiResponse<[**CustomerClosure**](CustomerClosure.md)>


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## eraseCustomer

> CustomerErased eraseCustomer(customerRefRequest)

Erase a customer&#39;s records

Hides every verification for the customer now and deletes them for good after &#x60;purged_after_days&#x60;; restore undoes it until then. Refused while the organization has a retention hold.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            CustomerErased result = apiInstance.eraseCustomer(customerRefRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#eraseCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

[**CustomerErased**](CustomerErased.md)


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
| **409** | The organization has a retention hold (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## eraseCustomerWithHttpInfo

> ApiResponse<CustomerErased> eraseCustomerWithHttpInfo(customerRefRequest)

Erase a customer&#39;s records

Hides every verification for the customer now and deletes them for good after &#x60;purged_after_days&#x60;; restore undoes it until then. Refused while the organization has a retention hold.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            ApiResponse<CustomerErased> response = apiInstance.eraseCustomerWithHttpInfo(customerRefRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#eraseCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

ApiResponse<[**CustomerErased**](CustomerErased.md)>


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
| **409** | The organization has a retention hold (conflict). |  -  |
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## reopenCustomer

> CustomerReopened reopenCustomer(customerRefRequest)

Undo a customer closure

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            CustomerReopened result = apiInstance.reopenCustomer(customerRefRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#reopenCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

[**CustomerReopened**](CustomerReopened.md)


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## reopenCustomerWithHttpInfo

> ApiResponse<CustomerReopened> reopenCustomerWithHttpInfo(customerRefRequest)

Undo a customer closure

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            ApiResponse<CustomerReopened> response = apiInstance.reopenCustomerWithHttpInfo(customerRefRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#reopenCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

ApiResponse<[**CustomerReopened**](CustomerReopened.md)>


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |


## restoreCustomer

> CustomerRestored restoreCustomer(customerRefRequest)

Restore an erased customer&#39;s records

Within the purge window after an erase.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            CustomerRestored result = apiInstance.restoreCustomer(customerRefRequest);
            System.out.println(result);
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#restoreCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

[**CustomerRestored**](CustomerRestored.md)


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

## restoreCustomerWithHttpInfo

> ApiResponse<CustomerRestored> restoreCustomerWithHttpInfo(customerRefRequest)

Restore an erased customer&#39;s records

Within the purge window after an erase.

### Example

```java
// Import classes:
import com.addressproofs.client.ApiClient;
import com.addressproofs.client.ApiException;
import com.addressproofs.client.ApiResponse;
import com.addressproofs.client.Configuration;
import com.addressproofs.client.auth.*;
import com.addressproofs.client.models.*;
import com.addressproofs.api.CustomersApi;

public class Example {
    public static void main(String[] args) {
        ApiClient defaultClient = Configuration.getDefaultApiClient();
        defaultClient.setBasePath("https://addressproofs.com/api/v1");
        
        // Configure HTTP bearer authorization: bearerAuth
        HttpBearerAuth bearerAuth = (HttpBearerAuth) defaultClient.getAuthentication("bearerAuth");
        bearerAuth.setBearerToken("BEARER TOKEN");

        CustomersApi apiInstance = new CustomersApi(defaultClient);
        CustomerRefRequest customerRefRequest = new CustomerRefRequest(); // CustomerRefRequest | 
        try {
            ApiResponse<CustomerRestored> response = apiInstance.restoreCustomerWithHttpInfo(customerRefRequest);
            System.out.println("Status code: " + response.getStatusCode());
            System.out.println("Response headers: " + response.getHeaders());
            System.out.println("Response body: " + response.getData());
        } catch (ApiException e) {
            System.err.println("Exception when calling CustomersApi#restoreCustomer");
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
| **customerRefRequest** | [**CustomerRefRequest**](CustomerRefRequest.md)|  | |

### Return type

ApiResponse<[**CustomerRestored**](CustomerRestored.md)>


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
| **429** | Too many requests (rate_limited). Retry after a minute. |  -  |

