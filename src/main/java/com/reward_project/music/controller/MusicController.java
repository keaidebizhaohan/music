package com.reward_project.music.controller;

import com.reward_project.music.controller.cmd.MusicCmd;
import com.reward_project.music.controller.converter.MusicVOConverter;
import com.reward_project.music.controller.vo.BaseVO;
import com.reward_project.music.controller.vo.MusicDetailPageVO;
import com.reward_project.music.controller.vo.MusicVO;
import com.reward_project.music.controller.vo.RankPageVO;
import com.reward_project.music.entity.Music;
import com.reward_project.music.exception.AddMusicFailException;
import com.reward_project.music.exception.MusicRecommendFailException;
import com.reward_project.music.service.MusicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/music")
public class MusicController {

    @Autowired
    private MusicService musicService;

    @PostMapping("/add")
    public BaseVO addMusic(@RequestBody MusicCmd musicCmd) {
        long start = System.currentTimeMillis();
        long end;
        try {
            musicService.add(musicCmd);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (AddMusicFailException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(501, end - start, false, e.getMessage());
        } catch (MusicRecommendFailException e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(502, end - start, false, e.getMessage());
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "添加音乐失败，未知异常");
        }
    }

    @GetMapping("/search/by/name")
    public MusicDetailPageVO searchByName(String musicName) {
        MusicDetailPageVO musicDetailPageVO = new MusicDetailPageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            Music music = musicService.searchByName(musicName);
            long rank = musicService.searchRankByMusicId(music.getId());
            MusicVO musicVO = MusicVOConverter.convertToVO(music, (int) rank);
            musicDetailPageVO.setMusicVO(musicVO);
            end = System.currentTimeMillis();
            musicDetailPageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return musicDetailPageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            musicDetailPageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, false, "搜索音乐失败，未知异常"));
            return musicDetailPageVO;
        }
    }

    @GetMapping("/search/by/id")
    public MusicDetailPageVO searchByName(int musicId) {
        MusicDetailPageVO musicDetailPageVO = new MusicDetailPageVO();
        long start = System.currentTimeMillis();
        long end;
        try {
            Music music = musicService.searchById(musicId);
            long rank = musicService.searchRankByMusicId(musicId);
            MusicVO musicVO = MusicVOConverter.convertToVO(music, (int) rank);
            musicDetailPageVO.setMusicVO(musicVO);
            end = System.currentTimeMillis();
            musicDetailPageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return musicDetailPageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            musicDetailPageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, false, "搜索音乐失败，未知异常"));
            return musicDetailPageVO;
        }
    }

    @PutMapping("/update")
    public BaseVO updateMusic(@RequestBody MusicCmd musicCmd) {
        long start = System.currentTimeMillis();
        long end;
        try {
            musicService.update(musicCmd);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "音乐更新失败，未知异常");
        }
    }

    @DeleteMapping("/delete")
    public BaseVO deleteMusic(int musicId) {
        long start = System.currentTimeMillis();
        long end;
        try {
            musicService.delete(musicId);
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(200, end - start, true, null);
        } catch (Exception e) {
            end = System.currentTimeMillis();
            return BaseVO.buildBaseVo(500, end - start, false, "音乐删除失败，未知异常");
        }
    }

    @GetMapping("/topN")
    public RankPageVO searchTopN(int n) {
        long start = System.currentTimeMillis();
        long end;
        RankPageVO rankPageVO = new RankPageVO();
        try {
            List<Music> musicList = musicService.searchTopMusics(n);
            List<MusicVO> musicVOS = MusicVOConverter.convertToVOList(musicList);
            rankPageVO.setMusicVOs(musicVOS);
            end = System.currentTimeMillis();
            rankPageVO.setBaseVO(BaseVO.buildBaseVo(200, end - start, true, null));
            return rankPageVO;
        } catch (Exception e) {
            end = System.currentTimeMillis();
            rankPageVO.setBaseVO(BaseVO.buildBaseVo(500, end - start, false, "音乐排行榜获取失败，未知异常"));
            return rankPageVO;
        }
    }

}
