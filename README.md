
# Sorteringsarenan

Jag har byggt en sorteringsarena där jag provar hastigheten med 3 olika sorterings metoder, Bubble, Insertion och Merge. 

### 1.
När listan växer så växer antalet jämförelser med algoritmens Big-O.
Bubble får 4 gånger fler jämförelser, O(n2).
Insertion får 4 gånger fler, O(n2).
Merge får lite mer än dubbelt, O(n log n).

### 2.
På en sorterad lista är insertion snabbast, den går igenom objekten i listan en gång.
Om listan är sorterad baklänges så blir insertion mest påverkad då varje tal måste flyttas hela vägen åt vänster, förbi alla tal som redan är sorterade.
Bubble blir helt opåverkad då den alltid går igenom alla talen varje gång.

### 3.
Ibland kan tiden variera när man kör programmet på grund av att datorn jobbar i olika hastigheter varje körning.
Datorns prestanda påverkar körningen.

### 4.
Om man skulle sortera 1 miljon tal så skulle jag välja merge som sorterar för det går snabbast. Merge är O(n log n) och växer mycket mindre när listan blir större än O(n2).

