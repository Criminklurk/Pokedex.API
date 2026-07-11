-- ============================================================
-- V2: Datos iniciales - regiones, tipos y Pokemon de ejemplo
-- ============================================================

INSERT INTO region (name, description) VALUES
    ('Kanto',   'La region original, hogar de los primeros 151 Pokemon'),
    ('Johto',   'Region vecina a Kanto, conocida por sus templos antiguos'),
    ('Hoenn',   'Region tropical con gran diversidad de mar y tierra'),
    ('Sinnoh',  'Region montanosa asociada a los mitos de la creacion'),
    ('Unova',   'Region inspirada en la ciudad de Nueva York'),
    ('Kalos',   'Region inspirada en Francia, cuna de la Mega Evolucion'),
    ('Alola',   'Archipielago tropical inspirado en Hawai'),
    ('Galar',   'Region inspirada en Reino Unido, hogar de la Dinamax'),
    ('Paldea',  'Region de mundo abierto inspirada en Espana');

INSERT INTO type (name, color) VALUES
    ('Normal',   '#A8A878'),
    ('Fuego',    '#F08030'),
    ('Agua',     '#6890F0'),
    ('Electrico','#F8D030'),
    ('Planta',   '#78C850'),
    ('Hielo',    '#98D8D8'),
    ('Lucha',    '#C03028'),
    ('Veneno',   '#A040A0'),
    ('Tierra',   '#E0C068'),
    ('Volador',  '#A890F0'),
    ('Psiquico', '#F85888'),
    ('Bicho',    '#A8B820'),
    ('Roca',     '#B8A038'),
    ('Fantasma', '#705898'),
    ('Dragon',   '#7038F8'),
    ('Siniestro','#705848'),
    ('Acero',    '#B8B8D0'),
    ('Hada',     '#EE99AC');

INSERT INTO pokemon (national_number, name, description, image_url, generation, has_mega, region_id) VALUES
    (1, 'Bulbasaur',  'Puede vivir muchos dias sin comer gracias al bulbo de su lomo.', 'https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1.png',  1, TRUE,  (SELECT id FROM region WHERE name = 'Kanto')),
    (4, 'Charmander', 'La llama en la punta de su cola indica su fuerza vital.',       'https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/4.png',  1, TRUE,  (SELECT id FROM region WHERE name = 'Kanto')),
    (7, 'Squirtle',   'Se retrae dentro de su caparazon cuando se siente en peligro.', 'https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/7.png',  1, TRUE,  (SELECT id FROM region WHERE name = 'Kanto')),
    (25,'Pikachu',    'Almacena electricidad en sus mejillas para usarla en apuros.',  'https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png', 1, FALSE, (SELECT id FROM region WHERE name = 'Kanto'));

INSERT INTO pokemon_stats (pokemon_id, hp, attack, defense, special_attack, special_defense, speed) VALUES
    ((SELECT id FROM pokemon WHERE national_number = 1),  45, 49, 49, 65, 65, 45),
    ((SELECT id FROM pokemon WHERE national_number = 4),  39, 52, 43, 60, 50, 65),
    ((SELECT id FROM pokemon WHERE national_number = 7),  44, 48, 65, 50, 64, 43),
    ((SELECT id FROM pokemon WHERE national_number = 25), 35, 55, 40, 50, 50, 90);

INSERT INTO pokemon_type (pokemon_id, type_id) VALUES
    ((SELECT id FROM pokemon WHERE national_number = 1), (SELECT id FROM type WHERE name = 'Planta')),
    ((SELECT id FROM pokemon WHERE national_number = 1), (SELECT id FROM type WHERE name = 'Veneno')),
    ((SELECT id FROM pokemon WHERE national_number = 4), (SELECT id FROM type WHERE name = 'Fuego')),
    ((SELECT id FROM pokemon WHERE national_number = 7), (SELECT id FROM type WHERE name = 'Agua')),
    ((SELECT id FROM pokemon WHERE national_number = 25),(SELECT id FROM type WHERE name = 'Electrico'));