# OMNI-NOTE
A secured terminal based application to manipulate thoughts.


## Features

- In built database connectivity.
- Password protected access for everyuser.
- Command line interface with no prerequisites.

## Requirements

- Java 17+
- Maven 3.8+
- MariaDB 10.5+
- JDBC

## Setup


1. Create the database:
   ```sql
   CREATE DATABASE omninote;
   ```

2. Run the schema:
   ```bash
   mariadb -u USER_NAME -p omninote < sql/init_schema.sql
   ```
3. Set environment variables(for linux/Mac):
   ```bash
   export DB_URL='jdbc:mariadb://localhost:3306/omninote'
   export DB_USER='USER_NAME'
   export DB_PASSWORD='PASSWORD'
   ```
  
  for Windows(Command Prompt)
   ```bash
   set DB_URL='jdbc:mariadb://localhost:3306/omninote'
   set DB_USER='USER_NAME'
   set DB_PASSWORD='PASSWORD'

   ```
   OR
   you could also set the variables in a seperate .env file of the root directory of this repository.
   refer to the .env.example file for template.


4. Build and run
   ```bash
   mvn clean package
   java -jar target/omni-note.jar
   ```


## Usage
Register or Log in with an username and a password. Add, view, edit, delete notes.
Also change the password if you wish :-)


>**Note:** OMNI-NOTE is actively being upgraded. Some features may be incomplete or change without notice.
>Expect rough edges until v1 stabilizes.

## Project Structure


```
omni-note/
├── sql/
│   └── init_schema.sql   # database schema
├── src/
│   └── main/
│       └── java/         # Java source code
├── pom.xml               # Maven build config
├── .env.example          # environment variable template
├── .gitignore
├── README.md
└── LICENSE
```

## License

This project is licesed under the [0BSD License](https://opensource.org/license/0bsd)








