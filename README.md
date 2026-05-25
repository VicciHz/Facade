Detta är en exempelapplikation för designmönstret **Facade**
---

# Facade (Fasad)

## Introduktion

Facade är ett **strukturmönster** som tillhandahåller ett förenklat gränssnitt till ett bibliotek, ett ramverk eller en komplex uppsättning klasser.

---

## Problem

Tänk dig att du måste få din kod att fungera med ett komplext videokonverteringsramverk. För att konvertera en fil behöver du initiera en `VideoFile`, hämta rätt codec via `CodecFactory`, läsa och konvertera bitrate via `BitrateReader` och mixa om ljudet med `AudioMixer` — allt i rätt ordning med rätt beroenden.

Affärslogiken i din app blir hårt kopplad till dessa implementationsdetaljer, koden svår att förstå och varje förändring i ramverket riskerar att ha sönder din kod.

## Lösning

En **Facade** erbjuder ett enkelt gränssnitt till det komplexa delsystemet. Den innehåller precis de funktioner klienten bryr sig om och döljer alla rörliga delar bakom en enda, väldefinierad ingångspunkt.

## När ska Facade användas?

- När du behöver ett enkelt gränssnitt till ett komplext delsystem.
- När du vill strukturera ett delsystem i lager med tydliga ingångspunkter.
- När du vill minska beroenden mellan flera delsystem.

## Struktur

| Roll | Ansvar |
|------|--------|
| **Facade** | Tar emot klientens begäran och koordinerar delsystemet. |
| **Subsystem-klasser** | Innehåller den faktiska logiken; känner inte till Facade. |
| **Klient** | Anropar bara Facade — behöver inte känna till delsystemet. |

---

## Exempel — Videokonverterare (Java)

Scenariot: En `VideoConversionFacade` döljer ett komplext ramverk för videokonvertering. Klienten behöver bara anropa en metod.
