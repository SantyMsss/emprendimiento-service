-- Insertar emprendimientos de ejemplo
-- Emprendimiento 1: Tienda de ropa
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (1, 1, 'https://ejemplo.com/logos/moda-urbana.jpg', 'Moda Urbana', 'Tienda de ropa casual y deportiva para jóvenes. Ofrecemos las últimas tendencias en moda urbana con precios accesibles.', 'Bogotá', 'Moda', 'contacto@modaurbana.com', '3001234567', 'https://facebook.com/modaurbana', 'https://instagram.com/modaurbana', '573001234567', 'https://www.modaurbana.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 2: Cafetería
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (2, 2, 'https://ejemplo.com/logos/cafe-aroma.jpg', 'Café Aroma', 'Cafetería artesanal con café de origen colombiano. Ambiente acogedor y productos de repostería casera.', 'Medellín', 'Alimentos y Bebidas', 'info@cafearoma.co', '3109876543', 'https://facebook.com/cafearoma', 'https://instagram.com/cafearoma', '573109876543', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 3: Servicios de diseño gráfico
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (3, 1, 'https://ejemplo.com/logos/diseno-creativo.jpg', 'Diseño Creativo', 'Servicios profesionales de diseño gráfico, branding y marketing digital para empresas y emprendedores.', 'Cali', 'Servicios Digitales', 'hola@disenocreativo.co', '3157654321', NULL, 'https://instagram.com/disenocreativo', '573157654321', 'https://www.disenocreativo.co', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 4: Repostería
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (4, 3, 'https://ejemplo.com/logos/dulce-manjar.jpg', 'Dulce Manjar', 'Repostería casera con productos 100% naturales. Tortas, cupcakes y postres personalizados para toda ocasión.', 'Barranquilla', 'Alimentos y Bebidas', NULL, '3201112233', 'https://facebook.com/dulcemanjar', 'https://instagram.com/dulcemanjar', '573201112233', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 5: Accesorios artesanales
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (5, 2, 'https://ejemplo.com/logos/arte-manos.jpg', 'Arte en Manos', 'Accesorios artesanales hechos a mano: collares, pulseras, aretes y más. Cada pieza es única.', 'Cartagena', 'Artesanías', 'ventas@artemanos.co', '3158889900', 'https://facebook.com/artemanos', 'https://instagram.com/artemanos', '573158889900', 'https://www.artemanos.co', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 6: Academia de idiomas online
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (6, 4, 'https://ejemplo.com/logos/idiomas-plus.jpg', 'Idiomas Plus', 'Academia virtual de inglés y francés. Clases personalizadas con profesores nativos.', 'Bogotá', 'Educación', 'info@idiomasplus.com', '3176665544', 'https://facebook.com/idiomasplus', 'https://instagram.com/idiomasplus', '573176665544', 'https://www.idiomasplus.com', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 7: Productos eco-amigables
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (7, 5, 'https://ejemplo.com/logos/eco-verde.jpg', 'Eco Verde', 'Productos sostenibles y eco-amigables para el hogar. Reducimos el impacto ambiental con estilo.', 'Medellín', 'Sostenibilidad', 'contacto@ecoverde.co', '3144443322', NULL, 'https://instagram.com/ecoverde', '573144443322', NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
-- Emprendimiento 8: Gimnasio personal
INSERT INTO emprendimientos (id, emprendedor_id, logo_emprendimiento, nombre_emprendimiento, descripcion, ciudad, categoria, correo_electronico, numero_telefonico, facebook, instagram, whatsapp, website, fecha_creacion, fecha_actualizacion) VALUES (8, 3, 'https://ejemplo.com/logos/fit-life.jpg', 'Fit Life', 'Entrenamiento personal y planes nutricionales personalizados. Transforma tu vida con nosotros.', 'Bucaramanga', 'Salud y Fitness', 'coach@fitlife.co', '3055554433', 'https://facebook.com/fitlife', 'https://instagram.com/fitlife', '573055554433', 'https://www.fitlife.co', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Etiquetas del emprendimiento 1
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (1, '#moda');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (1, '#ropa');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (1, '#urbano');
-- Etiquetas del emprendimiento 2
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (2, '#café');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (2, '#comida');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (2, '#artesanal');
-- Etiquetas del emprendimiento 3
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (3, '#diseño');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (3, '#branding');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (3, '#marketing');
-- Etiquetas del emprendimiento 4
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (4, '#repostería');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (4, '#postres');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (4, '#casero');
-- Etiquetas del emprendimiento 5
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (5, '#artesanía');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (5, '#accesorios');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (5, '#hechoamano');
-- Etiquetas del emprendimiento 6
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (6, '#educación');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (6, '#idiomas');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (6, '#online');
-- Etiquetas del emprendimiento 7
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (7, '#ecológico');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (7, '#sostenible');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (7, '#verde');
-- Etiquetas del emprendimiento 8
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (8, '#fitness');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (8, '#salud');
INSERT INTO emprendimiento_etiquetas (emprendimiento_id, etiqueta) VALUES (8, '#entrenamiento');

-- Actualizar la secuencia para que el siguiente ID sea 9
ALTER SEQUENCE emprendimientos_id_seq RESTART WITH 9;
