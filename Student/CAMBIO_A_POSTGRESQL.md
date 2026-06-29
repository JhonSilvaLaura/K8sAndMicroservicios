# CAMBIO DE MONGODB A POSTGRESQL ✅

## 🎉 CAMBIOS REALIZADOS

### 1. Dependencias actualizadas (pom.xml)
- ❌ Eliminado: `spring-boot-starter-data-mongodb-reactive`
- ✅ Agregado: `spring-boot-starter-data-r2dbc`
- ✅ Agregado: `r2dbc-postgresql`

### 2. Modelo actualizado (Student.java)
- Cambiado de `@Document` a `@Table("students")`
- ID cambió de `String` a `Long` (autoincremental)
- Agregados campos: `firstName`, `lastName`, `status`, `createdAt`, `updatedAt`
- Agregadas anotaciones `@Column` para mapeo de columnas

### 3. Repository actualizado
- Cambiado de `ReactiveMongoRepository` a `ReactiveCrudRepository<Student, Long>`
- Agregados métodos: `findByStatus()`, `findByCourseId()`

### 4. Configuración (application.yaml)
- Cambiado de `spring.data.mongodb` a `spring.r2dbc`
- Configuración con variables de entorno:
  - `R2DBC_URL`
  - `DB_USERNAME`
  - `DB_PASSWORD`

### 5. Scripts SQL creados
- `schema.sql` - Estructura de la tabla students
- `data.sql` - Datos de ejemplo

---

## 📝 INSTRUCCIONES PARA TI

### PASO 1: Crear la base de datos PostgreSQL

Crea una base de datos en **Neon** (o cualquier PostgreSQL en la nube) usando el archivo:
```
Student/schema-postgresql.sql
```

O ejecuta este SQL directamente:

```sql
CREATE TABLE IF NOT EXISTS students (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    course_id BIGINT,
    status VARCHAR(1) DEFAULT 'A' CHECK (status IN ('A', 'I')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX IF NOT EXISTS idx_students_email ON students(email);
CREATE INDEX IF NOT EXISTS idx_students_course_id ON students(course_id);
CREATE INDEX IF NOT EXISTS idx_students_status ON students(status);

-- Datos de ejemplo
INSERT INTO students (first_name, last_name, email, course_id, status) VALUES
('Juan', 'Pérez', 'juan.perez@test.com', 1, 'A'),
('María', 'González', 'maria.gonzalez@test.com', 1, 'A'),
('Carlos', 'Rodríguez', 'carlos.rodriguez@test.com', 2, 'A'),
('Ana', 'Martínez', 'ana.martinez@test.com', 2, 'A'),
('Luis', 'López', 'luis.lopez@test.com', 3, 'I')
ON CONFLICT (email) DO NOTHING;
```

### PASO 2: Obtener las credenciales

Después de crear la base de datos, obtén:
- **Host**: ejemplo `ep-xxx.us-east-1.aws.neon.tech`
- **Port**: usualmente `5432`
- **Database**: ejemplo `studentdb`
- **Username**: ejemplo `studentdb_owner`
- **Password**: ejemplo `npg_xxxxx`
- **SSL Mode**: `require` (Neon usa SSL)

### PASO 3: Actualizar el Secret de Kubernetes

Edita el archivo: `Student/k8s/01-JhonSilva-secret.yml`

Reemplaza estos valores:
```yaml
stringData:
  R2DBC_URL: "r2dbc:postgresql://HOST:5432/DATABASE?sslmode=require"
  DB_USERNAME: "TU_USERNAME"
  DB_PASSWORD: "TU_PASSWORD"
```

**Ejemplo con Neon:**
```yaml
stringData:
  R2DBC_URL: "r2dbc:postgresql://ep-cool-moon-123456.us-east-1.aws.neon.tech:5432/studentdb?sslmode=require"
  DB_USERNAME: "studentdb_owner"
  DB_PASSWORD: "npg_AbCdEfGh123456"
```

### PASO 4: Actualizar application.yaml (opcional, para testing local)

Si quieres probar localmente antes de deployar, edita:
`Student/src/main/resources/application.yaml`

```yaml
spring:
  r2dbc:
    url: r2dbc:postgresql://HOST:5432/DATABASE?sslmode=require
    username: TU_USERNAME
    password: TU_PASSWORD
```

---

## 🚀 COMANDOS PARA DEPLOYAR

Una vez que actualices las credenciales en el Secret:

```powershell
cd C:\Users\USER\Documents\TareaRedesInalambricas\Student

# 1. Compilar el proyecto
mvn clean package -DskipTests

# 2. Construir imagen Docker v7
docker build -t jhonbrayansilvalaura/student-service:v7 .

# 3. Subir a Docker Hub
docker push jhonbrayansilvalaura/student-service:v7

# 4. Aplicar cambios en Kubernetes
cd ..
kubectl apply -f Student\k8s\01-JhonSilva-secret.yml
kubectl apply -f Student\k8s\03-JhonSilva-deployment.yml
kubectl apply -f Student\k8s\05-JhonSilva-deployment-8081.yml

# 5. Reiniciar deployments
kubectl rollout restart deployment student-deployment student-deployment-8081

# 6. Verificar pods (espera ~1 minuto)
kubectl get pods -l app=student

# 7. Ver logs
kubectl logs -l app=student --tail=50
```

---

## ✅ VERIFICACIÓN

Cuando los pods estén corriendo, los logs deben mostrar:
```
r2dbc:postgresql://HOST:5432/studentdb
```

Y NO debe aparecer:
```
localhost:27017
mongodb
```

---

## 📊 ENDPOINTS (igual que antes)

- GET `/api/students` - Listar todos
- GET `/api/students/{id}` - Obtener por ID
- POST `/api/students` - Crear
- PUT `/api/students/{id}` - Actualizar
- DELETE `/api/students/{id}` - Eliminar

**Ejemplo de JSON para crear:**
```json
{
  "firstName": "Pedro",
  "lastName": "Sánchez",
  "email": "pedro.sanchez@test.com",
  "courseId": 1,
  "status": "A"
}
```

---

## 🎯 VENTAJAS DE POSTGRESQL

1. ✅ Variables de entorno funcionan correctamente
2. ✅ Mismo patrón que Course Service (consistencia)
3. ✅ R2DBC muy estable y probado
4. ✅ Debugging más fácil
5. ✅ Mejor integración con Spring Boot

---

**Cuando tengas las credenciales de PostgreSQL, pásalas y te ayudo a actualizar el Secret! 🚀**
