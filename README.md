# Activitat RA3 i RA4: JUnit 5, CI, optimització i documentació

Aquest projecte simula un sistema de reserves de recursos d'un centre educatiu. Inclou recursos reservables com aules, laboratoris i equipaments, i un servei que permet gestionar-los.

## Execució dels tests

Per executar totes les proves unitàries:

```bash
mvn test
```

## Treball realitzat

- S'han completat proves unitàries amb JUnit 5 per validar casos normals, casos límit i situacions d'error.
- S'han inclòs proves amb `assertThrows` per comprovar les excepcions esperades.
- S'ha afegit una prova parametritzada amb `@ParameterizedTest` i `@CsvSource`.
- S'han provat els mètodes optimitzats de `ServeiReserves`.
- S'ha documentat la classe `Aula` amb Javadoc.
- S'ha mantingut el workflow de GitHub Actions per executar `mvn -B test` automàticament.

## Optimització RA4

S'han optimitzat dos mètodes de `ServeiReserves` sense canviar-ne el comportament extern:

- `obtenirRecursosOrdenatsPerNom()`: s'ha substituït l'ordenació manual amb dos bucles per `List.sort()` amb un `Comparator`. Aquesta versió és més clara, fa servir una eina pròpia del llenguatge Java i evita mantenir un algorisme d'ordenació manual.
- `generarInformeRecursos()`: s'ha substituït la concatenació de `String` dins del bucle per un `StringBuilder`. Això evita crear múltiples objectes `String` intermedis mentre es genera l'informe.

Les proves de `ServeiReservesOptimitzacioTest` demostren que els mètodes continuen retornant els resultats esperats:

- L'ordenació retorna els recursos ordenats per nom.
- L'ordenació no modifica la llista original.
- L'informe conserva el format amb nom, tipus i estat del recurs.

## CI

El projecte inclou el workflow `.github/workflows/maven-tests.yml`, que configura JDK 17 i executa els tests amb Maven en cada `push` o `pull_request` contra la branca `main`.

## Requisits coberts

- Més de 12 tests unitaris.
- Més de 2 tests amb `assertThrows`.
- 1 prova parametritzada.
- Tests dels mètodes optimitzats.
- Classe `Aula` documentada amb Javadoc.
- Pipeline de GitHub Actions configurat.
