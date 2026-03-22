package com.mycompany.jcore.service;

import com.mycompany.jcore.repository.PersonRepository;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author User
 */
public class PersonService {
    
    private PersonRepository personRepository;
    
    public PersonService(PersonRepository personRepository)
    {
        this.personRepository = personRepository;
    }
    
    public Long getIdPersonByLogin(String personLogin) throws SQLException
    {
        
        ResultSet rs = personRepository.getIdByPersonLogin(personLogin);
        
        if(rs.next()) { //важно! переходим на след. строку для получения результата
            return rs.getLong("id");
        } else {
            return null;
        }
    }
}
