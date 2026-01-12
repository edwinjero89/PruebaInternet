# language: es
@CASO3
Característica: Add/Remove Elements

  Esquema del escenario: Agregar y eliminar elementos dinámicamente
    Dado que el usuario accede a la pagina The Internet
    Cuando navega a la opcion "<opcion>"
    Y agrega <cantidad> elementos
    Entonces debería visualizar <cantidad> botones Delete
    Y eliminar <cantidad> elementos

    Ejemplos:
      | opcion              | cantidad |
      | Add/Remove Elements | 2        |