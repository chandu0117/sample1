package com.music.music_crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.music.music_crud.entity.Music;

public interface MusicRepository extends JpaRepository<Music, Long> {
}
