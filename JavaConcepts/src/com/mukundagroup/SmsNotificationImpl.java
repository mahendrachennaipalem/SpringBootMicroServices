package com.mukundagroup;

public class SmsNotificationImpl implements NotificationService{
	
	@Override
	public void send()
	{
		System.out.println("SMS Notification sent");
	}

}