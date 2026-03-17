SELECT
    u.id AS UserID,
    ui.name AS Name,
    o.order_number AS OrderNumber,
    o.order_date AS OrderDate,
    o.order_status AS Status,
    CONCAT('$', o.order_total) AS Total,
    GROUP_CONCAT(DISTINCT CONCAT(p.name, '[', ci.quantity , ']')
                 ORDER BY ci.id SEPARATOR ', ') AS Cart
FROM
    user u
        LEFT JOIN
    user_meta_data ui ON u.id = ui.id
        INNER JOIN
    `order` o ON u.id = o.orders_id
        LEFT JOIN
    cart_item ci ON o.order_number = ci.cart_order_number
        LEFT JOIN
    product p ON ci.product_id = p.id
GROUP BY u.id, ui.name, o.order_number, ci.cart_order_number