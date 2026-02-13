////package com.policy.controller;
////
////import com.policy.dto.*;
////import com.policy.service.PolicyService;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/policies")
////public class PolicyController {
////
////    private final PolicyService policyService;
////
////    public PolicyController(PolicyService policyService) {
////        this.policyService = policyService;
////    }
////    
////    @GetMapping
////    public ResponseEntity<List<PolicyResponse>> getAllPolicies() {
////        return ResponseEntity.ok(policyService.getAllPolicies());
////    }
////
////
////    @PostMapping
////    public ResponseEntity<PolicyResponse> createPolicy(
////            @RequestBody PolicyRequest request) {
////
////        return ResponseEntity.ok(policyService.createPolicy(request));
////    }
////
////    @PostMapping("/activate")
////    public ResponseEntity<String> activatePolicy(
////            @RequestBody PolicyActivationRequest request) {
////
////        return ResponseEntity.ok(policyService.activatePolicy(request));
////    }
////
////    @GetMapping("/user/{userId}")
////    public ResponseEntity<List<PolicyResponse>> getPoliciesByUser(
////            @PathVariable Long userId) {
////
////        return ResponseEntity.ok(policyService.getPoliciesByUser(userId));
////    }
////
////    @GetMapping("/{id}")
////    public ResponseEntity<PolicyResponse> getPolicyById(
////            @PathVariable Long id) {
////
////        return ResponseEntity.ok(policyService.getPolicyById(id));
////    }
////}
//
//package com.policy.controller;
//
//import com.policy.dto.*;
//import com.policy.service.PolicyService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/policies")
//public class PolicyController {
//
//    private final PolicyService policyService;
//
//    public PolicyController(PolicyService policyService) {
//        this.policyService = policyService;
//    }
//
//    // Get all policies (User view)
//    @GetMapping
//    public ResponseEntity<List<PolicyResponse>> getAllPolicies() {
//        return ResponseEntity.ok(policyService.getAllPolicies());
//    }
//
//    // Admin creates policy
//    @PostMapping
//    public ResponseEntity<PolicyResponse> createPolicy(
//            @RequestBody PolicyRequest request) {
//
//        return ResponseEntity.ok(policyService.createPolicy(request));
//    }
//
//    // Get policy by ID
//    @GetMapping("/{id}")
//    public ResponseEntity<PolicyResponse> getPolicyById(
//            @PathVariable Long id) {
//
//        return ResponseEntity.ok(policyService.getPolicyById(id));
//    }
//}


package com.policy.controller;

import com.policy.model.Policy;
import com.policy.service.PolicyService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @PostMapping
    public Policy createPolicy(@RequestBody Policy policy) {
        return policyService.createPolicy(policy);
    }

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }

    @GetMapping("/{id}")
    public Policy getPolicy(@PathVariable Long id) {
        return policyService.getPolicyById(id);
    }
    
    @PutMapping("/{id}")
    public Policy updatePolicy(@PathVariable Long id,
                               @RequestBody Policy policy) {
        return policyService.updatePolicy(id, policy);
    }

    @DeleteMapping("/{id}")
    public void deletePolicy(@PathVariable Long id) {
        policyService.deletePolicy(id);
    }

}

