package com.omarea.vtools.activities;

import a.a11;
import a.a41;
import a.a90;
import a.am1;
import a.b7;
import a.c00;
import a.c7;
import a.d7;
import a.e7;
import a.ex0;
import a.f;
import a.f30;
import a.f7;
import a.fd1;
import a.fq;
import a.ga1;
import a.gu1;
import a.j40;
import a.kz;
import a.ls0;
import a.lx0;
import a.m00;
import a.mj1;
import a.ms;
import a.mz;
import a.nv1;
import a.o6;
import a.p00;
import a.p5;
import a.p6;
import a.q30;
import a.ql;
import a.r6;
import a.rt;
import a.sd0;
import a.sl1;
import a.sq;
import a.u6;
import a.ud0;
import a.ur1;
import a.v6;
import a.va1;
import a.wk1;
import a.ww;
import a.x6;
import a.xk1;
import a.y01;
import a.y1;
import a.y6;
import a.za0;
import a.zx0;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.common.ui.OverScrollView;
import com.omarea.model.CpuClusterStatus;
import com.omarea.model.CpuStatus;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;

/* loaded from: classes.dex */
public final class ActivityCpuControl extends p5 {
    public static final /* synthetic */ ex0[] J;
    public boolean B;
    public CpuStatus C;
    public Timer I;
    public String u;
    public int v;
    public int w;
    public boolean y;
    public final gu1 d = xk1.o(this, R.id.cpu_apply_boot);
    public final gu1 e = xk1.o(this, R.id.cpu_apply_onboot);
    public final gu1 f = xk1.o(this, R.id.cpu_cluster_list);
    public final gu1 g = xk1.o(this, R.id.cpu_cores);
    public final gu1 h = xk1.o(this, R.id.cpu_cpuctl);
    public final gu1 i = xk1.o(this, R.id.cpu_sched);
    public final gu1 j = xk1.o(this, R.id.cpu_stune);
    public final gu1 k = xk1.o(this, R.id.cpuset_bg);
    public final gu1 l = xk1.o(this, R.id.cpuset_foreground);
    public final gu1 m = xk1.o(this, R.id.cpuset_system_bg);
    public final gu1 n = xk1.o(this, R.id.cpuset_top_app);
    public final gu1 o = xk1.o(this, R.id.gpu_governor);
    public final gu1 p = xk1.o(this, R.id.gpu_max_freq);
    public final gu1 q = xk1.o(this, R.id.gpu_min_freq);
    public final gu1 r = xk1.o(this, R.id.gpu_params);
    public final gu1 s = xk1.o(this, R.id.nav_more);
    public final gu1 t = xk1.o(this, R.id.root);
    public final ArrayList x = new ArrayList();
    public String[] z = {""};
    public String[] A = {""};
    public CpuStatus D = new CpuStatus();
    public final HashMap E = new HashMap();
    public String[] F = new String[0];
    public final rt G = new rt();
    public final ls0 H = new ls0();

