package com.Shivam.MovieTicketBooking.resource;

import com.Shivam.MovieTicketBooking.domain.Show;
import com.Shivam.MovieTicketBooking.domain.ShowSeat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class TicketMessage {

    private String  userName;
    private String  mobile;
    private String email;
    private Show show;
    private List<ShowSeat> seats;
}
