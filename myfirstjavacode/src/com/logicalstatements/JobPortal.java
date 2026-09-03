package com.logicalstatements;

import java.util.Scanner;

public class JobPortal {

	public static void main(String[] args) {
		System.out.println("---------welcome to our online Job Portal--------------");

		Scanner sc = new Scanner(System.in);

		System.out.println("enter your name");
		String name = sc.next();

		System.out.println("enter your higher qualification");
		String qual = sc.next();

		System.out.println("enter your years of experience:");
		double yoe = sc.nextDouble();

		System.out.println("enter your current location");
		String loc = sc.next();

		if (qual.equalsIgnoreCase("B.Tech")) {
			System.out.println("your qualification matched our profile");

			if (yoe >= 2 && yoe <= 5) {
				System.out.println("your experience matched this job");

				System.out.println("enter your current ctc:");
				double ctc1 = sc.nextDouble();

				System.out.println("enter your expected ctc:");
				double ctc2 = sc.nextDouble();

				if (ctc1 <= 8) {
					System.out.println("salary is within the our company budget");

					System.out.println("do you know java(yes/no)");
					String java = sc.next();

					System.out.println("do you know sql(yes/no)");
					String sql = sc.next();

					System.out.println("do you know react(yes/no)");
					String react = sc.next();

					System.out.println("do you angular(yes/no)");
					String angular = sc.next();

					System.out.println("do you know html(yes/no)");
					String html = sc.next();

					if (java.equalsIgnoreCase(java)) {
						System.out.println("matched our job skills");

						if (sql.equalsIgnoreCase(sql)) {
							System.out.println("matched our job skills");

							if (react.equalsIgnoreCase(react)) {
								System.out.println("matched our job skills");

								if (angular.equalsIgnoreCase(angular)) {
									System.out.println("matched our job skills");

									if (html.equalsIgnoreCase(html)) {
										System.out.println("matched our job skills");

										System.out.println("are you willing to relocated(yes/no)");
										String reloc = sc.next();

										if (reloc.equalsIgnoreCase(reloc)) {
											System.out.println("accepted your relocated");

											System.out.print("Enter notice period in days: ");
											int noticePeriod = sc.nextInt();

											if (noticePeriod <= 30) {
												System.out.println("Notice period accepted.");

												System.out.println("Are you available for interview? (yes/no): ");
												String interview = sc.next();

												if (interview.equalsIgnoreCase("yes")) {
													System.out.println("that's grate!!");
													
													System.out.println("Are you selected by HR? (yes/no): ");
		                                                String selected = sc.next();

		                                                if (selected.equalsIgnoreCase("yes")) {
		                                                    System.out.println("Congratulations! You are selected for HR Round.");
		                                                } else {

		                                                    System.out.println("Profile not selected by HR.");
		                                                }
		                                                System.out.println("Congratulations " + name + "! Your profile has been shortlisted for HR discussion.");
												} else {
													System.out.println("Interview not available. Profile kept on hold.");
												}
											} else {
												System.out.println("we are looking for immediate joiner or minimum 30 days notice period is accepted");
											}
										} else {
											System.out.println("sorry we are looking for relocated");
										}
									} else {
										System.out.println("this skill is required");
									}
								} else {
									System.out.println("this skill is required");
								}
							} else {
								System.out.println("this skill is required");
							}
						} else {
							System.out.println("this skill is required");
						}
					} else {
						System.out.println("the skill is required");
					}
				} else {
					System.out.println("Expected CTC exceeds company budget.");
				}
			} else {
				System.out.println("Experience requirement not satisfied. Required: 2-5 years.");
			}

		} else {
			System.out.println("your qualification does not matched this job");
		}

		sc.close();
	}

}
