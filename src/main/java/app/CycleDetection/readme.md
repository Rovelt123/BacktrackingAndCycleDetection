
# Autopiloten der kører i ring

Kør `main()` i `CycleDetection.java`.
Fjern kommenteringen fra det ønskede testscenarie.
Kald `compareTime()` for at sammenligne algoritmerne.

## Cyklus
- Startpunkt: C
- Halens længde: 2
- Cyklussens længde: 3

## Performance – 1.000.000 rum

| Algoritme | Time | Space | Køretid |
|---|---|---|---|
| Floyd | O(n) | O(1) | 28,77 ms |
| HashSet | O(n) forventet | O(n) | 184,24 ms |

Floyd var 6,4 gange hurtigere i målingen.
HashSet bruger ekstra hukommelse på besøgte rum og
udfører hashing, opslag og indsættelser.

## Refleksion
Floyd kræver kun en entydig rute. Hvis et rum har flere
udgående forbindelser, kan markørerne vælge forskellige
veje og dermed overse en cyklus. Derfor kan floyd ikke 
garantere en cyclus hvis det sker


# Dokumentation / Visualisering:


### Med cyklus
![Med cyklus](img/AddCycleDetection.png)

### Uden cyklus (lige antal rum)
![Uden cyklus](img/NoCycleDetection.png)

### Tom rute
![Tom rute](img/Empty.png)

### Rum der peger på sig selv
![Self-loop](img/SingleRoom.png)

### Rum med samme navn
![Samme navn](img/RoomSameName.png)

### Ulige antal rum
![Ulige antal rum](img/OddNumber.png)

### HashSet
![HashSet](img/HashSet.png)

### Performance sammenligning
![Performance](img/TimeCompared.png)
