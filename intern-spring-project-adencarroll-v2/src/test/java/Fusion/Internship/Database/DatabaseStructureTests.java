package Fusion.Internship.Database;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.persistence.*;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import Fusion.Internship.Entities.User; 
import Fusion.Internship.Entities.Orders;
import Fusion.Internship.Entities.UserMetaData;
import Fusion.Internship.Entities.CartItem;
import Fusion.Internship.Entities.OrderStatus;
import Fusion.Internship.Entities.Product;
import Fusion.Internship.Entities.ProductCategory;
import Fusion.Internship.Entities.ProductImage;

import static org.junit.jupiter.api.Assertions.*; 

/**
 * Unit test class to verify the structure and relationships of JPA entities in the
 * Fusion.Internship.Entities package. Ensures that fields, annotations, and mappings
 * conform to the expected design as defined in the entity classes.
 *
 * <p>
 *     <strong>
 *         THIS WILL NOT BE MADE BY THE INTERN BUT INSTEAD SOMETHING TO UTILIZE TO CHECK THEIR WORK
 *     </strong>
 * </p>
 */
class DatabaseStructureTests {

    /**
     * Tests the structure of the {@link User} entity, ensuring fields and relationships
     * match the specified design.
     */
    @Test
    void testUserStructure() {
        // Verify class annotations
        assertTrue(User.class.isAnnotationPresent(Entity.class), "User must be annotated with @Entity");
        assertFalse(User.class.isAnnotationPresent(Table.class), "User should not override table name");

        // Check fields
        Field idField = assertFieldExists(User.class, "id", Long.class);
        assert idField != null;
        assertTrue(idField.isAnnotationPresent(Id.class), "id must be annotated with @Id");
        assertTrue(idField.isAnnotationPresent(GeneratedValue.class), "id must have @GeneratedValue");
        assertEquals(GenerationType.IDENTITY, idField.getAnnotation(GeneratedValue.class).strategy(),
                "id should use IDENTITY strategy");

        Field userInfoField = assertFieldExists(User.class, "userInfo", UserMetaData.class);
        assert userInfoField != null;
        assertTrue(userInfoField.isAnnotationPresent(OneToOne.class), "userInfo must be @OneToOne");
        OneToOne oneToOne = userInfoField.getAnnotation(OneToOne.class);
        assertArrayEquals(new CascadeType[]{CascadeType.ALL}, oneToOne.cascade(),
                "userInfo should cascade ALL operations");
        assertTrue(oneToOne.orphanRemoval(), "userInfo should have orphanRemoval=true");

        Field ordersField = assertFieldExists(User.class, "orders", List.class);
        assert ordersField != null;
        assertTrue(ordersField.isAnnotationPresent(OneToMany.class), "orders must be @OneToMany");
        assertTrue(ordersField.isAnnotationPresent(JoinColumn.class), "orders must have @JoinColumn");
        OneToMany oneToMany = ordersField.getAnnotation(OneToMany.class);
        assertEquals(FetchType.EAGER, oneToMany.fetch(), "orders should be eagerly fetched");
    }

    /**
     * Tests the structure of the {@link UserMetaData} entity, ensuring fields and annotations
     * match the specified design.
     */
    @Test
    void testUserMetaDataStructure() {
        assertTrue(UserMetaData.class.isAnnotationPresent(Entity.class), "UserMetaData must be @Entity");

        Field idField = assertFieldExists(UserMetaData.class, "id", Long.class);
        assert idField != null;
        assertTrue(idField.isAnnotationPresent(Id.class), "id must be @Id");
        assertTrue(idField.isAnnotationPresent(GeneratedValue.class), "id must have @GeneratedValue");
        assertEquals(GenerationType.IDENTITY, idField.getAnnotation(GeneratedValue.class).strategy(),
                "id should use IDENTITY strategy");

        assertFieldExists(UserMetaData.class, "name", String.class);
        assertFieldExists(UserMetaData.class, "email", String.class);

        Field passwordField = assertFieldExists(UserMetaData.class, "password", String.class);
        assert passwordField != null;
        assertTrue(passwordField.isAnnotationPresent(JsonIgnore.class), "password must be @JsonIgnore");

        assertFieldExists(UserMetaData.class, "age", Integer.class);
        assertFieldExists(UserMetaData.class, "sex", String.class);
        assertFieldExists(UserMetaData.class, "race", String.class);
        assertFieldExists(UserMetaData.class, "lastLogin", Timestamp.class);
        assertFieldExists(UserMetaData.class, "googleId", String.class);

        Field oauth2Field = assertFieldExists(UserMetaData.class, "isOauth2UserOnly", Boolean.class);
        assert oauth2Field != null;
        assertTrue(oauth2Field.isAnnotationPresent(Column.class), "isOauth2UserOnly must have @Column");
        assertEquals("BOOLEAN DEFAULT FALSE", oauth2Field.getAnnotation(Column.class).columnDefinition(),
                "isOauth2UserOnly should have BOOLEAN DEFAULT FALSE");
    }

