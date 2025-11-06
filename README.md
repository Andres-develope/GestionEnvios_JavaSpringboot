# Sistema de Gestión de Envíos - Ingeneo

## 📋 Descripción

API REST desarrollada con Spring Boot para la gestión de envíos marítimos y terrestres. El sistema permite administrar clientes y realizar el seguimiento de diferentes tipos de envíos con sus características específicas.

## 🚀 Tecnologías Utilizadas

- **Java 17** ⚠️ **REQUERIDO** (No compatible con Java 8 ni Java 21+)
- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **Hibernate**
- **H2 Database** (Desarrollo - Base de datos en memoria)
- **MySQL** (Producción - Base de datos persistente)
- **Lombok 1.18.34** (Reducción de código boilerplate)
- **Maven** (Gestión de dependencias)

## 📦 Características Principales

### Módulos del Sistema

1. **Gestión de Clientes**
   - CRUD completo de clientes
   - Campos: ID, nombre, dirección, teléfono

2. **Envíos Marítimos**
   - Gestión de envíos por vía marítima
   - Validación de número de flota (formato: ABC1234D)
   - Número de guía (10 caracteres)
   - Campos específicos: puerto de entrega, número de flota

3. **Envíos Terrestres**
   - Gestión de envíos por vía terrestre
   - Validación de placa de vehículo (formato: ABC123)
   - Número de guía (10 caracteres)
   - Campos específicos: bodega de entrega, placa

## 🛠️ Requisitos Previos

### ⚠️ IMPORTANTE: Java 17 es OBLIGATORIO

Este proyecto **requiere específicamente Java 17**. No funcionará con otras versiones.

