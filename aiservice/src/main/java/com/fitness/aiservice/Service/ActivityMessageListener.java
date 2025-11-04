package com.fitness.aiservice.Service;

import com.fitness.aiservice.Repository.RecommendationRepository;
import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ActivityMessageListener {
    private static final Logger log = LoggerFactory.getLogger(ActivityMessageListener.class);

    private final ActivityAiService activityAiService;
    private final RecommendationRepository recommendationRepository;

    public ActivityMessageListener(ActivityAiService activityAiService,RecommendationRepository recommendationRepository) {
        this.activityAiService = activityAiService;
        this.recommendationRepository=recommendationRepository;
    }


    @KafkaListener(topics = "${kafka.topic.name}",groupId = "activity-processor-group")
    public void processActivity(Activity activity){
        log.info("Received activity for processing: {}",activity.getUserId());
       Recommendation recommendation = activityAiService.generateRecommendation(activity);
       recommendationRepository.save(recommendation);


       // System.out.println("activity"+activity.getUserId());
    }
}
