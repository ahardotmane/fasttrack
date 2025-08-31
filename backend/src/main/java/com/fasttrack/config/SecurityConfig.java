package com.fasttrack.config;

import com.fasttrack.config.security.JWTAuthenticationFilter;
import com.fasttrack.config.security.JWTAuthorizationFilter;
import com.fasttrack.config.security.SecurityParameters;
import com.fasttrack.repositories.UserRepository;
import com.fasttrack.services.LoggedUserService;
import com.fasttrack.services.imp.LoggedUserServiceImp;
import com.fasttrack.utils.services.LocaleService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final UserRepository userRepository;
    private final LoggedUserService loggedUserService;
    private final SecurityParameters securityParameters;
    private final LocaleService localeService;
    private final AuthenticationManagerBuilder authManagerBuilder;
    private final AccessDeniedHandler accessDeniedHandler;
    private final AuthenticationEntryPoint authenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        CorsConfigurationSource corsConfigurationSource = request -> {
            CorsConfiguration corsConfig = new CorsConfiguration();
            corsConfig.setAllowCredentials(true);
            corsConfig.addAllowedOriginPattern("*");
            corsConfig.addAllowedHeader("*");
            corsConfig.addAllowedMethod("*");
            return corsConfig;
        };

        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                .headers(headers -> headers
                        .addHeaderWriter(new StaticHeadersWriter("Access-Control-Allow-Origin", "*"))
                        .addHeaderWriter(new StaticHeadersWriter("Access-Control-Allow-Headers",
                                "Origin, Accept, X-Requested-With, Content-Type, Access-Control-Request-Method, Access-Control-Request-Headers, Authorization, Wpp_custs, app_logo"))
                        .addHeaderWriter(new StaticHeadersWriter("Access-Control-Expose-Headers",
                                "Access-Control-Allow-Origin, Access-Control-Allow-Credentials, authorization"))
                        .addHeaderWriter(new StaticHeadersWriter("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,PATCH"))
                        .addHeaderWriter(new StaticHeadersWriter("X-Frame-Options", "ALLOW-FROM *"))
                )
                .authorizeHttpRequests(authorize -> authorize
                        /******** START REST *************/
                        .requestMatchers("/api/assets").hasAnyAuthority("MANAGE_FILES")
                        .requestMatchers(HttpMethod.GET, "/api/blogs").permitAll()
                        .requestMatchers(HttpMethod.DELETE,"/api/blogs/{id}").hasAuthority("DELETE_BLOGS")
                        .requestMatchers("/api/blogs/**").hasAuthority("MANAGE_BLOGS")
                        .requestMatchers(HttpMethod.GET, "/api/bookings/plans").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/bookings").hasAuthority("RESERVE_BOOKING")
                        .requestMatchers(HttpMethod.GET,"/api/bookings/{id}").hasAuthority("RESERVE_BOOKING")
                        .requestMatchers("/api/bookings/**").hasAuthority("MANAGE_BOOKING")
                        .requestMatchers("/api/contact").permitAll()
                        .requestMatchers("/api/marketing").hasAuthority("EMAIL_MARKETING")
                        .requestMatchers("/api/params").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/rates").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/rates/mine").hasAuthority("RESERVE_BOOKING")
                        .requestMatchers(HttpMethod.POST,"/api/rates").hasAuthority("RESERVE_BOOKING")
                        .requestMatchers("/api/rates/**").hasAuthority("MANAGE_REVIEWS")
                        .requestMatchers("/api/rights").authenticated()
                        .requestMatchers("/api/roles").hasAuthority("MANAGE_ROLES")
                        .requestMatchers("/api/settings/public").permitAll()
                        .requestMatchers("/api/settings").hasAuthority("MANAGE_SETTINGS")
                        .requestMatchers("/api/statistics").hasAuthority("VIEW_STATISTICS")
                        .requestMatchers(HttpMethod.POST,"/api/tickets").hasAuthority("OPEN_TICKET")
                        .requestMatchers("/api/tickets/all","/api/tickets/paged","/api/tickets/{id}/status").hasAuthority("MANAGE_TICKET")
                        .requestMatchers("/api/tickets/**").hasAnyAuthority("MANAGE_TICKET","OPEN_TICKET")
                        .requestMatchers("/api/users/profile","/api/users/password/update","/api/users/profile").authenticated()
                        .requestMatchers("/api/user/reset-password","/api/users/signup").permitAll()
                        .requestMatchers("/api/users").hasAuthority("MANAGE_USERS")
                        /******** END REST *************/
                        .requestMatchers("/swagger-ui/**","/v3/**").permitAll() //Swagger
                        .requestMatchers("/**").permitAll()
                )
                .exceptionHandling(configurer -> configurer
                        .accessDeniedHandler(accessDeniedHandler)
                        .authenticationEntryPoint(authenticationEntryPoint)
                )
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .sessionManagement(e->e.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.addFilter(new JWTAuthenticationFilter(authenticationManager(),loggedUserService,userRepository,localeService))
                .addFilterBefore(new JWTAuthorizationFilter(securityParameters), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager() {
        return authManagerBuilder.getOrBuild();
    }

    @Bean
    @Primary
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
