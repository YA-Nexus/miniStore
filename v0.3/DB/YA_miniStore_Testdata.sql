-- Insert Status-Data
INSERT INTO YA_Status (Status_ID, Status_Name) VALUES (1, 'verf�gbar');
INSERT INTO YA_Status (Status_ID, Status_Name) VALUES (2, 'storniert');

-- Insert Article-Data
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (1, 'Kissen', 'Ein sehr weiches Kissen!', 20, 'Donaueschingen', 1, 'Hardware');
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (2, 'Laptop', 'Ein sehr guter Laptop!', 13, 'Donaueschingen', 1, 'Hardware');
INSERT INTO YA_Articles (Article_ID, Name, Description, Amount, Storage_Location, Status_ID, Type) VALUES (3, 'Stuhl', 'Ein sehr bequemer Stuhl!', 0, 'Donaueschingen', 2, 'Hardware');

COMMIT;