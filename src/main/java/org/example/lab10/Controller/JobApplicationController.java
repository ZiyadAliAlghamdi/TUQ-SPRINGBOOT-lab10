package org.example.lab10.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.ApiResponse.ApiResponse;
import org.example.lab10.Model.JobApplication;
import org.example.lab10.Repository.JobApplicationRepository;
import org.example.lab10.Service.JobApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobApplication")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllJobApplications(){
        return ResponseEntity.ok(jobApplicationService.getAllJobApplication());
    }


    @PostMapping("/applyJob/{userId}/{jobPostId}")
    public ResponseEntity<?> applyJob(@PathVariable Integer userId,@PathVariable Integer jobPostId){


        String applyJob = jobApplicationService.applyJob(userId,jobPostId);
        if (applyJob.equalsIgnoreCase("applyJob(you have been applied to the job successfully)")){
            return ResponseEntity.ok(new ApiResponse(applyJob));
        }

        return ResponseEntity.status(404).body(new ApiResponse(applyJob));
    }


    @DeleteMapping("/withDraw/{id}")
    public ResponseEntity<?> withDrawJob(@PathVariable Integer id){
        Boolean withDrawStatus = jobApplicationService.withDrawJob(id);

        if (!withDrawStatus){
            return ResponseEntity.status(404).body(new ApiResponse("job application not found"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("job application withdrowed"));
    }
}
