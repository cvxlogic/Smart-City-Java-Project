CREATE DATABASE smartcity
USE smartcity

CREATE TABLE tourist_places (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    location VARCHAR(50)
)

INSERT INTO tourist_places (name, location) VALUES
('Clock Tower', 'Dehradun'),
('Robber’s Cave', 'Dehradun'),
('Sahastradhara', 'Dehradun')

-- Hotels Table
CREATE TABLE hotels (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    location VARCHAR(50),
    type VARCHAR(20)   -- Budget, Luxury, 5-Star
);

INSERT INTO hotels (name, location, type) VALUES
('Hotel Pacific', 'Dehradun', 'Luxury'),
('Ginger Hotel', 'Dehradun', 'Budget'),
('Marriott', 'Dehradun', '5-Star'),
('Lemon Tree Hotel', 'Dehradun', 'Business'),
('Hotel Madhuban', 'Dehradun', 'Mid-Range');

-- Hospitals Table
CREATE TABLE hospitals (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    location VARCHAR(50),
    emergencyNo VARCHAR(10)
);

INSERT INTO hospitals (name, location, emergencyNo) VALUES
('Max Hospital', 'Dehradun', '108'),
('AIIMS Rishikesh', 'Rishikesh', '102'),
('Synergy Hospital', 'Dehradun', '106'),
('Doon Hospital', 'Dehradun', '100'),
('Himalayan Hospital', 'Jolly Grant', '101');

-- Restaurants Table
CREATE TABLE restaurants (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    location VARCHAR(50),
    foodType VARCHAR(30)
);

INSERT INTO restaurants (name, location, foodType) VALUES
('Kalsang', 'Dehradun', 'Tibetan/Chinese'),
('Black Pepper', 'Dehradun', 'North Indian'),
('McDonald''s', 'Rajpur Road', 'Fast Food'),
('Orchard', 'Dehradun', 'Multi-cuisine'),
('Dominos', 'Clock Tower', 'Pizza');

-- Transport Table
CREATE TABLE transport (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name VARCHAR(50),
    location VARCHAR(50),
    type VARCHAR(20)  -- Bus Stand, Airport, Railway
);

INSERT INTO transport (name, location, type) VALUES
('ISBT', 'Dehradun', 'Bus Stand'),
('Jolly Grant', 'Dehradun', 'Airport'),
('Dehradun Station', 'Dehradun', 'Railway'),
('Rishikesh Station', 'Rishikesh', 'Railway'),
('Haridwar Station', 'Haridwar', 'Railway');

select * from transport






