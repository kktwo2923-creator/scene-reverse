package a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class wi0 {
    public static final uh0 v = new uh0(2, 0);
    public static int w;
    public static sl1 x;
    public static View y;

    /* renamed from: a, reason: collision with root package name */
    public final Context f678a;
    public final SharedPreferences b;
    public final View c;
    public final TextView d;
    public final View e;
    public final View f;
    public final View g;
    public final TextView h;
    public final ql i;
    public final l41 j;
    public final Handler k;
    public boolean l;
    public ep1 m;
    public String n;
    public long o;
    public final kl p;
    public final WindowManager.LayoutParams q;
    public final WindowManager r;
    public String s;
    public final ip1 t;
    public k41 u;

    public wi0(Context context) {
        xk1.A(context, "context");
        int i = hk0.t;
        Context a2 = uh0.a(context);
        this.f678a = a2;
        this.b = a2.getSharedPreferences("monitor", 0);
        View inflate = LayoutInflater.from(a2).inflate(R.layout.fw_threads, (ViewGroup) null);
        xk1.z(inflate, "from(mContext).inflate(R.layout.fw_threads, null)");
        this.c = inflate;
        View findViewById = inflate.findViewById(R.id.fw_title);
        xk1.z(findViewById, "view.findViewById(R.id.fw_title)");
        this.d = (TextView) findViewById;
        View findViewById2 = inflate.findViewById(R.id.fw_back);
        xk1.z(findViewById2, "view.findViewById(R.id.fw_back)");
        this.e = findViewById2;
        View findViewById3 = inflate.findViewById(R.id.fw_thread_list);
        xk1.z(findViewById3, "view.findViewById(R.id.fw_thread_list)");
        this.f = findViewById3;
        View findViewById4 = inflate.findViewById(R.id.fw_thread_detail);
        xk1.z(findViewById4, "view.findViewById(R.id.fw_thread_detail)");
        this.g = findViewById4;
        View findViewById5 = inflate.findViewById(R.id.fw_thread_detail_info);
        xk1.z(findViewById5, "view.findViewById(R.id.fw_thread_detail_info)");
        this.h = (TextView) findViewById5;
        fq fqVar = Scene.e;
        this.i = new ql(nv1.u(), 14);
        this.j = new l41();
        this.k = new Handler(Looper.getMainLooper());
        this.n = "Threads";
        this.o = 1000L;
        kl klVar = new kl(a2, new p20(12, this));
        this.p = klVar;
        this.q = uh0.j(a2, 8388659);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.fw_threads);
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setAdapter(klVar);
        findViewById2.setOnClickListener(new ti0(this, 0));
        Object systemService = a2.getSystemService("window");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.r = (WindowManager) systemService;
        this.s = "";
        this.t = new ip1();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(wi0 wi0Var, kz kzVar) {
        vi0 vi0Var;
        int i;
        Integer Z1;
        Integer Z12;
        Integer Z13;
        Integer Z14;
        Integer Z15;
        Integer Z16;
        Integer Z17;
        Integer Z18;
        ArrayList arrayList;
        int i2;
        String str;
        wi0Var.getClass();
        if (kzVar instanceof vi0) {
            vi0Var = (vi0) kzVar;
            int i3 = vi0Var.i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vi0Var.i = i3 - Integer.MIN_VALUE;
                Object obj = vi0Var.g;
                Object obj2 = m00.c;
                i = vi0Var.i;
                ur1 ur1Var = ur1.f627a;
                int i4 = 1;
                if (i != 0) {
                    xk1.B1(obj);
                    k41 k41Var = null;
                    if (wi0Var.l) {
                        ep1 ep1Var = wi0Var.m;
                        if (ep1Var != null) {
                            int i5 = ep1Var.f135a;
                            wi0Var.j.getClass();
                            String str2 = "";
                            f30 f30Var = f30.f142a;
                            String M = f30.M("adb-monitor-t", String.valueOf(i5), null);
                            if (!xk1.g(M, "error") && M.length() != 0) {
                                try {
                                    int i6 = 0;
                                    List w2 = am1.w2(am1.D2(M).toString(), new String[]{"|"}, 0, 6);
                                    k41 k41Var2 = new k41();
                                    k41Var2.b = "";
                                    int i7 = -1;
                                    k41Var2.g = -1;
                                    k41Var2.h = "";
                                    k41Var2.i = "";
                                    String str3 = (String) ww.z2(w2, 0);
                                    k41Var2.f302a = (str3 == null || (Z18 = yl1.Z1(str3)) == null) ? 0 : Z18.intValue();
                                    String str4 = (String) ww.z2(w2, 1);
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    k41Var2.b = str4;
                                    String str5 = (String) ww.z2(w2, 2);
                                    k41Var2.c = (str5 == null || (Z17 = yl1.Z1(str5)) == null) ? 0 : Z17.intValue();
                                    String str6 = (String) ww.z2(w2, 3);
                                    k41Var2.d = (str6 == null || (Z16 = yl1.Z1(str6)) == null) ? 0 : Z16.intValue();
                                    String str7 = (String) ww.z2(w2, 4);
                                    k41Var2.e = (str7 == null || (Z15 = yl1.Z1(str7)) == null) ? 0 : Z15.intValue();
                                    String str8 = (String) ww.z2(w2, 5);
                                    k41Var2.f = (str8 == null || (Z14 = yl1.Z1(str8)) == null) ? 0 : Z14.intValue();
                                    String str9 = (String) ww.z2(w2, 6);
                                    if (str9 != null && (Z13 = yl1.Z1(str9)) != null) {
                                        i7 = Z13.intValue();
                                    }
                                    k41Var2.g = i7;
                                    String str10 = (String) ww.z2(w2, 7);
                                    if (str10 == null) {
                                        str10 = "";
                                    }
                                    k41Var2.h = str10;
                                    String str11 = (String) ww.z2(w2, 8);
                                    if (str11 != null) {
                                        str2 = str11;
                                    }
                                    k41Var2.i = str2;
                                    String str12 = (String) ww.z2(w2, 9);
                                    k41Var2.j = (str12 == null || (Z12 = yl1.Z1(str12)) == null) ? 0 : Z12.intValue();
                                    String str13 = (String) ww.z2(w2, 10);
                                    if (str13 != null && (Z1 = yl1.Z1(str13)) != null) {
                                        i6 = Z1.intValue();
                                    }
                                    k41Var2.k = i6;
                                    k41Var = k41Var2;
                                } catch (Exception unused) {
                                }
                            }
                        }
                        wi0Var.k.post(new zb(k41Var, 23, wi0Var));
                        return ur1Var;
                    }
                    int i8 = w;
                    ip1 ip1Var = wi0Var.t;
                    if (i8 > 0) {
                        if (ip1Var.f254a != i8) {
                            ip1Var.c.clear();
                        }
                        ip1Var.f254a = i8;
                        ip1Var.b = null;
                        vi0Var.f = wi0Var;
                        vi0Var.i = 1;
                        obj = ip1Var.a(15, vi0Var);
                        if (obj == obj2) {
                            return obj2;
                        }
                        arrayList = (ArrayList) obj;
                    } else {
                        String str14 = jt0.j;
                        ip1Var.getClass();
                        xk1.A(str14, "targetApp");
                        if (!xk1.g(ip1Var.b, str14)) {
                            ip1Var.c.clear();
                        }
                        ip1Var.b = str14;
                        ip1Var.f254a = 1;
                        vi0Var.f = wi0Var;
                        vi0Var.i = 2;
                        obj = ip1Var.a(15, vi0Var);
                        if (obj == obj2) {
                            return obj2;
                        }
                        arrayList = (ArrayList) obj;
                    }
                } else if (i == 1) {
                    wi0Var = vi0Var.f;
                    xk1.B1(obj);
                    arrayList = (ArrayList) obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    wi0Var = vi0Var.f;
                    xk1.B1(obj);
                    arrayList = (ArrayList) obj;
                }
                ed1 ed1Var = new ed1();
                i2 = w;
                if (i2 <= 0) {
                    str = "#[" + i2 + "]" + wi0Var.s;
                } else {
                    str = jt0.j;
                }
                ed1Var.c = str;
                wi0Var.k.post(new tq0(arrayList, ed1Var, wi0Var, i4));
                return ur1Var;
            }
        }
        vi0Var = new vi0(wi0Var, kzVar);
        Object obj3 = vi0Var.g;
        Object obj22 = m00.c;
        i = vi0Var.i;
        ur1 ur1Var2 = ur1.f627a;
        int i42 = 1;
        if (i != 0) {
        }
        ed1 ed1Var2 = new ed1();
        i2 = w;
        if (i2 <= 0) {
        }
        ed1Var2.c = str;
        wi0Var.k.post(new tq0(arrayList, ed1Var2, wi0Var, i42));
        return ur1Var2;
    }

    public final void b() {
        sl1 sl1Var = x;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        x = null;
        d();
        View view = y;
        if (view != null) {
            Object systemService = view.getContext().getSystemService("window");
            xk1.y(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).removeViewImmediate(y);
            y = null;
        }
    }

    public final void c(String str, int i) {
        xk1.A(str, "pName");
        b();
        if (i > 0) {
            w = i;
            this.s = str;
        } else {
            w = 0;
            this.s = "";
        }
        if (v.h()) {
            return;
        }
        d();
        View view = this.c;
        WindowManager.LayoutParams layoutParams = this.q;
        hk0 hk0Var = new hk0(view, layoutParams, this.r, this.b, "thread_x", "thread_y", null, null, 448);
        hk0Var.c();
        View view2 = this.c;
        this.r.addView(view2, layoutParams);
        hk0Var.a();
        view2.setOnTouchListener(new oh0(hk0Var, 2));
        view2.findViewById(R.id.close).setOnClickListener(new ti0(this, 1));
        y = view2;
        e();
    }

    public final void d() {
        this.m = null;
        this.l = false;
        this.g.setVisibility(8);
        this.f.setVisibility(0);
        this.e.setVisibility(8);
        this.d.setText(this.n);
        this.o = 1000L;
        e();
    }

    public final void e() {
        sl1 sl1Var = x;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        x = null;
        x = q30.K0(q30.b(za0.b), null, new ui0(this, null), 3);
    }
}
