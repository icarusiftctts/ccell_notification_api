package com.example.controller;

import com.example.model.Notification;
import com.example.repository.FCMTokenRepo;
import com.example.repository.NotificationRepository;
import com.example.repository.TopicSubscriptionRepository;
import com.example.service.AuthService;
import com.example.service.FCMService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class NotificationControllerTest {

    private static final String SENDER = "sender@example.com";

    private final AuthService auth = mock(AuthService.class);
    private final NotificationRepository notifications = mock(NotificationRepository.class);
    private final FCMService fcm = mock(FCMService.class);
    private final NotificationController controller = new NotificationController(
            auth, notifications, fcm, mock(FCMTokenRepo.class), mock(TopicSubscriptionRepository.class));

    @Test
    void rejectsSendersWhoAreNotApproved() {
        when(auth.isAuthorized(SENDER)).thenReturn(false);

        var response = controller.postNotification(notification(null), SENDER);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        verify(notifications, never()).save(any());
        verifyNoInteractions(fcm);
    }

    @Test
    void savesAndBroadcastsWhenNoTopicIsGiven() {
        when(auth.isAuthorized(SENDER)).thenReturn(true);
        Notification notification = notification(null);

        var response = controller.postNotification(notification, SENDER);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(notification.getDatePosted());
        verify(notifications).save(notification);
        verify(fcm).sendPushAll("Title", "Message");
    }

    @Test
    void sendsToTheTopicWhenOneIsGiven() {
        when(auth.isAuthorized(SENDER)).thenReturn(true);

        controller.postNotification(notification("events"), SENDER);

        verify(fcm).sendToTopic("events", "Title", "Message");
    }

    private static Notification notification(String topic) {
        Notification notification = new Notification();
        notification.setTitle("Title");
        notification.setMessage("Message");
        notification.setTargetTopic(topic);
        return notification;
    }
}
