# JSON Parser

A small JSON validator written from scratch in Java 17, without any JSON library.
It reads a file and tells you if the JSON object inside is valid.

I built it to practise parsing, clean class design and unit testing.

## What it supports

| Feature | Status |
|---|---|
| Empty object `{}` | Done |
| String keys and string values | Done |
| Numbers, `true`, `false`, `null` | Done |
| Errors such as a trailing comma or a key without quotes | Done |
| Nested objects | Partly: the content of a nested object is not fully checked yet |
| Arrays | In progress: `parseArray` exists but is not connected to the validator yet |

## Example

```java
int result = JsonValidator.validateJsonFile("src/main/resources/tests/step3/valid.json");

if (result == ValidationResult.VALID) {
    System.out.println("Valid JSON");
}
```

## Project structure

```
src/main/java/org/example
├── io          reads the file and checks the path
├── validator   JsonValidator (entry point), JsonSyntaxValidator, PrimitiveValidator
└── constants   result codes and array types
src/main/resources/tests   sample JSON files for steps 1 to 4
```

## Run the tests

Requirements: Java 17+ and Maven.

```bash
mvn test
```

The tests for steps 1 and 2 pass. The two tests that use arrays (step 4) fail until array support is finished.

## Next steps

- Connect array parsing to the validator
- Replace `split(",")` with a tokenizer, so that commas inside strings and nested objects work
- Add a command line entry point
