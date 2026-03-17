SELECT
    u.id AS UserID,
    umd.name AS Name,
    umd.email AS Email,
    umd.age AS Age,
    umd.race AS Race,
    umd.sex AS Sex,
    umd.last_login AS LastLogin
FROM
    User u
        LEFT JOIN
    user_meta_data umd ON u.id = umd.id