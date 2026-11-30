package com.omarea.scene_mode;

import a.uh0;
import a.xk1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.omarea.vtools.services.QuickPanelService;

/* loaded from: classes.dex */
public final class ReceiverSceneMode extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        xk1.A(context, "context");
        xk1.A(intent, "intent");
        int i = QuickPanelService.d;
        uh0.k(context, null);
    }
}