    static {
        va1 va1Var = new va1(ActivityCpuControl.class, "cpu_apply_boot", "getCpu_apply_boot()Lcom/omarea/ui/BlurViewLinearLayout;");
        fd1.f150a.getClass();
        J = new ex0[]{va1Var, new va1(ActivityCpuControl.class, "cpu_apply_onboot", "getCpu_apply_onboot()Landroid/widget/Switch;"), new va1(ActivityCpuControl.class, "cpu_cluster_list", "getCpu_cluster_list()Landroid/widget/LinearLayout;"), new va1(ActivityCpuControl.class, "cpu_cores", "getCpu_cores()Landroid/widget/GridLayout;"), new va1(ActivityCpuControl.class, "cpu_cpuctl", "getCpu_cpuctl()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpu_sched", "getCpu_sched()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpu_stune", "getCpu_stune()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpuset_bg", "getCpuset_bg()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpuset_foreground", "getCpuset_foreground()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpuset_system_bg", "getCpuset_system_bg()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "cpuset_top_app", "getCpuset_top_app()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "gpu_governor", "getGpu_governor()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "gpu_max_freq", "getGpu_max_freq()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "gpu_min_freq", "getGpu_min_freq()Landroid/widget/TextView;"), new va1(ActivityCpuControl.class, "gpu_params", "getGpu_params()Lcom/omarea/ui/BlurView;"), new va1(ActivityCpuControl.class, "nav_more", "getNav_more()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityCpuControl.class, "root", "getRoot()Lcom/omarea/common/ui/OverScrollView;")};
    }

    public static void B(TextView textView, String str) {
        if (textView == null || xk1.g(textView.getText(), str)) {
            return;
        }
        textView.setText(str);
    }

    public static ArrayList D(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = str;
            mj1Var.c = str;
            arrayList.add(mj1Var);
        }
        return new ArrayList(arrayList);
    }

    public static String E(String str) {
        if (str.length() <= 3) {
            return str;
        }
        String substring = str.substring(0, str.length() - 3);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring.concat(" MHz");
    }

    public static String F(String str) {
        if (str.length() == 0) {
            return "";
        }
        if (str.length() <= 3) {
            return str;
        }
        String substring = str.substring(0, str.length() - 3);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring.concat(" MHz");
    }

    public static final String p(ActivityCpuControl activityCpuControl, boolean[] zArr) {
        activityCpuControl.getClass();
        StringBuilder sb = new StringBuilder();
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            if (zArr[i]) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(i);
            }
        }
        String sb2 = sb.toString();
        xk1.z(sb2, "stringBuilder.toString()");
        return sb2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(10:5|6|7|(1:(1:(6:11|12|13|(1:15)|17|18)(2:20|21))(2:22|23))(10:28|29|30|(2:31|(3:33|(2:35|36)(1:38)|37)(1:39))|40|(1:42)|43|(1:(3:46|(1:48)|49)(1:54))(1:55)|50|(2:52|53))|24|(2:26|27)|13|(0)|17|18))|57|6|7|(0)(0)|24|(0)|13|(0)|17|18) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0143 A[Catch: Exception -> 0x0146, TRY_LEAVE, TryCatch #0 {Exception -> 0x0146, blocks: (B:12:0x002d, B:13:0x013f, B:15:0x0143, B:23:0x003c, B:24:0x0112, B:29:0x0044, B:33:0x004b, B:35:0x0057, B:37:0x0063, B:40:0x0084, B:42:0x0088, B:43:0x00b6, B:46:0x00c6, B:48:0x00d0, B:50:0x00e9, B:54:0x00dc, B:55:0x00e7), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r9v2, types: [a.ud0] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(ActivityCpuControl activityCpuControl, kz kzVar) {
        e7 e7Var;
        Object obj;
        int i;
        rt rtVar;
        ?? r9;
        y01 y01Var;
        f7 f7Var;
        ls0 ls0Var = activityCpuControl.H;
        if (kzVar instanceof e7) {
            e7Var = (e7) kzVar;
            int i2 = e7Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e7Var.i = i2 - Integer.MIN_VALUE;
                Object obj2 = e7Var.g;
                obj = m00.c;
                i = e7Var.i;
                if (i != 0) {
                    xk1.B1(obj2);
                    int i3 = activityCpuControl.v;
                    int i4 = 0;
                    while (true) {
                        rtVar = activityCpuControl.G;
                        if (i4 >= i3) {
                            break;
                        }
                        int i5 = i4 + 1;
                        if (activityCpuControl.D.clusters.size() < i5) {
                            activityCpuControl.D.clusters.add(new CpuClusterStatus());
                        }
                        CpuClusterStatus cpuClusterStatus = activityCpuControl.D.clusters.get(i4);
                        rtVar.getClass();
                        cpuClusterStatus.min_freq = rt.k(i4);
                        cpuClusterStatus.max_freq = rt.j(i4);
                        cpuClusterStatus.governor = rt.m(i4);
                        i4 = i5;
                    }
                    if (activityCpuControl.y) {
                        CpuStatus cpuStatus = activityCpuControl.D;
                        String[] strArr = activityCpuControl.z;
                        String h = ls0Var.h();
                        xk1.z(h, "gpuUtils.minFreq");
                        cpuStatus.gpuMinFreq = v(h, strArr);
                        CpuStatus cpuStatus2 = activityCpuControl.D;
                        String[] strArr2 = activityCpuControl.z;
                        String g = ls0Var.g();
                        xk1.z(g, "gpuUtils.maxFreq");
                        cpuStatus2.gpuMaxFreq = v(g, strArr2);
                        activityCpuControl.D.adrenoGovernor = ls0.d();
                    }
                    CpuStatus cpuStatus3 = activityCpuControl.D;
                    rtVar.getClass();
                    boolean[] g2 = rt.g();
                    int length = g2.length;
                    if (length == 0) {
                        r9 = ud0.c;
                    } else if (length != 1) {
                        r9 = new ArrayList(g2.length);
                        for (boolean z : g2) {
                            r9.add(Boolean.valueOf(z));
                        }
                    } else {
                        r9 = xk1.D0(Boolean.valueOf(g2[0]));
                    }
                    cpuStatus3.coreOnline = new ArrayList<>((Collection) r9);
                    e7Var.f = activityCpuControl;
                    e7Var.i = 1;
                    obj2 = lx0.f363a.f(new String[]{"/dev/cpuset/background/cpus", "/dev/cpuset/system-background/cpus", "/dev/cpuset/foreground/cpus", "/dev/cpuset/restricted/cpus", "/dev/cpuset/top-app/cpus"}, e7Var);
                    if (obj2 == obj) {
                        return obj;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        activityCpuControl = e7Var.f;
                        xk1.B1(obj2);
                        if (activityCpuControl.u != null) {
                            activityCpuControl.C();
                        }
                        return ur1.f627a;
                    }
                    activityCpuControl = e7Var.f;
                    xk1.B1(obj2);
                }
                String[] strArr3 = (String[]) obj2;
                CpuStatus cpuStatus4 = activityCpuControl.D;
                cpuStatus4.cpusetBg = strArr3[0];
                cpuStatus4.cpusetSysBg = strArr3[1];
                cpuStatus4.cpusetFg = strArr3[2];
                cpuStatus4.cpusetRestricted = strArr3[3];
                cpuStatus4.cpusetTop = strArr3[4];
                j40 j40Var = za0.f763a;
                y01Var = a11.f10a;
                f7Var = new f7(activityCpuControl, null);
                e7Var.f = activityCpuControl;
                e7Var.i = 2;
                if (q30.L1(y01Var, f7Var, e7Var) == obj) {
                    return obj;
                }
                if (activityCpuControl.u != null) {
                }
                return ur1.f627a;
            }
        }
        e7Var = new e7(activityCpuControl, kzVar);
        Object obj22 = e7Var.g;
        obj = m00.c;
        i = e7Var.i;
        if (i != 0) {
        }
        String[] strArr32 = (String[]) obj22;
        CpuStatus cpuStatus42 = activityCpuControl.D;
        cpuStatus42.cpusetBg = strArr32[0];
        cpuStatus42.cpusetSysBg = strArr32[1];
        cpuStatus42.cpusetFg = strArr32[2];
        cpuStatus42.cpusetRestricted = strArr32[3];
        cpuStatus42.cpusetTop = strArr32[4];
        j40 j40Var2 = za0.f763a;
        y01Var = a11.f10a;
        f7Var = new f7(activityCpuControl, null);
        e7Var.f = activityCpuControl;
        e7Var.i = 2;
        if (q30.L1(y01Var, f7Var, e7Var) == obj) {
        }
        if (activityCpuControl.u != null) {
        }
        return ur1.f627a;
    }

    public static String v(String str, String[] strArr) {
        try {
            if (sq.Z1(strArr, str)) {
                return str;
            }
            int i = 0;
            String str2 = (strArr.length == 0) ^ true ? strArr[0] : "";
            int length = strArr.length;
            while (i < length) {
                String str3 = strArr[i];
                if (Integer.parseInt(str3) > Integer.parseInt(str)) {
                    break;
                }
                i++;
                str2 = str3;
            }
            return str2;
        } catch (Exception unused) {
            return str;
        }
    }

    public static ArrayList y(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = E(str);
            mj1Var.c = str;
            arrayList.add(mj1Var);
        }
        return arrayList;
    }

    public static ArrayList z(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = F(str);
            mj1Var.c = str;
            arrayList.add(mj1Var);
        }
        return arrayList;
    }

    public final void A() {
        p00 p00Var = new p00(getContext());
        String str = this.u;
        String str2 = p00Var.c;
        if (str == null) {
            if (!((Switch) this.e.a(J[1])).isChecked()) {
                p00Var.i(null, str2);
                return;
            }
        }
        ArrayList<CpuClusterStatus> arrayList = this.D.clusters;
        if (arrayList != null) {
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    xk1.A1();
                    throw null;
                }
                this.G.getClass();
                ((CpuClusterStatus) obj).governor_params = mz.P(rt.n(i));
                i = i2;
            }
        }
        CpuStatus cpuStatus = this.D;
        String str3 = this.u;
        if (str3 != null) {
            str2 = str3;
        }
        if (!p00Var.i(cpuStatus, str2)) {
            Toast.makeText(getContext(), getString(R.string.perf_save_fail), 0).show();
        } else if (this.u != null) {
            p00Var.l();
        }
    }

    public final void C() {
        try {
            Timer timer = this.I;
            if (timer != null) {
                xk1.x(timer);
                timer.cancel();
                this.I = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void G() {
        ex0[] ex0VarArr;
        try {
            int i = this.v;
            int i2 = 0;
            while (true) {
                ex0VarArr = J;
                if (i2 >= i) {
                    break;
                }
                if (this.D.clusters.size() > i2) {
                    View findViewWithTag = ((LinearLayout) this.f.a(ex0VarArr[2])).findViewWithTag("cluster_" + i2);
                    TextView textView = (TextView) findViewWithTag.findViewById(R.id.cluster_min_freq);
                    TextView textView2 = (TextView) findViewWithTag.findViewById(R.id.cluster_max_freq);
                    TextView textView3 = (TextView) findViewWithTag.findViewById(R.id.cluster_governor);
                    CpuClusterStatus cpuClusterStatus = this.D.clusters.get(i2);
                    xk1.x(cpuClusterStatus);
                    CpuClusterStatus cpuClusterStatus2 = cpuClusterStatus;
                    String str = cpuClusterStatus2.min_freq;
                    xk1.z(str, "status.min_freq");
                    B(textView, E(str));
                    String str2 = cpuClusterStatus2.max_freq;
                    xk1.z(str2, "status.max_freq");
                    B(textView2, E(str2));
                    String str3 = cpuClusterStatus2.governor;
                    xk1.z(str3, "status.governor");
                    B(textView3, str3);
                }
                i2++;
            }
            if (this.y) {
                TextView textView4 = (TextView) this.q.a(ex0VarArr[13]);
                String str4 = this.D.gpuMinFreq;
                xk1.z(str4, "status.gpuMinFreq");
                textView4.setText(F(str4));
                TextView textView5 = (TextView) this.p.a(ex0VarArr[12]);
                String str5 = this.D.gpuMaxFreq;
                xk1.z(str5, "status.gpuMaxFreq");
                textView5.setText(F(str5));
                ((TextView) this.o.a(ex0VarArr[11])).setText(this.D.adrenoGovernor);
            }
            int i3 = this.w;
            for (int i4 = 0; i4 < i3; i4++) {
                CheckBox checkBox = (CheckBox) this.x.get(i4);
                Boolean bool = this.D.coreOnline.get(i4);
                xk1.z(bool, "status.coreOnline[i]");
                checkBox.setChecked(bool.booleanValue());
            }
            ((TextView) this.k.a(ex0VarArr[7])).setText(this.D.cpusetBg);
            ((TextView) this.m.a(ex0VarArr[9])).setText(this.D.cpusetSysBg);
            ((TextView) this.l.a(ex0VarArr[8])).setText(this.D.cpusetFg);
            ((TextView) this.n.a(ex0VarArr[10])).setText(this.D.cpusetTop);
        } catch (Exception unused) {
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_cpu_control);
        setBackArrow();
        if (getIntent().hasExtra("cpuModeName")) {
            this.u = getIntent().getStringExtra("cpuModeName");
        }
        ((OverScrollView) this.t.a(J[16])).setVisibility(8);
        c00 c00Var = za0.b;
        b7 b7Var = new b7(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, b7Var) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, b7Var);
        fq fqVar = Scene.e;
        if (nv1.E().getBoolean("dynamic_control", false) && this.u == null) {
            q30.K0(q30.b(a11.f10a), null, new c7(this, null), 3);
            return;
        }
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            this.G.getClass();
            String[] p = rt.p();
            if (p.length > 0) {
                q30.K0(q30.b(a11.f10a), null, new d7(this, p, null), 3);
            }
        }
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C();
        A();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onStart() {
        String str;
        super.onStart();
        if (this.u == null) {
            str = getString(R.string.menu_core_control);
        } else {
            String string = getString(R.string.perf_custom);
            ql qlVar = a41.c;
            str = string + "[" + ga1.o(this.u) + "]";
        }
        setTitle(str);
        if ((this.C == null || this.u == null) && this.I == null) {
            Timer timer = new Timer("ActivityCPUController");
            timer.schedule(new ms(3, this), 300L, 1000L);
            this.I = timer;
        }
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onStop() {
        super.onStop();
        C();
    }

    public final void r(int i) {
        View inflate = View.inflate(getContext(), R.layout.layout_cpu_cluster, null);
        ((LinearLayout) this.f.a(J[2])).addView(inflate);
        ((TextView) inflate.findViewById(R.id.cluster_title)).setText("CPU - Cluster " + i);
        inflate.setTag("cluster_" + i);
        TextView textView = (TextView) inflate.findViewById(R.id.cluster_min_freq);
        TextView textView2 = (TextView) inflate.findViewById(R.id.cluster_max_freq);
        TextView textView3 = (TextView) inflate.findViewById(R.id.cluster_governor);
        View findViewById = inflate.findViewById(R.id.cluster_governor_params);
        View findViewById2 = inflate.findViewById(R.id.cluster_time_in_state);
        textView.setOnClickListener(new o6(this, i, 1));
        textView2.setOnClickListener(new o6(this, i, 2));
        textView3.setOnClickListener(new o6(this, i, 3));
        findViewById.setOnClickListener(new o6(this, i, 4));
        findViewById2.setOnClickListener(new o6(this, i, 5));
    }

    public final void s() {
        ex0[] ex0VarArr = J;
        ((TextView) this.k.a(ex0VarArr[7])).setOnClickListener(new p6(this, 2));
        ((TextView) this.m.a(ex0VarArr[9])).setOnClickListener(new p6(this, 3));
        ((TextView) this.l.a(ex0VarArr[8])).setOnClickListener(new p6(this, 4));
        ((TextView) this.n.a(ex0VarArr[10])).setOnClickListener(new p6(this, 5));
    }

    public final void t(String str, v6 v6Var) {
        if (str.length() > 0) {
            ArrayList arrayList = new ArrayList();
            int i = this.w;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(Boolean.FALSE);
            }
            if (str.length() != 0 && !xk1.g(str, "error")) {
                for (String str2 : am1.w2(str, new String[]{","}, 0, 6)) {
                    if (am1.d2(str2, "-")) {
                        try {
                            List w2 = am1.w2(str2, new String[]{"-"}, 0, 6);
                            int parseInt = Integer.parseInt((String) w2.get(0));
                            int parseInt2 = Integer.parseInt((String) w2.get(1));
                            if (parseInt <= parseInt2) {
                                while (true) {
                                    if (parseInt < arrayList.size()) {
                                        arrayList.set(parseInt, Boolean.TRUE);
                                    }
                                    if (parseInt != parseInt2) {
                                        parseInt++;
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        int parseInt3 = Integer.parseInt(str2);
                        if (parseInt3 < arrayList.size()) {
                            arrayList.set(parseInt3, Boolean.TRUE);
                        }
                    }
                }
            }
            boolean[] N2 = ww.N2(arrayList);
            String string = getString(R.string.perf_choose_cores);
            xk1.z(string, "getString(R.string.perf_choose_cores)");
            ArrayList arrayList2 = new ArrayList();
            int i3 = this.w;
            for (int i4 = 0; i4 < i3; i4++) {
                mj1 mj1Var = new mj1();
                mj1Var.f378a = wk1.d("Cpu", i4);
                if (i4 < N2.length) {
                    mj1Var.d = N2[i4];
                }
                arrayList2.add(mj1Var);
            }
            a90 a90Var = new a90(getThemeMode().f553a, arrayList2, true, new y1(2, new u6(v6Var, this)), 7);
            a90Var.t0 = string;
            a90Var.Z();
            a90Var.W(getSupportFragmentManager(), "cpu-control");
        }
    }

    public final void u() {
        ex0[] ex0VarArr = J;
        int i = 1;
        int i2 = 8;
        int i3 = 6;
        try {
            int i4 = this.v;
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                r(i6);
            }
            if (this.y) {
                ((TextView) this.q.a(ex0VarArr[13])).setOnClickListener(new p6(this, i3));
                ((TextView) this.p.a(ex0VarArr[12])).setOnClickListener(new p6(this, 7));
                ((TextView) this.o.a(ex0VarArr[11])).setOnClickListener(new p6(this, i2));
            }
            ArrayList arrayList = this.x;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((CheckBox) arrayList.get(i7)).setOnClickListener(new o6(this, i7, i5));
            }
            s();
            ((Switch) this.e.a(ex0VarArr[1])).setOnClickListener(new p6(this, i5));
        } catch (Exception unused) {
        }
        if (this.u != null) {
            ((BlurViewLinearLayout) this.s.a(ex0VarArr[15])).setVisibility(8);
            return;
        }
        TextView textView = (TextView) this.h.a(ex0VarArr[4]);
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        q30.K0(q30.b(y01Var), null, new x6(textView, this, null), 3);
        q30.K0(q30.b(y01Var), null, new y6((TextView) this.j.a(ex0VarArr[6]), this, null), 3);
        ((TextView) this.i.a(ex0VarArr[5])).setOnClickListener(new p6(this, i));
    }

    public final String[] w(int i) {
        HashMap hashMap = this.E;
        String[] strArr = (String[]) hashMap.get(Integer.valueOf(i));
        if (strArr == null || strArr.length < 2) {
            Integer valueOf = Integer.valueOf(i);
            this.G.getClass();
            String[] c = rt.c(i);
            xk1.z(c, "cpuUtil.getAvailableFrequencies(cluster)");
            hashMap.put(valueOf, c);
        }
        Object obj = hashMap.get(Integer.valueOf(i));
        xk1.x(obj);
        return (String[]) obj;
    }

    public final void x(String str, ArrayList arrayList, int i, r6 r6Var) {
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            boolean z = true;
            char c = 1;
            if (!it.hasNext()) {
                a90 a90Var = new a90(getThemeMode().f553a, arrayList, false, new y1(c == true ? 1 : 0, r6Var), 7);
                a90Var.t0 = str;
                a90Var.Z();
                a90Var.W(getSupportFragmentManager(), "cpu-control");
                return;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                xk1.A1();
                throw null;
            }
            mj1 mj1Var = (mj1) next;
            if (i2 != i) {
                z = false;
            }
            mj1Var.d = z;
            i2 = i3;
        }
    }
}
