# language: es
@CASO5
Característica: Gestión de Checkboxes

  Esquema del escenario: Marcar o desmarcar un checkbox
    Dado que el usuario accede a la pagina The Internet
    Cuando navega a la opcion "Checkboxes"
    Y cambia el estado del checkbox numero <indice>
    Entonces el checkbox numero <indice> deberia estar <estado>

    Ejemplos:
      | indice | estado     |
      | 1      | marcado    |