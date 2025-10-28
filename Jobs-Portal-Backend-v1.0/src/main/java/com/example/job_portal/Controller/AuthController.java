package com.example.job_portal.Controller;

import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Model.JobSeeker;
import com.example.job_portal.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AuthController {

    @Autowired
    AuthService s;

    //-------------------- JobSeeker Sign In --------------------//
    @PostMapping("/jobSeeker/mobileNumber")
    public ResponseEntity<?> jobSeekerLogin(@RequestBody Map<String, String> request) {
        String phone = request.get("phoneNumber");
        System.out.println("JobSeeker Mobile: " + phone);

        try {
            String token = s.jobSeekerLogin(phone).toString();
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    //-------------------- JobProvider Sign In --------------------//
    @PostMapping("/jobProvider/mobileNumber")
    public ResponseEntity<?> jobProviderLogin(@RequestBody Map<String, String> request) {
        String phone = request.get("phoneNumber");
        System.out.println("JobProvider Mobile: " + phone);

        try {
            String token = s.jobProviderLogin(phone).toString();
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
        }
    }

    // ------------------ JobProvider SignUp ------------------
    @PostMapping("/addNewProvider")
    public String createProvider(@RequestBody JobProvider provider) {
        return s.createProvider(provider);
    }

    // ------------------ JobSeeker SignUp ------------------
    @PostMapping("/addNewJobSeeker")
    public String createJobSeeker(@RequestBody JobSeeker jobSeeker) {
        return s.createJobSeeker(jobSeeker);
    }

    //-----------------------------------------------OTP-----------------------------------------------//
    @PostMapping("/getOtp")
    public String getOtp(@RequestBody Map<String, String> request) {
        String phone = request.get("phoneNumber");
        String otp = s.generateOtp(phone);
        s.sendOtp(phone, otp);
        return "OTP sent to " + phone;
    }

    @PostMapping("/verifyOtp")
    public boolean verifyOtp(@RequestBody Map<String, String> request) {
        String phone = request.get("phoneNumber");
        String otp = request.get("otp");
        return s.verifyOtp(phone, otp);
    }
}
