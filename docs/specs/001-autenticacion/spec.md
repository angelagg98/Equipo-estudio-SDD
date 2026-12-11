# 001 - Autenticación
## Objetivo
Que una persona pueda registrarse, iniciar sesión y cerrar sesión de forma segura.
## Historias
- Como estudiante, quiero registrarme con mi nombre, correo y contraseña para tener una cuenta.
- Como estudiante, quiero iniciar sesión con mi correo y contraseña para entrar a la app.
- Como estudiante, quiero cerrar sesión para que nadie más use mi cuenta en ese computador.
## Criterios de aceptación
- [ ] Me registro con nombre, correo y una contraseña de al menos 8 caracteres
- [ ] Si el correo ya está registrado, se muestra un mensaje de error y no se crea la cuenta
- [ ] Si la contraseña tiene menos de 8 caracteres, se muestra un mensaje de error
- [ ] Después de registrarme, vuelvo a la pantalla de inicio de sesión
- [ ] Con correo y contraseña correctos, inicio sesión y veo "Hola, [mi nombre]"
- [ ] Con correo o contraseña incorrectos, se muestra un mensaje de error
- [ ] La sesión dura 24 horas; después, la app pide iniciar sesión de nuevo
- [ ] El botón "Cerrar sesión" termina la sesión y vuelve a la pantalla de inicio de sesión
- [ ] Sin sesión iniciada no se puede ver la pantalla "Hola, [nombre]"
- [ ] La contraseña se guarda cifrada en la base de datos
- [ ] Las pruebas del backend y del frontend pasan
## Fuera de alcance
- Recuperar contraseña y editar perfil.
- Registrarse desde una invitación (spec 003).
- Equipos, proyectos, tareas y correos.