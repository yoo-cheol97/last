package com.ktdsuniversity.edu.file.service;

import java.io.File;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ktdsuniversity.edu.file.dao.FileDao;
import com.ktdsuniversity.edu.file.vo.FileVO;

@Service
public class FileServiceImpl implements FileService {

    @Autowired
    private FileDao fileDao;

    @Override
    public void saveFiles(List<MultipartFile> files, String movieId) {

        if (files == null) return;

        for (MultipartFile file : files) {

            if (file.isEmpty()) continue;

            String saveName = UUID.randomUUID().toString();

            File store = new File("C:\\uploadFiles", saveName);

            try {
                file.transferTo(store);
            } catch (Exception e) {
                e.printStackTrace();
            }

            FileVO fileVO = new FileVO();
            fileVO.setFileGroupId(movieId); 
            fileVO.setObfuscateName(saveName);
            fileVO.setDisplayName(file.getOriginalFilename());

            String originalName = file.getOriginalFilename();
            String ext = originalName.substring(originalName.lastIndexOf(".") + 1);
            fileVO.setExtendName(ext);

            fileVO.setFileLength(file.getSize());
            fileVO.setFilePath(store.getAbsolutePath());

            fileDao.insertFile(fileVO);
        }
    }
   

    @Override
    public List<FileVO> getFilesByMovieId(String movieId) {
        return fileDao.selectFileByMovieId(movieId);
    }
  
    
  
    
}