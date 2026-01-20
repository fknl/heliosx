## How To Run
mvn clean package  
java -jar target/genovia-0.0.1-SNAPSHOT.jar

## There is 3 rest api
-/products (GET) 
    To see what products are there and their ids
-/questions/{productId} (GET)
    To get the questions about related product
-/questions/{productId} (POST)
    To send the questions and get the result

## Please check Heliosx.postman_collection for example payloads


Products.json and Questions.json is replication of database. 
Repository folder reads from these files. These files shows the real data structure

My approach is stick the related questions to the Product. If you need a new question just add it to the questions and set it 
to the related product.
All necessary information is at questions like can e multiple answer , all choices and correct answers.
With json ignore properties some data is hidden at rest level like answers



