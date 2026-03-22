package com.mycompany.jcore.repository;

import com.mycompany.jcore.entities.File;
import java.sql.ResultSet;
import java.sql.SQLException;
import vendor.EntityOrm.Entity;
import vendor.EntityOrm.Repository;

/**
 *
 * @author User
 */
public class FileRepository extends Repository<File, File> {
    
    public FileRepository(File entityFile)
    {
        super(entityFile);
    }
    
    /**
     * Сохранить метаданные создаваемого файла.
     * @param file метаданные сохраняемого файла.
     * @return Количество сохраненных строк.
     * @throws SQLException 
     */
    public int saveFileMetadata(File file) throws SQLException
    {
        int data = super.getEntity().executeUpdate(
                """
                INSERT INTO file
                (
                    patch,
                    name,
                    extension,
                    date,
                    personId
                )
                VALUES
                (?, ?, ?, ?, ?)
                """,
                new Object[] {
                    file.patch,
                    file.name,
                    file.extension,
                    file.date,
                    file.personId
                }
        );
        
        return data;
    }
}
