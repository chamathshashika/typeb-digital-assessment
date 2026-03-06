# typeb-digital-assessment
Simple HTTP API


## How to Run the Application

#### Run using Maven
mvn spring-boot:run

#### The application will start on
http://localhost:8080

#### Example request
curl "http://localhost:8080/hello-world?name=Alice"

#### Expected result
{
  "message": "Hello Alice"
}


## How to run tests
Run all unit test using: mvn test

#### This project include tests that verify:
- Valid inputs (A-M, a-m)
- Invalid inputs (N-Z, n-z)
- Empty input
- Blank input


## Assumptions
- Only first character of the name is used for validation
- if the name parameter is missing, empty or blank, response will be invalid input