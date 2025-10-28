//package com.example.job_portal.Service;
//
//import com.example.job_portal.Model.JobProvider;
//import com.example.job_portal.Model.JobSeeker;
//import com.example.job_portal.Repository.JobProviderRepository;
//import com.example.job_portal.Repository.JobSeekerRepository;
//import com.example.job_portal.Security.JWT;
//import com.twilio.Twilio;
//import com.twilio.rest.api.v2010.account.Message;
//import com.twilio.type.PhoneNumber;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.security.SecureRandom;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//import java.util.Random;
//
//@Service
//public class AuthService {
//
//    private HashMap<String, String> otpStorage = new HashMap<>();
//    private Random random = new SecureRandom();
//
//    @Autowired
//    private JobSeekerRepository jobSeekerRepository;
//
//    @Autowired
//    private JobProviderRepository jobProviderRepository;
//
//    // ------------------ JobSeeker SignIn ------------------
//    public String jobSeekerLogin(String mobileNumber) {
//        String trimmed = mobileNumber.trim();
//        Optional<JobSeeker> result = jobSeekerRepository.findByPhoneNumber(trimmed);
//
//        if (result.isPresent()) {
//            JobSeeker user = result.get();
//            String token = JWT.generateToken(user.getSeekerId(), user.getPhoneNumber());
//            System.out.println("in service"+token);
//            Map<String, String> response = new HashMap<>();
//            response.put("token", token);
//            return token;
//        } else {
//            throw new RuntimeException("User not found with phone number: " + mobileNumber);
//        }
//    }
//
//    // ------------------ JobProvider SignIn ------------------
//    public String jobProviderLogin(String mobileNumber) {
//        String trimmed = mobileNumber.trim();
//        Optional<JobProvider> result = jobProviderRepository.findByPhoneNumber(trimmed);
//
//        if (result.isPresent()) {
//            JobProvider user = result.get();
//            String token = JWT.generateToken(user.getProviderId(), user.getPhoneNumber());
//
//            Map<String, String> response = new HashMap<>();
//            response.put("token", token);
//            return token;
//        } else {
//            throw new RuntimeException("Provider not found with phone number: " + mobileNumber);
//        }
//    }
//
//    // ------------------ JobProvider SignUp ------------------
//    public String createProvider(JobProvider provider) {
//        String trimmed = provider.getPhoneNumber().trim();
//        Optional<JobProvider> result = jobProviderRepository.findByPhoneNumber(trimmed);
//
//        if (!result.isPresent()) {
//            jobProviderRepository.save(provider);
//            JobProvider user = result.get();
//            String token = JWT.generateToken(user.getProviderId(), user.getPhoneNumber());
//
//            Map<String, String> response = new HashMap<>();
//            response.put("token", token);
//            return token;
//        } else {
//            throw new RuntimeException("Provider already present ");
//        }
//    }
//
//    // ------------------ JobSeeker SignUp ------------------
//    public String createJobSeeker(JobSeeker jobSeeker) {
//        String trimmed = jobSeeker.getPhoneNumber().trim();
//        Optional<JobSeeker> result = jobSeekerRepository.findByPhoneNumber(trimmed);
//        System.out.println("hey im in auth seeker");
//        if (!result.isPresent()) {
//            jobSeekerRepository.save(jobSeeker);
//            JobSeeker user = result.get();
//            String token = JWT.generateToken(user.getSeekerId(), user.getPhoneNumber());
//
//            Map<String, String> response = new HashMap<>();
//            response.put("token", token);
//            return token;
//        } else {
//            throw new RuntimeException("seeker already present ");
//        }
//    }
//
//
//
//    // ------------------ OTP ------------------
//    public String generateOtp(String phone) {
//        String otp = String.format("%06d", random.nextInt(1000000));
//        otpStorage.put(phone, otp);
//        return otp;
//    }
//
//    public void sendOtp(String phone, String otp) {
//        Twilio.init("AC5be52185a743c608ed8e179d0401e84d",
//                "9405eb659bb15a6ee02ce66f27816791");
//
//        phone = "+91" + phone;
//
//        Message.creator(
//                new PhoneNumber(phone),
//                new PhoneNumber("+17632984563"),
//                "Your OTP code is: " + otp
//        ).create();
//    }
//
//    public boolean verifyOtp(String phone, String otp) {
//        String storedOtp = otpStorage.get(phone);
//        return storedOtp != null && storedOtp.equals(otp);
//    }
//}