    /**
     * Tests the structure of the {@link Order} entity, ensuring fields and relationships
     * match the specified design.
     */
    @Test
    void testOrderStructure() {
        assertTrue(Orders.class.isAnnotationPresent(Entity.class), "Orders must be @Entity");

        Field orderNumberField = assertFieldExists(Orders.class, "orderNumber", UUID.class);
        assert orderNumberField != null;
        assertTrue(orderNumberField.isAnnotationPresent(Id.class), "orderNumber must be @Id");
        assertTrue(orderNumberField.isAnnotationPresent(GeneratedValue.class), "orderNumber must have @GeneratedValue");
        assertEquals(GenerationType.UUID, orderNumberField.getAnnotation(GeneratedValue.class).strategy(),
                "orderNumber should use UUID strategy");

        Field orderDateField = assertFieldExists(Orders.class, "orderDate", Date.class);
        assert orderDateField != null;
        assertTrue(orderDateField.isAnnotationPresent(JsonFormat.class), "orderDate must have @JsonFormat");
        assertEquals("yyyy-MM-dd", orderDateField.getAnnotation(JsonFormat.class).pattern(),
                "orderDate pattern must be yyyy-MM-dd");

        assertFieldExists(Orders.class, "orderTotal", BigDecimal.class);

        Field orderStatusField = assertFieldExists(Orders.class, "orderStatus", OrderStatus.class);
        assert orderStatusField != null;
        assertTrue(orderStatusField.isAnnotationPresent(Enumerated.class), "orderStatus must be @Enumerated");
        assertEquals(EnumType.STRING, orderStatusField.getAnnotation(Enumerated.class).value(),
                "orderStatus must use STRING enum type");

        Field cartField = assertFieldExists(Orders.class, "cart", List.class);
        assert cartField != null;
        assertTrue(cartField.isAnnotationPresent(OneToMany.class), "cart must be @OneToMany");
        assertTrue(cartField.isAnnotationPresent(JoinColumn.class), "cart must have @JoinColumn");
        assertEquals(FetchType.EAGER, cartField.getAnnotation(OneToMany.class).fetch(),
                "cart should be eagerly fetched");
    }

    /**
     * Tests the structure of the {@link Product} entity, ensuring fields and relationships
     * match the specified design.
     */
    @Test
    void testProductStructure() {
        assertTrue(Product.class.isAnnotationPresent(Entity.class), "Product must be @Entity");

        Field idField = assertFieldExists(Product.class, "id", Long.class);
        assert idField != null;
        assertTrue(idField.isAnnotationPresent(Id.class), "id must be @Id");
        assertTrue(idField.isAnnotationPresent(GeneratedValue.class), "id must have @GeneratedValue");
        assertEquals(GenerationType.IDENTITY, idField.getAnnotation(GeneratedValue.class).strategy(),
                "id should use IDENTITY strategy");

        assertFieldExists(Product.class, "name", String.class);

        Field categoryField = assertFieldExists(Product.class, "category", ProductCategory.class);
        assert categoryField != null;
        assertTrue(categoryField.isAnnotationPresent(Enumerated.class), "category must be @Enumerated");
        assertEquals(EnumType.STRING, categoryField.getAnnotation(Enumerated.class).value(),
                "category must use STRING enum type");

        assertFieldExists(Product.class, "description", String.class);
        assertFieldExists(Product.class, "price", BigDecimal.class);

        Field imagesField = assertFieldExists(Product.class, "images", List.class);
        assert imagesField != null;
        assertTrue(imagesField.isAnnotationPresent(OneToMany.class), "images must be @OneToMany");
        assertTrue(imagesField.isAnnotationPresent(JoinColumn.class), "images must have @JoinColumn");
        assertEquals(FetchType.EAGER, imagesField.getAnnotation(OneToMany.class).fetch(),
                "images should be eagerly fetched");
    }

    /**
     * Tests the structure of the {@link ProductImage} entity, ensuring fields and annotations
     * match the specified design.
     */
    @Test
    void testProductImageStructure() {
        assertTrue(ProductImage.class.isAnnotationPresent(Entity.class), "ProductImage must be @Entity");

        Field idField = assertFieldExists(ProductImage.class, "id", UUID.class);
        assert idField != null;
        assertTrue(idField.isAnnotationPresent(Id.class), "id must be @Id");
        assertTrue(idField.isAnnotationPresent(GeneratedValue.class), "id must have @GeneratedValue");
        assertEquals(GenerationType.UUID, idField.getAnnotation(GeneratedValue.class).strategy(),
                "id should use UUID strategy");

        Field imageDataField = assertFieldExists(ProductImage.class, "imageData", byte[].class);
        assert imageDataField != null;
        assertTrue(imageDataField.isAnnotationPresent(Lob.class), "imageData must be @Lob");
    }

