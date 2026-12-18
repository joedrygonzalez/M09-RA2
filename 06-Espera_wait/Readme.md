## 1. Perquè s'atura l'execució al cap d'un temps?
Resposta:
```text
Per que tots els fills acaben dormint dins del "wait()" i ningú queda despert per despertar-los.

Això passa perquè "ferReserva" fa "wait()" mentre "placesDisponibles == 0". Un assistent pot tenir ja una reserva (o diverses, ja que la llista no impedeix duplicats) i tornar a intentar reservar quan l'esdeveniment està ple. Aleshores s'espera dins de "wait()", i com que és "synchronized" alliberant el monitor, la resta pot continuar. Amb el temps pot arribar un moment en què les 5 places estan ocupades ("placesDisponibles == 0"), i els 10 assistents són dins de "wait()" esperant una plaça.
 
Com que l'únic que fa "notifyAll()" és "cancelaReserva", i cap fil està despert per cridar-lo, ningú notifica mai. El programa no acaba, però tampoc imprimeix res més.

```
## 2. Què passaria si en lloc de una probabilitat de 50%-50% fora de 70%(ferReserva)-30%(cancel·lar)? Isi foren al revés les probabilitats? → Mostra la porció de codi modificada i la sortida resultant en cada un dels 2 casos
Resposta:
```text    
Cas A 70-30: Es reserva més del que es cancel·la, de manera que les places s'esgoten ràpidament i cada cop més fils acaben a "wait()". El bloqueig de la pregunta 1 arriba molt abans.

Cas B 30-70: Es cancel·la molt més del que es reserva, de manera que hi ha moltes línies de "no ha pogut cancel·lar una reserva inexistent", gairebé sempre hi ha places lliures i gairebé no hi ha esperes. El bloqueig és molt més difícil que es produeixi 
```
## 3. Perquè creu que fa falta la llista i no valdria només amb un variable sencera de reserves?
Resposta:
```text    
Un simple comptador només diu quantes places hi ha ocupades, però no qui les ha reservades. Si només hi hagués un nombre:
 
- Un assistent que no té cap reserva podria "cancel·lar" i augmentar les places disponibles, i es podrien arribar a superar les 5 places reals de l'esdeveniment.
- No es podria distingir entre una cancel·lació vàlida i una d'inexistent, que és el que s'ha de mostrar a la sortida ("no ha pogut cancel·lar una reserva inexistent").
 
La llista permet comprovar que l'assistent concret té una reserva abans de cancel·lar-la, i només en aquest cas s'incrementen les places i es fa "notifyAll()".
```