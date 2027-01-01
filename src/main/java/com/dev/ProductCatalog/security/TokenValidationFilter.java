package com.dev.ProductCatalog.security;

import com.dev.ProductCatalog.dto.AuthUserDto;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TokenValidationFilter extends OncePerRequestFilter {

    private final String authServiceUrl;

    private final RestClient restClient;
    public TokenValidationFilter(@Value("${auth.service.url}") String authServiceUrl, RestClient.Builder builder) {
        this.authServiceUrl = authServiceUrl;
        this.restClient = builder.baseUrl(authServiceUrl).build();
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        if(request.getMethod().equals("GET")) {
               filterChain.doFilter(request, response);
               return;
        }
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            return;
        }

        AuthUserDto authUser = null;
        try{

             authUser = restClient.get().uri("/api/auth/validate")
                    .header("Authorization", header)
                    .retrieve()
                    .toEntity(AuthUserDto.class)
                    .getBody();
        }
        catch(HttpClientErrorException.Unauthorized e){
              response.setStatus(HttpStatus.UNAUTHORIZED.value());
              System.out.println("Exception in HTTPClient: " + e.getMessage());
              return;
        }
        catch(RestClientException e){
               response.setStatus(HttpStatus.SERVICE_UNAVAILABLE.value());
               System.out.println("Exception in RestClient: " + e.getMessage());
               return;
        }
        catch(Exception e){
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            System.out.println("Exception in TokenValidationFilter: " + e.getMessage());
            return;
        }

        if(request.getMethod().equals("DELETE") && (authUser == null || !"ADMIN".equals(authUser.getRole()))){
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return;
        }
        filterChain.doFilter(request, response);
    }
}
