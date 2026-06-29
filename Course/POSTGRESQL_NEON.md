# 🐘 PostgreSQL Neon - Configuración

## 📊 Base de Datos Configurada

**Proveedor:** Neon (PostgreSQL Serverless)  
**Región:** US East 1 (AWS)  
**Base de datos:** `course`  
**Usuario:** `neondb_owner`  
**Host:** `ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech`

---

## 🔗 URL de Conexión

### URL Original (JDBC):
```
postgresql://neondb_owner:npg_pHT4NJx3gnSG@ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech/course?sslmode=require
```

### URL R2DBC (Usada en Spring):
```
r2dbc:postgresql://ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech:5432/course?sslmode=require
```

---

## ⚙️ Configuración Actual

### Local (`application.yaml`):

```yaml
spring:
  r2dbc:
    url: r2dbc:postgresql://ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech:5432/course?sslmode=require
    username: neondb_owner
    password: npg_pHT4NJx3gnSG
```

### Kubernetes (Deployments):

Agregar estas variables de entorno en los manifiestos:

```yaml
env:
- name: SPRING_R2DBC_URL
  value: "r2dbc:postgresql://ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech:5432/course?sslmode=require"
- name: SPRING_R2DBC_USERNAME
  value: "neondb_owner"
- name: SPRING_R2DBC_PASSWORD
  value: "npg_pHT4NJx3gnSG"
```

---

## 📋 Tabla y Datos

### Tabla: `courses`

**Schema PostgreSQL:**
```sql
CREATE TABLE IF NOT EXISTS courses (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    credits INT
);
```

**Notas:**
- `BIGSERIAL` = Auto-incremento en PostgreSQL
- `PRIMARY KEY` = Clave primaria
- `IF NOT EXISTS` = No da error si ya existe

### Datos iniciales:

```sql
INSERT INTO courses (name, description, credits) VALUES 
('Java Spring', 'Framework para desarrollo de aplicaciones empresariales', 5),
('Docker', 'Contenerización de aplicaciones', 4),
('Kubernetes', 'Orquestación de contenedores', 4)
ON CONFLICT DO NOTHING;
```

**Nota:** `ON CONFLICT DO NOTHING` evita error si los datos ya existen.

---

## 🔍 Verificar Conexión

### Desde Neon Dashboard:

1. Ir a https://console.neon.tech/
2. Seleccionar el proyecto
3. Ir a "Tables"
4. Ver la tabla `courses`

### Desde la aplicación:

```bash
# Iniciar Course Service
cd Course
mvnw.cmd clean package -DskipTests
java -jar target\Course-0.0.1-SNAPSHOT.jar

# En los logs deberías ver:
# "Initializing database..."
# "Started CourseApplication on port 8090"
```

### Probar endpoint:

```bash
curl http://localhost:8090/api/courses
```

Deberías recibir:
```json
[
  {
    "id": 1,
    "name": "Java Spring",
    "description": "Framework para desarrollo de aplicaciones empresariales",
    "credits": 5
  },
  {
    "id": 2,
    "name": "Docker",
    "description": "Contenerización de aplicaciones",
    "credits": 4
  },
  {
    "id": 3,
    "name": "Kubernetes",
    "description": "Orquestación de contenedores",
    "credits": 4
  }
]
```

---

## 🚨 Seguridad

### ⚠️ IMPORTANTE para Producción:

**NO dejar credenciales hardcodeadas en producción!**

### Opción 1: Variables de entorno

```yaml
spring:
  r2dbc:
    url: ${R2DBC_URL}
    username: ${R2DBC_USERNAME}
    password: ${R2DBC_PASSWORD}
```

```bash
export R2DBC_URL="r2dbc:postgresql://..."
export R2DBC_USERNAME="neondb_owner"
export R2DBC_PASSWORD="npg_pHT4NJx3gnSG"
```

### Opción 2: Kubernetes Secrets

```yaml
apiVersion: v1
kind: Secret
metadata:
  name: postgres-secret
type: Opaque
stringData:
  url: r2dbc:postgresql://...
  username: neondb_owner
  password: npg_pHT4NJx3gnSG
```

Deployment:
```yaml
env:
- name: SPRING_R2DBC_URL
  valueFrom:
    secretKeyRef:
      name: postgres-secret
      key: url
- name: SPRING_R2DBC_USERNAME
  valueFrom:
    secretKeyRef:
      name: postgres-secret
      key: username
- name: SPRING_R2DBC_PASSWORD
  valueFrom:
    secretKeyRef:
      name: postgres-secret
      key: password
```

