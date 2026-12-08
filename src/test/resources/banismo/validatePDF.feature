Feature: el usuario descarga PDF y lo valida

  Scenario Outline: usuario descarga PDF
    Given que el usuario ingresa a la <web>
    When se dirige a cuentas
    Then descarga y valida el <PDF>
    Examples:
    |web|PDF|
      | https://www.banistmo.com/empresas |https://assets.ctfassets.net/catp2t59asao/4lKTCdsD2dIN7Uh6LZCwHT/bd1fe44e0bd198c0b8f2f55b2e438073/Contrato-Unico-de-Productos-y-Serv-Bancarios.pdf|
