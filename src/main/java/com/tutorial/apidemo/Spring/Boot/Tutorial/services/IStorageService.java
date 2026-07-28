package com.tutorial.apidemo.Spring.Boot.Tutorial.services;

import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.stream.Stream;

// interface này đóng vai trò như Prototype ~ định nghĩa ra những hàm nào cần phải thực thi khi service nào implement nó
public interface IStorageService {
    public String storeFile(MultipartFile file);
    public Stream<Path> loadAll(); //load all files inside a folder
    public byte[] readFileContent(String fileName);
    public void deleteAllFiles();
}
