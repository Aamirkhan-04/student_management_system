package com.studentmanagementsystem.mapper;

import java.util.List;

import org.springframework.stereotype.Component;

import com.studentmanagementsystem.dto.marks.MarksRequestDTO;
import com.studentmanagementsystem.dto.marks.MarksResponseDTO;
import com.studentmanagementsystem.dto.marks.MarksUpdateDTO;
import com.studentmanagementsystem.entity.Enrollment;
import com.studentmanagementsystem.entity.Marks;
import com.studentmanagementsystem.entity.User;

@Component
public class MarksMapper {

    public Marks toEntity(MarksRequestDTO request, Enrollment enrollment,
            User enteredBy) {

        return toEntity(request.getAssessmentName(),
                request.getMaxMarks(),
                request.getObtainedMarks(),enrollment,enteredBy);
    }

    public Marks toEntity(String assessmentName,Double maxMarks,
            Double obtainedMarks,Enrollment enrollment,User enteredBy) {

        Marks marks = new Marks();

        marks.setEnrollment(enrollment);
        marks.setAssessmentName(assessmentName);
        marks.setMaxMarks(maxMarks);
        marks.setObtainMarks(obtainedMarks);
        marks.setEnteredBy(enteredBy);

        return marks;
    }

    public void updateEntity(
            Marks marks, MarksUpdateDTO request) {

        marks.setAssessmentName(request.getAssessmentName());
        marks.setMaxMarks(request.getMaxMarks());
        marks.setObtainMarks(request.getObtainedMarks());
    }

    public MarksResponseDTO toResponse(Marks marks) {

        Enrollment enrollment = marks.getEnrollment();

        return new MarksResponseDTO(
                marks.getId(),
                enrollment.getId(),
                enrollment.getStudent().getUser().getName(),
                enrollment.getCourse().getTitle(),
                marks.getAssessmentName(),
                marks.getMaxMarks(),
                marks.getObtainMarks(),
                marks.getEnteredBy().getName());
    }

    public List<MarksResponseDTO> toResponseList(
            List<Marks> marksList) {

        return marksList.stream()
                .map(this::toResponse)
                .toList();
    }
}