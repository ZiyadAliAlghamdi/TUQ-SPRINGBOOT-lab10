package org.example.lab10.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.ApiResponse.ApiResponse;
import org.example.lab10.Model.JobPost;
import org.example.lab10.Service.JobPostService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobPost")
@RequiredArgsConstructor
public class JobPostController {

    private final JobPostService jobPostService;


    @GetMapping("/get")
    public ResponseEntity<?> getAllJobPosts(){
        return ResponseEntity.status(200).body(jobPostService.getAllJobPost());
    }


    @PostMapping("/post")
    public ResponseEntity<?> addJobPost(@RequestBody @Valid JobPost jobPost, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        jobPostService.addJobPost(jobPost);
        return ResponseEntity.status(200).body(new ApiResponse("JOB POST CONTROLLER(job post added successfully)"));
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<?> updateJobPost(@PathVariable Integer id, @RequestBody @Valid JobPost jobPost, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        Boolean isUpdated = jobPostService.updateJobPost(id, jobPost);

        if (!isUpdated){
            return ResponseEntity.status(404).body(new ApiResponse("JOB POST CONTROLLER (job post not found)"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("JOB POST CONTROLLER(job post updated)"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteJobPost(@PathVariable Integer id){
        Boolean isDeleted = jobPostService.deleteJobPost(id);

        if (!isDeleted){
            return ResponseEntity.status(404).body(new ApiResponse("JOB POST CONTROLLER(job post not found)"));
        }

        return ResponseEntity.ok(new ApiResponse("JOB POST CONTROLLER(job post deleted successfully)"));
    }

}
