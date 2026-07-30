package elysiumMensPg.Mens.PG.App.service;

import elysiumMensPg.Mens.PG.App.DTO.GuestDTO;
import elysiumMensPg.Mens.PG.App.Entity.Guest;
import elysiumMensPg.Mens.PG.App.ExceptionHandling.GuestNotFoundException;
import elysiumMensPg.Mens.PG.App.Mapper.GuestMapper;
import elysiumMensPg.Mens.PG.App.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class guestServiceImpl implements guestService
{

    private final GuestRepository guestRepository;

    private final GuestMapper guestMapper;

    public guestServiceImpl(GuestRepository guestRepository,GuestMapper guestMapper)
    {
        this.guestRepository = guestRepository;
        this.guestMapper = guestMapper;
    }



    @Override
    public GuestDTO getGuestById(Long id) {

        Guest guest = guestRepository.findById(id)
                .orElseThrow(() -> new GuestNotFoundException("Guest Not Found with ID :"+id));

        return guestMapper.toDTO(guest);
    }

    @Override
    public List<GuestDTO> getAllGuests() {

        return guestRepository.findAll()
                .stream()
                .map(guestMapper::toDTO)
                .toList();
    }

    @Override
    public GuestDTO addGuest(GuestDTO guest) {

        Guest newGuest = guestMapper.toEntity(guest);

        Guest savedGuest = guestRepository.save(newGuest);

        return guestMapper.toDTO(savedGuest);

    }

    @Override
    public GuestDTO updateGuest(GuestDTO guest) {

        Guest existingGuest = guestRepository.findById(guest.getId())
                .orElseThrow(() -> new GuestNotFoundException("Guest Not Found with ID :"+guest.getId()));

        existingGuest.setFirstName(guest.getFirstName());
        existingGuest.setLastName(guest.getLastName());
        existingGuest.setMobileNumber(guest.getMobileNumber());
        existingGuest.setEmail(guest.getEmail());
        existingGuest.setPaidRent(guest.isPaidRent());

        Guest updatedGuest = guestRepository.save(existingGuest);

        return guestMapper.toDTO(updatedGuest);
    }

    @Override
    public String deleteGuest(Long id) {

        Guest existingGuest = guestRepository.findById(id)
                .orElseThrow(() -> new GuestNotFoundException("Guest Not Found with ID :"+id));

        guestRepository.delete(existingGuest);

        return "Guest with ID " + id + " has been deleted.";
    }
}