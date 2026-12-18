create table if not exists credentials(
	id int not null primary key auto_increment,
	username varchar(100) not null  unique,
	password varchar(200) not null
);


create table if not exists notes(
	id int not null primary key auto_increment,
	user_id int not null,
	title varchar(100) not null unique,
	body text ,
	last_change date not null set default(current_date),
	foreign key (user_id) references credentials(id),
	index notes_owner_idx  (user_id) 
);


