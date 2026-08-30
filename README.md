# 00-course-preflight-java-only

Progetto minimo per verificare JDK, compilatore e IDE prima delle esercitazioni Java.

## Obiettivo

1. Aprire il progetto in IntelliJ IDEA.
2. Eseguire `PreflightApp`.
3. Correggere `Calculator` fino a ottenere:

```text
OK: ambiente Java funzionante
```

Il progetto parte volutamente con un errore logico: è normale.

## Versione di Java

All'avvio il programma stampa la versione di Java in uso e si ferma se è più vecchia del JDK 17.
Il corso usa il **JDK 21**: con una versione più vecchia questo esercizio funzionerebbe lo stesso,
ma da martedì il codice del corso non compilerebbe più. Se compare quel messaggio, segnalalo al docente.

## Da terminale

macOS / Linux:

```bash
./run.sh
```

Windows PowerShell:

```powershell
.\run.ps1
```

## File da modificare

`src/it/its/preflight/Calculator.java`

Non servono Maven, Git o AI per completare questa verifica.
