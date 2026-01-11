# Demo Envio de Emails (Spring Boot)

Este es un proyecto demo desarrollado con Spring Boot para el envío de correos electrónicos utilizando **JavaMailSender** y plantillas de **Thymeleaf**.

## 🚀 Tecnologías

- **Java 21**
- **Spring Boot 4.0.1**
- **Thymeleaf** (Para plantillas de correo)
- **Maven**

## 📋 Requisitos Previos

- JDK 21 instalado.
- Maven instalado.
- Una cuenta de Google (Gmail) para el envío de correos.

## 🛠️ Instalación y Configuración

### 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd demo-envio-emails
```

### 2. Configuración de Google (Gmail)

Para que la aplicación pueda enviar correos, debes generar una **Contraseña de Aplicación** (App Password):

1.  Ve a tu cuenta de Google -> [Seguridad](https://myaccount.google.com/security).
2.  Asegúrate de tener activada la **Verificación en dos pasos**.
3.  Busca **Contraseñas de aplicaciones** (al final de la sección Inicio de sesión en Google).
4.  Selecciona "Correo" y "Otro (Nombre personalizado como 'Spring Boot App')".
5.  Copia la contraseña de 16 caracteres generada.

### 3. Configuración de Propiedades

Crea o edita el archivo `src/main/resources/application.properties` y añade la siguiente configuración:

```properties
# Configuración del servidor
server.port=8080

# Configuración de Mail (Google)
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=tu-correo@gmail.com
spring.mail.password=tu-contraseña-de-aplicacion-de-16-caracteres
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true

# Thymeleaf Config (Opcional para desarrollo)
spring.thymeleaf.cache=false
```

## 🏃 Ejecución

Para compilar y ejecutar la aplicación, usa el siguiente comando:

```bash
mvn spring-boot:run
```

## 📬 Uso de la API

La aplicación expone un endpoint para enviar correos.

**URL:** `http://localhost:8080/api/v1/enviar-mail`
**Método:** `POST`
**Cuerpo (JSON):**

```json
{
  "destinatario": "ejemplo@correo.com",
  "asunto": "Prueba de envío",
  "mensaje": "Hola, este es un mensaje enviado desde mi app de Spring Boot!"
}
```

### Ejemplo con cURL

```bash
curl -X POST http://localhost:8080/api/v1/enviar-mail \
     -H "Content-Type: application/json" \
     -d '{
           "destinatario": "sucorreo@ejemplo.com",
           "asunto": "Test Email",
           "mensaje": "Mensaje de prueba"
         }'
```

---

Desarrollado con ❤️ por Jhonatan.
