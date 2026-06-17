package com.example.grademanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.grademanagement.entity.Score;
import com.example.grademanagement.mapper.ScoreMapper;
import com.example.grademanagement.service.ScoreService;
import org.springframework.stereotype.Service;

@Service
public class ScoreServiceImpl extends ServiceImpl<ScoreMapper, Score> implements ScoreService {
}