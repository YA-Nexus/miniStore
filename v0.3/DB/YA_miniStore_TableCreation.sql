-- Sequence for the ID's
CREATE SEQUENCE seq_articles START WITH 4 INCREMENT BY 1;

CREATE TABLE YA_Status (
    Status_ID INT PRIMARY KEY,
    Status_Name VARCHAR(10) NOT NULL
);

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

COMMIT;