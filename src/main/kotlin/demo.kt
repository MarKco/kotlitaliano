fun main() {
    stampaLinea("Come ti chiami?")
    val nome = leggiLinea()
    stampaLinea("Ciao cara amica $nome")

    val lista = listaDi(Coppia("uno", 1), Coppia("due", 2), Coppia("tre", 3))
    val primiElementi = lista.mappa{ it.primo.inMaiuscolo() }
    stampaLinea("Primi elementi: $primiElementi")
    val secondiElementi = lista.mappa{ it.secondo }
    stampaLinea("Secondi elementi: $secondiElementi")
    val elementiQuadratici = secondiElementi.mappa { it * it }
    stampaLinea("Elementi quadratici: $elementiQuadratici")
}
