package com.mycompany.adapter.rest.mapper;

import org.mapstruct.Mapper;

/**
 * Base mapper interface for common mapping operations.
 * Extend this interface in specific entity mappers.
 *
 * @param <E> Entity type
 * @param <R> Request DTO type
 * @param <S> Response DTO type
 */
@Mapper(componentModel = "spring")
public interface BaseMapper<E, R, S> {
    E toEntity(R request);
    S toResponse(E entity);
}
