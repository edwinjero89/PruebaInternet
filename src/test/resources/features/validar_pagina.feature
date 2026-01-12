# language: es

@CASO1
Característica: Validar pagina The Internet

  Esquema del escenario: Validar que la pagina cargue correctamente
    Dado que el usuario accede a la pagina The Internet
    Entonces debería visualizar el titulo "<titulo>"

    Ejemplos:
      | titulo                    |
      | Welcome to the-internet   |