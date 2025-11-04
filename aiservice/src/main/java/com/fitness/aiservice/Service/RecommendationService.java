package com.fitness.aiservice.Service;

import com.fitness.aiservice.Repository.RecommendationRepository;
import com.fitness.aiservice.model.Recommendation;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;

    public RecommendationService(RecommendationRepository recommendationRepository) {
        this.recommendationRepository = recommendationRepository;
    }

    public List<Recommendation> getUserRecommendation(String userId){
        return recommendationRepository.findByUserId(userId);

    }
    public Recommendation getActivityRecommendation(String activityId){
        return recommendationRepository.findByActivityId(activityId).orElseThrow(
                ()->new RuntimeException("no recommendation found for activityId:"+activityId)
        );
    }
}
