package com.ktdsuniversity.edu.movie.vo.response;

import java.util.List;

import com.ktdsuniversity.edu.movie.vo.MovieVO;

public class SearchResultVO {
	
	private List<MovieVO> result;
	private int count;

	public List<MovieVO> getResult() {
		return result;
	}

	public void setResult(List<MovieVO> result) {
		this.result = result;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

}
