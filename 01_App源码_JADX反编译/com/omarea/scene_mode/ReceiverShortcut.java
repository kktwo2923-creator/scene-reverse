package com.omarea.scene_mode;

import a.fq;
import a.ga1;
import a.kh1;
import a.nv1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.omarea.Scene;

/* loaded from: classes.dex */
public class ReceiverShortcut extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (intent == null || !intent.hasExtra("packageName") || (stringExtra = intent.getStringExtra("packageName")) == null || stringExtra.equals(context.getPackageName())) {
            return;
        }
        fq fqVar = Scene.e;
        if (nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28)) {
            ga1 ga1Var = kh1.m;
            ga1.s(stringExtra);
        } else {
            ga1 ga1Var2 = kh1.m;
            ga1.e(stringExtra);
        }
    }
}
