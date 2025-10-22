package ca.sheridancollege.pourshir.database;

import ca.sheridancollege.pourshir.beans.Ticket;
import ca.sheridancollege.pourshir.beans.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DatabaseAccess2 {

//    @Autowired
//    @Lazy
//    protected JdbcTemplate jdbc;
//
//    @Autowired
//    private BCryptPasswordEncoder passwordEncoder;
//
//    public List<Ticket> getAllTickets() {
//        String query = "SELECT * FROM TICKET";
//        return jdbc.query(query, new BeanPropertyRowMapper<>(Ticket.class));
//    }
//
//    public List<Ticket> getTicketsByUsername(String username) {
//        String query = "SELECT * FROM TICKET WHERE guest=?";
//        return jdbc.query(query, new BeanPropertyRowMapper<>(Ticket.class), username);
//    }
//
//    public Ticket getTicketById(Long id) {
//        String query = "SELECT * FROM TICKET WHERE id=?";
//        return jdbc.queryForObject(query, new BeanPropertyRowMapper<>(Ticket.class), id);
//    }
//
//    public void insertTicket(Ticket ticket) {
//        String query = "INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, guest) VALUES (?, ?, ?, ?, ?, ?, ?)";
//        jdbc.update(query, ticket.getName(), ticket.getPrice(), ticket.getEventDate(), ticket.getEventTime(),
//                ticket.getVenue(), ticket.getSeatNumber(), ticket.getGuest());
//    }
//
//    public void updateTicket(Ticket ticket) {
//        String query = "UPDATE TICKET SET name=?, price=?, eventDate=?, eventTime=?, venue=?, seatNumber=?, guest=? WHERE id=?";
//        jdbc.update(query, ticket.getName(), ticket.getPrice(), ticket.getEventDate(), ticket.getEventTime(),
//                ticket.getVenue(), ticket.getSeatNumber(), ticket.getGuest(), ticket.getId());
//    }
//
//    public void deleteTicket(Long id) {
//        String query = "DELETE FROM TICKET WHERE id=?";
//        jdbc.update(query, id);
//    }
//
//    public List<User> getGuests() {
//        String query = "SELECT username FROM USERS WHERE role='ROLE_GUEST' ORDER BY username ASC";
//        return jdbc.query(query, new BeanPropertyRowMapper<>(User.class));
//    }
//
//    public void addUser(User user) {
//        String query = "INSERT INTO USERS (username, password, enabled, role) VALUES (?, ?, ?, ?)";
//        jdbc.update(query, user.getUsername(), passwordEncoder.encode(user.getPassword()), true, "ROLE_GUEST");
//        		
//    }
//
//    public User findUserAccount(String username) {
//        String query = "SELECT * FROM USERS WHERE username=?";
//        List<User> users = jdbc.query(query, new BeanPropertyRowMapper<>(User.class), username);
//        return users.isEmpty() ? null : users.get(0);
//    }
//    
//    public boolean hasTickets(String username) {
//        String query = "SELECT COUNT(*) FROM TICKET WHERE guest = ?";
//        Integer count = jdbc.queryForObject(query, Integer.class, username);
//        return count != null && count > 0;
//    }
//    
//    
//    
//    public void addRole(String username, String role) {
//    	 
//    	String query = "insert into user_role (username, role) " + "values (?, ?);";  
//    	jdbc.update(query, username, role);
//    	
//    }
//

}





