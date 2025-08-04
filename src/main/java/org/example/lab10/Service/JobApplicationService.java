package org.example.lab10.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab10.Model.JobApplication;
import org.example.lab10.Model.JobPost;
import org.example.lab10.Model.User;
import org.example.lab10.Repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository jobApplicationRepository;

    private final UserService userService;
    private final JobPostService jobPostService;


    public List<JobApplication> getAllJobApplication(){
        return jobApplicationRepository.findAll();
    }

    public String applyJob(Integer userId, Integer jobPostId){
        User user = userService.getSingleUser(userId);

        if (user == null){
            return "applyJob(user not found)";
        }

        JobPost jobPost = jobPostService.getSingleJobPost(jobPostId);

        if (jobPost == null){
            return "applyJob(job post not found)";
        }


        JobApplication jobApplication = new JobApplication();

        jobApplication.setUserId(userId);
        jobApplication.setJobPostId(jobPostId);
        jobApplicationRepository.save(jobApplication);
        return "applyJob(you have been applied to the job successfully)";
    }

    public Boolean withDrawJob(Integer jobApplicationId){
        JobApplication jobApplication = jobApplicationRepository.getById(jobApplicationId);

        if (jobApplication == null){
            return false;
        }

        jobApplicationRepository.delete(jobApplication);
        return true;
    }
}
