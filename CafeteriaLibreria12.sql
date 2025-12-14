create table libro( 

IDlibro int not null primary key, 

autor varchar(100), 

nombre varchar(100), 

editorial varchar(100), 

precio decimal(6,2) 

);  

  

create table lista( 

IDlista int not null primary key,  

descuento decimal(6,2), 

total decimal (6,2), 

fechar char(8), 

IDlibro int, 

FOREIGN KEY (IDlibro) references libro(IDlibro) 

); 

  

  

create table cliente( 

IDcliente int not null primary key, 

nombre varchar(100), 

dni int, 

edad int, 

direccion varchar(100) 

); 

  

  

create table venta( 

IDventa int not null primary key, 

preciototal decimal(6,2), 

IDlista int, 

foreign KEY (IDlista) references lista(IDlista), 

IDcliente int, 

foreign key (IDcliente) references cliente(IDCLiente), 

fecha char(8) 

); 


create login MewMew21 with password= 'admin';

create user Usuario1 for login MewMew21;

create role Grado1;

exec sp_addrolemember 'db_datareader', 'Grado1';

exec sp_addrolemember 'db_datawriter', 'Grado1';


grant select, insert, update, delete on dbo.libro to Usuario1;
grant select, insert, update, delete on dbo.lista to Usuario1;
grant select, insert, update, delete on dbo.cliente to Usuario1;
grant select, insert, update, delete on dbo.venta to Usuario1;

alter role Grado1 add member Usuario1;


create procedure IngresarLibro (
@IDlibro int,
@autor varchar(100),
@nombre varchar(100),
@editorial varchar(100),
@precio decimal(6,2))
as
begin
insert into libro(IDlibro, autor, nombre, editorial, precio)
values (@IDlibro, @autor, @nombre, @editorial, @precio);

end;


create procedure IngresarLista(
@IDlista int,
@descuento decimal(6,2),
@total decimal(6,2),
@fechar char(8),
@IDlibro int
)
as 
begin
insert into lista(IDlista, descuento, total, fechar, IDlibro) 
values (@IDlista, @descuento, @total, @fechar, @IDlibro);
end;


create procedure IngresarCliente(
@IDcliente int,
@nombre varchar(100),
@dni int,
@edad int,
@direccion varchar(100)

)
as 
begin
insert into cliente(IDcliente, nombre, dni, edad, direccion)
values (@IDcliente, @nombre, @dni, @edad, @direccion);


end;



create procedure IngresarVenta(
@IDventa int,
@preciototal decimal(6,2),
@IDlista int,
@IDcliente int,
@fecha char(8)
)
as
begin
insert into venta(IDventa, preciototal, IDlista, IDcliente, fecha)
values (@IDventa, @preciototal, @IDlista, @IDcliente, @fecha);

end;

--Permisos de los procedimientos 
grant execute on object::dbo.IngresarLibro to Usuario1;

grant execute on object::dbo.IngresarLista to Usuario1;
grant execute on object::dbo.IngresarCliente to Usuario1;
grant execute on object::dbo.IngresarVenta to Usuario1;


select *
from libro;