# Currency Converter

**A console program that looks up exchange rates and converts amounts between currencies.** It asks
ExchangeRate-API for live rates over Java's `HttpClient` and reads the JSON with Gson. Built for the Alura
Latam programming challenge.

> A learning project, kept as I wrote it. The known issues below are left unfixed on purpose, as a record.

## How it works

The menu offers three options:

1. **Every rate for one currency.** Type a code (`USD`, `EUR`, `COP`…) and it prints its rate against every
   currency the API supports, more than 160.
2. **Convert between two currencies.** Type the source and target codes, it prints the rate, then asks for
   an amount and prints the result.
3. **Exit.**

## Run it

A JDK 15 or newer (the menu uses a text block) and the Gson jar:

```bash
git clone https://github.com/YmidOrtega/Currency-Converter.git
cd Currency-Converter
javac -cp gson.jar -d out src/com/alura_challenge_2/*/*.java
java -cp gson.jar:out com.alura_challenge_2.main.Main
```

It needs internet access: every option is one request to the API.

## Known issues

- **The API key is written in the code**, in `API.java`, in a public repository. A key belongs in an
  environment variable.
- **Option 1 also prints "Opción no válida".** After it runs, the `else` that belongs to option 2 catches it.
- **The amount reuses the menu variable**, so it must be a whole number, and converting exactly 3 ends the
  program.

## Project layout

```
src/com/alura_challenge_2/
├── main/Main.java      Menu and conversion
└── modulo/
    ├── API.java        The request to ExchangeRate-API
    └── Dates.java      The record the JSON maps to
```

---

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/img/seal-dark.svg" />
  <img src="docs/img/seal-light.svg" alt="Seal: Currency Converter, handbuilt by Ymid, Java, HttpClient, Gson, Alura Latam challenge, 2024. Serial: the request it sends to convert US dollars to Colombian pesos" width="880" />
</picture>

<sub>The serial is the request option 2 sends to convert US dollars to Colombian pesos, as `Main` builds it,
with the key left out.
Each tick of the ring is a character of it. By [Ymid Ortega](https://github.com/YmidOrtega).</sub>
