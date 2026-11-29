# DB and Table Creation Exercises

## Exercise 1: `fines_collection` (*recaudación*)

We are going to create a **fines_collection** (*recaudación*) database to store information regarding fines issued by municipal officers to various vehicles. To do this, we will use the three tables shown below:

- `vehicle` (**plate_no**, make_model, tax)
- `police` (**police_code**, police_officer_code (FK), name)
- `fine` (**fine_no**, police_code (FK), plate_no (FK), date, place, amount, description, paid)

What is the E-R model for the three tables mentioned above?

The following table lists each of the attributes contained in these tables, providing their names, descriptions, and the constraints that apply to them. Primary and foreign key constraints are not specified in this table, as they can be easily deduced from the figure shown above.

| Table | Atributo | Descripción | Restricciones |
| :--- | :--- | :--- | :--- |
| `vehicle` | `plate_no` | Vehicle’s plate number | |
| `vehicle` | `make_model` | Make and modelo of the vehicle | Compulsory |
| `vehicle` | `tax` | Vehicle tax amount | Compulsory<br>Default €50<br>Greater than or equal to €10 |
| `police` | `police_code` | Guard identification code | |
| `police` | `police_officer_code` | Head guard's code | |
| `police` | `name` | Guard’s name and surnames | Compulsory |
| `fine` | `fine_no` | Unique number assigned to the fine | Autonumeric |
| `fine` | `police_code` | ID of the officer who issued the fine | Compulsory |
| `fine` | `plate_no` | License plate number of the vehicle that received the fine | Compulsory |
| `fine` | `date` | Date the fine was imposed | Compulsory<br>Current date by default |
| `fine` | `place` | Place where the fine was imposed | Compulsory |
| `fine` | `amount` | Fine amount | Compulsory<br>Between €15 and €600 |
| `fine` | `description` | Reason for the fine | Compulsory |
| `fine` | `paid` | Paid or not paid | Compulsory<br>Yes / no |

Create these tables, keeping in mind that an example of the data stored in them is shown below. Use this data as a guide for assigning data types and lengths.

### Sample Data

#### `vehicle` table

| Plate_no | Make_model | tax |
| :--- | :--- | :--- |
| 0001ZZZ | Nissan Patrol | 90,00 |
| 0654BBC | Mercedes 300D | 110,00 |
| 0001GGG | Ford Fiesta 1.1 | 48,80 |
| 0120BTT | Citroen AX | 61,35 |
| 9788KDD | Opel Astra | 75,50 |

#### `police` table

| police_code | police_officer_code | name |
| :--- | :--- | :--- |
| GU001 | GU002 | Miguel Gil Romero |
| GU002 | GU005 | María Alcázar Sol |
| GU003 | GU002 | Carlos Siles Bezue |
| GU004 | GU002 | Emilio Gil Pérez |
| GU005 | | Javier Valle Soler |

#### `fine` table

| fine_no | police_code | plate_no | date | place | description | amount | paid |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | GU002 | 0001ZZZ | 01/02/2018 | C/Escuela, 12 | Exceso de velocidad | 75,00 | Sí |
| 2 | GU003 | 9788KDD | 02/03/2018 | C/Madrid, 15 | Giro prohibido | 60,00 | No |
| 3 | GU002 | 0001ZZZ | 02/02/2018 | C/Rosas, 28 | Aparcar en doble fila | 36,00 | Sí |
| 4 | GU001 | 0120BTT | 04/02/2018 | C/Sigüenza, 20 | Aparcar en doble fila | 36,00 | Sí |
| 5 | GU004 | 0001ZZZ | 15/02/2018 | C/San Luis, 12 | Conducir sin cinturón | 70,50 | No |
| 6 | GU005 | 0654BBC | 20/02/2018 | C/Mayor, 45 | Aparcar en doble fila | 36,00 | No |

> As DML and DQL have not been studied yet here you have some prompts:
>
> - To insert information (a tuple) into a table:
>   ```sql
>   INSERT INTO table_name (attribute_1, attribute_2, …)
>   VALUES (value_1, value_2, …);
>   ```
> - To retrieve all the information in a table:
>   ```sql
>   SELECT * FROM table_name
>   ```

