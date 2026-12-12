package oop_94079_mariamakarioswirabektidamian.week14

class EmailNotifier : NotificationService {

    override fun sendNotification(message: String) {
        println("Email terkirim: $message")
    }
}