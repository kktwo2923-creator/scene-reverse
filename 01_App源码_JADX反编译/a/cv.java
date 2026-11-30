package a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Timer;

/* loaded from: classes.dex */
public final class cv implements tu0 {
    public static final nv1 g = new nv1(20, 0);
    public static int h;
    public final fv c;
    public Long d;
    public long e;
    public final ql f;

    public cv(Context context) {
        long j;
        xk1.A(context, "context");
        fv f = fv.f();
        this.c = f;
        h = f.i();
        f.n();
        Cursor rawQuery = ((SQLiteDatabase) f.d).rawQuery("select time from records order by time desc limit 1", new String[0]);
        try {
            if (rawQuery.moveToNext()) {
                j = Long.valueOf(rawQuery.getLong(0));
                rawQuery.close();
            } else {
                rawQuery.close();
                j = 0L;
            }
            this.d = j;
            this.f = new ql("Analyser-Charge", new bv(0, this));
        } catch (Throwable th) {
            if (rawQuery != null) {
                try {
                    rawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        int ordinal = ne0Var.ordinal();
        return ordinal == 0 || ordinal == 1 || ordinal == 4 || ordinal == 5;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0064, code lost:
    
        if ((r2 - r12.longValue()) <= 60000) goto L28;
     */
    @Override // a.tu0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        int ordinal = ne0Var.ordinal();
        if (ordinal != 0) {
            ql qlVar = this.f;
            if (ordinal != 1) {
                if (ordinal == 4) {
                    if (jt0.i == 2) {
                        qlVar.S(5000L, 1000L);
                        return;
                    }
                    return;
                } else if (ordinal != 5) {
                    return;
                }
            }
            this.e = System.currentTimeMillis();
            Timer timer = (Timer) qlVar.f;
            if (timer != null) {
                timer.cancel();
            }
            qlVar.f = null;
            return;
        }
        fv fvVar = this.c;
        int h2 = fvVar.h();
        long currentTimeMillis = System.currentTimeMillis();
        int i = jt0.f;
        if (i == -1 || i == h2) {
            Long l = this.d;
            if (l == null || l.longValue() != 0) {
                Long l2 = this.d;
                xk1.z(l2, "lastUpdate");
            }
            long j = this.e;
            if (j == 0 || currentTimeMillis - j <= 5000) {
                return;
            }
        }
        h = fvVar.m();
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
    }
}