---

## Exercise 2: `factory`

We are going to create the **factory** database for the following relational schema:

- `supplier` (**sup_code**, sup_name, address)
- `raw_material` (**material_code**, material_name, sup_code (FK))
- `component` (**comp_code**, comp_name, stock, min_stock)
- `composition` (**upper_comp_code** (FK), **subcomp_code** (FK), quantity)
- `manufacture` (**comp_code** (FK), **material_code** (FK))

Please note the following:

- **In the Supplier table:**
  - The code is an integer greater than 0.
  - The name and address are mandatory.
  - The name must also be unique.
- **In the RawMaterial table:**
  - The code is a non-negative integer.
  - The name is mandatory.
  - If a supplier's code is modified, we require that it also be updated accordingly in all rows of the RawMaterial table for the raw materials supplied by that supplier.
- **In the Component table:**
  - The code is a string of **exactly 4 characters**.
  - All fields are mandatory.
  - The stock is a non-negative integer.
  - The minimum stock is a non-negative integer with a default value of 5.
- **In the Composition table:**
  - Deleting components should not be permitted if they appear in any row of the Composition table.
  - The quantity must be a mandatory positive integer, with a default value of 1.
- **In the Manufacturing table:**
  - Deleting components or raw materials should not be permitted if they appear in any row of the Manufacturing table.

---

## Exercise 3: School Soccer League

We want to build a database that stores information about the results of a school soccer league. To do this, we will use the four tables shown below:

- `player` (**player_id**, name, birthdate, team_id (FK))
- `team` (**team_id**, name, stadium, capacity, fund_year, city)
- `match` (**home_team_id** (FK), **away_team_id** (FK), date, home_goals, away_goals, observations)
- `goal` (**home_team_id** (FK), **away_team_id** (FK), minute, description, player_id (FK))

The table lists each attribute contained within these tables, providing its name, description, and the constraints that apply to it. Primary and foreign key constraints are not explicitly specified, as they can be easily deduced from the figure shown above.

Create these tables, keeping in mind that the data to be stored in them is provided on the following page. Use this data as a guide for determining appropriate data types and lengths.

Furthermore, ensure that if a player is deleted from the `Players` table, all goals scored by that player are also removed from the `Goals` table. Additionally, if a player's identifier is modified in the `Players` table, that same identifier must be updated in all corresponding rows within the `Goals` table for the goals scored by that player.

| Table | Attribute | Description | Restrictions |
| :--- | :--- | :--- | :--- |
| `player` | `player_id` | Player identification number | Auto-numbered |
| `player` | `name` | Name by which the player is known | Mandatory<br>Unique |
| `player` | `birthdate` | Player's date of birth | Mandatory |
| `player` | `team_id` | Player's team identification number | Mandatory |
| `team` | `team_id` | Team identification number | Auto-numbered |
| `team` | `name` | Team name | Mandatory<br>Unique |
| `team` | `stadium` | Name of the stadium where the team plays | Mandatory |
| `team` | `capacity` | Stadium capacity (number of spectators) | Default 2000<br>Greater than 100 |
| `team` | `fund_year` | Year the team was founded | Between 1850 and 2050 |
| `team` | `city` | Team's city | Mandatory |
| `match` | `home_team_id` | Home team identification number | |
| `match` | `away_team_id` | Away team identification number | |
| `match` | `date` | Date the match takes place | Mandatory |
| `match` | `home_goals` | Number of goals scored by the home team | Mandatory<br>Default 0<br>Non-negative |
| `match` | `away_goals` | Number of goals scored by the away team | Mandatory<br>Default 0<br>Non-negative |
| `match` | `observations` | Notes regarding the match | |
| `goal` | `home_team_id` | Home team identification number | |
| `goal` | `away_team_id` | Away team identification number | |
| `goal` | `minute` | Minute in which the goal was scored | Between 0 and 130 |
| `goal` | `description` | Description of the goal | |
| `goal` | `player_id` | Identification number of the player who scored the goal | Mandatory |

