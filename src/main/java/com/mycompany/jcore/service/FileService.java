package com.mycompany.jcore.service;

import com.mycompany.jcore.entities.File;
import com.mycompany.jcore.repository.FileRepository;
import java.io.IOException;
import java.nio.file.Files;
import static java.nio.file.Files.lines;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.Base64;

/**
 *
 * @author User
 */
public class FileService {
    public static final String ROOT_DIR = "DATA";
    
    private FileRepository fileRepository;
    
    public FileService(FileRepository fileRepository)
    {
        this.fileRepository = fileRepository;
    }
    
    /**
     * Создание файлов, папок и директорий.
     * @param file Метаданные о создаваемом файле.
     * @param data Данные самого файла в base64 кодировке.
     * @param loginPerson Логин персоны, создаваемой файл/директорию/файл.
     * @return Результат выполнения (в формате строки).
     */
    public String create(File file, String data, String loginPerson) throws SQLException
    {
        try {
            java.io.File ioFile = new java.io.File(
                createInitStructurePatch(loginPerson).getPath()
                       + java.io.File.separator
                       + file.patch
                       + java.io.File.separator
                       + file.name
            );

            if (ioFile.exists()) {
                return "Ошибка - файл или папка с таким именем уже существует!";
            }

            if(file.extension.equals("-dir"))
            {
                ioFile.mkdirs();
            } else
            {
                byte[] decodeBytes = Base64.getDecoder().decode(data); //декодируем содержимое файла из base64 в байты
                
                //пересоздаем путь к файлу для добавления конкретного расширения файла (если не директория)
                ioFile = new java.io.File(ioFile.getAbsolutePath() + file.extension);
                
                Files.write(ioFile.toPath(), decodeBytes);
                
                saveMetadataWithFile(file); //сохраняем метаданные в базе данных
            }
        } catch (IOException t)
        {
            return t.getMessage();
        }
        
        return "Элемент был успешно создан!";
    }
    
    /**
     * Сохранение метаданных сохраняемого файла пользователя.
     * @param file Метаданные сохраняемого файла пользователя.
     * @return Количество сохраненных строк.
     * @throws SQLException 
     */
    public int saveMetadataWithFile(File file) throws SQLException
    {
        return fileRepository.saveFileMetadata(file);
    }
    
    /**
     * Создание изначальной структуры пути, если она не существует.
     * @param loginPerson Логин текущего пользователя.
     * @return Путь
     */
    public java.io.File createInitStructurePatch(String loginPerson)
    {
        java.io.File patch = new java.io.File(
                ROOT_DIR
                + java.io.File.separator
                + loginPerson
        );
        
        if(!patch.exists()){
            patch.mkdirs();
        }
        
        java.io.File publicPatch = new java.io.File(
                patch.getPath()
                + java.io.File.separator
                + "public"
        );
        
        if(!publicPatch.exists()){
            publicPatch.mkdirs();
        }
        
        java.io.File privatePatch = new java.io.File(
                patch.getPath()
                + java.io.File.separator
                + "private"
        );
        
        if(!privatePatch.exists()){
            privatePatch.mkdirs();
        }
        
        return patch;
    }
}
