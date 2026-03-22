package com.mycompany.jcore.repository;

import com.mycompany.jcore.entities.Person;
import java.sql.ResultSet;
import java.sql.SQLException;
import vendor.EntityOrm.Repository;

/**
 * Пример репозитория сущности Person.
 * 
 * Репозитории всегда наследуются от Repository<ENTITY, DTO>
 * так как он имеет все необходимые свойства и методы для всех репозиториев
 * - создание таблиц на основании сущности в базе данных
 * - передача обьекта сущности для извлечения из нее данных и вставку в базу данных 
 * @author User
 */
public class PersonRepository extends Repository<Person, Person> {
    
    public PersonRepository(Person entityClass) {
        super(entityClass);
    }
    
    /**
     * Можете создавать свои методы с выборкой данных из этой сущности
     * (репозиторные функции на взятие данных из базы данных)
     */
    
    /**
     * Взять id пользователя по логину из Базы Данных
     * @param loginPerson логин пользователя
     * @return id пользователя
     * @throws SQLException 
     */
    public ResultSet getIdByPersonLogin(String loginPerson) throws SQLException
    {
        ResultSet data = super.getEntity().executeSQL(
                """
                SELECT p.id
                FROM Person p
                WHERE p.login = ?
                LIMIT 1
                """,
                new Object[]
                {
                    loginPerson
                }
        );
        
        return data;
    }
}