    /**
     * Tests the structure of the {@link CartItem} entity, ensuring fields and relationships
     * match the specified design.
     */
    @Test
    void testCartItemStructure() {
        assertTrue(CartItem.class.isAnnotationPresent(Entity.class), "CartItem must be @Entity");

        Field idField = assertFieldExists(CartItem.class, "id", Long.class);
        assert idField != null;
        assertTrue(idField.isAnnotationPresent(Id.class), "id must be @Id");
        assertTrue(idField.isAnnotationPresent(GeneratedValue.class), "id must have @GeneratedValue");
        assertEquals(GenerationType.IDENTITY, idField.getAnnotation(GeneratedValue.class).strategy(),
                "id should use IDENTITY strategy");

        Field productField = assertFieldExists(CartItem.class, "product", Product.class);
        assert productField != null;
        assertTrue(productField.isAnnotationPresent(ManyToOne.class), "product must be @ManyToOne");
        assertTrue(productField.isAnnotationPresent(JoinColumn.class), "product must have @JoinColumn");

        assertFieldExists(CartItem.class, "quantity", Long.class);
    }

    /**
     * Helper method to assert that a field exists in a class with the expected type.
     *
     * @param clazz the class to inspect
     * @param fieldName the name of the field to find
     * @param expectedType the expected type of the field
     * @return the found Field object for further inspection
     */
    private Field assertFieldExists(Class<?> clazz, String fieldName, Class<?> expectedType) {
        try {
            Field field = clazz.getDeclaredField(fieldName);
            assertEquals(expectedType, field.getType(), fieldName + " must be of type " + expectedType.getSimpleName());
            return field;
        } catch (NoSuchFieldException e) {
            fail("Field " + fieldName + " not found in " + clazz.getSimpleName());
        }
        return null;
    }

    /**
     * Tests that the JSON serialization of a User object and its related entities
     * matches the exact structure of the provided JSON sample.
     */
    @Test
    void testUserJsonStructureMatchesSample() throws Exception {
        // Create test data matching the sample JSON
        UserMetaData userMetaData = new UserMetaData();
        userMetaData.setId(1L);
        userMetaData.setName("John Doe");
        userMetaData.setEmail("doej@gmail.com");
        userMetaData.setPassword("SemiSecurePass");
        userMetaData.setAge(34);
        userMetaData.setSex("Male");
        userMetaData.setRace("White");
        userMetaData.setLastLogin(null);
        userMetaData.setGoogleId("1122334455");
        userMetaData.setIsOauth2UserOnly(false);

        Product product = new Product();
        product.setId(3L);
        product.setName("Fusion Phone Case");
        product.setDescription("Extra Durable Case");
        product.setPrice(new BigDecimal("79.99"));
        product.setCategory(ProductCategory.ACCESSORIES);
        UUID imageId = UUID.randomUUID();
        byte[] imageData = new byte[0];
        ProductImage productImage = new ProductImage();
        productImage.setId(imageId);
        productImage.setImageData(imageData);
        product.setImages(List.of(productImage));

        CartItem cartItem = new CartItem();
        cartItem.setId(6L);
        cartItem.setProduct(product);
        cartItem.setQuantity(4L);

        Orders order = new Orders();
        order.setOrderNumber(UUID.fromString("142ea2be-e631-462f-aae1-9a3b80900c41"));
        order.setOrderDate(Date.valueOf("2025-02-11"));
        order.setOrderTotal(new BigDecimal("319.96"));
        order.setOrderStatus(OrderStatus.Submitted);
        order.setCart(Collections.singletonList(cartItem));

        User user = new User();
        user.setId(1L);
        user.setUserInfo(userMetaData);
        user.setOrders(Collections.singletonList(order));

        // Configure ObjectMapper to match the expected JSON format
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        // Serialize to JSON
        String actualJson = mapper.writeValueAsString(user);

        // Expected JSON from the sample
        String expectedJson = "{" +
                "\"id\":1," +
                "\"userInfo\":{" +
                "\"id\":1," +
                "\"name\":\"John Doe\"," +
                "\"email\":\"doej@gmail.com\"," +
                "\"age\":34," +
                "\"sex\":\"Male\"," +
                "\"race\":\"White\"," +
                "\"lastLogin\":null," +
                "\"googleId\":\"1122334455\"," +
                "\"isOauth2UserOnly\":false" +
                "}," +
                "\"orders\":[{" +
                "\"orderNumber\":\"142ea2be-e631-462f-aae1-9a3b80900c41\"," +
                "\"orderDate\":\"2025-02-11\"," +
                "\"orderTotal\":319.96," +
                "\"orderStatus\":\"Submitted\"," +
                "\"cart\":[{" +
                "\"id\":6," +
                "\"product\":{" +
                "\"id\":3," +
                "\"name\":\"Fusion Phone Case\"," +
                "\"category\":\"ACCESSORIES\"," +
                "\"description\":\"Extra Durable Case\"," +
                "\"price\":79.99," +
                "\"images\":[{" +
                "\"id\":\"" + imageId + "\"," +
                "\"imageData\":\"\"" +
                "}]" +
                "}," +
                "\"quantity\":4" +
                "}]" +
                "}]" +
                "}";

        // Compare the JSON strings
        assertEquals(
                mapper.readTree(expectedJson),
                mapper.readTree(actualJson),
                "JSON structure must match the provided sample exactly"
        );
    }
}
