package com.wap.study.demo.bbs.service;

import com.wap.study.demo.bbs.dto.BbsDto;
import com.wap.study.demo.bbs.entity.Bbs;
import com.wap.study.demo.bbs.repository.BbsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BbsService {
    BbsRepository bbsRepository;

    public void writeArticle(String title, String author, String content) {

    }

    public List<BbsDto> getArticles() {

    }
}
