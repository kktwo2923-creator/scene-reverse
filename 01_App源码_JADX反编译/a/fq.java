package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;

/* loaded from: classes.dex */
public final class fq extends a41 implements tu0 {
    public static final /* synthetic */ int E = 0;
    public final kh1 A;
    public Timer B;
    public final hm1 C;
    public sl1 D;
    public String s;
    public String t;
    public String u;
    public final SharedPreferences v;
    public final SharedPreferences w;
    public final ArrayList x;
    public boolean y;
    public long z;

    public fq(Context context) {
        xk1.A(context, "context");
        this.t = "com.android.systemui";
        this.u = "";
        fq fqVar = Scene.e;
        this.v = nv1.u().getSharedPreferences("powercfg", 0);
        this.w = nv1.u().getSharedPreferences("scene_black_list_spf", 0);
        this.x = new ArrayList();
        ga1 ga1Var = kh1.m;
        fv fvVar = new fv(nv1.u(), 2);
        kh1 kh1Var = kh1.p;
        if (kh1Var != null) {
            kh1Var.c = "com.android.systemui";
            kh1Var.k();
            kh1Var.l();
            kh1Var.i = null;
            kh1Var.f.L();
            kh1.p = null;
        }
        kh1 kh1Var2 = new kh1(context, fvVar);
        kh1.p = kh1Var2;
        this.A = kh1Var2;
        this.C = new hm1(nv1.u());
        this.C = new hm1(nv1.u());
        if (this.y) {
            zl.f(true);
        }
        c00 c00Var = za0.b;
        aq aqVar = new aq(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        c00Var = i != 0 ? c00Var2 : c00Var;
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, aqVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, aqVar);
        ArrayList arrayList = ge0.f180a;
        ge0.c(this);
    }

    public static boolean g() {
        fq fqVar = Scene.e;
        return nv1.E().getBoolean("dynamic_control", false) && !nv1.E().getBoolean("daemon_auto", false);
    }

    @Override // a.tu0
    public final boolean eventFilter(ne0 ne0Var) {
        int ordinal = ne0Var.ordinal();
        return ordinal == 0 || ordinal == 1 || ordinal == 7 || ordinal == 8 || ordinal == 9 || ordinal == 18 || ordinal == 19;
    }

    public final void f(String str) {
        String str2;
        rw b;
        if (str == null || xk1.g(str, this.t)) {
            return;
        }
        this.t = str;
        if (g()) {
            rw b2 = a41.b();
            if (b2 != null && b2.b) {
                fq fqVar = Scene.e;
                if (nv1.E().getBoolean("pedestal_mode", false)) {
                    str2 = a41.m;
                    if (!xk1.g(str2, a41.o) && (!xk1.g(this.u, str2) || (b = a41.b()) == null || b.f526a)) {
                        this.u = str2;
                        e(str2, str, "dynamic");
                        return;
                    }
                }
            }
            SharedPreferences sharedPreferences = this.v;
            String string = sharedPreferences.getString(str, null);
            if (string == null) {
                str2 = sharedPreferences.getString("*", a41.l);
                xk1.x(str2);
            } else {
                str2 = string;
            }
            if (!xk1.g(str2, a41.o)) {
                this.u = str2;
                e(str2, str, "dynamic");
                return;
            }
        }
        fq fqVar2 = Scene.e;
        if (nv1.E().getBoolean("daemon_auto", false)) {
            return;
        }
        ql qlVar = a41.c;
        qlVar.getClass();
        qlVar.e = str;
        ArrayList arrayList = ge0.f180a;
        ge0.a(ne0.t, null);
    }

    public final void h() {
        fq fqVar = Scene.e;
        Resources resources = nv1.u().getResources();
        sn snVar = new sn(21);
        ArrayList arrayList = this.x;
        arrayList.clear();
        String[] stringArray = resources.getStringArray(R.array.config_powercfg_force_igoned);
        xk1.z(stringArray, "res.getStringArray(R.arr…ig_powercfg_force_igoned)");
        vw.r2(arrayList, stringArray);
        arrayList.addAll(new n1(nv1.u(), 6).c());
        if (this.v.getAll().isEmpty()) {
            snVar.x();
        }
        if (nv1.E().getBoolean("dynamic_control", false)) {
            if (!a41.d()) {
                nv1.E().edit().putBoolean("dynamic_control", false).apply();
            } else {
                ga1.r();
                c();
            }
        }
    }

