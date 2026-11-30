package com.omarea.vtools;

import a.ls1;
import a.xk1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.omarea.vtools.services.BootService;

/* loaded from: classes.dex */
public final class ReceiverBoot extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f801a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        xk1.A(context, "context");
        xk1.A(intent, "intent");
        if (f801a) {
            return;
        }
        f801a = true;
        if (true ^ new ls1(context).a()) {
            return;
        }
        try {
            context.startForegroundService(new Intent(context, (Class<?>) BootService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
