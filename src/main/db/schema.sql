CREATE TABLE autor(
    integer id primary key,
    varchar(20) nombre,
    varchar(20) apellido,
    varchar(20) telefono
);

CREATE TABLE libros(
    integer id primary key,
    varchar(20) titulo,
    varchar(20) editorial,
    varchar(20) genero,
    numeric precio,
    date fechaedicion,
    int autor_id,
    foreign key(autor_id) references autor(id)
);

