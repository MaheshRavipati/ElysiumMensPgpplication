package elysiumMensPg.Mens.PG.App.service;

import elysiumMensPg.Mens.PG.App.DTO.GuestDTO;
import elysiumMensPg.Mens.PG.App.Entity.Guest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface guestService
{

    public GuestDTO getGuestById(Long id);

//    public  Guest getGuestByEmail(String email);
//
//    public Guest getGuestByLastName(String lastName);
//
//    public Guest getGuestByFirstName(String firstName);
//
//    public Guest getGuestByIsPaidRent(boolean isPaidRent);

    public List<GuestDTO> getAllGuests();

    public GuestDTO addGuest(GuestDTO guest);

    public GuestDTO updateGuest(GuestDTO guest);

    public String deleteGuest(Long id);


}
