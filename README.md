.\mvnw.cmd spring-boot:run (para iniciar los microservicios desde la consola)

.\mvnw.cmd test (para pruebas unitarias)

docker ps (verifica que el docker esta up)

docker exec -it postgres_electromechanic_login psql -U postgres -d login_db (te mete a la base de datos)


INSERT INTO usuarios (
    admin,
    apellidos,
    email,
    nombre,
    password,
    rut,
    telefono
)
VALUES (
    TRUE,
    'Gonzalez',
    'jose@electromechanic.cl',
    'Jose',
    crypt('204702446J', gen_salt('bf', 12)),
    '204702446',
    '985006446'
)
RETURNING id, nombre, apellidos, email, admin;
(para crear un admin ingresar datos que sean necesarios, esto fue un ejemplo)
