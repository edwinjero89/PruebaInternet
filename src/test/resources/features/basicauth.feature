# language: es
@CASO4
Característica: Ingreso exitoso a Basic Auth

  Esquema del escenario: Acceso exitoso con credenciales válidas
    Dado que el usuario accede a la pagina The Internet
    Cuando navega a la opcion "<opcion>"
    Y ingresa las credenciales "<usuario>" y "<clave>"
    Entonces debería visualizar el mensaje de acceso exitoso

    Ejemplos:
      | opcion     | usuario | clave |
      | Basic Auth | admin   | admin |