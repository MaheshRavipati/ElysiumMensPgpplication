package elysiumMensPg.Mens.PG.App.controllers;

import elysiumMensPg.Mens.PG.App.DTO.GuestDTO;
import elysiumMensPg.Mens.PG.App.Entity.Guest;
import elysiumMensPg.Mens.PG.App.service.guestService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestController
{
    private final guestService guestService;

    public GuestController(guestService guestService)
    {
        this.guestService = guestService;
    }

    // URL ila untundi: GET http://localhost:8080/api/guests/1
    @GetMapping("/{id}")
    public ResponseEntity<GuestDTO> getGuestById(@PathVariable Long id)
    {
        GuestDTO guest = guestService.getGuestById(id);
        return ResponseEntity.ok(guest);
    }

    // URL: GET http://localhost:8080/api/guests/all
    @GetMapping("/all")
    public ResponseEntity<List<GuestDTO>> getAllGuests()
    {
        List<GuestDTO> guests = guestService.getAllGuests();
        return ResponseEntity.ok(guests);
    }

    // URL: POST http://localhost:8080/api/guests/add
    @PostMapping("/add")
    public ResponseEntity<GuestDTO> addGuest(@Valid @RequestBody GuestDTO guestRequest) {
        GuestDTO guest = guestService.addGuest(guestRequest);
        return ResponseEntity.ok(guest);
    }

    // URL: PUT http://localhost:8080/api/guests/update
    @PutMapping("/update")
    public ResponseEntity<GuestDTO> updateGuest(@Valid @RequestBody GuestDTO guestRequest)
    {
        // JSON body lone id kooda pampali update ki
        GuestDTO guest = guestService.updateGuest(guestRequest);
        return ResponseEntity.ok(guest);
    }

    // URL: DELETE http://localhost:8080/api/guests/delete/1
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteGuest(@PathVariable Long id)
    {
        String response = guestService.deleteGuest(id);
        return ResponseEntity.ok(response);
    }
}