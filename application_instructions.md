####applications instructions########
open MySQL 

CREATE DATABASE car_rental;
USE car_rental;

then load the sql files on the gitlab and run

For springboot application 

run application as everything is instructed ensure in the yaml file 

user name is root
password Mysql@135

then connect the database and choose MySQl with the credentials above 

after it successfully connected run the application 

open the postman for the following commands 

 Get : http://localhost:8080/api/customers

 Post: http://localhost:8080/api/customers and write for example 

 {
  "name": "joe",
  "email": "joe@dock.com",
  "phone": "05147946218"
}

 Get : http://localhost:8080/api/cars

Post : http://localhost:8080/api/cars and write for example

{
  "brand": "toyota",
  "dailyrate": 70,
  "model": "yars",
  "status": "Rented",
  "year":2020
}

or 

{
  "brand": "toyota",
  "dailyrate": 70,
  "model": "yars",
  "year":2020
}

Put : http://localhost:8080/api/cars/5/dailyrate and change carId number (5,4,3,etc) but it should be present in the database and write 

50 

Post : http://localhost:8080/api/rentals?carId=11&customerId=2&start=2025-01-01&end=2025-02-05 and write in Params something like 

carId : 5
customerId : 2 
start : 2025-01-01
end :  2025-02-05 

the rental will be done genrating the payment 

go to the database in MySQL to check that the data stored or not 

SELECT * FROM customers;
SELECT * FROM cars;
SELECT * FROM payments;
SELECT * FROM rental;

execute statement by line and you will see the data is stored 

##thank_you##