**Para Desarrollo (Perfil por defecto - H2):**
- ✅ **Java JDK 17** (Descargar: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
- Maven 3.6 o superior

**Para Producción (Perfil prod - MySQL):**
- ✅ **Java JDK 17** 
- Maven 3.6 o superior
- MySQL 5.7 o superior

### 📥 Instalación de Java 17

1. **Descargar Java 17:**
   - Oracle JDK: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
   - OpenJDK (Gratis): https://adoptium.net/

2. **Configurar Variables de Entorno:**
   - `JAVA_HOME`: `C:\Program Files\Java\jdk-17`
   - Agregar al `PATH`: `%JAVA_HOME%\bin`

3. **Verificar instalación:**
   ```powershell
   java -version
   ```
   Debe mostrar: `java version "17.x.x"`

## ⚙️ Configuración

El proyecto está configurado con **Spring Profiles** para facilitar el cambio entre entornos:

### 🔵 Perfil de Desarrollo (dev) - **ACTIVO POR DEFECTO**

Usa **H2** (base de datos en memoria). **No requiere instalación de MySQL**.

**Ventajas:**
- ✅ Ejecución inmediata sin configuración adicional
- ✅ Ideal para demos y pruebas
- ✅ Los datos se recrean cada vez que se inicia la aplicación
- ✅ Incluye consola web H2 en: `http://localhost:9000/h2-console`

**Configuración automática** - No requiere cambios.

**Para acceder a la consola H2:**
1. Ir a: `http://localhost:9000/h2-console`
2. JDBC URL: `jdbc:h2:mem:ingeneo_andres`
3. Username: `sa`
4. Password: _(dejar vacío)_

### 🟢 Perfil de Producción (prod) - MySQL

Usa **MySQL** como base de datos persistente.

#### 1. Crear la base de datos en MySQL:

```sql
CREATE DATABASE ingeneo_andres;
```

#### 2. Configurar credenciales (si es necesario):

Editar `src/main/resources/application-prod.properties`:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

#### 3. Ejecutar con perfil de producción:

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=prod
```

O establecer variable de entorno:
```powershell
$env:SPRING_PROFILES_ACTIVE="prod"; .\mvnw.cmd spring-boot:run
```

## 🏃 Ejecución del Proyecto

### ⚠️ Antes de ejecutar: Verifica que estés usando Java 17

```powershell
java -version
```
**Debe mostrar:** `java version "17.x.x"`

Si muestra otra versión, configura las variables de entorno o ejecuta:
```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
```

### ⚡ Modo Rápido (Recomendado para demos - Perfil dev con H2)

**Con Maven Wrapper (Windows):**
```powershell
.\mvnw.cmd spring-boot:run
```

**Con Maven instalado:**
```powershell
mvn spring-boot:run
```

**Desde IDE:**
Ejecutar la clase principal `PruebaApplication.java`

El servidor iniciará en: `http://localhost:9000`  
Consola H2 disponible en: `http://localhost:9000/h2-console`

### 🗄️ Con MySQL (Perfil prod)

Primero asegúrate de tener MySQL corriendo y la base de datos creada.

**Con Maven Wrapper:**
```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=prod
```

**Con Maven:**
```powershell
mvn spring-boot:run -Dspring.profiles.active=prod
```

**Desde IDE:**
Agregar variable de entorno: `SPRING_PROFILES_ACTIVE=prod`

## 📡 API Endpoints

### Clientes

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/cliente` | Obtener todos los clientes |
| GET | `/api/cliente/{id}` | Obtener cliente por ID |
| POST | `/api/cliente` | Crear nuevo cliente |
| PUT | `/api/cliente/{id}` | Actualizar cliente |
| DELETE | `/api/cliente/{id}` | Eliminar cliente |

#### Ejemplo de JSON - Cliente:
```json
{
  "id": "CLI001",
  "nombre": "Juan Pérez",
  "direccion": "Calle 123 #45-67",
  "telefono": "3001234567"
}
```

### Envíos Marítimos

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/envio-maritimo` | Obtener todos los envíos marítimos |
| GET | `/api/envio-maritimo/{id}` | Obtener envío marítimo por ID |
| POST | `/api/envio-maritimo` | Crear nuevo envío marítimo |
| PUT | `/api/envio-maritimo/{id}` | Actualizar envío marítimo |
| DELETE | `/api/envio-maritimo/{id}` | Eliminar envío marítimo |

#### Ejemplo de JSON - Envío Marítimo:
```json
{
  "cliente": "CLI001",
  "tipoProducto": "Electrónicos",
  "cantidadProducto": 100,
  "fechaRegistro": "2024-11-06",
  "fechaEntrega": "2024-11-20",
  "puertoEntrega": "Buenaventura",
  "precioEnvio": 5000000,
  "numeroFlota": "ABC1234D",
  "numeroGuia": "MAR0001234"
}
```

**Validaciones:**
- `numeroFlota`: Debe seguir el patrón ABC1234D (3 letras, 4 números, 1 letra)
- `numeroGuia`: Exactamente 10 caracteres

### Envíos Terrestres

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/envio-terrestre` | Obtener todos los envíos terrestres |
| GET | `/api/envio-terrestre/{id}` | Obtener envío terrestre por ID |
| POST | `/api/envio-terrestre` | Crear nuevo envío terrestre |
| PUT | `/api/envio-terrestre/{id}` | Actualizar envío terrestre |
| DELETE | `/api/envio-terrestre/{id}` | Eliminar envío terrestre |

#### Ejemplo de JSON - Envío Terrestre:
```json
{
  "cliente": "CLI001",
  "tipoProducto": "Alimentos",
  "cantidadProducto": 50,
  "fechaRegistro": "2024-11-06",
  "fechaEntrega": "2024-11-10",
  "bodegaEntrega": "Bodega Central Bogotá",
  "precioEnvio": 150000.50,
  "placa": "ABC123",
  "numeroGuia": "TER0001234"
}
```

**Validaciones:**
- `placa`: Debe seguir el patrón ABC123 (3 letras, 3 números)
- `numeroGuia`: Exactamente 10 caracteres

## 🧪 Pruebas con cURL

### Crear un Cliente
```bash
curl -X POST http://localhost:9000/api/cliente \
  -H "Content-Type: application/json" \
  -d '{
    "id": "CLI001",
    "nombre": "María González",
    "direccion": "Carrera 7 #12-34",
    "telefono": "3209876543"
  }'
```

### Obtener todos los Clientes
```bash
curl http://localhost:9000/api/cliente
```

### Crear Envío Marítimo
```bash
curl -X POST http://localhost:9000/api/envio-maritimo \
  -H "Content-Type: application/json" \
  -d '{
    "cliente": "CLI001",
    "tipoProducto": "Maquinaria",
    "cantidadProducto": 5,
    "fechaRegistro": "2024-11-06",
    "fechaEntrega": "2024-12-01",
    "puertoEntrega": "Cartagena",
    "precioEnvio": 8500000,
    "numeroFlota": "XYZ5678A",
    "numeroGuia": "MAR1234567"
  }'
