package com.example.it213ss11.bai3;

import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.SpanContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class TraceMdcFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        Span currentSpan = Span.current();
        SpanContext spanContext = currentSpan.getSpanContext();

        String traceId = spanContext.getTraceId();

        try {
            if (spanContext.isValid()) {
                MDC.put("trace_id", traceId);
            } else {
                MDC.put("trace_id", "NO_TRACE");
            }

            // Log tại Filter
            org.slf4j.LoggerFactory
                    .getLogger(TraceMdcFilter.class)
                    .info("Filter - Request received: {} {}",
                            request.getMethod(),
                            request.getRequestURI());

            filterChain.doFilter(request, response);

        } finally {
            // Bắt buộc phải clear MDC sau khi request kết thúc
            MDC.clear();
        }
    }
}