package a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.BatteryManager;
import com.omarea.Scene;
import com.omarea.model.BatteryStatus;
import java.util.HashMap;
import java.util.Timer;

/* loaded from: classes.dex */
public final class a91 implements tu0 {
    public static final nv1 i = new nv1(21, 0);
    public static int j;
    public final fv c;
    public final ql d;
    public final hm1 e;
    public boolean f;
    public long g;
    public int h;

    public a91(Context context) {
        long j2;
        xk1.A(context, "context");
        fv g = fv.g();
        this.c = g;
        j = g.i();
        this.d = new ql("Analyser-Power", new bv(1, this));
        this.e = new hm1(context);
        this.f = true;
        g.n();
        Cursor rawQuery = ((SQLiteDatabase) g.d).rawQuery("select max(time) AS current from records", new String[0]);
        try {
            if (rawQuery.moveToNext()) {
                j2 = rawQuery.getLong(0);
                rawQuery.close();
            } else {
                rawQuery.close();
                j2 = 0;
            }
            this.g = j2;
            this.h = g.h();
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

    public final void a() {
        this.f = false;
        j = this.c.m();
    }

    public final void b() {
        ym1 ym1Var = jt0.c;
        int i2 = jt0.i;
        if (i2 == 5 || i2 == 1) {
            jt0.i();
            ym1 ym1Var2 = jt0.d;
            jt0.f = ((BatteryManager) ym1Var2.a()).getIntProperty(4);
            int intProperty = ((BatteryManager) ym1Var2.a()).getIntProperty(6);
            if (intProperty != 1) {
                jt0.i = intProperty;
            }
        } else {
            jt0.i();
        }
        if (jt0.a()) {
            return;
        }
        boolean s = this.e.s();
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - this.g;
        if (j2 > 86400000 || (j2 > 30000 && jt0.f > this.h)) {
            a();
        }
        this.g = currentTimeMillis;
        this.h = jt0.f;
        if (Math.abs(jt0.h) > 60000) {
            a();
            if (pc0.b) {
                return;
            }
            fq fqVar = Scene.e;
            new pc0(nv1.u()).a(true);
            return;
        }
        BatteryStatus batteryStatus = new BatteryStatus();
        batteryStatus.time = currentTimeMillis;
        batteryStatus.session = j;
        batteryStatus.temperature = jt0.f292a;
        batteryStatus.status = jt0.i;
        batteryStatus.current = (int) jt0.h;
        double f = jt0.f();
        if (f > 0.0d) {
            batteryStatus.voltage = f;
        }
        batteryStatus.screenOn = s;
        batteryStatus.capacity = jt0.f;
        batteryStatus.packageName = jt0.j;
        ql qlVar = a41.c;
        batteryStatus.mode = ga1.k();
        fv fvVar = this.c;
        fvVar.n();
        try {
            ((SQLiteDatabase) fvVar.d).execSQL("insert into records(time, session, temperature, status, mode, current, voltage, package, screen_on, capacity) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{"" + batteryStatus.time, Integer.valueOf(batteryStatus.session), Double.valueOf(batteryStatus.temperature), Integer.valueOf(batteryStatus.status), batteryStatus.mode, Integer.valueOf(batteryStatus.current), Double.valueOf(batteryStatus.voltage), batteryStatus.packageName, Integer.valueOf(batteryStatus.screenOn ? 1 : 0), Integer.valueOf(batteryStatus.capacity)});
        } catch (Exception unused) {
        }
        this.f = true;
        if (s) {
            return;
        }
        ql qlVar2 = this.d;
        Timer timer = (Timer) qlVar2.f;
        if (timer != null) {
            timer.cancel();
        }
        qlVar2.f = null;
    }

    public final void c() {
        ql qlVar = this.d;
        if (((Timer) qlVar.f) == null && this.e.s() && qlVar.S(1000L, 3000L)) {
            jt0.g(5000L);
        }
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        int ordinal = ne0Var.ordinal();
        return ordinal == 0 || ordinal == 1 || ordinal == 4 || ordinal == 5 || ordinal == 7 || ordinal == 8;
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return true;
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        int ordinal = ne0Var.ordinal();
        if (ordinal == 0) {
            a();
            return;
        }
        if (ordinal == 1) {
            if (this.f) {
                a();
            }
            c();
            return;
        }
        if (ordinal != 4) {
            if (ordinal == 5) {
                a();
                return;
            } else if (ordinal == 7) {
                c();
                return;
            } else {
                if (ordinal != 8) {
                    return;
                }
                b();
                return;
            }
        }
        ym1 ym1Var = jt0.c;
        int i2 = jt0.i;
        if (i2 == 3 || i2 == 4) {
            c();
        } else if (this.f) {
            a();
        }
    }

    @Override // a.tu0
    public final void onSubscribe() {
        c();
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
        ql qlVar = this.d;
        Timer timer = (Timer) qlVar.f;
        if (timer != null) {
            timer.cancel();
        }
        qlVar.f = null;
    }
}
