package com.andres.curso.springboot.app.interceptor.springboot_interceptor.interceptors;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component("timeInterceptor")
public class LoadTimeInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoadTimeInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        
        logger.info("LoadingTimeInterceptor: preHandle() entrando ........" .concat(((HandlerMethod)handler).getMethod().getName()));

        Long start = System.currentTimeMillis();
        request.setAttribute("start", start); //guardamos el valor en el objeto request

        Random random = new Random();
        int delay = random.nextInt(500); //creamos un numero random de 0 a 500

        Thread.sleep(delay); //pàramos el procesador el tiempo random        
        
        Map<String, String> json = new HashMap<>();
        json.put("error","no tiene acceso a este recurso");
        json.put("date", new Date().toString());

        ObjectMapper mapper = new ObjectMapper();
        String jsonString = mapper.writeValueAsString(json);

        //En la respuesta vamos a introducir un valor personalizado que se enviará
        //cuando devolvamos false
        response.setContentType("application/json");
        response.setStatus(401);
        response.getWriter().write(jsonString);

        return false;
        //return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            ModelAndView modelAndView) throws Exception {
                HandlerMethod controller = ((HandlerMethod)handler);

                Long end = System.currentTimeMillis();
                Long start = (Long) request.getAttribute("start");

                Long result = end - start;
                logger.info("Tiempo transcurrido = ".concat(result.toString()));
                logger.info("LoadingTimeInterceptor: postHandle() saliendo ........" + controller.getMethod().getName());
    }
}
