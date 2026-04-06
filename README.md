# MiApp - Java EE Enterprise Application

## Estructura
```
MiApp-ear/
├── MiApp-ejb/           <- Logica de negocio (EJB)
├── MiApp-war/           <- Capa web (Servlets)
└── MiApp-ear-module/    <- Empaquetado EAR
```

## Compilar
```bash
mvn clean install
```

## URL de prueba
http://localhost:8080/MiApp/hola?nombre=TuNombre
