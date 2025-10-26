package com.anoman.mechinerepair.repository.review;

import com.anoman.mechinerepair.model.review.MachineRepairReview;

import java.util.List;

public interface MachineRepairReviewRepository {

    List<MachineRepairReview> reviewMesin();

    List<MachineRepairReview> findbyStatus(String status);

    List<MachineRepairReview> findByCategoryMachine(String categoryName);

    List<MachineRepairReview> findByCategoryAndStatus(String status, String categoryName);

}
