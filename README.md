## Implementation 

### 1. Project Architecture
The project splits the code into three main layers:
* **The Controller Layer** (`EmployeeController.java`) handles incoming HTTP endpoints. I used Spring's `@GetMapping` and `@PostMapping` annotations here.
* **The Service Layer** (`EmployeeService.java` & `EmployeeServiceImpl.java`) since we don't need a database  this stores the list of employees in memory.
* **The Data/Model Layer** (`EmployeeImpl.java` & `CreateEmployeeRequest.java`) defines the data structures. `EmployeeImpl` implements the required interface, and `CreateEmployeeRequest` acts as the DTO for the POST request body.

### 2. Design Decisions
* **In-Memory Store**: I used a `LinkedHashMap` to store employees, and stay in the order which they were added
* **Initial Data**: I preloaded 3 mock employees inside the service constructor.
* **Errors**: If a UUID lookup fails, the service throws a standard Spring `ResponseStatusException` (which automatically returns a `404 Not Found` response).

Also Followed `./gradlew spotlessApply` rules.

And tested the api's on POSTMAN.