    public final void i() {
        this.z = System.currentTimeMillis();
        this.A.o();
        if (kh1.n.length() > 0) {
            q30.K0(q30.b(za0.b), null, new bh1(2, null), 3);
        }
        sl1 sl1Var = this.D;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        if (!this.y) {
            this.y = true;
            j();
        }
        if (!g() || this.u.length() <= 0) {
            return;
        }
        this.s = null;
        this.t = null;
        ArrayList arrayList = ge0.f180a;
        ge0.a(ne0.r, null);
    }

    @Override // a.tu0
    public final boolean isAsync() {
        return false;
    }

    public final void j() {
        if (this.B == null && this.y && !this.C.r()) {
            Timer timer = new Timer("ProcessPolling", true);
            timer.schedule(new eq(timer, this), 1000L, 6 * 1000);
            this.B = timer;
        }
    }

    public final void k() {
        try {
            Timer timer = this.B;
            if (timer != null) {
                xk1.x(timer);
                timer.cancel();
                Timer timer2 = this.B;
                xk1.x(timer2);
                timer2.purge();
                this.B = null;
            }
        } catch (Exception unused) {
        }
    }

    @Override // a.tu0
    public final void onReceive(ne0 ne0Var, HashMap hashMap) {
        int ordinal = ne0Var.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            String str = this.t;
            this.t = "com.android.systemui";
            f(str);
            return;
        }
        if (ordinal == 7) {
            i();
            return;
        }
        kh1 kh1Var = this.A;
        if (ordinal == 8) {
            fq fqVar = Scene.e;
            if (new hm1(nv1.u()).r()) {
                long currentTimeMillis = System.currentTimeMillis() - this.z;
                if (0 > currentTimeMillis || currentTimeMillis >= 100) {
                    this.y = false;
                    this.z = System.currentTimeMillis();
                    kh1Var.f.L();
                    this.D = q30.K0(q30.b(za0.b), null, new cq(this, null), 3);
                    return;
                }
                return;
            }
            return;
        }
        if (ordinal == 9) {
            ym1 ym1Var = jt0.c;
            String b = jt0.b();
            if (!this.y && !this.C.r()) {
                i();
            }
            if (xk1.g(this.s, b) || this.x.contains(b) || this.w.contains(b)) {
                return;
            }
            if (this.s == null) {
                this.s = "com.android.systemui";
            }
            f(b);
            ga1 ga1Var = kh1.m;
            kh1Var.g(b, false);
            this.s = b;
            return;
        }
        if (ordinal == 18) {
            q30.K0(q30.b(za0.b), null, new bq(this, null), 3);
            return;
        }
        if (ordinal == 19 && hashMap != null && hashMap.containsKey("app")) {
            if (g() && this.y && hashMap.containsKey("mode")) {
                Object obj = hashMap.get("mode");
                String obj2 = obj != null ? obj.toString() : null;
                Object obj3 = hashMap.get("app");
                String obj4 = obj3 != null ? obj3.toString() : null;
                if (obj2 != null && obj4 != null && xk1.g(obj4, this.t)) {
                    this.u = obj2;
                    e(obj2, obj4, "dynamic");
                }
            }
            if (kh1Var.c.length() > 0) {
                kh1Var.g(kh1Var.c, true);
            }
        }
    }

    @Override // a.tu0
    public final void onSubscribe() {
    }

    @Override // a.tu0
    public final void onUnsubscribe() {
        kh1 kh1Var = this.A;
        kh1Var.c = "com.android.systemui";
        kh1Var.k();
        kh1Var.l();
        kh1Var.i = null;
        kh1Var.f.L();
        kh1.p = null;
        zl zlVar = zl.c;
        zl.e();
        k();
    }
}
