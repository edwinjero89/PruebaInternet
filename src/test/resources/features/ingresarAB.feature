# language: es
@CASO2
Característica: Validar A/B Testing

  Esquema del escenario: Validar título en la página A/B Testing
    Dado que el usuario accede a la pagina The Internet
    Cuando navega a la opcion "<opcion>"
    Entonces debería visualizar el encabezado "<titulo>"

    Ejemplos:
      | opcion       | titulo              |
      | A/B Testing  | A/B Test Control    |