package com.ktdsuniversity.edu.movie.service;

import com.ktdsuniversity.edu.movie.vo.MovieVO;
import com.ktdsuniversity.edu.movie.vo.request.WriteVO;
import com.ktdsuniversity.edu.movie.vo.response.SearchResultVO;

public interface MovieService {
	SearchResultVO findAllMovies();

	boolean createNewMovie(WriteVO writeVO);

	MovieVO getOneMovie(String movieId);
	

}