### Sample Data

#### Equipos

| ID_EQU | NOMBRE | ESTADIO | AFORO | ANO_FUNDACION | CIUDAD |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Retortillo | Los pinares | 1200 | 1960 | Retortillo |
| 2 | Villa F.C. | San Isidro | 3500 | 1970 | Villa |
| 3 | Athletic Formeñosa | La Huerta | 350 | 1963 | Formeñosa |
| 4 | Valdeajos | Municipal de valdeajos | 2100 | 1962 | Valdeajos |

#### Jugadores

| ID_JUGADOR | NOMBRE | FECHA_NAC | ID_EQUIPO |
| :--- | :--- | :--- | :--- |
| 1 | Alberto | 12/03/1985 | 1 |
| 2 | Diego | 13/04/1990 | 1 |
| 3 | José | 02/02/1991 | 1 |
| 4 | Díez Crespo | 01/05/1987 | 1 |
| 5 | Avellaneda | 25/02/1990 | 1 |
| 6 | Julianillo | 30/05/1996 | 1 |
| 7 | Redondela | 18/11/1993 | 1 |
| 8 | Casero | 03/12/1994 | 1 |
| 9 | Quirós | 17/11/1995 | 1 |
| 10 | Fonseca | 18/03/1991 | 1 |
| 11 | Lucín | 12/07/1993 | 1 |
| 12 | Pacheco | 12/11/1995 | 2 |
| 13 | Pablillo | 02/01/1998 | 2 |
| 14 | Sandrelli | 08/07/1999 | 2 |
| 15 | Caramiñán | 12/03/1995 | 2 |
| 16 | Sondíez | 31/01/2000 | 2 |
| 17 | Carrasco | 19/09/1996 | 2 |
| 18 | Rodríguez | 07/06/1995 | 2 |
| 19 | Mercena | 28/11/1996 | 2 |
| 20 | Frasco | 12/07/1997 | 2 |
| 21 | Carmona | 31/05/2000 | 2 |
| 22 | Velazquez | 02/12/1993 | 2 |

#### Partidos

| ID_EQUIPO_CASA | ID_EQUIPO_FUERA | FECHA | GOLES_CASA | GOLES_FUERA | OBSERVACIONES |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | 2 | 10/05/2018 | 1 | 2 | Se aplazó al día siguiente |
| 1 | 3 | 17/05/2018 | 2 | 0 | |
| 2 | 4 | 17/05/2018 | 4 | 2 | |
| 3 | 2 | 25/05/2018 | 0 | 2 | |
| 3 | 4 | 10/05/2018 | 0 | 0 | |
| 4 | 1 | 25/05/2018 | 2 | 2 | |

#### Goles

| ID_EQUIPO_CASA | ID_EQUIPO_FUERA | MINUTO | DESCRIPCION | ID_JUGADOR |
| :--- | :--- | :--- | :--- | :--- |
| 1 | 2 | 9 | Golazo de cabeza | 1 |
| 1 | 2 | 60 | Carambola | 16 |
| 1 | 2 | 87 | Zurdazo impresionantes | 12 |
| 1 | 3 | 28 | De penalti | 1 |
| 1 | 3 | 57 | De falta | 1 |
| 2 | 4 | 17 | Gran combinación | 12 |
| 2 | 4 | 21 | De falta | 12 |
| 2 | 4 | 75 | Desde el medio campo | 34 |
| 2 | 4 | 78 | Centro chut | 35 |
| 2 | 4 | 82 | De penalti | 14 |
| 2 | 4 | 89 | De penalti | 12 |
| 4 | 1 | 67 | En propia puerta | 34 |
| 4 | 1 | 68 | Regate impresionante y marca | 36 |
| 3 | 2 | 27 | De falta | 12 |
| 4 | 1 | 83 | Cabezazo desde el borde del area pequeña | 1 |
| 4 | 1 | 88 | De penalti | 1 |
| 3 | 2 | 78 | De cabeza | 16 |
