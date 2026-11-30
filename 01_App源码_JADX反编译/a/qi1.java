package a;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qi1 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f489a;
    public long b;

    public static final boolean a(qi1 qi1Var) {
        Object systemService = qi1Var.f489a.getSystemService("keyguard");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.KeyguardManager");
        KeyguardManager keyguardManager = (KeyguardManager) systemService;
        try {
            if (keyguardManager.isKeyguardLocked() || keyguardManager.inKeyguardRestrictedInputMode()) {
                return true;
            }
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.j, null);
            jt0.l = true;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
    
        r2 = java.lang.System.currentTimeMillis();
        r6.b = java.lang.System.currentTimeMillis();
        a.q30.K0(a.q30.b(a.za0.b), null, new a.pi1(r2, r6, null), 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003f, code lost:
    
        if (r8.equals("android.intent.action.SCREEN_ON") == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r8.equals("android.intent.action.USER_UNLOCKED") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -2128145023:
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        this.b = System.currentTimeMillis();
                        ArrayList arrayList = ge0.f180a;
                        ge0.a(ne0.k, null);
                        jt0.l = false;
                        break;
                    }
                    break;
                case -1454123155:
                    break;
                case 823795052:
                    if (action.equals("android.intent.action.USER_PRESENT")) {
                        this.b = System.currentTimeMillis();
                        ArrayList arrayList2 = ge0.f180a;
                        ge0.a(ne0.j, null);
                        jt0.l = true;
                        break;
                    }
                    break;
                case 833559602:
                    break;
            }
        }
        goAsync.finish();
    }
}
