package elysiumMensPg.Mens.PG.App.Mapper;

import elysiumMensPg.Mens.PG.App.DTO.GuestDTO;
import elysiumMensPg.Mens.PG.App.Entity.Guest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GuestMapper
{
    GuestDTO toDTO(Guest guest);

    Guest toEntity(GuestDTO guestDTO);
}
