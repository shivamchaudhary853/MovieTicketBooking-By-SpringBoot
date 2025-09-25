package com.Shivam.MovieTicketBooking.repository;


import com.Shivam.MovieTicketBooking.domain.TheaterSeats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterSeatsRepository extends JpaRepository<TheaterSeats, Long> {

}