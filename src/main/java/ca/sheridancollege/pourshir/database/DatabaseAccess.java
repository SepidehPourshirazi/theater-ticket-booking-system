package ca.sheridancollege.pourshir.database;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.pourshir.beans.Ticket;
import ca.sheridancollege.pourshir.beans.User;

@Repository
public class DatabaseAccess {

    @Autowired
    private NamedParameterJdbcTemplate jdbc; 

    public User findUserAccount(String username) {
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();

        String query = "SELECT * FROM users where username = :username";
        namedParameters.addValue("username", username);

        try {
            List<User> users = jdbc.query(query, namedParameters, new BeanPropertyRowMapper<User>(User.class));
            if (users.size() != 1) return null;
            return users.get(0);
        } catch (EmptyResultDataAccessException erdae) {
            return null;
        }
    }
    
    public List<User> getAllUsers() {
        String query = "SELECT * from users";
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        return jdbc.query(query,namedParameters,new BeanPropertyRowMapper<User>(User.class));
    }
    
    

    @Autowired 
    @Lazy
    private BCryptPasswordEncoder passwordEncoder;
    
    public void addUser(String username, String password) {
        
        MapSqlParameterSource parameters = new MapSqlParameterSource(); 
        String query = "insert into users " + "(username, password, enabled, role)" + " values (:username, :password, 1, :role)"; 
        parameters.addValue("username", username);
        parameters.addValue("password",passwordEncoder.encode(password));
        parameters.addValue("role","ROLE_GUEST");
        jdbc.update(query, parameters);
    }
    
//    public void addRole(long userId, long roleId) {
//        MapSqlParameterSource parameters = new
//        MapSqlParameterSource(); String query = "insert into user_role (userId, roleId)" + "values(:userId, :roleId);";
//        parameters.addValue("userId", userId);
//        parameters.addValue("roleId", roleId);
//        jdbc.update(query, parameters);
//        
//    }
    
    
    public List<Ticket> getAllTickets() {
        String query = "SELECT * FROM TICKET";
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        return jdbc.query(query,namedParameters,new BeanPropertyRowMapper<Ticket>(Ticket.class));
    }

    public List<Ticket> getTicketsByUserId(long userId) {
        String query = "SELECT * FROM TICKET WHERE userId=:userId";
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("userId", userId);
        return jdbc.query(query,namedParameters,new BeanPropertyRowMapper<Ticket>(Ticket.class));
//        return jdbc.queryForList(query,namedParameters, Ticket.class);
    }

    public Ticket getTicketById(Long id) {
        String query = "SELECT * FROM TICKET WHERE id=:id";
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("id", id);
        return jdbc.queryForObject(query, namedParameters, new BeanPropertyRowMapper<Ticket>(Ticket.class));
        
    }

    public void insertTicket(Ticket ticket) {
        String query = "INSERT INTO TICKET (name, price, eventDate, eventTime, venue, seatNumber, userId) VALUES (:name, :price, :eventDate, :eventTime, :venue, :seatNumber, :userId)";
        
        MapSqlParameterSource parameters = new MapSqlParameterSource(); 
         
        parameters.addValue("name", ticket.getName());
        parameters.addValue("price", ticket.getPrice());
        parameters.addValue("eventDate", ticket.getEventDate());
        parameters.addValue("eventTime", ticket.getEventTime());
        parameters.addValue("venue", ticket.getVenue());
        parameters.addValue("seatNumber", ticket.getSeatNumber());
        parameters.addValue("userId", ticket.getUserId());
        jdbc.update(query, parameters);
        
    }

    public void updateTicket(Ticket ticket) {
        String query = "UPDATE TICKET SET name=:name, price=:price, eventDate=:eventDate, eventTime=:eventTime, venue=:venue, seatNumber=:seatNumber WHERE id=:id";
        
        MapSqlParameterSource parameters = new MapSqlParameterSource(); 
         
        parameters.addValue("name", ticket.getName());
        parameters.addValue("price", ticket.getPrice());
        parameters.addValue("eventDate", ticket.getEventDate());
        parameters.addValue("eventTime", ticket.getEventTime());
        parameters.addValue("venue", ticket.getVenue());
        parameters.addValue("seatNumber", ticket.getSeatNumber());
        parameters.addValue("id", ticket.getId());
        jdbc.update(query, parameters);
        
    }

    public void deleteTicket(Long id) {
        String query = "DELETE FROM TICKET WHERE id=:id";
        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("id", id.toString());
        jdbc.update(query, parameters);
    }
    
    public boolean hasTickets(long userId) {
        String query = "SELECT * FROM TICKET WHERE userId = :userId";
        
        MapSqlParameterSource namedParameters = new MapSqlParameterSource();
        namedParameters.addValue("userId", userId);
        List<Ticket> tickets = jdbc.queryForList(query,namedParameters,Ticket.class);
        
        return tickets.size() > 0;
    }
    
}
