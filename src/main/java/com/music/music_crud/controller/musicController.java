package com.music.music_crud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.music.music_crud.entity.Music;
import com.music.music_crud.repository.MusicRepository;

@Controller
public class musicController {

	@Autowired
	private MusicRepository repository;

	@GetMapping("/")
	public String home() {
		return "main.html"; // home.html in src/main/resources/templates
	}

	@GetMapping("/add-music")
	public String loadAddMusic() {
		return "add.html";
	}

	@PostMapping("/add-music")
	public String addMusic(@ModelAttribute Music music) {
		repository.save(music);
		
		return "main.html";
	}

	@GetMapping("/view-music")
	public String viewMusic(ModelMap map) {

		List<Music> music = repository.findAll();
		map.put("music", music);
		return "music.html";
	}

	@GetMapping("/delete")
	public String deleteMusic(@RequestParam Long id,ModelMap map) {
		repository.deleteById(id);
		map.put("message","Data Deleted Successs");
		return viewMusic(map);
	}
	
	@GetMapping("/edit")
	public String editMusic(@RequestParam Long id,ModelMap map) {
		Music music = repository.findById(id).orElseThrow();
		map.put("music",music);
		return "edit.html";
	}
	@PostMapping("/update-music")
	public String addMusic(@ModelAttribute Music music,ModelMap map) {
		repository.save(music);
		map.put("message","Record Updated Success");
		return "main.html";
	}
}
