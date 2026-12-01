-- 1. Insert Provinces (using a unique constraint/index on name to prevent duplicates)
INSERT INTO provinces (name)
VALUES ('Eastern Cape'),
       ('Free State'),
       ('Gauteng'),
       ('KwaZulu-Natal'),
       ('Limpopo'),
       ('Northern Cape'),
       ('North West'),
       ('Western Cape'),
       ('Mpumalanga');

-- 2. Insert Cities (linking them dynamically to their respective province IDs)
INSERT INTO cities (name, province_id)
VALUES('Bhisho', (SELECT id FROM provinces WHERE name = 'Eastern Cape')),
      ('Gqeberha', (SELECT id FROM provinces WHERE name = 'Eastern Cape')),
      ('East London', (SELECT id FROM provinces WHERE name = 'Eastern Cape')),
      ('Bloemfontein', (SELECT id FROM provinces WHERE name = 'Free State')),
      ('Johannesburg', (SELECT id FROM provinces WHERE name = 'Gauteng')),
      ('Pietermaritzburg', (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal')),
      ('Polokwane', (SELECT id FROM provinces WHERE name = 'Limpopo')),
      ('Mbombela', (SELECT id FROM provinces WHERE name = 'Mpumalanga')),
      ('Kimberley', (SELECT id FROM provinces WHERE name = 'Northern Cape')),
      ('Mahikeng', (SELECT id FROM provinces WHERE name = 'North West')),
      ('Cape Town', (SELECT id FROM provinces WHERE name = 'Western Cape')),
      ('Stellenbosch', (SELECT id FROM provinces WHERE name = 'Western Cape')),
      ('George', (SELECT id FROM provinces WHERE name = 'Western Cape')),
      ('Paarl', (SELECT id FROM provinces WHERE name = 'Western Cape')),
      ('Durban', (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'));

-- 3. Insert Branches (linking dynamically to province and city IDs)
INSERT INTO branches (
    name,
    physical_address_line1,
    physical_address_line2,
    physical_suburb,
    physical_province_id,
    physical_city_id,
    physical_postal_code,
    email,
    fax_no,
    land_line
)
VALUES
    -- Durban Central & CBD (KwaZulu-Natal / Durban)
    (
        'The Workshop 72',
        'Shop 78, The Workshop Shopping Centre',
        'Samora Machel St',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),
    (
        'West 448',
        '448 West St',
        '',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),
    (
        'Smith 407',
        'Shop 5, Salmon Grove Chambers',
        'Beach Grove',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),
    (
        'Aliwal',
        'Shop 2, Boland Bank House',
        'Samora Machel St',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),
    (
        'Salisbury House',
        'Shop 27, Salisbury House',
        '328 Anton Lembede St',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),
    (
        'The Wheel Centre',
        'Shop 18A, The Wheel Shopping Centre',
        'Anton Lembede St',
        'Durban Central',
        (SELECT id FROM provinces WHERE name = 'KwaZulu-Natal'),
        (SELECT id FROM cities WHERE name = 'Durban'),
        '4001',
        '',
        '',
        ''
    ),

    -- Cape Town (Western Cape / Cape Town)
    (
        'Woodstock',
        '172 Victoria Rd',
        '',
        'Woodstock',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '7915',
        '',
        '',
        ''
    ),
    (
        'Cape Town Riebeeck',
        'Riebeek St',
        '',
        'Cape Town City Centre',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8000',
        '',
        '',
        ''
    ),
    (
        'Cape Town Constitution House',
        'Constitution House, 116 Adderley St',
        '',
        'Cape Town City Centre',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8001',
        '',
        '',
        ''
    ),
    (
        'Cape Town Grand Central',
        'Shop 20, Grand Central',
        'Adderley St',
        'Foreshore',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8001',
        '',
        '',
        ''
    ),
    (
        'Cape Town Golden Acre',
        'Shop S41, Golden Acre Shopping Centre',
        'Strand St',
        'Foreshore',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8001',
        '',
        '',
        ''
    ),
    (
        'Cape Town Gardens Centre',
        'Shop 39A, Gardens Shopping Centre',
        'Mill St',
        'Gardens',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8001',
        '',
        '',
        ''
    ),
    (
        'V&A Waterfront',
        'Victoria Wharf Shopping Centre',
        'Dock Rd',
        'V&A Waterfront',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8001',
        '',
        '',
        ''
    ),
    (
        'Capitec Business Centre Cape Town',
        'Ground Floor, Roggebaai Place',
        'Jetty St',
        'Cape Town City Centre',
        (SELECT id FROM provinces WHERE name = 'Western Cape'),
        (SELECT id FROM cities WHERE name = 'Cape Town'),
        '8000',
        '',
        '',
        ''
    );