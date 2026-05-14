# Sistema de Notificaciones en Java

Proyecto de ejemplo en Java que modela el envio de notificaciones para distintos tipos de usuarios.

## De que trata el proyecto

Esta app simula el envio de un mensaje por diferentes canales de notificacion:

- Email
- SMS
- Push

Tambien maneja dos tipos de usuario:

- `UsuarioRegular`
- `UsuarioPremium` (con validacion de nivel entre 1 y 3)

La clase `Principal` crea usuarios, configura canales y envia un mensaje de ejemplo por cada canal.

## Estructura del proyecto

```text
.
├── Principal.java
├── modelo/
│   ├── notificacion/
│   │   ├── CanalNotificacion.java
│   │   ├── Email.java
│   │   ├── SMS.java
│   │   └── Push.java
│   └── usuario/
│       ├── Usuario.java
│       ├── UsuarioRegular.java
│       └── UsuarioPremium.java
└── Dockerfile
```

## Requisitos

### Opcion 1: Ejecucion local

- JDK 21 instalado
- `java` y `javac` disponibles en el PATH

### Opcion 2: Ejecucion con contenedor

- Docker instalado

## Como ejecutar localmente

1. Compilar el proyecto:

```bash
javac -d . $(find . -name "*.java")
```

2. Ejecutar la aplicacion:

```bash
java Principal
```

## Como levantar y ejecutar en contenedor (Docker)

1. Construir la imagen:

```bash
docker build -t clases-java .
```

2. Levantar y ejecutar el contenedor:

```bash
docker run --rm clases-java
```

`--rm` elimina el contenedor automaticamente al finalizar.

## Comportamiento esperado

Al ejecutar la app, deberias ver en consola:

- envio de mensaje para usuario premium
- envio de mensaje para usuario regular
- salida de cada canal (`[EMAIL]`, `[SMS]`, `[PUSH]`)

## Notas tecnicas

- No hay Maven ni Gradle en este repositorio.
- La compilacion se hace directamente con `javac`.
- El Dockerfile usa `eclipse-temurin:21-jdk`.

## Posibles mejoras

- Agregar pruebas unitarias con JUnit.
- Incorporar una herramienta de build (Maven o Gradle).
- Reemplazar `System.out.println` por logging estructurado.
