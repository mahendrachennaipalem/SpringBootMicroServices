package com.mukundagroup;

public class OrderProcessing {
   
	public OrderProcessing(NotificationService Notify) {
		// TODO Auto-generated constructor stub
		 Notify.send();
	}
	private static void send(NotificationService notification)
	{
		notification.send();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		EmailNotificationImpl emailNotification = new EmailNotificationImpl();
		NotificationService   emailNotify       = new EmailNotificationImpl();
		//send(emailNotification);
		//emailNotification.send();
		
		//Directly call
		SmsNotificationImpl smsNotificationImpl = new SmsNotificationImpl();
		//smsNotificationImpl.send();
		
		NotificationService smsNotify = new SmsNotificationImpl();
		
		//Using static keyword
		//send(smsNotificationImpl);		
		
		SendNotification sendNotification = new SendNotification();
		
		sendNotification.send(emailNotification);
		sendNotification.send(smsNotificationImpl);
		
		//Using constructor 
		OrderProcessing processEmail = new OrderProcessing(emailNotify);
	}
}
