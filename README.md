### LEARNING Spring Security (Basic Authentication)

Topics covered by this project:
* Spring security (Basic Authentication)
* User authorization
* Password hashing
* Prevent from CORS issue when Spring Security is used
* Configuration of SecurityFilterChain
* Using localStorage (frontEnd)

No end point to create a user, however two default users provided:
1. User (ROLE_USER):
> username: user
> 
> password: userPass

2. Admin (ROLE_ADMIN):
> username: admin
>
> password: adminPass

Frontend:
>https://github.com/pauliustechin/spring-security-basic-auth-frontend-react
>
> Port: 5173
>
>In case if React is running on different port it must be changed in application.properties file
to corresponding port.

Postman requests in json file format provided with a project.

Run file:
>SecurityBasicAuthApplication

H2 database console (default connection):
> http://localhost:8080/h2-console



