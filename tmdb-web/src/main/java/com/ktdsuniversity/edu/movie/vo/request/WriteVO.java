package com.ktdsuniversity.edu.movie.vo.request;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.NotBlank;

public class WriteVO {
	@NotBlank(message = "제목을 입력해주세요")
	private String title;
	private int runningTime;
	@NotBlank(message = "개봉 상태 입력")
	private String state;
	@NotBlank(message = "언어 입력")
	private String language;
	private String movieRating;
	private String openDate;
	private String openCountry;
	

	public String getOpenDate() {
		return this.openDate;
	}

	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	public String getOpenCountry() {
		return this.openCountry;
	}

	public void setOpenCountry(String openCountry) {
		this.openCountry = openCountry;
	}

	public String getMovieRating() {
		return this.movieRating;
	}

	public void setMovieRating(String movieRating) {
		this.movieRating = movieRating;
	}

	private List<MultipartFile> attachFile;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getRunningTime() {
		return runningTime;
	}

	public void setRunningTime(int runningTime) {
		this.runningTime = runningTime;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}


	public List<MultipartFile> getAttachFile() {
		return attachFile;
	}

	public void setAttachFile(List<MultipartFile> attachFile) {
		this.attachFile = attachFile;
	}
	

}
