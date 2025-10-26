package com.navaz.rms.mappers;

import com.navaz.rms.dtos.requests.CreateJobRequest;
import com.navaz.rms.dtos.responses.JobResponse;
import com.navaz.rms.dtos.responses.JobWithApplicantsDto;
import com.navaz.rms.entities.Job;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface JobMapper {

    Job toEntity(CreateJobRequest createJobRequest);

    JobResponse toDto(Job job);

    List<JobResponse> toDtoList(List<Job> jobs);

    JobWithApplicantsDto toJobsWithApplicantsDto(Job job);

}
