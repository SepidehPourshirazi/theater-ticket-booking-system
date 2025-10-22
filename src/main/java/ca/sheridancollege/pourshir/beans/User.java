package ca.sheridancollege.pourshir.beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
	private long userId;
    private String username;
    private String password;
    private boolean enabled;
    private String role;
}
