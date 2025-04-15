package com.adil.application.dto.mapper;

import com.adil.application.dto.ClientDTO;
import com.adil.domain.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientDTOMapper extends DomainDTOMapper<Client, ClientDTO> {
}
