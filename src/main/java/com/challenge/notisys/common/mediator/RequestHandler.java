package com.challenge.notisys.common.mediator;

// T tipo de clase  -->caso de uso
//
public interface RequestHandler<T extends Request<R>, R> {
    R handle(T request);

    Class<T> getRequestType();
}
