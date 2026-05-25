echo 'Kompelerar java appen'
mvn clean package

echo 'startar singleton'
clear
java -jar ./target/Facade-1.0-SNAPSHOT.jar
