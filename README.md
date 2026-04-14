CINEMAADDICT - Gestor de Películas (ObjectDB + JavaFX)
Este proyecto es una aplicación de escritorio diseñada para la gestión de un catálogo de cine, utilizando ObjectDB como base de datos orientada a objetos y JavaFX para la interfaz de usuario.

🛠️ Tecnologías Utilizadas
Java 21.

ObjectDB 2.9.4: Motor de base de datos orientada a objetos (NoSQL/JPA).

Jakarta Persistence API (JPA) 3.1.0: Para el mapeo y gestión de entidades.

JavaFX 21.0.6: Framework para la interfaz gráfica de usuario.

Lombok: Para la optimización del código de las entidades.

Maven: Gestor de dependencias y construcción.

📂 Estructura del Proyecto (Paquetes)
org.example.GestorVideojuegosHibernateJavaFX: Contiene la clase principal App que gestiona el ciclo de vida de la aplicación e inicializa los datos de prueba.

controllers: Controladores para la gestión de las vistas (Login, Main, Añadir/Editar Copia, Nueva Película).

movie, user, copy: Contienen las entidades (Pelicula, Usuario, Copia) y sus respectivos repositorios para el acceso a datos.

services: Lógica de autenticación y gestión de sesiones.

utils: Clases de utilidad como DataProvider (gestión de EntityManagerFactory) y JavaFXUtil.

🚀 Funcionalidades Principales
Persistencia en ObjectDB: Almacenamiento directo de objetos Java sin necesidad de mapeo relacional complejo.

Inicialización Automática: Al arrancar por primera vez, el sistema crea un usuario administrador (juanperez) y películas de prueba si la base de datos está vacía.

Gestión de Sesiones: Control de acceso mediante login y mantenimiento de la sesión del usuario durante la navegación.

Interfaz de Cine: Pantallas específicas para el registro de títulos, directores, años y géneros, junto con la gestión de copias físicas.

⚙️ Configuración y Ejecución
Base de Datos: El sistema utiliza un archivo de base de datos local (configurado a través de DataProvider). No requiere un servidor SQL externo.

Dependencias: Las librerías se gestionan mediante el repositorio específico de ObjectDB definido en el pom.xml.

Arranque: La aplicación se inicia desde App.java o mediante el comando de Maven:

Bash
mvn javafx:run
