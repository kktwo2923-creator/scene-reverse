package a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ns extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final Context f418a;
    public int b;
    public int c;
    public BatteryManager d;

    public ns(Context context) {
        xk1.A(context, "applicationContext");
        this.f418a = context;
        this.c = 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00db A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140 A[Catch: all -> 0x0042, Exception -> 0x0149, TRY_LEAVE, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fd A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010a A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x011b A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c A[Catch: all -> 0x0042, Exception -> 0x0149, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00bf A[Catch: all -> 0x0042, Exception -> 0x0149, TRY_LEAVE, TryCatch #2 {Exception -> 0x0149, all -> 0x0042, blocks: (B:7:0x001d, B:9:0x0029, B:21:0x0045, B:23:0x0051, B:24:0x005d, B:26:0x006d, B:29:0x0075, B:31:0x0081, B:33:0x0085, B:34:0x0098, B:35:0x00a2, B:45:0x00c7, B:47:0x00cb, B:49:0x00db, B:50:0x00df, B:52:0x00ee, B:53:0x00f5, B:54:0x00f9, B:56:0x013c, B:58:0x0140, B:62:0x00fd, B:65:0x0106, B:66:0x010a, B:69:0x0113, B:70:0x011b, B:73:0x0124, B:74:0x012c, B:77:0x0135, B:78:0x00bf, B:79:0x00b3, B:83:0x005b), top: B:6:0x001d }] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        int intExtra;
        int intExtra2;
        double intExtra3;
        double intExtra4;
        double d;
        xk1.A(context, "context");
        xk1.A(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        try {
            intExtra = intent.getIntExtra("status", 1);
            if (intExtra == 1) {
                int intExtra5 = intent.getIntExtra("plugged", -1);
                boolean z = intExtra5 == 2;
                boolean z2 = intExtra5 == 1;
                if (!z && !z2) {
                    intExtra = 3;
                }
                intExtra = 4;
            }
            intExtra2 = intent.getIntExtra("level", -1);
            intExtra3 = intent.hasExtra("temperature") ? intent.getIntExtra("temperature", -1) / 10.0f : jt0.f292a;
            intExtra4 = intent.getIntExtra("voltage", 0);
            if (intExtra4 > 1000.0d) {
                intExtra4 /= 1000.0d;
            }
            d = 100.0d;
        } catch (Exception unused) {
        } catch (Throwable th) {
            goAsync.finish();
            throw th;
        }
        if (intExtra4 <= 100.0d) {
            d = 10.0d;
            if (intExtra4 > 10.0d) {
            }
            if (intExtra2 == -1) {
                if (this.d == null) {
                    Object systemService = context.getApplicationContext().getSystemService("batterymanager");
                    xk1.y(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                    this.d = (BatteryManager) systemService;
                }
                BatteryManager batteryManager = this.d;
                xk1.x(batteryManager);
                intExtra2 = batteryManager.getIntProperty(4);
            }
            jt0.i = intExtra;
            jt0.f = intExtra2;
            if (jt0.g > 3.0d || intExtra4 != 3.0d) {
                jt0.g = intExtra4;
            }
            if (intExtra3 == -0.1d) {
                jt0.f292a = intExtra3;
            }
            ne0 ne0Var = ne0.c;
            if (intExtra != 1 && intExtra != this.c) {
                this.c = intExtra;
                if (!Integer.valueOf(intExtra).equals(2)) {
                    ge0.a(ne0Var, null);
                } else if (Integer.valueOf(intExtra).equals(5)) {
                    ArrayList arrayList = ge0.f180a;
                    ge0.a(ne0.h, null);
                }
            }
            switch (action.hashCode()) {
                case -1886648615:
                    if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        break;
                    } else {
                        ArrayList arrayList2 = ge0.f180a;
                        ge0.a(ne0.d, null);
                        break;
                    }
                case -1538406691:
                    if (!action.equals("android.intent.action.BATTERY_CHANGED")) {
                        break;
                    } else {
                        ArrayList arrayList3 = ge0.f180a;
                        ge0.a(ne0.g, null);
                        break;
                    }
                case 490310653:
                    if (!action.equals("android.intent.action.BATTERY_LOW")) {
                        break;
                    } else {
                        ArrayList arrayList4 = ge0.f180a;
                        ge0.a(ne0.e, null);
                        break;
                    }
                case 1019184907:
                    if (!action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        break;
                    } else {
                        ge0.a(ne0Var, null);
                        break;
                    }
            }
            if (this.b != intExtra2) {
                this.b = intExtra2;
                ArrayList arrayList5 = ge0.f180a;
                ge0.a(ne0.f, null);
            }
            goAsync.finish();
        }
        intExtra4 /= d;
        if (intExtra2 == -1) {
        }
        jt0.i = intExtra;
        jt0.f = intExtra2;
        if (jt0.g > 3.0d) {
        }
        jt0.g = intExtra4;
        if (intExtra3 == -0.1d) {
        }
        ne0 ne0Var2 = ne0.c;
        if (intExtra != 1) {
            this.c = intExtra;
            if (!Integer.valueOf(intExtra).equals(2)) {
            }
        }
        switch (action.hashCode()) {
            case -1886648615:
                break;
            case -1538406691:
                break;
            case 490310653:
                break;
            case 1019184907:
                break;
        }
        if (this.b != intExtra2) {
        }
        goAsync.finish();
    }
}
