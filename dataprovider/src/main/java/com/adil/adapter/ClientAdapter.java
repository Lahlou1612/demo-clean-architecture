package com.adil.adapter;

import com.adil.data.entity.ClientEntity;
import com.adil.domain.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientAdapter extends JpaAndDomainObjectAdapter<ClientEntity, Client>  {
}