package com.example.job_portal.Service;

import com.example.job_portal.Model.JobProvider;
import com.example.job_portal.Model.JobSeeker;
import com.example.job_portal.Repository.JobProviderRepository;
import com.example.job_portal.Repository.JobSeekerRepository;
import com.example.job_portal.Security.JWT;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthService {

    private HashMap<String, String> otpStorage = new HashMap<>();
    private Random random = new SecureRandom();

    @Autowired
    private JobSeekerRepository jobSeekerRepository;

    @Autowired
    private JobProviderRepository jobProviderRepository;

    // ------------------ JobSeeker SignIn ------------------
    public String jobSeekerLogin(String mobileNumber) {
        String trimmed = mobileNumber.trim();
        Optional<JobSeeker> result = jobSeekerRepository.findByPhoneNumber(trimmed);

        if (result.isPresent()) {
            JobSeeker user = result.get();
            String token = JWT.generateToken(user.getSeekerId(), user.getPhoneNumber());
            System.out.println("in service"+token);
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return token;
        } else {
            throw new RuntimeException("User not found with phone number: " + mobileNumber);
        }
    }

    // ------------------ JobProvider SignIn ------------------
    public String jobProviderLogin(String mobileNumber) {
        String trimmed = mobileNumber.trim();
        Optional<JobProvider> result = jobProviderRepository.findByPhoneNumber(trimmed);

        if (result.isPresent()) {
            JobProvider user = result.get();
            String token = JWT.generateToken(user.getProviderId(), user.getPhoneNumber());

            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return token;
        } else {
            throw new RuntimeException("Provider not found with phone number: " + mobileNumber);
        }
    }

    // ------------------ JobProvider SignUp ------------------
    public String createProvider(JobProvider provider) {
        String trimmed = provider.getPhoneNumber().trim();
        Optional<JobProvider> result = jobProviderRepository.findByPhoneNumber(trimmed);

        if (!result.isPresent()) {
            // Save and get the saved entity
            JobProvider savedProvider = jobProviderRepository.save(provider);

            // Generate token using the saved entity
            String token = JWT.generateToken(savedProvider.getProviderId(), savedProvider.getPhoneNumber());
            return token;
        } else {
            throw new RuntimeException("Provider already present");
        }
    }

    // ------------------ JobSeeker SignUp ------------------
    public String createJobSeeker(JobSeeker jobSeeker) {
        String trimmed = jobSeeker.getPhoneNumber().trim();
        Optional<JobSeeker> result = jobSeekerRepository.findByPhoneNumber(trimmed);
        System.out.println("hey im in auth seeker");

        if (!result.isPresent()) {
            // Save and get the saved entity
            JobSeeker savedSeeker = jobSeekerRepository.save(jobSeeker);

            // Generate token using the saved entity
            String token = JWT.generateToken(savedSeeker.getSeekerId(), savedSeeker.getPhoneNumber());
            System.out.println(token);
            return token;
        } else {
            throw new RuntimeException("Seeker already present");
        }
    }

    // ------------------ OTP ------------------
    public String generateOtp(String phone) {
        String otp = String.format("%06d", random.nextInt(1000000));
        otpStorage.put(phone, otp);
        return otp;
    }

    public void sendOtp(String phone, String otp) {
        Twilio.init("AC5be52185a743c608ed8e179d0401e84d",
                "9405eb659bb15a6ee02ce66f27816791");

        phone = "+91" + phone;

        Message.creator(
                new PhoneNumber(phone),
                new PhoneNumber("+17632984563"),
                "Your OTP code is: " + otp
        ).create();
    }

    public boolean verifyOtp(String phone, String otp) {
        String storedOtp = otpStorage.get(phone);
        return storedOtp != null && storedOtp.equals(otp);
    }
}