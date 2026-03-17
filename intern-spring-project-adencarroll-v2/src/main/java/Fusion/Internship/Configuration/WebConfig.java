package Fusion.Internship.Configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuration class for customizing Spring Web MVC behavior, specifically for handling HTTP
 * requests. This class implements {@link WebMvcConfigurer} to define view controllers that
 * delegate non-API requests to the React front-end while allowing Spring Boot to handle API
 * requests.
 *
 * <p>The {@link Configuration} annotation marks this class as a Spring configuration bean,
 * enabling it to provide custom configuration for the Spring application context. By implementing
 * {@link WebMvcConfigurer}, this class overrides methods to customize Spring MVC settings, such
 * as routing HTTP requests to appropriate view handlers.</p>
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /** 
     * Configures additional view controllers to route non-API HTTP requests to the React front-end.
     *
     * <p>This method overrides {@link WebMvcConfigurer#addViewControllers(ViewControllerRegistry)}
     * to register custom view controllers in the {@link ViewControllerRegistry}. It sets up routing
     * rules to forward specific URL patterns to the React front-end's {@code index.html}, allowing
     * the client-side application to handle navigation while Spring Boot manages API endpoints.
     * The configuration includes forwarding the root path, single-level paths (e.g., "/shop"),
     * two-level paths (e.g., "/shop/cart"), and a signout path to the root, ensuring seamless
     * integration between the front-end and back-end.</p>
     *
     * @param registry the {@link ViewControllerRegistry} object used to register view controllers in Spring MVC
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        /*
            DO NOT CHANGE
         */
        // Root path
        registry.addViewController("/").setViewName("forward:/index.html");
        // Catch-all for non-API paths (ex. /shop, /account, /shop/cart)
        registry.addViewController("/{path:[^\\.]*}").setViewName("forward:/index.html");
        registry.addViewController("/{path:[^\\.]+}/{subpath:[^\\.]+}").setViewName("forward:/index.html");
        // Handle sign out
        registry.addViewController("/signout").setViewName("forward:/");
    }
}