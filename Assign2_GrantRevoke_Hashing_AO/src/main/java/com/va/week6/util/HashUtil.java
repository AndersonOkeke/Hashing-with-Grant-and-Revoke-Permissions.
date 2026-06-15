package com.va.week6.util;

import java.security.MessageDigest;

//================  MY Password Hashing Method is Done Here .................

public class HashUtil {
	
	  public static String getMD5(String password) {

	        try {

	            MessageDigest md =
	                    MessageDigest.getInstance("MD5");

	            byte[] hash =
	                    md.digest(password.getBytes());

	            StringBuilder sb =
	                    new StringBuilder();

	            for (byte b : hash) {
	                sb.append(
	                    String.format("%02x", b));
	            }

	            return sb.toString();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return null;
	    }

}
