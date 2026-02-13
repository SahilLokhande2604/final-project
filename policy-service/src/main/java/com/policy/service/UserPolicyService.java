////package com.policy.service;
////
////import com.policy.model.Policy;
////import com.policy.model.UserPolicy;
////import com.policy.repository.PolicyRepository;
////import com.policy.repository.UserPolicyRepository;
////import org.springframework.stereotype.Service;
////
////import java.time.LocalDateTime;
////import java.util.List;
////
////@Service
////public class UserPolicyService {
////
////    private final UserPolicyRepository userPolicyRepository;
////    private final PolicyRepository policyRepository;
////
////    public UserPolicyService(UserPolicyRepository userPolicyRepository,
////                             PolicyRepository policyRepository) {
////        this.userPolicyRepository = userPolicyRepository;
////        this.policyRepository = policyRepository;
////    }
////
////    public UserPolicy purchasePolicy(Long userId, Long policyId) {
////
////        Policy policy = policyRepository.findById(policyId)
////                .orElseThrow(() -> new RuntimeException("Policy not found"));
////
////        UserPolicy userPolicy = new UserPolicy();
////        userPolicy.setUserId(userId);
////        userPolicy.setPolicy(policy);
////        userPolicy.setStatus("PENDING_PAYMENT");
////        userPolicy.setPurchaseDate(LocalDateTime.now());
////
////        return userPolicyRepository.save(userPolicy);
////    }
////
////    public List<UserPolicy> getUserPolicies(Long userId) {
////        return userPolicyRepository.findByUserId(userId);
////    }
////}
//
//
//package com.policy.service;
//
//import com.policy.model.Policy;
//import com.policy.model.UserPolicy;
//import com.policy.repository.PolicyRepository;
//import com.policy.repository.UserPolicyRepository;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Service
//public class UserPolicyService {
//
//    private final UserPolicyRepository userPolicyRepository;
//    private final PolicyRepository policyRepository;
//
//    public UserPolicyService(UserPolicyRepository userPolicyRepository,
//                             PolicyRepository policyRepository) {
//        this.userPolicyRepository = userPolicyRepository;
//        this.policyRepository = policyRepository;
//    }
//
//    public UserPolicy purchasePolicy(Long userId, Long policyId) {
//
//        Policy policy = policyRepository.findById(policyId)
//                .orElseThrow(() -> new RuntimeException("Policy not found"));
//
//        UserPolicy userPolicy = new UserPolicy(
//                userId,
//                policy,
//                LocalDateTime.now(),
//                LocalDateTime.now().plusYears(1),
//                "ACTIVE"
//        );
//
//        return userPolicyRepository.save(userPolicy);
//    }
//
//    public List<UserPolicy> getUserPolicies(Long userId) {
//        return userPolicyRepository.findByUserId(userId);
//    }
//
////	public List<UserPolicy> getPoliciesByUserEmail(String email) {
////		// TODO Auto-generated method stub
////		return userPolicyRepository.findByUsername(email);
////	}
//}


package com.policy.service;

import com.policy.model.Policy;
import com.policy.model.UserPolicy;
import com.policy.repository.PolicyRepository;
import com.policy.repository.UserPolicyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserPolicyService {

    private final UserPolicyRepository userPolicyRepository;
    private final PolicyRepository policyRepository;

    public UserPolicyService(UserPolicyRepository userPolicyRepository,
                             PolicyRepository policyRepository) {
        this.userPolicyRepository = userPolicyRepository;
        this.policyRepository = policyRepository;
    }

    public UserPolicy purchasePolicy(String username, Long policyId) {

        Policy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));

        UserPolicy userPolicy = new UserPolicy(
                username,
                policy,
                LocalDateTime.now(),
                LocalDateTime.now().plusYears(1),
                "ACTIVE"
        );

        return userPolicyRepository.save(userPolicy);
    }

    public List<UserPolicy> getUserPolicies(String username) {
        return userPolicyRepository.findByUsername(username);
    }
}
