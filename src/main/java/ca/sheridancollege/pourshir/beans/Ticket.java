package ca.sheridancollege.pourshir.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    private Long id;
    private String name;
    private double price;
    private String eventDate;
    private String eventTime;
    private String venue;
    private String seatNumber;
    private Long userId;
}

