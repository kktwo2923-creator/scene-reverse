package com.omarea.vtools.services;

import a.g51;
import a.xk1;
import a.zl;
import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

/* loaded from: classes.dex */
public final class KeepAliveService extends Service {
    public static boolean c;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        xk1.A(intent, "intent");
        throw new g51("An operation is not implemented: Return the communication channel to the service.");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        c = false;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        c = true;
        zl zlVar = zl.c;
        zl.c();
        Notification notification = zl.e;
        if (!zl.d || notification == null) {
            notification = zl.b();
        }
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(256, notification, 1073741824);
        } else {
            startForeground(256, notification);
        }
        return super.onStartCommand(intent, i, i2);
    }
}
