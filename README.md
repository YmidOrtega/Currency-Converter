# Currency Converter

**A console program that looks up exchange rates and converts amounts between currencies.** It asks
ExchangeRate-API for the rates of the day over Java's `HttpClient` and reads the JSON with Gson. Built for the Alura
Latam programming challenge.

> A learning project from 2024. In 2026 I came back to fix what I had left wrong: see
> [What I fixed](#what-i-fixed).

## How it works

The menu offers three options:

1. **Every rate for one currency.** Type a code (`USD`, `EUR`, `COP`…) and it prints its rate against every
   currency the API supports, more than 160, with the date of the rates.
2. **Convert between two currencies.** Type the source and target codes, it prints the rate, then asks for
   an amount, with or without decimals, and prints the result.
3. **Exit.**

## Run it

You need JDK 17 or newer, Maven, and a free key from [ExchangeRate-API](https://www.exchangerate-api.com).

```bash
git clone https://github.com/YmidOrtega/Currency-Converter.git
cd Currency-Converter
cp .env.example .env      # then write your key in .env
mvn -q compile exec:java
```

The key can also come from the environment variable `EXCHANGE_RATE_API_KEY`, which wins over the file.
`.env` is in `.gitignore`, so it never reaches the repository.

## What I fixed

- **The API key was written in the code**, in a public repository, since 2024. Now each person uses their own,
  and it travels in a header instead of the URL. The old one is still in the git history, but it was revoked.
- **Option 1 also printed "Opción no válida"**, because the `else` of option 2 caught it.
- **The amount reused the menu variable**, so it had to be a whole number, and converting exactly 3 ended the
  program. Amounts are now `BigDecimal` and accept a comma or a point for the decimals.
- **A wrong currency, a bad key or no internet crashed the program** or printed a stack trace. Now each one
  explains itself and the menu comes back.

## Project layout

```
src/com/alura_challenge_2/
├── main/Main.java      Menu and conversion
└── modulo/
    ├── API.java        The requests to ExchangeRate-API and their errors
    ├── ApiKey.java     Reads the key from the environment or .env
    └── Dates.java      The record the JSON maps to
```

---

<picture>
  <source media="(prefers-color-scheme: dark)" srcset="docs/img/seal-dark.svg" />
  <img src="docs/img/seal-light.svg" alt="Seal: Currency Converter, handbuilt by Ymid, Java, HttpClient, Gson, Alura Latam challenge, 2024. Serial: the request it sends to convert US dollars to Colombian pesos" width="880" />
</picture>

<sub>The serial is the request option 2 sends to convert US dollars to Colombian pesos, as `API` builds it.
Each tick of the ring is a character of it. By [Ymid Ortega](https://github.com/YmidOrtega).</sub>
