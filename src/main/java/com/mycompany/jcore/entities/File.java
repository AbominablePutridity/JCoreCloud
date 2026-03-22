package com.mycompany.jcore.entities;

import java.sql.Statement;
import vendor.EntityOrm.Entity;
import vendor.EntityOrm.RelationField;

/**
 *
 * @author User
 */
public class File extends Entity {
    public String patch;
    public String name;
    public String extension;
    public String date;
    public Long personId;
    
    public File(Statement statement)
    {
        super(statement);
        
        refs.add(new RelationField(Person.class, personId));
    }
}
