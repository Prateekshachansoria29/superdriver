package com.udacity.jwdnd.course1.cloudstorage.services;


import com.udacity.jwdnd.course1.cloudstorage.Mapper.FileMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.File;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class FileService {

    private final FileMapper fileMapper;

    public FileService(FileMapper fileMapper) {
        this.fileMapper = fileMapper;
    }

    public List<File> getFiles(Integer userId) {
        return fileMapper.getFilesByUser(userId);
    }

    public void deleteFile(Integer fileId) {
        fileMapper.delete(fileId);
    }

    public File getFileByNameAndUser(String filename, Integer userId) {
        return fileMapper.getFileByNameAndUser(filename, userId);
    }

    public int addFile(MultipartFile multipartFile, Integer userId) throws IOException {
        File file = new File(
                null,
                multipartFile.getOriginalFilename(),
                multipartFile.getContentType(),
                String.valueOf(multipartFile.getSize()),
                userId,
                multipartFile.getBytes()
        );

        return fileMapper.insert(file);
    }
}