```

## 📂 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/ingeneo/practica/prueba/
│   │   ├── PruebaApplication.java          # Clase principal
│   │   ├── controllers/                    # Controladores REST
│   │   │   ├── ClienteController.java
│   │   │   ├── EnvioMaritimoController.java
│   │   │   └── EnvioTerrestreController.java
│   │   ├── models/                         # Entidades JPA
│   │   │   ├── Cliente.java
│   │   │   ├── EnvioMaritimo.java
│   │   │   └── EnvioTerrestre.java
│   │   ├── repositories/                   # Repositorios
│   │   │   ├── ClienteRepository.java
│   │   │   ├── EnvioMaritimoRepository.java
│   │   │   └── EnvioTerrestreRepository.java
│   │   ├── services/                       # Servicios de negocio
│   │   │   ├── ClienteService.java
│   │   │   ├── EnvioMaritimoService.java
│   │   │   └── EnvioTerrestreService.java
│   │   └── exceptions/                     # Excepciones personalizadas
│   │       └── NotFoundException.java
│   └── resources/
│       ├── application.properties          # Configuración general
│       ├── application-dev.properties      # Perfil desarrollo (H2)
│       ├── application-prod.properties     # Perfil producción (MySQL)
│       └── static/
│           └── index.html                  # Página de inicio
```

## 🔍 Validaciones Implementadas

### Envío Marítimo
- **Número de Flota**: Patrón regex `^[A-Za-z]{3}[0-9]{4}[A-Za-z]$`
  - Ejemplo válido: `ABC1234D`
- **Número de Guía**: Exactamente 10 caracteres

### Envío Terrestre
- **Placa**: Patrón regex `^[A-Za-z]{3}[0-9]{3}$`
  - Ejemplo válido: `ABC123`
- **Número de Guía**: Exactamente 10 caracteres

## ⚠️ Solución de Problemas

### Error: "Unsupported class file major version"

**Causa:** No estás usando Java 17.

**Solución:**
1. Verifica tu versión de Java:
   ```powershell
   java -version
   ```
2. Si no es Java 17, configura las variables de entorno o ejecuta:
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Java\jdk-17"
   $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
   ```
3. Cierra y vuelve a abrir la terminal

### Error de conexión a MySQL (cuando usas perfil prod)

```
Error: Communications link failure
```

**Solución:**
1. Verificar que MySQL esté ejecutándose
2. Confirmar que la base de datos `ingeneo_andres` existe
3. Validar usuario y contraseña en `application-prod.properties`
4. O simplemente usar el perfil `dev` con H2: `.\mvnw.cmd spring-boot:run`

### Puerto 9000 ocupado

**Solución:** Cambiar el puerto en `application.properties`:
```properties
server.port=8080
```

### No se ve la consola H2

**Verificar:**
1. Que estés usando el perfil `dev` (por defecto)
2. Acceder a: `http://localhost:9000/h2-console`
3. JDBC URL debe ser: `jdbc:h2:mem:ingeneo_andres`

## 🎯 Ventajas de usar Spring Profiles en este proyecto

✅ **Facilidad de demostración**: Ejecuta sin instalar nada adicional (H2)  
✅ **Flexibilidad**: Cambia entre dev y prod sin modificar código  
✅ **Profesionalismo**: Muestra buenas prácticas de desarrollo  
✅ **Portabilidad**: Cualquiera puede ejecutar el proyecto inmediatamente

## 👨‍💻 Autor

**Andrés Marín**  
Práctica Técnica - Ingeneo

## 📝 Notas

- **Este proyecto requiere Java 17 específicamente** - No compatible con Java 8, 11, 21 o versiones superiores
- El proyecto usa **Spring Profiles** para gestionar diferentes entornos
- **Perfil `dev`** (por defecto): H2 en memoria con `ddl-auto=create-drop` (recrea las tablas en cada inicio)
- **Perfil `prod`**: MySQL con `ddl-auto=update` (mantiene los datos entre reinicios)
- Las consultas SQL se muestran en consola gracias a `spring.jpa.show-sql=true`
- Los tests están deshabilitados en el build (`maven.test.skip=true`)
- La consola H2 está disponible en modo `dev` para inspeccionar la base de datos en tiempo real
- **Lombok 1.18.34** se usa para reducir código boilerplate con anotaciones `@Data`, `@AllArgsConstructor`, `@NoArgsConstructor`

---

**Versión:** 0.0.1-SNAPSHOT  
**Java:** 17  
**Spring Boot:** 2.7.18  
**Lombok:** 1.18.34
