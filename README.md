# ᚾ Nornir

**Nornir** is a REST API for Norse rune readings (Elder Futhark). The user picks a spread type, the app draws runes at random and explains each one according to its position in the spread.

The name comes from the **Norns**, the three figures of Norse mythology who weave fate: past, present and future.

> 🚧 **Work in progress.** This README describes the scope of version 1.
 
---

## ✨ Features (v1)

- Browse the **25 runes** of the Elder Futhark (24 runes + Wyrd, the blank rune), with their symbol, translation, keywords and meaning.
- List the available **spread types**:
  - **One-rune spread**: returns the rune's general meaning.
  - **Three-rune spread**: past, present and future.
- **Make a reading**: the app draws random runes without repetition and explains each one according to its position.
- **Reversed runes**: a rune can be drawn reversed, which changes its meaning. Symmetrical runes (such as Gebo, Isa or Dagaz) cannot be reversed, and the reading logic takes this into account.
  Version 1 has no user accounts and no reading history. It is designed so that new spread types can easily be added later.

> ℹ️ The rune content (meanings, keywords) is in Spanish, as the app is aimed at Spanish-speaking users. The code and the API are in English.
 
---

## 🛠️ Tech stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot (Spring Web, Spring Data JPA, Validation) |
| Database | MySQL 8 |
| Build | Maven |
| Testing | JUnit 5 |
| Frontend | Lovable *(coming soon)* |
 
---

## 🔌 Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/runes` | Returns all runes |
| `GET` | `/api/runes/{name}` | Returns a rune's details, including its meanings by position |
| `GET` | `/api/spread-types` | Returns the available spread types |
| `POST` | `/api/readings` | Makes a reading |

### Example: making a reading

**Request**

```http
POST /api/readings
Content-Type: application/json
 
{
  "spreadType": "THREE_RUNES"
}
```

**Response**

```json
{
  "spreadType": "THREE_RUNES",
  "runes": [
    {
      "name": "Fehu",
      "symbol": "ᚠ",
      "reversed": false,
      "position": "PAST",
      "meaning": "Has construido una base de recursos o logros sobre la que apoyarte."
    }
  ]
}
```
 
---

## 🧱 Data model

- **Rune**: name, symbol, ætt, translation, keywords, upright and reversed meaning, and whether it can be reversed.
- **RunePositionMeaning**: a rune's meaning in a given position (past, present or future), upright or reversed.
- **SpreadType**: a type of spread (code, name and number of runes).
- **SpreadPosition**: each position within a spread type, with its order.
---

## 🚀 Running locally

**Requirements:** Java 21, MySQL 8 and Maven (or the included `./mvnw` wrapper).

**1. Create the database**

```sql
CREATE DATABASE nornir CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

**2. Set the database credentials as environment variables**

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_password
```

**3. Clone and run**

```bash
git clone https://github.com/Selihelv/nornir.git
cd nornir
./mvnw spring-boot:run
```

The API runs at `http://localhost:8080`. On startup, the tables are created and filled with the rune data from `data.sql`.

### Tests

```bash
./mvnw test
```
 
---

## 🗺️ Roadmap

- [ ] `GET /api/runes` with sample data
- [ ] Rune details with meanings by position
- [ ] Spread types
- [ ] Reading logic + unit tests
- [ ] Validation and error handling (`@ControllerAdvice`)
- [ ] Full content for all 25 runes
- [ ] CORS configuration + Lovable frontend
- [ ] Deployment
  **Ideas for v2:** user accounts and login, reading history, new spread types and a rune of the day.

---

## 👤 Developer

**Selim**: [github.com/Selihelv](https://github.com/Selihelv)
 