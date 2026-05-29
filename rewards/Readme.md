#  Rewards Project

This project calculates customer reward points based on transaction history using defined reward rules.

---

##  Problem Statement

A customer receives:
-  2 points for every dollar spent **above $100**
-  1 point for every dollar spent **between $50 and $100**
-  No points for transactions below $50

---

##  Features

- Calculate reward points per transaction
- Monthly reward aggregation
- Total reward calculation per customer
- Supports multiple customers and transactions

---

##  Tech Stack

- Java
- Spring Boot
- REST API
- Maven
- H2 dadabase

---

 
## Project Structure 

     rewards-program 

      ├── src/main/java/com/example/rewards 

      │   ├── controller 

      │   ├── service 

      │   ├── model 

      │   ├── exception 
	  
	  │   ├── repository 

      │   └── RewardsApplication.java 

      │ 

      ├── src/test/java/com/example/rewards 

      │   ├── controller 

      │   └── service 

      │ 

      ├── pom.xml 

       └── README.md 

## Endpoint 

POST : http://localhost:8089/api/rewards
http://localhost:8089/api/rewards

Request: 
[
  {
    "customerId": "C1",
    "amount": 120,
    "date": "2024-01-10"
  },
  {
    "customerId": "C1",
    "amount": 75,
    "date": "2024-02-15"
  },
  {
    "customerId": "C2",
    "amount": 200,
    "date": "2024-03-05"
  },
  {
    "customerId": "C2",
    "amount": 40,
    "date": "2024-03-20"
  }
]

Response:
[
    {
        "customerId": "C1",
        "monthlyPoints": {
            "Feb-2024": 25,
            "Jan-2024": 90
        },
        "totalPoints": 115
    },
    {
        "customerId": "C2",
        "monthlyPoints": {
            "Mar-2024": 250
        },
        "totalPoints": 250
    }
]

	   

## Author
Sushama Thipe

