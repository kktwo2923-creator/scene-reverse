package com.omarea.scene_mode;

import a.ga1;
import a.kh1;
import android.service.notification.StatusBarNotification;
import com.omarea.model.SceneConfigInfo;

/* loaded from: classes.dex */
public final class NotificationListenerService extends android.service.notification.NotificationListenerService {
    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification) {
        SceneConfigInfo sceneConfigInfo;
        super.onNotificationPosted(statusBarNotification);
        if (statusBarNotification != null && statusBarNotification.isClearable()) {
            ga1 ga1Var = kh1.m;
            kh1 kh1Var = kh1.p;
            if (kh1Var == null || (sceneConfigInfo = kh1Var.i) == null || !sceneConfigInfo.disNotice) {
                return;
            }
            try {
                int i = statusBarNotification.getNotification().flags;
                cancelNotification(statusBarNotification.getKey());
            } catch (Exception unused) {
            }
        }
    }
}
