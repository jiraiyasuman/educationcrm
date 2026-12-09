package com.user_service.mapper;

import org.mapstruct.Mapper;

import com.user_service.dto.FeedbackDto;
import com.user_service.entity.Feedback;

@Mapper(componentModel = "cdi")
public interface FeedbacKMapper {
	public Feedback mapToFeedback(FeedbackDto feedbackDto);
	public FeedbackDto mapToFeedbackDto(Feedback feedback);
}
