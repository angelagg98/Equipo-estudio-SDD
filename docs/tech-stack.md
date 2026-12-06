# Equipos de Estudio — Stack tecnológico

| Componente | Tecnología | Para qué se usa | Por qué se eligió | Alternativa descartada y por qué | Origen |
|---|---|---|---|---|---|
| Backend | Spring Boot (última versión estable) | API REST con la lógica de negocio | Requisito de la entrega | — | Profesor |
| Lenguaje y construcción | Java 21 + Maven | Lenguaje del backend y gestión de dependencias | Java 21 es LTS (soporte largo); Maven es el estándar en cursos y documentación de Spring | Gradle: más flexible, pero su configuración es más difícil de leer | Angela |
| Base de datos | MySQL | Guardar usuarios, equipos, proyectos, roles y tareas | Datos relacionales; Railway la soporta | MongoDB: no relacional, mala opción para datos llenos de relaciones | Angela |
| Migraciones | Flyway | Crear y modificar tablas con archivos SQL numerados | Historial exacto de cambios; base local y de producción idénticas | ddl-auto de Hibernate: cambia tablas sin historial y puede dejar entornos distintos | Angela |
| Acceso a datos | Spring Data JPA | Conectar el backend con MySQL para leer y guardar datos | Viene incluido con Spring Boot | — | Propuesta aprobada por Angela |
| Seguridad | Spring Security + JWT | Inicio de sesión y permisos por rol | Frontend y backend en dominios distintos en Railway | Sesión con cookie: problemas entre dominios distintos | Angela |
| Pruebas backend | JUnit 5 + Mockito | Pruebas automatizadas de reglas de negocio | Vienen incluidas con Spring Boot | — | Propuesta aprobada por Angela |
| Frontend | Angular (última versión estable, standalone) | Interfaz web | Estructura definida, TypeScript, router y formularios incluidos | React: requiere elegir y armar más piezas por separado | Angela |
| Estilos | Angular Material | Componentes visuales (botones, tablas, formularios) | Librería oficial para Angular | Bootstrap / CSS propio | Angela |
| Serverless | Cloudflare Worker (TypeScript) | Enviar correos de notificación | Requisito de la entrega | — | Profesor |
| Recordatorios | Cron Trigger del Worker | Revisar a diario las tareas que vencen al día siguiente | Toda la lógica de notificaciones queda en el serverless | Tarea programada en Spring: carga más el backend | Angela |
| Correo | Brevo (plan gratuito) | Servicio que entrega los correos a cualquier destinatario | Gratuito y permite enviar a otras personas; se valida en el spec de notificaciones | Resend gratis: solo envía a tu propio correo | Angela |
| Despliegue | Railway CLI | Desplegar backend, frontend y MySQL | Requisito de la entrega | — | Profesor |
| Despliegue Worker | Wrangler | Desplegar el Worker | Herramienta oficial de Cloudflare | — | Profesor |