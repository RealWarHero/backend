package com.anand.tickets.mappers;

import com.anand.tickets.domain.CreateEventRequest;
import com.anand.tickets.domain.CreateTicketTypeRequest;
import com.anand.tickets.domain.UpdateEventRequest;
import com.anand.tickets.domain.UpdateTicketTypeRequest;
import com.anand.tickets.domain.dtos.CreateEventRequestDto;
import com.anand.tickets.domain.dtos.CreateEventResponseDto;
import com.anand.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.anand.tickets.domain.dtos.GetEventDetailsResponseDto;
import com.anand.tickets.domain.dtos.GetEventDetailsTicketTypesResponseDto;
import com.anand.tickets.domain.dtos.GetPublishedEventDetailsResponseDto;
import com.anand.tickets.domain.dtos.GetPublishedEventDetailsTicketTypesResponseDto;
import com.anand.tickets.domain.dtos.ListEventResponseDto;
import com.anand.tickets.domain.dtos.ListEventTicketTypeResponseDto;
import com.anand.tickets.domain.dtos.ListPublishedEventResponseDto;
import com.anand.tickets.domain.dtos.UpdateEventRequestDto;
import com.anand.tickets.domain.dtos.UpdateEventResponseDto;
import com.anand.tickets.domain.dtos.UpdateTicketTypeRequestDto;
import com.anand.tickets.domain.dtos.UpdateTicketTypeResponseDto;
import com.anand.tickets.domain.entities.Event;
import com.anand.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

  CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

  CreateEventRequest fromDto(CreateEventRequestDto dto);

  CreateEventResponseDto toDto(Event event);

  ListEventTicketTypeResponseDto toDto(TicketType ticketType);

  ListEventResponseDto toListEventResponseDto(Event event);

  GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);

  UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);

  UpdateEventRequest fromDto(UpdateEventRequestDto dto);

  UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);

  UpdateEventResponseDto toUpdateEventResponseDto(Event event);

  ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event);

  GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
}
