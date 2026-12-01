# Backtracking og cyklusdetektion

## Indhold
| Fil | Opgave |
|---|---|
| `src/main/java/app/Backtracking/Backtracking.java` | Labyrint med backtracking (`solveMaze`) + call stack-trace i konsollen |
| `src/main/java/app/CycleDetection/CycleDetection.java` | Autopilot: Floyd, ringstart/-laengde/hale, HashSet-version, benchmark med 1.000.000 rum, refleksion |
| `visualisering.html` | Trin-for-trin-animation af begge algoritmer (aaben i en browser, ingen server noedvendig) |

## Koer programmerne
Kraever JDK 21 eller nyere. Fra projektmappen:

```powershell
javac -encoding UTF-8 -d out src/main/java/app/Backtracking/Backtracking.java src/main/java/app/CycleDetection/CycleDetection.java
```
```powershell
java -cp out app.Backtracking.Backtracking
```
```powershell
java -cp out app.CycleDetection.CycleDetection
```
Eller koer `main` direkte fra IntelliJ (pom.xml er sat til Java 25, saa brug JDK 25 eller aendr `maven.compiler.source/target`).

## Visualisering
Dobbeltklik paa `visualisering.html`. Vaelg station, tryk *Naeste* eller *Afspil* og foelg markoererne (langsom/hurtig) og tabellen. Labyrinten viser stien (groen), blindgyder (roed) og call stacken. Tag skærmbilleder af trinene til afleveringen.

## Kort om loesningerne
* **Backtracking:** for hvert felt tjekkes graenser, mur, allerede besoegt, maal. Feltet markeres i `path`, de fire retninger proeves (ned, hoejre, op, venstre), og ved blindgyde fjernes feltet igen.
* **Floyd:** to markoerer, en flytter 1 og en flytter 2. Moeder de hinanden, er der en ring. Fase 2 finder ringstart (flyt en markoer til start, begge ét skridt ad gangen), ringlaengde (gaa en runde) og hale.
* **Sammenligning:** begge O(n) tid, men Floyd bruger O(1) hukommelse mod O(n) for HashSet (se udskrift fra opgave 4).
