package com.fdmgroup.CVGenerator;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class DatabaseCredentials {
	
	private final String tokenScriptPath = "C:\\Users\\felix\\Documents\\FDM\\CV_Generator\\cv-generator-backend-new\\MySQL-Course-Login.ps1";
	private final String databaseUrl = "jdbc:mysql://fdmt-mysql-uks-mysqlcourse-001.mysql.database.azure.com:3306/cvgeneratorpod";
	private final String username = "Felix.Boegge@fdmgroup.com";

}
