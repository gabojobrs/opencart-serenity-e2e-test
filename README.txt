EJERCICIO - PRUEBA FUNCIONAL AUTOMATIZADA EN SERENITY BDD

-----------------------------------------------------------
REQUISITOS DEL SISTEMA:
-----------------------------------------------------------
- Java JDK 17 o superior
- Maven 3.8 o superior
- Navegador Google Chrome (v. 140.0.7339.128)
- Sistema Operativo Windows / Linux / Mac
- IntelliJ IDEA (opcional, para abrir el proyecto)

-----------------------------------------------------------
HERRAMIENTAS UTILIZADAS:
-----------------------------------------------------------
- Serenity BDD
- JUnit
- WebDriver Manager
- Google Chrome
- Page Object Model (POM)

-----------------------------------------------------------
PASOS PARA EJECUTAR LA PRUEBA:
-----------------------------------------------------------
1. Clonar o descargar el repositorio:
   git clone https://github.com/gabojobrs/opencart-serenity-e2e-test.git

2. Ingresar a la carpeta del proyecto:
   cd opencart-serenity-e2e-test

3. Verificar que estén definidos los siguientes archivos:
   - serenity.properties
   - pom.xml

4. Ejecutar la prueba con Maven:
   mvn clean verify

5. Una vez finalizada la prueba, los reportes se generarán en:
   target/site/serenity/index.html

-----------------------------------------------------------
ESCENARIO AUTOMATIZADO:
-----------------------------------------------------------
1. Se abre la página principal: http://opencart.abstracta.us/
2. Se agregan 2 productos al carrito desde diferentes categorías
3. Se visualiza el carrito
4. Se realiza el proceso de compra como "Guest User"
5. Se completa el flujo de compra hasta ver el mensaje: “Your order has been placed!”

-----------------------------------------------------------
CONFIGURACIONES PERSONALIZADAS:
-----------------------------------------------------------
- serenity.properties incluye:
   webdriver.driver = chrome
   webdriver.base.url = http://opencart.abstracta.us/

- Se utilizó WebDriverManager para manejar la versión de Chrome:
   140.0.7339.128

-----------------------------------------------------------
AUTOR:
-----------------------------------------------------------
Gabriel Borrero
gabrieljesusborrero@gmail.com
