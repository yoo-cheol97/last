package com.ktdsuniversity.edu.file.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ktdsuniversity.edu.file.vo.FileVO;

@Mapper
public interface FileDao {

    int insertFile(FileVO fileVO);

    List<FileVO> selectFileByMovieId(String movieId);
}