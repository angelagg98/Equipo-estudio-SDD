# Equipos de Estudio — Documento de producto

## Visión
Aplicación web para que estudiantes organicen sus trabajos en grupo: se agrupan en
equipos de estudio, cada equipo maneja varios proyectos, y en cada proyecto se crean,
asignan y siguen tareas, con avisos por correo sobre el avance.

## Conceptos
- **Equipo de estudio**: grupo de estudiantes que tiene varios proyectos. (Angela)
- **Proyecto**: trabajo dentro de un equipo (ej. "Proyecto final de Cálculo"). Contiene tareas y tiene sus propios administradores y miembros. (Angela)
- **Tarea**: trabajo asignado a un miembro dentro de un proyecto. (Angela)
- **Invitación**: correo que invita a una persona a un proyecto específico y le permite registrarse si aún no tiene cuenta. (Angela)

## Roles
### En el equipo
| Rol | Qué puede hacer | Origen |
|---|---|---|
| Administrador del equipo | Es quien crea el equipo. Crea los proyectos del equipo y queda automáticamente como administrador de cada proyecto que crea | Angela |

### En cada proyecto
Una persona puede ser administradora en un proyecto y miembro en otro.
Ejemplo: admin del "Proyecto Cálculo" y miembro del "Taller de Física". (Angela)

| Rol | Qué puede hacer | Origen |
|---|---|---|
| Administrador del proyecto | Crear y asignar tareas; ver y modificar todas las tareas del proyecto, incluido su estado (por si un miembro no puede actualizarla); invitar personas al proyecto; convertir a un miembro en administrador | Angela |
| Miembro del proyecto | Ver solo sus tareas asignadas y cambiar su estado | Angela |

- Un proyecto puede tener varios administradores. (Angela)

## Requisitos funcionales
| ID | Requisito | Origen |
|---|---|---|
| RF-01 | Una persona puede registrarse e iniciar sesión | Profesor / Angela |
| RF-02 | Cualquier usuario registrado puede crear un equipo de estudio y queda como su administrador | Angela |
| RF-03 | El administrador del equipo crea proyectos dentro del equipo y queda automáticamente como administrador de cada proyecto que crea | Angela |
| RF-04 | El administrador del proyecto invita personas por correo a ese proyecto; la invitación permite registrarse si la persona no tiene cuenta | Angela |
| RF-05 | El administrador del proyecto puede convertir a un miembro en administrador | Angela |
| RF-06 | El administrador del proyecto crea tareas con: título, descripción, fecha de entrega, materia y prioridad (Alta, Media o Baja) | Angela |
| RF-07 | El administrador del proyecto asigna cada tarea a un miembro del proyecto | Angela |
| RF-08 | Estados de una tarea: Pendiente, En proceso y Finalizada | Angela |
| RF-09 | Un miembro solo ve y cambia el estado de sus tareas asignadas; el administrador del proyecto ve y cambia todas | Angela |

## Notificaciones por correo
| Evento | Quién recibe el correo | Origen |
|---|---|---|
| Invitación a un proyecto | La persona invitada | Angela |
| Tarea asignada | El miembro asignado | Angela |
| Tarea pasa a En proceso | Todos los administradores del proyecto | Angela |
| Tarea pasa a Finalizada | Todos los administradores del proyecto | Angela |
| Tarea por vencerse (un día antes de la fecha de entrega) | El miembro asignado y todos los administradores del proyecto | Angela |

Los correos los envía un servicio serverless en Cloudflare. (Profesor)

## Requisitos no funcionales
| ID | Requisito | Origen |
|---|---|---|
| RNF-01 | Las contraseñas se guardan cifradas | Propuesta aprobada por Angela |
| RNF-02 | Una persona solo ve los equipos y proyectos de los que es parte | Propuesta aprobada por Angela |
| RNF-03 | Si un correo falla, la acción del usuario se guarda igual | Propuesta aprobada por Angela |

## Fuera del alcance (mejoras futuras)
- Comentarios en tareas
- Archivos adjuntos
- Recuperar contraseña
- Editar perfil
- Eliminar equipos o proyectos
- Sacar miembros de un equipo o proyecto
- Panel de progreso del proyecto
- Notificaciones dentro de la app (solo habrá correo)