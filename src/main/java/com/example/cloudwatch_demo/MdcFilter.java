package com.example.cloudwatch_demo;

import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.UUID;

@Component
public class MdcFilter implements Filter {

    private static final String REQUEST_ID_HEADER = "X-Request-Id";
    private static final String MDC_TRACE_ID_KEY = "traceId";

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        try {
            if (request instanceof HttpServletRequest) {
                HttpServletRequest httpServletRequest = (HttpServletRequest) request;
                String traceId = httpServletRequest.getHeader(REQUEST_ID_HEADER);
                
                if (traceId == null || traceId.trim().isEmpty()) {
                    traceId = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
                }
                
                MDC.put(MDC_TRACE_ID_KEY, traceId);
            }
            
            chain.doFilter(request, response);
            
        } finally {
            MDC.clear(); // Always clear MDC to prevent memory leaks and incorrect states in thread pools
        }
    }
}
