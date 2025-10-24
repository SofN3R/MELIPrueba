# Prompts

### Se utilizaron estos 2 principales prompts mediante ChatGPT, a fin de sentar las bases de la arquitectura hexagonal y el modelado de dominio.
# Prompt 1, modelado de dominio
Eres un Arquitecto de Soluciones con enfoque en el modelado del dominio

Devuelve un archivo .txt con el código de Mermaid de un diagrama de clases representando el modelado del dominio de acuerdo 
al siguiente contexto:

Se cuenta con un artículo (item) disponible en stock para la venta por medio de una e-commerce, 
el item cuenta con los siguientes campos:
nombre
precio, descripción
categoría

características y variantes, cada item cuenta con características generales, características principales y 
otras características especiales por cada categoría, por ejemplo: la ropa cuenta con talla, color, material, 
los productos tecnológicos, como un celular, cuentan con características técnicas, como el tamaño de la pantalla, 
la capacidad de almacenamiento, sistema operativo, etc.

fecha estimada de entrega
costos de envió y de importación
stock
días devolución
imagenes del producto
y calificación.

A demás, cada item está relacionado con el vendedor que ofrece el producto, los campos del vendedor son:
nombre
cantidad productos vendidos
ubicación
calificación

El archivo debe mostrar los campos de cada entidad en inglés, con las mejores prácticas de modelado de dominio, con el fin de facilitar la futura implementación de dicho modelo en una aplicación de software.


# Prompt 2, arquitectura hexagonal base
Eres un Backend Developer con 3 años de experiencia en Java, spring boot, RESTFUL API Devuelve un archivo .zip en el que 
se encuentren los directorios base, junto a una clase de ejemplo, de manera que cumpla con la estructura esperada en una 
arquitectura hexagonal (puertos y adaptadores). Crea una estructura de directorios, con los nombres en inglés, 
basado en una arquitectura hexagonal, aplicando las mejores prácticas de desarrollo, crea una clase base para el controlador, 
una clase base para un repositorio (interfaz) del dominio, un modelo base llamado Item, con campos id (UUID), string name, 
String description, int price, debe ser un POJO. crea también una clase base que implemente el repositorio del dominio y 
un caso de uso que se le inyecte por dependencias dicha interfaz del dominio, 
esto siguiendo todas las buenas prácticas relacionadas a la implementación de una arquitectura hexagonal. 
No es necesario que compile en spring boot, solo que contenga lo necesario para que cumpla los requisitos de esta arquitectura.


### El resto del desarrollo tuvo el apoyo del Asistente de Código de IA (AI Assistance) de IntelliJ IDEA, y se utiliza puntualmente con prompts como este:
realiza el codigo para implementar el repositorio de productReview `AttributesViewRepository` , en la clase  `AttributesViewRepositoryImpl`