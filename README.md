# harbor-intake

Spring Boot intake for the shop desk. A message comes in, an intent is named, a policy says what the draft may promise, and the reply is returned with a ticket id.

```
POST /intake
{"text": "I was charged twice on INV-2041"}
```

```
mvn spring-boot:run
mvn test
```

The classifier is cue words on purpose. I got tired of a model promising refunds I cannot make.

## Framework modules

Spring Boot modules under `bench.harbor.desk`: JPA entities, repositories, validated commands, services, and REST controllers. H2 is in-memory so `mvn spring-boot:run` creates the tables. A save is refused when the detail promises a refund or asks for a password.
