package com.ktdsuniversity.edu.movie.web;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.ktdsuniversity.edu.file.service.FileService;
import com.ktdsuniversity.edu.file.vo.FileVO;
import com.ktdsuniversity.edu.movie.service.MovieService;
import com.ktdsuniversity.edu.movie.vo.MovieVO;
import com.ktdsuniversity.edu.movie.vo.request.WriteVO;
import com.ktdsuniversity.edu.movie.vo.response.SearchResultVO;

import jakarta.validation.Valid;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    @Autowired
    private FileService fileService;

    @GetMapping("/list")
    public String movieList(Model model) {

        SearchResultVO result = movieService.findAllMovies();

        model.addAttribute("movieList", result.getResult());
        model.addAttribute("movieCount", result.getCount());

        return "movie/list";
    }

    @GetMapping("/write")
    public String writePage() {
        return "movie/write";
    }

    @PostMapping("/write")
    public String doWrite(@Valid WriteVO writeVO, BindingResult bindingResult,
			Model model) {
    	
    	if (bindingResult.hasErrors()) {
    		System.out.println(bindingResult.getAllErrors());
    	model.addAttribute("inputData", writeVO);	
        return "movie/write";
    	}
    	
//    	String posterUrl = writeVO.getPosterUrl(); // 파라미터 검사
//    	posterUrl = posterUrl.replace("<", "&lt;").replace(">", "&gt;");
//    	writeVO.setPosterUrl(posterUrl);
    	
//    	 l
    	
    	
   	 	movieService.createNewMovie(writeVO);

        return "redirect:/list";
    }

    @GetMapping("/movie/view")
    public String viewDetail(String movieId, Model model) {

        MovieVO movie = movieService.getOneMovie(movieId);

        List<FileVO> fileList = fileService.getFilesByMovieId(movieId);

        model.addAttribute("movie", movie);
        model.addAttribute("fileList", fileList);

        return "movie/view";
    }
}