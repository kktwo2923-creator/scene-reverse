package a;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.os.PowerManager;
import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Calendar;

/* loaded from: classes.dex */
public final class in extends kn {
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ nn d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(nn nnVar, ql qlVar) {
        super(nnVar);
        this.d = nnVar;
        this.e = qlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in(nn nnVar, Context context) {
        super(nnVar);
        this.d = nnVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // a.kn
    public final IntentFilter c() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ea, code lost:
    
        if (r1 < 22) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00d1, code lost:
    
        if (r1 != false) goto L51;
     */
    @Override // a.kn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d() {
        long j;
        boolean z;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!((PowerManager) obj).isPowerSaveMode()) {
                    break;
                }
                break;
            default:
                ql qlVar = (ql) obj;
                jr1 jr1Var = (jr1) qlVar.f;
                if (jr1Var.b <= System.currentTimeMillis()) {
                    Location q = q30.q((Context) qlVar.d, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? qlVar.q("network") : null;
                    Location q2 = q30.q((Context) qlVar.d, "android.permission.ACCESS_FINE_LOCATION") == 0 ? qlVar.q("gps") : null;
                    if (q2 == null || q == null ? q2 != null : q2.getTime() > q.getTime()) {
                        q = q2;
                    }
                    if (q == null) {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 >= 6) {
                            break;
                        }
                    } else {
                        jr1 jr1Var2 = (jr1) qlVar.f;
                        long currentTimeMillis = System.currentTimeMillis();
                        if (ir1.d == null) {
                            ir1.d = new ir1();
                        }
                        ir1 ir1Var = ir1.d;
                        ir1Var.a(currentTimeMillis - 86400000, q.getLatitude(), q.getLongitude());
                        ir1Var.a(currentTimeMillis, q.getLatitude(), q.getLongitude());
                        boolean z2 = ir1Var.c == 1;
                        long j2 = ir1Var.b;
                        long j3 = ir1Var.f257a;
                        ir1Var.a(currentTimeMillis + 86400000, q.getLatitude(), q.getLongitude());
                        long j4 = ir1Var.b;
                        if (j2 == -1 || j3 == -1) {
                            j = 43200000 + currentTimeMillis;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        jr1Var2.f290a = z2;
                        jr1Var2.b = j;
                        z = jr1Var.f290a;
                        break;
                    }
                } else {
                    z = jr1Var.f290a;
                    break;
                }
                break;
        }
        return 1;
    }

    @Override // a.kn
    public final void f() {
        int i = this.c;
        nn nnVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                nnVar.p(true, true);
                break;
            default:
                nnVar.p(true, true);
                break;
        }
    }
}
