# Journal API

This project loads a set of journals from disk and presents them via an API 

## To run

Requires java 18

#### Build:
```
mvn clean install
```
#### Run:

Run `net.openathens.journal.JournalApplication` in your IDE

OR

```
mvn spring-boot:run
```

Under `localhost:8080/api/v1/articles-fetch/all` you should see a list of all journals.