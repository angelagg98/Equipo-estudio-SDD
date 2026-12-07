# Instrucciones para el agente de IA

## Antes de hacer cualquier cambio
- Leer docs/product.md, docs/tech-stack.md y docs/architecture.md
- Trabajar solo en el spec indicado: docs/specs/NNN-nombre/
- Orden de trabajo: spec.md → plan.md → tasks.md → implementación
- No implementar nada que no esté en spec.md
- Seguir tasks.md en orden y marcar cada tarea con [x] al terminarla
- No modificar archivos fuera del spec sin preguntar

## Reglas del proyecto
- Usar solo las tecnologías de docs/tech-stack.md
- Ningún secreto (claves, contraseñas) en el código: todo por variables de entorno
- Las contraseñas se guardan cifradas
- Los permisos se validan siempre en el backend
- El backend nunca envía correos: le avisa al Worker
- Si un correo falla, la acción del usuario se guarda igual
- Cada regla de negocio (permisos, estados, notificaciones) tiene al menos una prueba automatizada
- Los cambios en la base de datos se hacen solo con migraciones Flyway nuevas; nunca se edita una ya aplicada
- Código simple y explicado, que un estudiante pueda entender