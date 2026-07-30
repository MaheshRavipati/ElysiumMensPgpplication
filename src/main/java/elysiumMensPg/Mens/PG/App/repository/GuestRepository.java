package elysiumMensPg.Mens.PG.App.repository;

import elysiumMensPg.Mens.PG.App.Entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {

}
