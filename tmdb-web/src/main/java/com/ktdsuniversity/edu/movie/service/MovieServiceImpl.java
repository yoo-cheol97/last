package com.ktdsuniversity.edu.movie.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ktdsuniversity.edu.file.service.FileService;
import com.ktdsuniversity.edu.helper.MultipartFileHandler;
import com.ktdsuniversity.edu.movie.dao.MovieDao;
import com.ktdsuniversity.edu.movie.vo.MovieVO;
import com.ktdsuniversity.edu.movie.vo.request.WriteVO;
import com.ktdsuniversity.edu.movie.vo.response.SearchResultVO;

@Service
public class MovieServiceImpl implements MovieService {
	@Autowired
	private MovieDao movieDao;

	@Autowired
	private MultipartFileHandler multipartFileHandler;

	@Override
	public SearchResultVO findAllMovies() {

		SearchResultVO result = new SearchResultVO();

		int count = movieDao.selectMovieCount();
		result.setCount(count);

		if (count == 0) {
			return result;
		}

		List<MovieVO> list = movieDao.selectMovieList();
		result.setResult(list);

		return result;
	}

	
	@Override
	public MovieVO getOneMovie(String movieId) {
	    return movieDao.selectOneMovie(movieId);
	}
	
	@Autowired
	private FileService fileService;
	
	@Override
	public boolean createNewMovie(WriteVO writeVO) {

	    MovieVO movieVO = new MovieVO();
	    movieVO.setTitle(writeVO.getTitle());
	    movieVO.setRunningTime(writeVO.getRunningTime());
	    movieVO.setState(writeVO.getState());
	    movieVO.setLanguage(writeVO.getLanguage());

	    int insertCount = movieDao.insertMovie(movieVO);

	    List<MultipartFile> attachFiles = writeVO.getAttachFile();


	    fileService.saveFiles(attachFiles, movieVO.getMovieId());

	    return insertCount == 1;
	}
	
}
