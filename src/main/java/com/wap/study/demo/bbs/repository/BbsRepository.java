package com.wap.study.demo.bbs.repository;

import com.wap.study.demo.bbs.entity.Bbs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BbsRepository extends JpaRepository<Bbs, Long> {

}