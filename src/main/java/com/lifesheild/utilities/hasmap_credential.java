package com.lifesheild.utilities;

import java.util.HashMap;

public class hasmap_credential 
{
  public static HashMap<String, String> getCredential()
  {
	  HashMap<String, String> map=new HashMap<String, String>();
	  map.put("Insurance Advisor (IRDAI IC-38)","advisor@lifeshieldindia.in:Adv#2026");
	  return map;
  }
  
  public static String getUsername(String role)
  {
	  String username = getCredential().get(role).split(":")[0];
	  return username;
  }
  
  public static String getPassword(String role)
  {
	  String password = getCredential().get(role).split(":")[0];
	  return password;
  }
}
