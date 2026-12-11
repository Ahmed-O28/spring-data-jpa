package spring.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.authentication.configurers.userdetails.DaoAuthenticationConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
//don't go with the default go with the flow (security) which I mentioned here
public class SecurityConfig {

//    @Autowired
//    public UserDetailsService userDetailsService;

    //Spring boot automatically creates a default user using the credentials in the app.properties
    HttpSecurity http;
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
    {

        //http is the object provided by the spring (we disable the csrf token,authorise the requests and authenticated and managing sessions)
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(request->request
                        .requestMatchers("/api/login","/api/register")
                        .permitAll()
                        .anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(session->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter,UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }


    //defining our own set of authenticated users (don't go for the user credentials in the app.properties)
    //it returns our hardcoded users to the provider(dao)
//    @Bean
//    public UserDetailsService userDetailsService(){
//        //InmemoryUserDetailsManager which implements UserDetailsService
//        UserDetails user1 = User
//                .withDefaultPasswordEncoder()
//                .username("kiran")
//                .password("kiran123")
//                .roles("USER")
//                .build();
//        UserDetails user2 = User
//                .withDefaultPasswordEncoder()
//                .username("harsh")
//                .password("harsh123")
//                .roles("ADMIN")
//                .build();
//
//        //stores in the memory (these users are authenticated users with the respective password)
//        return new InMemoryUserDetailsManager(user1,user2);
//    }

    //- InMemoryUserDetailsManager → implements UserDetailsService(stored the user infos in the memory)
    //- MyUserDetailsService → implements UserDetailsService(our own implementation with our configuration).


    //to check whether the username and password are correct(without any inmemory users we manually implement the userdetailservice which fetches the datas from database)
    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService){
        //userDetailService contains the user details (username and password)
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        //Dao verifes and do the authentication
        //NoOp without any encoding compare the plain text
        //provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        //if we  need a particular password encoder(incase of we used a hashing algo like bcrypt just set them)
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
    {
        return config.getAuthenticationManager();

    }

}

//the exact flow
//client/browser
//spring security filter chain then
//dispatcher servlet (selects which servlet to be loaded)
//our controller