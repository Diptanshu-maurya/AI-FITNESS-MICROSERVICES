package com.fitness.activityService.service;

import com.fitness.activityService.dto.ActivityRequest;
import com.fitness.activityService.dto.ActivityResponse;
import com.fitness.activityService.model.Activity;
import com.fitness.activityService.repository.ActivityRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserValidationService userValidationService;
    private final KafkaTemplate<String,Activity> kafkaTemplate;

    @Value("${kafka.topic.name}")
    private String topicName;

    public ActivityService(ActivityRepository activityRepository,UserValidationService userValidationService,KafkaTemplate<String,Activity> kafkaTemplate) {
        this.activityRepository = activityRepository;
        this.userValidationService=userValidationService;
        this.kafkaTemplate=kafkaTemplate;
    }
    public ActivityResponse trackActivity(ActivityRequest request){
        Boolean isValidUser=userValidationService.validateUser(request.getUserId());
        if(!isValidUser){
          //  System.out.println("isValidUSer"+isValidUser);
            throw new RuntimeException("Invalid user:"+request.getUserId());
        }
        Activity activity=new Activity();
        activity.setUserId(request.getUserId());
        activity.setType(request.getType());
        activity.setDuration(request.getDuration());
        activity.setCaloriesBurned(request.getCaloriesBurned());
        activity.setStartTime(request.getStartTime());
        activity.setAdditionalMetrics(request.getAdditionalMetrics());

        Activity savedActivity =activityRepository.save(activity);

        try{
            kafkaTemplate.send(topicName,savedActivity.getUserId(),savedActivity);

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
       // System.out.println("saved activity"+activity);

        ActivityResponse activityResponse=new ActivityResponse(
                savedActivity.getId(),
                savedActivity.getUserId(),
                savedActivity.getType(),
                savedActivity.getDuration(),
                savedActivity.getCaloriesBurned(),
                savedActivity.getStartTime(),
                savedActivity.getAdditionalMetrics(),
                savedActivity.getCreatedAt(),
                savedActivity.getUpdatedAt()
        );

        return activityResponse;




    }

}
