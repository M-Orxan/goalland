WITH branch AS (
INSERT INTO branches (name, address, description)
VALUES ('Bakı filialı',
    'Bakı, Səbail rayonu, Neftçilər prospekti',
    'Mərkəzdə yerləşən əsas filial. Süni örtüklü 3 meydança, soyunma otaqları və avtomobil dayanacağı var.')
    RETURNING id
    )
INSERT INTO football_fields (branch_id, field_number, name)
SELECT branch.id, f.field_number, f.name
FROM branch,
     (VALUES (1, '1 nömrəli meydança'),
             (2, '2 nömrəli meydança'),
             (3, '3 nömrəli meydança')) AS f (field_number, name);

WITH branch AS (
INSERT INTO branches (name, address, description)
VALUES ('Gənclik filialı',
    'Bakı, Nərimanov rayonu, Atatürk prospekti',
    'Gənclik metrosunun yaxınlığında kiçik filial. Bir açıq meydança var.')
    RETURNING id
    )
INSERT INTO football_fields (branch_id, field_number, name)
SELECT branch.id, f.field_number, f.name
FROM branch,
     (VALUES (1, '1 nömrəli meydança')) AS f (field_number, name);

WITH branch AS (
INSERT INTO branches (name, address, description)
VALUES ('Nərimanov filialı',
    'Bakı, Nərimanov rayonu, Təbriz küçəsi',
    'Bir açıq və bir qapalı meydançası olan filial. Axşam saatlarında işıqlandırma var.')
    RETURNING id
    )
INSERT INTO football_fields (branch_id, field_number, name)
SELECT branch.id, f.field_number, f.name
FROM branch,
     (VALUES (1, '1 nömrəli meydança'),
             (2, '2 nömrəli meydança')) AS f (field_number, name);