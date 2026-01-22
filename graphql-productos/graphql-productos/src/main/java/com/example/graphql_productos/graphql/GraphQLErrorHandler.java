package com.example.graphql_productos.graphql;

import com.example.graphql_productos.excepciones.ProductoNoEncontradoException;
import graphql.GraphQLError;
import graphql.GraphqlErrorBuilder;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

@Component
public class GraphQLErrorHandler extends DataFetcherExceptionResolverAdapter {

    @Override
    protected GraphQLError resolveToSingleError(Throwable ex, DataFetchingEnvironment env) {
        if (ex instanceof ProductoNoEncontradoException) {
            return GraphqlErrorBuilder.newError(env).message(ex.getMessage()).build();
        }
        return GraphqlErrorBuilder.newError(env).message("Error interno: " + ex.getMessage()).build();
    }
}
