package com.example.ToDoList.model;

import java.time.LocalDate;

import org.springframework.stereotype.Repository;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "notes")
public class Note {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int noteId;

	private String userName;

	private String password;

	private String Title;

	@Column(name = "content", columnDefinition = "TEXT")
	private String content;
	
	private LocalDate dateAdded;

	private LocalDate dateModified;

	@Enumerated(EnumType.STRING)
	private Priority priority = Priority.NORMAL;

	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private Status status;

	public enum Priority {
		HIGH, MEDIUM, LOW, NORMAL
	}
	
	public enum Status{
		TO_DO,IN_PROGRESS,Completed
	}

}
