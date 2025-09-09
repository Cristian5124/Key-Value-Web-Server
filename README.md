# Sistema Distribuido de Almacenamiento Llave-Valor

Un sistema distribuido que permite almacenar y recuperar pares llave-valor usando una arquitectura de tres capas: Cliente Web → Fachada → Backend.

## Arquitectura

- **Backend**: Servidor que almacena los datos en memoria (puerto 36001)
- **Fachada**: Servidor que valida peticiones y las reenvía al backend (puerto 36000)
- **Cliente Web**: Interfaz HTML+JS servida desde la fachada

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior

## Compilación

```bash
mvn clean install
```

## Ejecución

### 1. Iniciar el Backend

```bash
cd backend
java -jar target/backend-1.0.0.jar
```

El backend se iniciará en el puerto 36001.

### 2. Iniciar la Fachada

```bash
cd facade
java -jar target/facade-1.0.0.jar
```

La fachada se iniciará en el puerto 36000.

### 3. Acceder al Cliente Web

Abrir en el navegador: `http://localhost:36000`

## API

### SET Key-Value
```
GET /setkv?key={key}&value={value}
```

**Respuesta exitosa (200):**
```json
{
  "key": "mi_llave",
  "value": "mi_valor", 
  "status": "created"
}
```

**Respuesta de error (400):**
```json
{
  "error": "invalid_key",
  "key": "mi_llave",
  "message": "Key is required and cannot be empty"
}
```

### GET Value
```
GET /getkv?key={key}
```

**Respuesta exitosa (200):**
```json
{
  "key": "mi_llave",
  "value": "mi_valor"
}
```

**Respuesta no encontrado (404):**
```json
{
  "error": "key_not_found",
  "key": "mi_llave"
}
```

## Validaciones

La fachada realiza las siguientes validaciones:
- Key no puede ser vacío después de trim
- Value no puede ser null
- Key máximo 100 caracteres
- Value máximo 1000 caracteres

## Estructura del Proyecto

```
├── backend/           # Servidor de almacenamiento
├── facade/            # Servidor fachada con cliente web
├── common/            # Utilidades compartidas
└── pom.xml           # Configuración Maven principal
```
