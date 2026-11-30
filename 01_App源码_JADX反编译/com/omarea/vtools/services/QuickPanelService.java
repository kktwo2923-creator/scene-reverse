package com.omarea.vtools.services;

import a.fq;
import a.nt;
import a.nv1;
import a.uh0;
import a.wf1;
import a.zl;
import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.omarea.Scene;

/* loaded from: classes.dex */
public final class QuickPanelService extends Service {
    public static final /* synthetic */ int d = 0;
    public boolean c;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        stopForeground(2);
        zl zlVar = zl.c;
        nt ntVar = new nt(2);
        fq fqVar = Scene.e;
        nv1.M(ntVar);
        Scene.g.postDelayed(ntVar, 800L);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int i3 = 2;
        try {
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
            nt ntVar = new nt(i3);
            fq fqVar = Scene.e;
            nv1.M(ntVar);
            Scene.g.postDelayed(ntVar, 800L);
            if (!this.c) {
                boolean k = uh0.k(this, new wf1(29, this));
                this.c = k;
                if (!k) {
                    stopSelf(i2);
                }
            }
            return 2;
        } catch (Exception unused) {
            uh0.k(this, null);
            stopSelf(i2);
            return 2;
        }
    }
}
