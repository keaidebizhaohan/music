package com.reward_project.music.mapper;

import com.reward_project.music.entity.Music;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MusicMapper {
    void add(Music music);
    void update(Music music);
    Music queryById(int id);
    List<Music> queryByNameOrLyrics(String content);
    Music queryByName(String name);
    List<Music> queryByIds(List<Integer> musicIds);
    List<String> queryNamesByIds(List<Integer> musicIds);
}
