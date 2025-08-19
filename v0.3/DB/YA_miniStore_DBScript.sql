-- Sequence for the ID's
CREATE SEQUENCE seq_articles START WITH 4 INCREMENT BY 1;

CREATE TABLE YA_Status (
    Status_ID INT PRIMARY KEY,
    Status_Name VARCHAR(10) NOT NULL
);

-- Insert Status-Data
INSERT INTO YA_Status (Status_ID, Status_Name) VALUES (1, 'verf�gbar');
INSERT INTO YA_Status (Status_ID, Status_Name) VALUES (2, 'storniert');

CREATE TABLE YA_Articles (
    Article_ID INT PRIMARY KEY,
    Name VARCHAR(50) NOT NULL,
    Description VARCHAR(255) NOT NULL,
    Amount INT NOT NULL,
    Storage_Location VARCHAR(50) NOT NULL,
    Status_ID INT NOT NULL,
    Type VARCHAR(10) NOT NULL,
    FOREIGN KEY (Status_ID) REFERENCES YA_Status(Status_ID)
);

-- Insert Article-Data
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (1, 'Kissen', 'Ein sehr weiches Kissen!', 20, 'Donaueschingen', 1, 'Hardware');
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (2, 'Laptop', 'Ein sehr guter Laptop!', 13, 'Donaueschingen', 1, 'Hardware');
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (3, 'Stuhl', 'Ein sehr bequemer Stuhl!', 0, 'Donaueschingen', 2, 'Hardware');

--Deletion

--DROP SEQUENCE seq_articles;
--DROP TABLE YA_Status;
--DROP TABLE YA_Articles;

COMMIT;