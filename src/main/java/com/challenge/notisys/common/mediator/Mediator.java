package com.challenge.notisys.common.mediator;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/***
 * En lugar de que los objetos se comuniquen directamente entre sí, todos se comunican a través de un intermediario central
 * Reduce acoplamiento.
 * Descubre todos los handlers
 * Los indexa por tipo de request
 * Ejecuta el correcto dinámicamente
 * Está bien ubicado en "common"? SI. Pero en arquitectura hexagonal pura lo ideal sería: application.shared
 * Porque el mediator pertenece a la capa de aplicación.
 * Si mañana quieres:
 * * Agregar validaciones automáticas
 * * Agregar logging
 * * Agregar métricas
 * * Agregar retry
 * * Agregar eventos
 * * lo pondría  * 👉 Dentro del Mediator.  * Ahí está el verdadero poder.
 * “Uso un patrón Mediator para desacoplar completamente los controladores de los casos de uso.
 * El mediator actúa como un dispatcher que enruta cada Request hacia su correspondiente Handler. Esto me permite centralizar cross-cutting concerns como logging, validación y transacciones.”
 */
@Component
public class Mediator {
    Map<? extends Class<?>, RequestHandler<?, ?>> requestHandlerMap;

    //Spring inyecta automáticamente todos los beans que implementan:
    public Mediator(List<RequestHandler<?, ?>> requestsHandle) {
        requestHandlerMap = requestsHandle.stream().collect(Collectors.toMap(RequestHandler::getRequestType, Function.identity()));
        ;
    }

    public <R, T extends Request<R>> R dispatch(T request) {
        //Toma cada handler y lo indexa por el tipo de Request que maneja.
        RequestHandler<T, R> handler = (RequestHandler<T, R>) requestHandlerMap.get(request.getClass());
        if (handler == null) {
            throw new RuntimeException("No handler for " + request.getClass());
        }
        return handler.handle(request);

    }
}
