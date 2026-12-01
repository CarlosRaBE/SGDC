
# SGDC – Sistema de Gestión de Descuentos de Cafetería

## Descripción
SGDC fue creada como una aplicación de escritorio desarrollada en Java para gestionar pedidos de una cafetería y calcular descuentos según la modalidad del pedido.

## Funcionalidades
- Registro de pedidos.
- Manejo de tres modalidades: consumo local, para llevar y combo de cafetería.
- Cálculo de descuentos mediante expresiones lambda e interfaz funcional.
- Validación de datos y control de códigos de pedido duplicados.
- Almacenamiento de información mediante SQLite y JDBC.
- Interfaz gráfica desarrollada con Java Swing.

## Tecnologías utilizadas
- Java 21.
- Apache NetBeans IDE 25.
- Maven.
- SQLite.
- JDBC.
- Java Swing.
- Git y GitHub.

## Estructura del proyecto
- `modelo`: clases y modalidades de pedidos.
- `funcional`: interfaz funcional y estrategias de descuento.
- `servicio`: lógica de gestión de pedidos.
- `vista`: interfaz gráfica.
- `servicio`: conexión y persistencia de datos mediante SQLite.

## Ejecución
1. Abre el proyecto en Apache NetBeans.
2. Verifica que Maven descargue las dependencias.
3. Ejecuta la clase principal `com.sgdc.Main`.
4. Registra pedidos desde la interfaz gráfica.

## Persistencia
Esta aplicación utiliza una base de datos SQLite denominada `sgdc.db`, Se creó automáticamente al iniciar el sistema.

## Autor
Carlos Alberto Ramos Bettín Proyecto académico individual (No encontré Grupo) – Ingeniería de Software y Datos.