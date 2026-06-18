package com.ktdsuniversity.edu.file.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.ktdsuniversity.edu.file.vo.FileVO;

public interface FileService {

    void saveFiles(List<MultipartFile> files, String movieId);

    List<FileVO> getFilesByMovieId(String movieId);
    
    
}