---

## 🔧 Comandos PostgreSQL Útiles

### Conectar desde psql:

```bash
psql postgresql://neondb_owner:npg_pHT4NJx3gnSG@ep-rough-violet-adi6ri0k-pooler.c-2.us-east-1.aws.neon.tech/course?sslmode=require
```

### Comandos útiles:

```sql
-- Ver todas las tablas
\dt

-- Ver estructura de tabla
\d courses

-- Ver todos los cursos
SELECT * FROM courses;

-- Ver curso específico
SELECT * FROM courses WHERE id = 1;

-- Agregar curso
INSERT INTO courses (name, description, credits) 
VALUES ('React', 'Frontend framework', 3);

-- Actualizar curso
UPDATE courses 
SET description = 'Framework moderno de Java' 
WHERE id = 1;

-- Eliminar curso
DELETE FROM courses WHERE id = 4;

-- Contar cursos
SELECT COUNT(*) FROM courses;

-- Limpiar tabla (cuidado!)
DELETE FROM courses;

-- Reiniciar secuencia
ALTER SEQUENCE courses_id_seq RESTART WITH 1;
```

---

## 📊 Ventajas de Neon PostgreSQL

✅ **Serverless**: Sin servidores que mantener  
✅ **Auto-scaling**: Escala automáticamente  
✅ **Branching**: Crea branches como en Git  
✅ **Backups automáticos**: Punto de recuperación  
✅ **PostgreSQL completo**: 100% compatible  
✅ **Free tier**: 0.5GB gratis  
✅ **Rápido**: Baja latencia  

---

## 🆚 Comparación H2 vs PostgreSQL

| Aspecto | H2 (Antes) | PostgreSQL Neon (Ahora) |
|---------|------------|-------------------------|
| Tipo | En memoria | Persistente en la nube |
| Persistencia | ❌ Se pierde al reiniciar | ✅ Permanente |
| Producción | ❌ Solo desarrollo | ✅ Listo para producción |
| Escalabilidad | ❌ Limitada | ✅ Auto-scaling |
| Backups | ❌ Manual | ✅ Automático |
| SQL | Limitado | ✅ PostgreSQL completo |

---

## 🔄 Cambios Realizados

### 1. pom.xml:
```xml
<!-- ELIMINADO -->
<dependency>
    <groupId>io.r2dbc</groupId>
    <artifactId>r2dbc-h2</artifactId>
</dependency>

<!-- AGREGADO -->
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>r2dbc-postgresql</artifactId>
</dependency>
```

### 2. application.yaml:
```yaml
# ANTES (H2)
r2dbc:
  url: r2dbc:h2:mem:///coursedb

# AHORA (PostgreSQL)
r2dbc:
  url: r2dbc:postgresql://ep-rough-violet-adi6ri0k-pooler...
  username: neondb_owner
  password: npg_pHT4NJx3gnSG
```

### 3. schema.sql:
```sql
# ANTES
id BIGINT GENERATED BY DEFAULT AS IDENTITY PRIMARY KEY

# AHORA
id BIGSERIAL PRIMARY KEY
```

### 4. data.sql:
```sql
# AGREGADO
ON CONFLICT DO NOTHING
```

---

## 🎯 Para tu Informe

### Sección: Base de Datos Course Service

**Tecnología:** PostgreSQL 15 (Serverless con Neon)  
**Tipo:** Relacional SQL  
**Proveedor:** Neon Tech  
**Ubicación:** AWS US East 1  

**Ventajas:**
- Base de datos real, no en memoria
- Persistencia de datos garantizada
- Escalabilidad automática
- Backups automáticos
- Production-ready

**Schema:**
```sql
CREATE TABLE courses (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(500),
    credits INT
);
```

**Datos iniciales:** 3 cursos (Java Spring, Docker, Kubernetes)

---

## ✅ Checklist de Configuración

- [x] Dependencia R2DBC PostgreSQL agregada
- [x] H2 removido del pom.xml
- [x] URL de Neon en application.yaml
- [x] Credenciales configuradas
- [x] Schema adaptado a PostgreSQL (BIGSERIAL)
- [x] ON CONFLICT DO NOTHING agregado
- [x] SSL requerido en conexión

---

**¡PostgreSQL Neon configurado correctamente! 🎉🐘**
