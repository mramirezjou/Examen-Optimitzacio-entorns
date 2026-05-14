# 🚀 Optimització de Codi i Gestió d'Eficiència (RA4)

Aquest repositori conté les implementacions optimitzades per a la gestió de recursos del sistema de reserves. A continuació es detalla la justificació tècnica de les millores aplicades als mètodes clau per complir els requeriments d'eficiència de la **RA4**.

---

## 📋 Mètodes Optimitzats

### 1. Generació d'Informes Eficient (`generarInformeRecursos`)

#### El Problema de la Immutabilitat
En la versió ineficient, s'utilitzava la concatenació clàssica d'estils amb l'operador `+` dins d'un bucle. A Java, la classe `String` és **immutable**. Cada modificació genera un nou objecte a la memòria (*Heap*), forçant el sistema a:
1. Copiar tota la cadena anterior.
2. Afegir el nou fragment de text.
3. Deixar l'objecte antic disponible per al **Garbage Collector** (Recollidor de brossa).

Això eleva la complexitat temporal de gestió de memòria a **$O(n^2)$**, degradant el rendiment de l'aplicació en llistes de recursos grans.

#### La Solució: `StringBuilder`
S'ha reescrit el mètode utilitzant un buffer mutable que afegeix els elements directament en memòria sense crear objectes entremitjos, rebaixant la complexitat a **$O(n)$**.

```java
public String generarInformeRecursos() {
    StringBuilder informe = new StringBuilder();

    for (Reservable recurs : recursos) {
        String estat = recurs.estaDisponible() ? "Disponible" : "Reservat";

        informe.append(recurs.getNom())
                .append(" - ")
                .append(recurs.getTipus())
                .append(" - ")
                .append(estat)
                .append(System.lineSeparator());
    }

    return informe.toString();
}
