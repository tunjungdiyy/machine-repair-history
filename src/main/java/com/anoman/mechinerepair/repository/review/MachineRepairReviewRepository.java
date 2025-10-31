package com.anoman.mechinerepair.repository.review;

import com.anoman.mechinerepair.model.review.MachineRepairReview;

import java.util.List;

public interface MachineRepairReviewRepository {

    List<MachineRepairReview> reviewMesin(Long from, Long to);

    List<MachineRepairReview> findbyStatus(String status, Long from, Long to);

    List<MachineRepairReview> findByCategoryMachine(String categoryName, Long from, Long to);

    List<MachineRepairReview> findByCategoryAndStatus(String status, String categoryName, Long from, Long to);



}
