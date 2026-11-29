# Labb2 - Rami Aldelemi

[SQL-fil](verksamhet.sql)

## Datamodell

| Tabell         | Uppgifter                                                                  |
|----------------|----------------------------------------------------------------------------|
| `department`   | Avdelnings-id, namn och ort                                                |
| `person`       | Person-id, förnamn, efternamn, e-post, anställningsdatum och avdelnings-id |
| `access_card`  | Kortnummer, utfärdandedatum, sista giltighetsdatum och person-id           |
| `skill`        | Kompetens-id, namn och beskrivning                                         |
| `person_skill` | Person-id och kompetens-id                                                 |

Jag använder `INT` för id, `VARCHAR` för text och kortnummer och `DATE` för datum. Kolumnerna är obligatoriska. E-post
och kompetensnamn ska vara unika.

- Avdelnings-id, person-id, kortnummer och kompetens-id är primärnycklar i sina respektive tabeller.
- `person.department_id` är en främmande nyckel till avdelningen. Varje person har en avdelning. En avdelning kan ha
  flera personer eller vara tom.
- `access_card.person_id` är en unik främmande nyckel till personen. Det gör att varje person kan ha högst ett kort.
- `person_skill` kopplar personer och kompetenser. Båda id-kolumnerna är främmande nycklar och bildar tillsammans
  primärnyckeln. Då kan samma koppling bara sparas en gång. Både en person och en kompetens kan finnas utan någon
  koppling.

![MySQL](bilder/datamodell.png)

# G-nivå

## G1 – Anställda med avdelning

Med `INNER JOIN` visas varje anställd tillsammans med sin avdelning.

![G1](bilder/g1.png)

## G2 – Alla avdelningar

Med `LEFT JOIN` visas även avdelningarna i Göteborg som saknar anställda. Förnamn och efternamn blir `NULL` på de
raderna.

![G2](bilder/g2.png)

## G3 – Java

`Person`, `Department` och `AccessCard` motsvarar tabellerna. En person har ett avdelningsobjekt och kan ha ett
passerkort. För Emilia är kortet `null`.

Öppna projektet i IntelliJ med Java 25 eller nyare och kör `Main.java`. Testdatan skapas i Java när programmet startar.

# VG-nivå

## VG1 – Anställda med passerkort

Emilia visas även fast hon saknar passerkort. Hennes kortnummer blir `NULL`.

![VG1](bilder/vg1.png)

## VG2 – Alla avdelningar med passerkort

Båda Göteborgsavdelningarna visas trots att de är tomma. Emilia visas också, med `NULL` som kortnummer.

![VG2](bilder/vg2.png)

## VG3 – En anställds uppgifter

Cecilia får två rader eftersom hon har Java och Git. Hennes person-, avdelnings- och kortuppgifter upprepas på varje
rad.

![VG3 Cecilia](bilder/vg3cecilia.png)

Emilia saknar både passerkort och kompetenser. `LEFT JOIN` gör att hon ändå visas, med `NULL` i de kolumnerna.

![VG3 Emilia](bilder/vg3emilia.png)

## VG4 – INNER JOIN och LEFT JOIN

Med `INNER JOIN` försvinner IT och Logistik i Göteborg eftersom de saknar anställda.

![VG4 INNER JOIN](bilder/vg4inner.png)

Med `LEFT JOIN` visas båda och personens förnamn och efternamn blir `NULL`.

![VG4 LEFT JOIN](bilder/vg4left.png)

## VG5 – Kompetenser i Java

`Skill` motsvarar kompetenstabellen. I `Person` använder jag en `List<Skill>` för kopplingen. Chik och Cecilia delar
samma Java-objekt och Cecilia har även Git. Emilia har en tom lista. Projektledning finns registrerad utan att vara
kopplad till någon.

![Java-utskrift för G3 och VG5](bilder/java.png)