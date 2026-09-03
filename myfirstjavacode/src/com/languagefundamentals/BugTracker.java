package com.languagefundamentals;

public class BugTracker {

	int bugId;
	String applicationName;
	String bugTitle;
	String severity;
	String priority;
	String status;
	String assignedDeveloper;

	int getBugid() {
		return bugId;
	}

	String getApplicationName() {
		return applicationName;
	}

	String getBugTitle() {
		return bugTitle;
	}

	String getseverity() {
		return severity;
	}

	String getPriority() {
		return priority;
	}

	String getstatus() {
		return status;
	}

	String getAssignedDeveloper() {
		return assignedDeveloper;
	}

	void assignToDeveloper(int bugid, String developerName) {
		this.bugId = bugid;
		assignedDeveloper = developerName;
		updateStatus("In Development");
	}

	void updateStatus(String newstatus) {
		status = newstatus;
	}

	void displayBugSummary() {
		System.out.println("Bug ID: " + getBugid());
		System.out.println("Application Name: " + getApplicationName());
		System.out.println("Bug Title: " + getBugTitle());
		System.out.println("Severity: " + getseverity());
		System.out.println("Priority: " + getPriority());
		System.out.println("Status: " + getstatus());
		System.out.println("Assigned Developer: " + getAssignedDeveloper());
		System.out.println("----------------------------");
	}

	public static void main(String[] args) {

		BugTracker b1 = new BugTracker();

		b1.bugId = 101;
		b1.applicationName = "Banking Application";
		b1.bugTitle = "Login Button Not Working";
		b1.severity = "High";
		b1.priority = "Medium";
		b1.status = "Open";
		b1.assignedDeveloper = "Not Assigned";

		b1.assignToDeveloper(101, "yamuna");

		b1.displayBugSummary();

		BugTracker b2 = new BugTracker();

		b2.bugId = 102;
		b2.applicationName = "Shopping Application";
		b2.bugTitle = "Payment Failure";
		b2.severity = "Critical";
		b2.priority = "High";
		b2.status = "Open";

		b2.assignToDeveloper(102, "vijaya");

		b2.displayBugSummary();
	}
}