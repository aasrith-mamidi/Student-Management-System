package com.sms;

public class Result {
	private int resultId;
	private int studentId;
	private double marks;
	private double percentage;
	private String grade;
	public Result(int resultId, int studentId, double marks, double percentage, String grade) {
		super();
		this.resultId = resultId;
		this.studentId = studentId;
		this.marks = marks;
		this.percentage = percentage;
		this.grade = grade;
	}
	public int getResultId() {
		return resultId;
	}
	public void setResultId(int resultId) {
		this.resultId = resultId;
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	public double getPercentage() {
		return percentage;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	@Override
	public String toString() {
		return "Result [resultId=" + resultId + ", studentId=" + studentId + ", marks=" + marks + ", percentage="
				+ percentage + ", grade=" + grade + "]";
	}
	
	
}
