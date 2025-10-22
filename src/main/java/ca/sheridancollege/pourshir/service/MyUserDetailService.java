package ca.sheridancollege.pourshir.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ca.sheridancollege.pourshir.beans.User;
import ca.sheridancollege.pourshir.database.DatabaseAccess;

@Service
public class MyUserDetailService implements UserDetailsService {
	
	@Autowired
    private DatabaseAccess da;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		User user =  this.da.findUserAccount(username);
		if (user == null) throw new UsernameNotFoundException("Ussser not found");
		return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), new ArrayList<>());
	}

}
