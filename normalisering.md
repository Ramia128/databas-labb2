# Labb 2 del 2 - Rami Aldelemi

## 1. Dela upp kunduppgifterna

Jag delade upp kunduppgifterna i namn, e-post och telefon. Speltiden anges i minuter så att värdet i kolumnen kan vara
ett tal.

| uthyrningsnummer | datum      | kundnamn  | epost            | telefon     | filmtitel   | speltid_min |
|------------------|------------|-----------|------------------|-------------|-------------|-------------|
| 101              | 2026-11-01 | Anna Berg | anna@example.com | 070-1111111 | Stjärnresan | 119         |
| 102              | 2026-11-02 | Erik Lind | erik@example.com | 070-2222222 | Månjakten   | 99          |
| 103              | 2026-11-05 | Anna Berg | anna@example.com | 070-1111111 | Månjakten   | 99          |

## 2. Lägg kunderna i en egen tabell

Annas namn och telefonnummer finns på två rader. Om hon byter nummer måste det ändras på båda raderna. Jag sparar
kunduppgifterna en gång och använder e-post som primärnyckel eftersom den identifierar kunden i uppgiften.

**kund**

| epost (PK)       | namn      | telefon     |
|------------------|-----------|-------------|
| anna@example.com | Anna Berg | 070-1111111 |
| erik@example.com | Erik Lind | 070-2222222 |

**uthyrning efter att kunduppgifterna flyttats**

| uthyrningsnummer (PK) | datum      | kund_epost (FK)  | filmtitel   | speltid_min |
|-----------------------|------------|------------------|-------------|-------------|
| 101                   | 2026-11-01 | anna@example.com | Stjärnresan | 119         |
| 102                   | 2026-11-02 | erik@example.com | Månjakten   | 99          |
| 103                   | 2026-11-05 | anna@example.com | Månjakten   | 99          |

`kund_epost` pekar på `kund.epost`. Speltiden för Månjakten står fortfarande på två rader.

## 3. Lägg filmerna i en egen tabell

Jag sparar speltiden en gång per film. Titeln är primärnyckel eftersom den identifierar filmen i den här uppgiften.
Kundtabellen från steg 2 ingår i den färdiga modellen tillsammans med de här två tabellerna.

**film**

| titel (PK)  | speltid_min |
|-------------|-------------|
| Stjärnresan | 119         |
| Månjakten   | 99          |

**uthyrning**

| uthyrningsnummer (PK) | datum      | kund_epost (FK)  | filmtitel (FK) |
|-----------------------|------------|------------------|----------------|
| 101                   | 2026-11-01 | anna@example.com | Stjärnresan    |
| 102                   | 2026-11-02 | erik@example.com | Månjakten      |
| 103                   | 2026-11-05 | anna@example.com | Månjakten      |

Uthyrningsnumret identifierar varje uthyrning. `kund_epost` pekar på `kund.epost` och `filmtitel` pekar på `film.titel`.

## Relationer

- **Kund och uthyrning (en-till-många).** En kund kan ha flera uthyrningar. Varje uthyrning har en kund.
- **Film och uthyrning (en-till-många).** En film kan förekomma i flera uthyrningar. Varje uthyrning gäller en film.

Alla uppgifter finns kvar. För uthyrning 103 kan jag till exempel hämta datumet från `uthyrning`, Annas namn och telefon
från `kund` och speltiden 99 minuter från `film`.