package com.adil.adapter;

import java.util.Collection;
import java.util.List;

public interface JpaAndDomainObjectAdapter<J, D> {

    J toJpaEntity(D domainObject);

    D toDomain(J jpaEntity);

    List<J> toJpaEntities(Collection<D> domainObjects);

    List<D> toDomainObjects(Collection<J> jpaEntities);

}
