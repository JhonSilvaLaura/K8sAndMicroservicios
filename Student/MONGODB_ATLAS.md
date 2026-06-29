# 🍃 MongoDB Atlas - Configuración

## 📊 Base de Datos Configurada

**Proveedor:** MongoDB Atlas (Cloud)  
**Cluster:** FitGym  
**Base de datos:** `studentdb`  
**Usuario:** `jhonsilvalaura_fitGym`

---

## 🔗 URI de Conexión

```
mongodb+srv://jhonsilvalaura_fitGym:jhonbrayansilva@fitgym.61rdimv.mongodb.net/?appName=FitGym
```

**Nota:** La URI ya está configurada en `application.yaml`

---

## ⚙️ Configuración Actual

### Local (`application.yaml`):

```yaml
spring:
  data:
    mongodb:
      uri: mongodb+srv://jhonsilvalaura_fitGym:jhonbrayansilva@fitgym.61rdimv.mongodb.net/?appName=FitGym
      database: studentdb
```

### Kubernetes (Deployments):

Las variables de entorno están configuradas en los manifiestos:

```yaml
env:
- name: SPRING_DATA_MONGODB_URI
  value: "mongodb+srv://jhonsilvalaura_fitGym:jhonbrayansilva@fitgym.61rdimv.mongodb.net/?appName=FitGym"
- name: SPRING_DATA_MONGODB_DATABASE
  value: "studentdb"
```

---

## 📋 Colección y Documentos

### Colección: `students`

**Estructura del documento:**
```json
{
  "_id": "ObjectId (generado automáticamente)",
  "name": "String",
  "email": "String",
  "courseId": "Long",
  "_class": "pe.edu.vallegrande.Student.domain.model.Student"
}
```

### Datos iniciales (insertados automáticamente):

```javascript
[
  {
    "name": "Juan",
    "email": "juan@vallegrande.edu.pe",
    "courseId": 2  // Docker
  },
  {
    "name": "María",
    "email": "maria@vallegrande.edu.pe",
    "courseId": 1  // Java Spring
  },
  {
    "name": "Luis",
    "email": "luis@vallegrande.edu.pe",
    "courseId": 3  // Kubernetes
  }
]
```

**Nota:** Los datos se insertan automáticamente al iniciar la aplicación gracias a `DatabaseInitializer.java`

---

## 🔍 Verificar Conexión

### Desde MongoDB Atlas Dashboard:

1. Ir a https://cloud.mongodb.com/
2. Seleccionar el cluster "FitGym"
3. Clic en "Browse Collections"
4. Ver la base de datos `studentdb` > colección `students`

### Desde la aplicación:

```bash
# Iniciar Student Service
cd Student
java -jar target\Student-0.0.1-SNAPSHOT.jar

# En los logs deberías ver:
# "Initializing student database..."
# "Student saved: Juan"
# "Student saved: María"
# "Student saved: Luis"
# "Database initialization completed"
```

### Probar endpoint:

```bash
curl http://localhost:8080/api/students
```

Deberías recibir los 3 estudiantes con sus IDs de MongoDB.

---

## 🚨 Seguridad

### ⚠️ IMPORTANTE para Producción:

**NO dejar credenciales hardcodeadas en producción!**

### Opción 1: Variables de entorno

```yaml
spring:
  data:
    mongodb:
      uri: ${MONGODB_URI}
      database: ${MONGODB_DATABASE}
```

```bash
export MONGODB_URI="mongodb+srv://usuario:password@cluster.mongodb.net/"
export MONGODB_DATABASE="studentdb"
```

### Opción 2: Kubernetes Secrets

```yaml
apiVersion: v1
kind: Secret
metadata:
  name: mongodb-secret
type: Opaque
stringData:
  uri: mongodb+srv://usuario:password@cluster.mongodb.net/
  database: studentdb
```

Deployment:
```yaml
env:
- name: SPRING_DATA_MONGODB_URI
  valueFrom:
    secretKeyRef:
      name: mongodb-secret
      key: uri
- name: SPRING_DATA_MONGODB_DATABASE
  valueFrom:
    secretKeyRef:
      name: mongodb-secret
      key: database
```

---

## 🔧 Comandos MongoDB Útiles

### Desde MongoDB Compass o mongo shell:

```javascript
// Ver todos los estudiantes
db.students.find()

// Ver estudiante específico
db.students.findOne({ name: "Juan" })

// Contar estudiantes
db.students.countDocuments()

// Agregar estudiante
db.students.insertOne({
  name: "Carlos",
  email: "carlos@vallegrande.edu.pe",
  courseId: 1,
  _class: "pe.edu.vallegrande.Student.domain.model.Student"
})

// Actualizar estudiante
db.students.updateOne(
  { name: "Juan" },
  { $set: { email: "juan.nuevo@vallegrande.edu.pe" } }
)

// Eliminar estudiante
db.students.deleteOne({ name: "Carlos" })

// Buscar por courseId
db.students.find({ courseId: 2 })

// Limpiar toda la colección
db.students.deleteMany({})
```

---

## 📊 Ventajas de MongoDB Atlas

✅ **Cloud nativo**: Sin necesidad de instalar MongoDB local  
✅ **Backup automático**: Copias de seguridad diarias  
✅ **Escalable**: Fácil aumentar capacidad  
✅ **Monitoreo**: Dashboard con métricas en tiempo real  
✅ **Seguridad**: Cifrado y autenticación integrados  
✅ **Free tier**: Hasta 512MB gratis  

---

## 🎯 Para tu Informe

### Sección: Base de Datos

**Student Service - MongoDB Atlas:**
- Tipo: NoSQL (Documental)
- Proveedor: MongoDB Atlas (Cloud)
- Cluster: FitGym
- Base de datos: studentdb
- Colección: students
- Documentos iniciales: 3 estudiantes

**Ventajas de usar MongoDB Atlas:**
- No requiere instalación local
- Escalabilidad automática
- Backup y recuperación incluidos
- Monitoreo en tiempo real
- Acceso desde cualquier lugar

---

## 🔗 Enlaces Útiles

- MongoDB Atlas: https://cloud.mongodb.com/
- MongoDB Compass: https://www.mongodb.com/try/download/compass
- Spring Data MongoDB: https://docs.spring.io/spring-data/mongodb/reference/

---

## ✅ Checklist de Configuración

- [x] URI de MongoDB Atlas en `application.yaml`
- [x] Variables de entorno en Kubernetes manifiestos
- [x] DatabaseInitializer para datos iniciales
- [x] Conexión probada localmente
- [x] Colección `students` creada automáticamente
- [x] 3 documentos insertados al iniciar

---

**¡MongoDB Atlas configurado correctamente! 🎉**
