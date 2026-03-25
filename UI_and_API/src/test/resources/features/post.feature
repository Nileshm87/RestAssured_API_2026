Feature: API
Scenario: Testing

#below is token generator url
Given Post API endpoint is available for the service: "https://api-m.sandbox.paypal.com" 
And Query parameters for the service "Auth2Config2" are constructed using the below details
| client_id     | ARnN7otv01ZVzY9f8JHy2dqqFlopxwjbtDuhz6HgdZpCQHWRGCY-D83fIBCqD0342FjYIEYWHY6h5KPZ |
| client_secret | EGb4uRHBht0BIN4jJ4I90wuIf3-_8gmWjqcvCBjUpg21QkokOZHefK2H9tzIApXsZ0THAfVAEOeQAjHa |
| grant_type    | client_credentials |
|Content-Type   | application/x-www-form-urlencoded |
When a POST request is made to the service with endpoints "/v1/oauth2/token"
And copy the accesstoken
And Post status code of the response equals 200
#below we will paste token
Given Get API endpoint is available for the service: "https://api-m.sandbox.paypal.com" 
And Header section 	
|Content-Type|application/json|
|Authorization|Bearer         |
When Get request is made to the service with endpoints "/v2/invoicing/templates"
Then get status code of the response equals 200

And  open url "https://demoqa.com/login"
And Enter user name and password
And click on login button
And verify "admin" is available on home page
And store value of admin in variable "adminvalue"
And enter userename as 
|adminvalue|
And verfiy get response value with UI value
|addresses[1].admin_area_2|adminvalue|