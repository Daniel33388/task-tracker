# Task Tracker

CLI para gestionar tus tareas directamente desde la terminal. Permite registrar tareas, marcarlas como en desarrollo o completadas, y filtrarlas por estado.

## Requisitos

- Java 21 o superior

Verificar versión:
```bash
java --version
```

## Instalación

```bash
git clone <repositorio>
cd task-tracker
chmod +x compile.sh run.sh
./compile.sh
```

## Uso

La forma general de invocar el programa es:

```bash
./run.sh <comando> [argumentos]
```

> Los valores que contengan espacios deben ir entre comillas dobles.

---

## Comandos

### Agregar una tarea

```bash
./run.sh add "<titulo>" "<descripcion>" <ALTA|MEDIA|BAJA>
```

Crea una nueva tarea en estado **PENDING**.

```bash
./run.sh add "Implementar login" "Agregar autenticacion JWT al backend" ALTA
# Task #1 created: "Implementar login"
```

---

### Listar tareas

```bash
# Todas las tareas
./run.sh list

# Filtrar por estado
./run.sh list pending
./run.sh list in-progress
./run.sh list done
```

---

### Marcar como en desarrollo

```bash
./run.sh start <id>
# Task #1 status updated to IN_PROGRESS.
```

---

### Marcar como completada

```bash
./run.sh done <id>
# Task #1 status updated to DONE.
```

---

### Eliminar una tarea

```bash
./run.sh delete <id>
# Task #1 deleted.
```

---

### Actualizar una tarea

Permite modificar uno o más campos de forma opcional:

```bash
./run.sh update <id> [--title "<nuevo titulo>"] [--desc "<nueva descripcion>"] [--priority <ALTA|MEDIA|BAJA>]
```

```bash
./run.sh update 2 --title "Nuevo titulo" --priority BAJA
# Task #2 updated successfully.

./run.sh update 3 --desc "Descripcion actualizada"
# Task #3 updated successfully.
```

---

## Estados de las tareas

| Estado        | Descripcion                        |
|---------------|------------------------------------|
| `PENDING`     | Tarea registrada, sin iniciar      |
| `IN_PROGRESS` | Tarea en desarrollo actualmente    |
| `DONE`        | Tarea completada                   |

## Prioridades

| Prioridad | Descripcion     |
|-----------|-----------------|
| `ALTA`    | Urgente         |
| `MEDIA`   | Normal          |
| `BAJA`    | Puede esperar   |

## Almacenamiento

Las tareas se guardan en:

```
~/.task-tracker/tasks.json
```

El directorio y el archivo se crean automáticamente al agregar la primera tarea.
