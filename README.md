Prueba realizada por Raquel Sofia Neira Chaparro, Desarrolladora Backend.

# Item Detail API
Item detail API construida con Spring Boot 3, Java 21 y Springdoc OpenAPI. Aplica principios de arquitectura hexagonal (puertos y adaptadores) para aislar el dominio de los detalles de infraestructura.

## Tecnologías principales
- Java 21, Spring Boot 3
- Springdoc OpenAPI 3 (Swagger UI)
- MapStruct (mapeo Domain -> DTO)
- Jackson (lectura de datos JSON)
- JUnit 5, Mockito (tests)

## Objetivo funcional
Exponer un endpoint de lectura que agregue el detalle de un ítem combinando toda la información necesaria, como:
- Item base (precio, stock, delivery, categoría, vendedor)
- Imágenes
- Reseñas
- Vista de atributos y variantes

---

## Modelado del dominio
Se buscó principalmente seguir las mejores prácticas de modelado según el concepto DDD (Domain Driven Design),
de manera que el dominio que estuviera claro y conciso, y se resolvieran las posibles relaciones complejas entre entidades.
Así nuestro dominio se compone de:
- Core: Modelos y Value Objects (VO)
- Repositories: Repositorios de dominio como puertos para acceso a datos y evitar acoplamiento de infraestructura
- Exceptions: Excepciones de dominio, tales como validaciones de tipo de campos necesarios o reglas de negocio incumplidas

### Documentación
Para plantear mejor el modelado del dominio, se realizó un diagrama de clases, que se encuentra en la carpeta `resources/docs`.
También se añadió el archivo que contiene los prompts utilizados para esta prueba, en `resources/docs/PROMPTS.md`.

## Arquitectura
Para cumplir con los principios DDD y con el fin de dejar el dominio limpio, se eligió
una arquitectura hexagonal (ports & adapters) con separación clara de:
- Capa de aplicación (use cases)
- Capa de dominio (modelos y puertos)
- Adaptadores primarios (controllers REST)
- Adaptadores secundarios (lectura de datos desde resources JSON)

Ventajas:
- Aislamiento del dominio: el core no depende de frameworks ni de detalles de IO.
- Testeabilidad: los use cases se prueban con stubs/mocks de puertos.
- Sustituibilidad: los adaptadores secundarios (por ejemplo, JSON) pueden reemplazarse por una base de datos sin tocar el dominio.
- Evolución segura: al tener contratos claros (puertos), los cambios en infraestructura no rompen la lógica central.
- Documentación viva: OpenAPI se genera desde código y se mantiene alineado con los controladores/DTOs.

## Cómo correr el proyecto y probar el servicio
- Instalar Docker
- Ejecutar los siguientes comandos:
    1. docker build . -t melidocker
    2. docker run -d --name containermeli -p 9090:8080 melidocker
- probar el servicio en: http://localhost:9090/v3/api-docs o http://localhost:8080/swagger-ui/index.html
- También se puede probar desde postman así: http://localhost:8080/api/v1/item-detail/{item-id}
