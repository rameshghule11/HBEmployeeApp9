package com.vmte9.configuration;

import javax.security.auth.login.Configuration;

import com.mysql.cj.xdevapi.SessionFactory;

public class HibernateConfig {

	public  static SessionFactory getConfiguration() {
		
		Configuration cfg=new Configuration();
		cfg.configure();
		
		SessionFactory sf=cfg.buildSessionFactory();
		return sf;
	}
}
