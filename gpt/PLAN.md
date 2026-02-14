# Plan aplicatie Android: MoneyPilot

## 1. Scop produs
MoneyPilot este o aplicatie Android care ajuta utilizatorii sa isi urmareasca veniturile/cheltuielile, sa seteze obiective de economii si sa primeasca recomandari simple pentru optimizare financiara.

## 2. Cum produce bani (monetizare)
1. **Reclame (AdMob)**
   - Banner in ecranul principal pentru utilizatorii free.
2. **Abonament Premium (Google Play Billing)**
   - Fara reclame.
   - Categorii custom nelimitate.
   - Export CSV/PDF.
   - Insight-uri avansate.
3. **Upsell punctual**
   - Trial 7 zile Premium.
   - Ecrane de conversie dupa folosirea functiilor cheie.

## 3. MVP tehnic
- Android nativ in Kotlin + Jetpack Compose.
- Arhitectura simpla MVVM.
- Persistenta locala cu liste in memorie (MVP); ulterior Room.
- Ecrane:
  - Dashboard sold curent.
  - Lista tranzactii.
  - Adaugare tranzactie.
  - Ecran Premium.

## 4. Roadmap pe faze
- **Faza 1 (MVP):** UI, adaugare tranzactii, calcul sold, mock Premium.
- **Faza 2:** Room, filtre, grafice.
- **Faza 3:** Billing real, AdMob real, analytics, notificari inteligente.

## 5. Workflow de build & release
- Build automat pe GitHub Actions la push/PR:
  - setup JDK 17
  - lint
  - test
  - assembleDebug
- Optional: job de release manual pentru semnare + upload Play Console.

## 6. KPI business
- Conversie Free -> Premium.
- ARPU (average revenue per user).
- Retentie D7 / D30.
- Cost/venit reclame per utilizator activ.
