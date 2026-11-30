package com.omarea.vtools.activities;

import a.a11;
import a.au1;
import a.av0;
import a.be;
import a.cd1;
import a.d4;
import a.dl1;
import a.ex0;
import a.f30;
import a.fd1;
import a.fe;
import a.fq;
import a.ge;
import a.gu1;
import a.he;
import a.ho0;
import a.ie;
import a.je;
import a.jt0;
import a.jw0;
import a.ke;
import a.kq1;
import a.kx;
import a.kz;
import a.le;
import a.lr0;
import a.lw0;
import a.lx0;
import a.m00;
import a.me;
import a.mj1;
import a.mz;
import a.ne;
import a.nv1;
import a.od;
import a.p4;
import a.p5;
import a.pv0;
import a.q30;
import a.qt;
import a.qv0;
import a.rq;
import a.rt;
import a.sq;
import a.ud0;
import a.ur1;
import a.va1;
import a.vd;
import a.vz;
import a.w81;
import a.wk1;
import a.ww;
import a.x81;
import a.xk1;
import a.xw0;
import a.xx0;
import a.y01;
import a.y61;
import a.y81;
import a.yd;
import a.ym1;
import a.za0;
import a.zb;
import a.zj;
import android.content.ContentValues;
import android.database.Cursor;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.Tags;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurView;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.BlurViewRelativeLayout;
import com.omarea.ui.bench.CyclesPowerView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerBench;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ActivityPowerBench extends p5 {
    public static final /* synthetic */ ex0[] U;
    public final gu1 A;
    public final gu1 B;
    public final gu1 C;
    public final gu1 D;
    public final ym1 E;
    public final rt F;
    public final String G;
    public final ArrayList H;
    public x81 I;
    public final int J;
    public lw0 K;
    public final ym1 L;
    public final ym1 M;
    public final ym1 N;
    public final ym1 O;
    public final ym1 P;
    public final ym1 Q;
    public List R;
    public boolean[] S;
    public final ym1 T;
    public final gu1 d = xk1.o(this, R.id.rootView);
    public final gu1 e = xk1.o(this, R.id.cpu_title);
    public final gu1 f = xk1.o(this, R.id.cpu_title_text);
    public final gu1 g = xk1.o(this, R.id.cpu_options);
    public final gu1 h;
    public final gu1 i;
    public final gu1 j;
    public final gu1 k;
    public final gu1 l;
    public final gu1 m;
    public final gu1 n;
    public final gu1 o;
    public final gu1 p;
    public final gu1 q;
    public final gu1 r;
    public final gu1 s;
    public final gu1 t;
    public final gu1 u;
    public final gu1 v;
    public final gu1 w;
    public final gu1 x;
    public final gu1 y;
    public final gu1 z;

    static {
        va1 va1Var = new va1(ActivityPowerBench.class, "rootView", "getRootView()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        U = new ex0[]{va1Var, new va1(ActivityPowerBench.class, "cpu_title", "getCpu_title()Lcom/omarea/ui/BlurView;"), new va1(ActivityPowerBench.class, "cpu_title_text", "getCpu_title_text()Landroid/widget/TextView;"), new va1(ActivityPowerBench.class, "cpu_options", "getCpu_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPowerBench.class, "cpu_test_options", "getCpu_test_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPowerBench.class, "cpu_load_type", "getCpu_load_type()Lcom/omarea/common/ui/Tags;"), new va1(ActivityPowerBench.class, "cpu_bench_threads", "getCpu_bench_threads()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_bench_duration", "getCpu_bench_duration()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_bench_period", "getCpu_bench_period()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_ram_access_opt", "getCpu_ram_access_opt()Landroid/widget/LinearLayout;"), new va1(ActivityPowerBench.class, "cpu_ram_access", "getCpu_ram_access()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_bench_load", "getCpu_bench_load()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_test_options2", "getCpu_test_options2()Landroid/widget/LinearLayout;"), new va1(ActivityPowerBench.class, "cpu_cpuset", "getCpu_cpuset()Landroid/widget/TextView;"), new va1(ActivityPowerBench.class, "cpu_min_freq", "getCpu_min_freq()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_max_freq", "getCpu_max_freq()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "ddr_min_freq", "getDdr_min_freq()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_temp_limit", "getCpu_temp_limit()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPowerBench.class, "cpu_perf_stat", "getCpu_perf_stat()Landroid/widget/Switch;"), new va1(ActivityPowerBench.class, "cpu_stop", "getCpu_stop()Landroid/widget/Button;"), new va1(ActivityPowerBench.class, "cpu_start", "getCpu_start()Landroid/widget/Button;"), new va1(ActivityPowerBench.class, "cpu_bench_chart_view", "getCpu_bench_chart_view()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityPowerBench.class, "cpu_bench_legend", "getCpu_bench_legend()Landroid/widget/TextView;"), new va1(ActivityPowerBench.class, "chart_left_title", "getChart_left_title()Landroid/widget/TextView;"), new va1(ActivityPowerBench.class, "chart_toggle_cycles", "getChart_toggle_cycles()Landroid/widget/ImageView;"), new va1(ActivityPowerBench.class, "cpu_bench_export", "getCpu_bench_export()Landroid/widget/ImageView;"), new va1(ActivityPowerBench.class, "cpu_bench_history", "getCpu_bench_history()Landroid/widget/ImageView;"), new va1(ActivityPowerBench.class, "cpu_bench_chart", "getCpu_bench_chart()Lcom/omarea/ui/bench/CyclesPowerView;"), new va1(ActivityPowerBench.class, "cpu_cluster_legend", "getCpu_cluster_legend()Landroid/widget/TextView;"), new va1(ActivityPowerBench.class, "cpu_bench_result", "getCpu_bench_result()Landroid/widget/TextView;")};
    }

    public ActivityPowerBench() {
        xk1.o(this, R.id.cpu_test_options);
        this.h = xk1.o(this, R.id.cpu_load_type);
        this.i = xk1.o(this, R.id.cpu_bench_threads);
        this.j = xk1.o(this, R.id.cpu_bench_duration);
        this.k = xk1.o(this, R.id.cpu_bench_period);
        this.l = xk1.o(this, R.id.cpu_ram_access_opt);
        this.m = xk1.o(this, R.id.cpu_ram_access);
        this.n = xk1.o(this, R.id.cpu_bench_load);
        xk1.o(this, R.id.cpu_test_options2);
        this.o = xk1.o(this, R.id.cpu_cpuset);
        this.p = xk1.o(this, R.id.cpu_min_freq);
        this.q = xk1.o(this, R.id.cpu_max_freq);
        this.r = xk1.o(this, R.id.ddr_min_freq);
        this.s = xk1.o(this, R.id.cpu_temp_limit);
        this.t = xk1.o(this, R.id.cpu_perf_stat);
        xk1.o(this, R.id.cpu_stop);
        this.u = xk1.o(this, R.id.cpu_start);
        this.v = xk1.o(this, R.id.cpu_bench_chart_view);
        this.w = xk1.o(this, R.id.cpu_bench_legend);
        this.x = xk1.o(this, R.id.chart_left_title);
        this.y = xk1.o(this, R.id.chart_toggle_cycles);
        this.z = xk1.o(this, R.id.cpu_bench_export);
        this.A = xk1.o(this, R.id.cpu_bench_history);
        this.B = xk1.o(this, R.id.cpu_bench_chart);
        this.C = xk1.o(this, R.id.cpu_cluster_legend);
        this.D = xk1.o(this, R.id.cpu_bench_result);
        this.E = new ym1(d4.i);
        this.F = new rt();
        int i = 0;
        this.G = rt.m(0);
        this.H = new ArrayList();
        fq fqVar = Scene.e;
        String n = new od(this, nv1.u()).n();
        int parseInt = (n == null || n.length() == 0) ? 0 : Integer.parseInt(n);
        this.J = parseInt;
        this.L = new ym1(new yd(this, 4));
        this.M = new ym1(new yd(this, 3));
        this.N = new ym1(d4.h);
        this.O = new ym1(new yd(this, 2));
        this.P = new ym1(new yd(this, 1));
        this.Q = new ym1(new yd(this, i));
        this.R = new ArrayList();
        boolean[] zArr = new boolean[parseInt];
        while (i < parseInt) {
            zArr[i] = true;
            i++;
        }
        this.S = zArr;
        this.T = new ym1(new yd(this, 10));
    }

    public static String A(boolean[] zArr) {
        Iterable iterable;
        xk1.A(zArr, "<this>");
        qv0 qv0Var = new qv0(0, zArr.length - 1, 1);
        ArrayList arrayList = new ArrayList();
        pv0 it = qv0Var.iterator();
        while (it.e) {
            Object next = it.next();
            if (zArr[((Number) next).intValue()]) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        int size = arrayList.size() - 1;
        if (size <= 0) {
            iterable = ud0.c;
        } else if (size == 1) {
            iterable = xk1.D0(ww.C2(arrayList));
        } else {
            ArrayList arrayList2 = new ArrayList(size);
            int size2 = arrayList.size();
            for (int i = 1; i < size2; i++) {
                arrayList2.add(arrayList.get(i));
            }
            iterable = arrayList2;
        }
        ArrayList M0 = xk1.M0(new y61(ww.w2(arrayList), ww.w2(arrayList)));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            if (((Number) ((y61) ww.D2(M0)).d).intValue() + 1 == intValue) {
                M0.set(xk1.m0(M0), new y61(((y61) ww.D2(M0)).c, Integer.valueOf(intValue)));
            } else {
                M0.add(new y61(Integer.valueOf(intValue), Integer.valueOf(intValue)));
            }
        }
        return ww.B2(M0, ",", null, null, p4.k, 30);
    }

    public static final void p(ActivityPowerBench activityPowerBench, x81 x81Var, ArrayList arrayList) {
        activityPowerBench.z().setVisibility(8);
        activityPowerBench.y().setVisibility(8);
        ex0[] ex0VarArr = U;
        ((BlurViewRelativeLayout) activityPowerBench.v.a(ex0VarArr[21])).setVisibility(0);
        ((TextView) activityPowerBench.w.a(ex0VarArr[22])).setText(activityPowerBench.D(x81Var));
        TextView u = activityPowerBench.u();
        u.setText((CharSequence) null);
        xk1.d(u, activityPowerBench.getString(R.string.pb_idle_power) + "#I     " + x81Var.g + "mW\n");
        xk1.d(u, activityPowerBench.C());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            w81 w81Var = (w81) it.next();
            boolean[] zArr = x81Var.f;
            if (zArr == null) {
                xk1.C1("cpus");
                throw null;
            }
            xk1.d(u, activityPowerBench.F(zArr, w81Var));
        }
        activityPowerBench.u().setVisibility(0);
        activityPowerBench.I = x81Var;
        ArrayList arrayList2 = activityPowerBench.H;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        fq fqVar = Scene.e;
        Scene.g.postDelayed(new zb(activityPowerBench, 4, arrayList), 50L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x0558, code lost:
    
        if (a.am1.z2(a.f30.M("path-basic-info", "/sys/module/migt/parameters", 10000L), "dir") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0a7b, code lost:
    
        if (a.q30.L1(r1, r2, r11) == r7) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0aa8, code lost:
    
        if (a.q30.L1(r1, r2, r11) == r7) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0b8a, code lost:
    
        if (a.q30.L1(r1, r2, r11) == r7) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x097d, code lost:
    
        if (a.q30.L1(r1, r2, r6) == r7) goto L124;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x07f4 A[Catch: all -> 0x0bbf, TRY_LEAVE, TryCatch #4 {all -> 0x0bbf, blocks: (B:98:0x07ee, B:100:0x07f4), top: B:97:0x07ee }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0632 A[LOOP:3: B:123:0x062c->B:125:0x0632, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0a58  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0a7f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0888  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0a14  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0a17  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0776 A[Catch: Exception -> 0x0785, TryCatch #3 {Exception -> 0x0785, blocks: (B:82:0x073d, B:84:0x0776, B:88:0x077f, B:92:0x078a), top: B:81:0x073d }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /* JADX WARN: Type inference failed for: r0v16, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r0v40, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r0v41, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r0v60, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r12v16, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r13v34, types: [int] */
    /* JADX WARN: Type inference failed for: r13v39, types: [int] */
    /* JADX WARN: Type inference failed for: r1v114 */
    /* JADX WARN: Type inference failed for: r1v90 */
    /* JADX WARN: Type inference failed for: r1v98, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v34, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r8v55, types: [int] */
    /* JADX WARN: Type inference failed for: r8v62, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r9v16, types: [a.lr0] */
    /* JADX WARN: Type inference failed for: r9v39, types: [a.lr0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0a17 -> B:17:0x0a29). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object q(final ActivityPowerBench activityPowerBench, boolean[] zArr, kz kzVar) {
        he heVar;
        int i;
        String str;
        String str2;
        String jw0Var;
        int i2;
        final String sb;
        String str3;
        ArrayList d;
        String str4;
        cd1 cd1Var;
        HashSet hashSet;
        he heVar2;
        Object C;
        m00 m00Var;
        ActivityPowerBench activityPowerBench2;
        String str5;
        int i3;
        String str6;
        int i4;
        String str7;
        long j;
        int i5;
        int i6;
        m00 m00Var2;
        int i7;
        ne neVar;
        int[] iArr;
        int i8;
        HashSet hashSet2;
        int i9;
        m00 m00Var3;
        yd ydVar;
        ArrayList arrayList;
        int i10;
        int i11;
        int i12;
        ActivityPowerBench activityPowerBench3;
        int i13;
        int i14;
        Iterator it;
        String str8;
        yd ydVar2;
        int i15;
        Object H;
        m00 m00Var4;
        boolean[] zArr2;
        HashSet hashSet3;
        Object obj;
        ActivityPowerBench activityPowerBench4;
        int i16;
        int i17;
        int i18;
        String str9;
        long j2;
        ne neVar2;
        int i19;
        ArrayList arrayList2;
        w81 w81Var;
        int i20;
        w81 w81Var2;
        String str10;
        String str11;
        long j3;
        Cursor rawQuery;
        x81 x81Var;
        String str12;
        HashSet hashSet4;
        boolean[] zArr3;
        int i21;
        m00 m00Var5;
        long j4;
        String str13;
        m00 m00Var6;
        int i22;
        cd1 cd1Var2;
        Object obj2;
        int i23;
        he heVar3;
        ActivityPowerBench activityPowerBench5;
        ?? r11;
        int i24;
        ArrayList arrayList3;
        String str14;
        boolean[] zArr4;
        String str15;
        ne neVar3;
        yd ydVar3;
        m00 m00Var7;
        int i25;
        int[] iArr2;
        String str16;
        ArrayList arrayList4;
        w81 w81Var3;
        yd ydVar4;
        ne neVar4;
        int i26;
        String str17;
        Iterator it2;
        boolean hasNext;
        ne neVar5;
        cd1 cd1Var3;
        boolean[] zArr5 = zArr;
        activityPowerBench.getClass();
        if (kzVar instanceof he) {
            heVar = (he) kzVar;
            int i27 = heVar.y;
            if ((i27 & Integer.MIN_VALUE) != 0) {
                heVar.y = i27 - Integer.MIN_VALUE;
                he heVar4 = heVar;
                Object obj3 = heVar4.w;
                m00 m00Var8 = m00.c;
                i = heVar4.y;
                ur1 ur1Var = ur1.f627a;
                ex0[] ex0VarArr = U;
                String str18 = "session";
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        xk1.B1(obj3);
                        activityPowerBench.t().setSamples(new ArrayList<>());
                        int intValue = ((Number) activityPowerBench.R.get(activityPowerBench.x().getProgress())).intValue();
                        int intValue2 = ((Number) activityPowerBench.R.get(activityPowerBench.w().getProgress())).intValue();
                        long progress = ((SeekBar) activityPowerBench.j.a(ex0VarArr[7])).getProgress() * 1000;
                        String str19 = ((String[]) activityPowerBench.Q.a())[((Tags) activityPowerBench.h.a(ex0VarArr[5])).getCheckedIndex()];
                        xk1.z(str19, "calcModes[cpu_load_type.checkedIndex]");
                        final int progress2 = ((SeekBar) activityPowerBench.n.a(ex0VarArr[11])).getProgress();
                        int progress3 = ((SeekBar) activityPowerBench.s.a(ex0VarArr[17])).getProgress();
                        final int intValue3 = ((Number) activityPowerBench.B().get(((SeekBar) activityPowerBench.r.a(ex0VarArr[16])).getProgress())).intValue() / 1000;
                        int progress4 = ((SeekBar) activityPowerBench.m.a(ex0VarArr[10])).getProgress();
                        ((Switch) activityPowerBench.t.a(ex0VarArr[18])).isChecked();
                        str = "cpu-bench";
                        str2 = str19;
                        me meVar = new me(activityPowerBench, progress2, progress, str19, zArr, intValue3, progress4);
                        xw0 xw0Var = new xw0();
                        meVar.i(xw0Var);
                        jw0Var = xw0Var.toString();
                        xk1.z(jw0Var, "private suspend fun star…n = false\n        }\n    }");
                        final TextView textView = (TextView) activityPowerBench.w.a(ex0VarArr[22]);
                        if (xk1.g(str2, "int") || xk1.g(str2, "float")) {
                            String string = activityPowerBench.getString(R.string.pb_random_mem_access);
                            String string2 = activityPowerBench.getString(R.string.pb_random_mem_access);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string);
                            sb2.append(string2);
                            sb2.append(" ");
                            i2 = progress4;
                            sb2.append(i2);
                            sb2.append("    ");
                            sb = sb2.toString();
                        } else {
                            sb = "";
                            i2 = progress4;
                        }
                        final String str20 = (String) ((Map) activityPowerBench.P.a()).get(str2);
                        str3 = " ";
                        int i28 = i2;
                        textView.post(new Runnable() { // from class: a.xd
                            @Override // java.lang.Runnable
                            public final void run() {
                                ex0[] ex0VarArr2 = ActivityPowerBench.U;
                                TextView textView2 = textView;
                                xk1.A(textView2, "$this_run");
                                ActivityPowerBench activityPowerBench6 = activityPowerBench;
                                xk1.A(activityPowerBench6, "this$0");
                                String str21 = sb;
                                xk1.A(str21, "$ramAccessStr");
                                textView2.setText(((String) activityPowerBench6.E.a()) + "     " + str20 + "     " + activityPowerBench6.v().getProgress() + activityPowerBench6.getString(R.string.pb_threads) + "    " + str21 + "CPU " + ActivityPowerBench.A(activityPowerBench6.S) + "    " + activityPowerBench6.getString(R.string.pb_target_load) + " " + progress2 + "    " + activityPowerBench6.getString(R.string.pb_ddr_min) + " " + intValue3);
                            }
                        });
                        activityPowerBench.F.getClass();
                        d = rt.d();
                        HashSet hashSet5 = new HashSet();
                        xk1.A(zArr5, "<this>");
                        au1 au1Var = new au1((Iterator) new rq(1, zArr5).b());
                        while (au1Var.hasNext()) {
                            av0 av0Var = (av0) au1Var.next();
                            if (((Boolean) av0Var.b).booleanValue()) {
                                hashSet5.add(String.valueOf(av0Var.f31a));
                            }
                        }
                        HashSet hashSet6 = new HashSet();
                        xk1.z(d, "clusters");
                        Iterator it3 = ww.T2(d).iterator();
                        while (it3.hasNext()) {
                            av0 av0Var2 = (av0) it3.next();
                            Object obj4 = av0Var2.b;
                            xk1.z(obj4, "cluster.value");
                            String[] strArr = (String[]) obj4;
                            int length = strArr.length;
                            int i29 = 0;
                            while (i29 < length) {
                                if (hashSet5.contains(strArr[i29])) {
                                    hashSet2 = hashSet5;
                                    hashSet6.add(new Integer(av0Var2.f31a));
                                } else {
                                    hashSet2 = hashSet5;
                                }
                                i29++;
                                hashSet5 = hashSet2;
                            }
                        }
                        cd1 cd1Var4 = new cd1();
                        cd1Var4.c = intValue;
                        cd1 cd1Var5 = new cd1();
                        int size = d.size();
                        int[] iArr3 = new int[size];
                        for (int i30 = 0; i30 < size; i30++) {
                            iArr3[i30] = 0;
                        }
                        str4 = "clusters";
                        cd1Var = cd1Var4;
                        hashSet = hashSet6;
                        ne neVar6 = new ne(cd1Var5, cd1Var4, activityPowerBench, d, hashSet6, iArr3, intValue2);
                        rt.b(rt.p());
                        Iterator it4 = rt.d().iterator();
                        while (it4.hasNext()) {
                            String[] strArr2 = (String[]) it4.next();
                            String i31 = dl1.i("/sys/devices/system/cpu/", "cpu" + strArr2[0], "/core_ctl/");
                            lx0 lx0Var = lx0.f363a;
                            lx0.l(i31 + "enable", "1");
                            lx0.i(i31 + "max_cpus", "" + strArr2.length);
                            lx0.i(i31 + "min_cpus", "" + strArr2.length);
                            lx0.i(i31 + "enable", "0");
                        }
                        File file = new File("/sys/module/migt/parameters");
                        if (!file.exists() || !file.isDirectory()) {
                            f30 f30Var = f30.f142a;
                            break;
                        }
                        lx0 lx0Var2 = lx0.f363a;
                        lx0.i("/sys/module/migt/parameters/choose_cpu_enable", "0");
                        lx0.i("/sys/module/migt/parameters/choose_cpu_exclusive_enable", "0");
                        f30 f30Var2 = f30.f142a;
                        heVar2 = heVar4;
                        heVar2.f = activityPowerBench;
                        heVar2.g = zArr5;
                        heVar2.h = str2;
                        heVar2.i = jw0Var;
                        heVar2.j = d;
                        heVar2.k = hashSet;
                        heVar2.l = cd1Var;
                        heVar2.m = iArr3;
                        heVar2.n = neVar6;
                        heVar2.p = intValue;
                        heVar2.q = intValue2;
                        heVar2.v = progress;
                        heVar2.r = progress2;
                        heVar2.s = progress3;
                        heVar2.t = intValue3;
                        heVar2.u = i28;
                        heVar2.y = 1;
                        C = f30.f142a.C("", "", "stop", "manual", "", false, false, heVar2);
                        m00Var = m00Var8;
                        if (C != m00Var) {
                            activityPowerBench2 = activityPowerBench;
                            str5 = "0";
                            i3 = intValue2;
                            str6 = "";
                            i4 = progress2;
                            str7 = "1";
                            j = progress;
                            i5 = progress3;
                            i6 = i28;
                            m00Var2 = m00Var;
                            i7 = intValue;
                            neVar = neVar6;
                            iArr = iArr3;
                            i8 = intValue3;
                            int i32 = i5;
                            yd ydVar5 = new yd(activityPowerBench2, 9);
                            heVar2.f = activityPowerBench2;
                            heVar2.g = zArr5;
                            heVar2.h = str2;
                            heVar2.i = jw0Var;
                            heVar2.j = d;
                            heVar2.k = hashSet;
                            heVar2.l = cd1Var;
                            heVar2.m = iArr;
                            heVar2.n = neVar;
                            heVar2.o = ydVar5;
                            heVar2.p = i7;
                            heVar2.q = i3;
                            heVar2.v = j;
                            i9 = i4;
                            heVar2.r = i9;
                            ActivityPowerBench activityPowerBench6 = activityPowerBench2;
                            heVar2.s = i32;
                            heVar2.t = i8;
                            heVar2.u = i6;
                            heVar2.y = 2;
                            int i33 = i7;
                            m00Var = m00Var2;
                            if (q30.I(2000L, heVar2) != m00Var) {
                                m00Var3 = m00Var;
                                ydVar = ydVar5;
                                arrayList = d;
                                i10 = i32;
                                i11 = i33;
                                i12 = i3;
                                activityPowerBench3 = activityPowerBench6;
                                i13 = i6;
                                i14 = i8;
                                ydVar.b();
                                int i34 = i10;
                                String str21 = str4;
                                xk1.z(arrayList, str21);
                                it = ww.T2(arrayList).iterator();
                                while (it.hasNext()) {
                                    String str22 = str21;
                                    av0 av0Var3 = (av0) it.next();
                                    int i35 = i9;
                                    rt rtVar = activityPowerBench3.F;
                                    int i36 = i12;
                                    int i37 = av0Var3.f31a;
                                    rtVar.getClass();
                                    rt.u("performance", i37);
                                    rt rtVar2 = activityPowerBench3.F;
                                    int i38 = av0Var3.f31a;
                                    rtVar2.w(str5, i38);
                                    rtVar2.v(String.valueOf(((Number) activityPowerBench3.L.a()).intValue()), i38);
                                    i9 = i35;
                                    str21 = str22;
                                    i12 = i36;
                                }
                                str8 = str21;
                                int i39 = i12;
                                int i40 = i9;
                                ym1 ym1Var = jt0.c;
                                int max = !jt0.a() ? 4 : Math.max(30, ((int) j) / 2000);
                                heVar2.f = activityPowerBench3;
                                heVar2.g = zArr5;
                                heVar2.h = str2;
                                heVar2.i = jw0Var;
                                heVar2.j = arrayList;
                                heVar2.k = hashSet;
                                heVar2.l = cd1Var;
                                heVar2.m = iArr;
                                heVar2.n = neVar;
                                ydVar2 = ydVar;
                                heVar2.o = ydVar2;
                                heVar2.p = i11;
                                i15 = i39;
                                heVar2.q = i15;
                                heVar2.v = j;
                                ArrayList arrayList5 = arrayList;
                                heVar2.r = i40;
                                heVar2.s = i34;
                                heVar2.t = i14;
                                heVar2.u = i13;
                                heVar2.y = 3;
                                H = activityPowerBench3.H(max, heVar2);
                                m00Var4 = m00Var3;
                                if (H != m00Var4) {
                                    return m00Var4;
                                }
                                zArr2 = zArr5;
                                hashSet3 = hashSet;
                                ActivityPowerBench activityPowerBench7 = activityPowerBench3;
                                obj = H;
                                activityPowerBench4 = activityPowerBench7;
                                long j5 = j;
                                i16 = i11;
                                i17 = i14;
                                i18 = i40;
                                str9 = jw0Var;
                                j2 = j5;
                                neVar2 = neVar;
                                i19 = i34;
                                arrayList2 = arrayList5;
                                w81Var = (w81) obj;
                                i20 = w81Var.c;
                                y81 G = activityPowerBench4.G();
                                y81 G2 = activityPowerBench4.G();
                                int progress5 = activityPowerBench4.v().getProgress();
                                he heVar5 = heVar2;
                                int[] iArr4 = iArr;
                                int progress6 = ((SeekBar) activityPowerBench4.k.a(ex0VarArr[8])).getProgress();
                                int i41 = i17 * 1000;
                                yd ydVar6 = ydVar2;
                                cd1 cd1Var6 = cd1Var;
                                int i42 = (int) (j2 / 1000);
                                boolean[] zArr6 = activityPowerBench4.S;
                                ym1 ym1Var2 = jt0.c;
                                boolean a2 = jt0.a();
                                G2.getClass();
                                int i43 = i19;
                                xk1.A(str2, "method");
                                m00 m00Var9 = m00Var4;
                                xk1.A(zArr6, "cpus");
                                long j6 = j2;
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    w81Var2 = w81Var;
                                } catch (Exception unused) {
                                    w81Var2 = w81Var;
                                }
                                try {
                                    contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
                                    contentValues.put("method", str2);
                                    contentValues.put("thread_count", Integer.valueOf(progress5));
                                    contentValues.put("target_load", Integer.valueOf(i18));
                                    contentValues.put("load_period_ms", Integer.valueOf(progress6));
                                    contentValues.put("step_duration", Integer.valueOf(i42));
                                    ArrayList arrayList6 = new ArrayList(zArr6.length);
                                    for (boolean z : zArr6) {
                                        arrayList6.add(z ? str7 : str5);
                                    }
                                    contentValues.put("cpus", ww.B2(arrayList6, ",", null, null, null, 62));
                                    contentValues.put("cpu_min_freq", Integer.valueOf(i16));
                                    contentValues.put("cpu_max_freq", Integer.valueOf(i15));
                                    contentValues.put("ddr_min_freq", Integer.valueOf(i41));
                                    contentValues.put("idle_power", Integer.valueOf(i20));
                                    contentValues.put("charging", Integer.valueOf(a2 ? 1 : 0));
                                    str10 = str18;
                                    str11 = str6;
                                    try {
                                        j3 = G2.a().insert(str10, str11, contentValues);
                                    } catch (Exception unused2) {
                                        j3 = -1;
                                        rawQuery = G.a().rawQuery("select * from session where id = ?", new String[]{String.valueOf(j3)});
                                        if (rawQuery.moveToNext()) {
                                        }
                                        xk1.x(x81Var);
                                        activityPowerBench4.I = x81Var;
                                        xk1.d(activityPowerBench4.u(), activityPowerBench4.getString(R.string.pb_idle_power) + "#I     " + i20 + "mW\n");
                                        ArrayList<w81> arrayList7 = activityPowerBench4.H;
                                        arrayList7.clear();
                                        arrayList7.add(w81Var2);
                                        activityPowerBench4.t().setSamples(arrayList7);
                                        xk1.d(activityPowerBench4.u(), activityPowerBench4.C());
                                        ?? r1 = iArr4;
                                        cd1 cd1Var7 = cd1Var6;
                                        str18 = str10;
                                        str12 = str11;
                                        yd ydVar7 = ydVar6;
                                        ne neVar7 = neVar2;
                                        hashSet4 = hashSet3;
                                        ArrayList arrayList8 = arrayList2;
                                        String str23 = str9;
                                        zArr3 = zArr2;
                                        i21 = i43;
                                        he heVar6 = heVar5;
                                        m00Var5 = m00Var9;
                                        j4 = j6;
                                        neVar7.b();
                                        ydVar7.b();
                                        int i44 = i20;
                                        str17 = str8;
                                        xk1.z(arrayList8, str17);
                                        it2 = ww.T2(arrayList8).iterator();
                                        while (true) {
                                            hasNext = it2.hasNext();
                                            str15 = str17;
                                            rt rtVar3 = activityPowerBench4.F;
                                            if (!hasNext) {
                                            }
                                        }
                                    }
                                } catch (Exception unused3) {
                                    str10 = str18;
                                    str11 = str6;
                                    j3 = -1;
                                    rawQuery = G.a().rawQuery("select * from session where id = ?", new String[]{String.valueOf(j3)});
                                    if (rawQuery.moveToNext()) {
                                    }
                                    xk1.x(x81Var);
                                    activityPowerBench4.I = x81Var;
                                    xk1.d(activityPowerBench4.u(), activityPowerBench4.getString(R.string.pb_idle_power) + "#I     " + i20 + "mW\n");
                                    ArrayList<w81> arrayList72 = activityPowerBench4.H;
                                    arrayList72.clear();
                                    arrayList72.add(w81Var2);
                                    activityPowerBench4.t().setSamples(arrayList72);
                                    xk1.d(activityPowerBench4.u(), activityPowerBench4.C());
                                    ?? r12 = iArr4;
                                    cd1 cd1Var72 = cd1Var6;
                                    str18 = str10;
                                    str12 = str11;
                                    yd ydVar72 = ydVar6;
                                    ne neVar72 = neVar2;
                                    hashSet4 = hashSet3;
                                    ArrayList arrayList82 = arrayList2;
                                    String str232 = str9;
                                    zArr3 = zArr2;
                                    i21 = i43;
                                    he heVar62 = heVar5;
                                    m00Var5 = m00Var9;
                                    j4 = j6;
                                    neVar72.b();
                                    ydVar72.b();
                                    int i442 = i20;
                                    str17 = str8;
                                    xk1.z(arrayList82, str17);
                                    it2 = ww.T2(arrayList82).iterator();
                                    while (true) {
                                        hasNext = it2.hasNext();
                                        str15 = str17;
                                        rt rtVar32 = activityPowerBench4.F;
                                        if (!hasNext) {
                                        }
                                    }
                                }
                                rawQuery = G.a().rawQuery("select * from session where id = ?", new String[]{String.valueOf(j3)});
                                try {
                                    if (rawQuery.moveToNext()) {
                                        xk1.D(rawQuery, null);
                                        x81Var = null;
                                    } else {
                                        x81Var = y81.c(rawQuery);
                                        xk1.D(rawQuery, null);
                                    }
                                    xk1.x(x81Var);
                                    activityPowerBench4.I = x81Var;
                                    xk1.d(activityPowerBench4.u(), activityPowerBench4.getString(R.string.pb_idle_power) + "#I     " + i20 + "mW\n");
                                    ArrayList<w81> arrayList722 = activityPowerBench4.H;
                                    arrayList722.clear();
                                    arrayList722.add(w81Var2);
                                    activityPowerBench4.t().setSamples(arrayList722);
                                    xk1.d(activityPowerBench4.u(), activityPowerBench4.C());
                                    ?? r122 = iArr4;
                                    cd1 cd1Var722 = cd1Var6;
                                    str18 = str10;
                                    str12 = str11;
                                    yd ydVar722 = ydVar6;
                                    ne neVar722 = neVar2;
                                    hashSet4 = hashSet3;
                                    ArrayList arrayList822 = arrayList2;
                                    String str2322 = str9;
                                    zArr3 = zArr2;
                                    i21 = i43;
                                    he heVar622 = heVar5;
                                    m00Var5 = m00Var9;
                                    j4 = j6;
                                    neVar722.b();
                                    ydVar722.b();
                                    int i4422 = i20;
                                    str17 = str8;
                                    xk1.z(arrayList822, str17);
                                    it2 = ww.T2(arrayList822).iterator();
                                    while (true) {
                                        hasNext = it2.hasNext();
                                        str15 = str17;
                                        rt rtVar322 = activityPowerBench4.F;
                                        if (!hasNext) {
                                            int i45 = i21;
                                            yd ydVar8 = ydVar722;
                                            int i46 = i15;
                                            ?? sb3 = new StringBuilder();
                                            qt[] i47 = rtVar322.i();
                                            int length2 = i47.length;
                                            int i48 = 0;
                                            while (i48 < length2) {
                                                int i49 = length2;
                                                qt qtVar = i47[i48];
                                                qt[] qtVarArr = i47;
                                                if (hashSet4.contains(new Integer(i48))) {
                                                    String str24 = qtVar.c;
                                                    neVar5 = neVar722;
                                                    xk1.z(str24, "freqInfo.cur");
                                                    if (Math.abs(Integer.parseInt(str24) - r122[i48]) > 50000) {
                                                        sb3.append("cluster" + i48);
                                                        cd1Var3 = cd1Var722;
                                                        dl1.u(str3, activityPowerBench4.getString(R.string.pb_target), ":", sb3);
                                                        sb3.append(r122[i48]);
                                                        dl1.u("   ", activityPowerBench4.getString(R.string.pb_real), ":", sb3);
                                                        sb3.append(qtVar.c);
                                                        i48++;
                                                        i47 = qtVarArr;
                                                        length2 = i49;
                                                        neVar722 = neVar5;
                                                        cd1Var722 = cd1Var3;
                                                    }
                                                } else {
                                                    neVar5 = neVar722;
                                                }
                                                cd1Var3 = cd1Var722;
                                                i48++;
                                                i47 = qtVarArr;
                                                length2 = i49;
                                                neVar722 = neVar5;
                                                cd1Var722 = cd1Var3;
                                            }
                                            ne neVar8 = neVar722;
                                            cd1 cd1Var8 = cd1Var722;
                                            if (sb3.length() > 0) {
                                                y01 y01Var = a11.f10a;
                                                ie ieVar = new ie(activityPowerBench4, sb3, null);
                                                heVar622.f = null;
                                                heVar622.g = null;
                                                heVar622.h = null;
                                                heVar622.i = null;
                                                heVar622.j = null;
                                                heVar622.k = null;
                                                heVar622.l = null;
                                                heVar622.m = null;
                                                heVar622.n = null;
                                                heVar622.o = null;
                                                heVar622.y = 4;
                                                break;
                                            } else {
                                                f30 f30Var3 = f30.f142a;
                                                String str25 = str;
                                                f30.M(str25, str2322, null);
                                                heVar622.f = activityPowerBench4;
                                                heVar622.g = zArr3;
                                                heVar622.h = str2322;
                                                heVar622.i = arrayList822;
                                                heVar622.j = hashSet4;
                                                cd1Var2 = cd1Var8;
                                                heVar622.k = cd1Var2;
                                                heVar622.l = r122;
                                                neVar3 = neVar8;
                                                heVar622.m = neVar3;
                                                heVar622.n = ydVar8;
                                                heVar622.o = null;
                                                heVar622.p = i46;
                                                heVar622.v = j4;
                                                Object obj5 = r122;
                                                heVar622.q = i45;
                                                heVar622.r = i4422;
                                                heVar622.y = 5;
                                                obj2 = activityPowerBench4.H((int) (j4 / 1000), heVar622);
                                                if (obj2 != m00Var5) {
                                                    heVar3 = heVar622;
                                                    m00Var6 = m00Var5;
                                                    i22 = i46;
                                                    str13 = str25;
                                                    i23 = i45;
                                                    r11 = obj5;
                                                    ydVar3 = ydVar8;
                                                    arrayList3 = arrayList822;
                                                    str14 = str2322;
                                                    zArr4 = zArr3;
                                                    activityPowerBench5 = activityPowerBench4;
                                                    i24 = i4422;
                                                    w81 w81Var4 = (w81) obj2;
                                                    int i50 = i23;
                                                    w81Var4.d = w81Var4.c - i24;
                                                    heVar3.f = activityPowerBench5;
                                                    heVar3.g = zArr4;
                                                    heVar3.h = str14;
                                                    heVar3.i = arrayList3;
                                                    heVar3.j = hashSet4;
                                                    heVar3.k = cd1Var2;
                                                    heVar3.l = r11;
                                                    heVar3.m = neVar3;
                                                    heVar3.n = ydVar3;
                                                    heVar3.o = w81Var4;
                                                    heVar3.p = i22;
                                                    heVar3.v = j4;
                                                    heVar3.q = i50;
                                                    heVar3.r = i24;
                                                    int i51 = i24;
                                                    heVar3.y = 6;
                                                    activityPowerBench4 = activityPowerBench5;
                                                    boolean[] zArr7 = zArr4;
                                                    m00Var7 = m00Var6;
                                                    if (q30.I(3000L, heVar3) != m00Var7) {
                                                        return m00Var7;
                                                    }
                                                    zArr3 = zArr7;
                                                    i25 = i51;
                                                    iArr2 = r11;
                                                    heVar4 = heVar3;
                                                    int i52 = i22;
                                                    m00Var5 = m00Var7;
                                                    str16 = str14;
                                                    arrayList4 = arrayList3;
                                                    i21 = i50;
                                                    w81Var3 = w81Var4;
                                                    ydVar4 = ydVar3;
                                                    neVar4 = neVar3;
                                                    i26 = i52;
                                                    f30 f30Var4 = f30.f142a;
                                                    String str26 = str16;
                                                    ArrayList arrayList9 = arrayList4;
                                                    ne neVar9 = neVar4;
                                                    long j7 = j4;
                                                    String str27 = str13;
                                                    jw0 jw0Var2 = new jw0(f30.M(str27, "score", null));
                                                    w81Var3.f = jw0Var2.d("score");
                                                    w81Var3.h = jw0Var2.h("perfStat");
                                                    activityPowerBench4.H.add(w81Var3);
                                                    if (w81Var3.e >= i21) {
                                                        y01 y01Var2 = a11.f10a;
                                                        je jeVar = new je(activityPowerBench4, null);
                                                        heVar4.f = null;
                                                        heVar4.g = null;
                                                        heVar4.h = null;
                                                        heVar4.i = null;
                                                        heVar4.j = null;
                                                        heVar4.k = null;
                                                        heVar4.l = null;
                                                        heVar4.m = null;
                                                        heVar4.n = null;
                                                        heVar4.o = null;
                                                        heVar4.y = 7;
                                                        break;
                                                    } else if (!w81Var3.g) {
                                                        y01 y01Var3 = a11.f10a;
                                                        ke keVar = new ke(activityPowerBench4, null);
                                                        heVar4.f = null;
                                                        heVar4.g = null;
                                                        heVar4.h = null;
                                                        heVar4.i = null;
                                                        heVar4.j = null;
                                                        heVar4.k = null;
                                                        heVar4.l = null;
                                                        heVar4.m = null;
                                                        heVar4.n = null;
                                                        heVar4.o = null;
                                                        heVar4.y = 8;
                                                        break;
                                                    } else {
                                                        xk1.d(activityPowerBench4.u(), activityPowerBench4.F(zArr3, w81Var3));
                                                        activityPowerBench4.t().setSamples(activityPowerBench4.H);
                                                        y81 G3 = activityPowerBench4.G();
                                                        x81 x81Var2 = activityPowerBench4.I;
                                                        if (x81Var2 == null) {
                                                            xk1.C1(str18);
                                                            throw null;
                                                        }
                                                        long j8 = x81Var2.f703a;
                                                        G3.getClass();
                                                        ContentValues contentValues2 = new ContentValues();
                                                        String str28 = str18;
                                                        contentValues2.put(str28, Long.valueOf(j8));
                                                        contentValues2.put("pass", Boolean.valueOf(w81Var3.g));
                                                        contentValues2.put("frequencies", ww.B2(w81Var3.b(), ",", null, null, null, 62));
                                                        contentValues2.put("cycles", ww.B2(w81Var3.a(), ",", null, null, null, 62));
                                                        contentValues2.put("power_total", Integer.valueOf(w81Var3.c));
                                                        contentValues2.put("power_dynamic", Integer.valueOf(w81Var3.d));
                                                        contentValues2.put("temperature_avg", Integer.valueOf(w81Var3.e));
                                                        contentValues2.put("temperature_max", Integer.valueOf(w81Var3.e));
                                                        contentValues2.put("total_score", Integer.valueOf(w81Var3.f));
                                                        contentValues2.put("scores", Integer.valueOf(w81Var3.f));
                                                        contentValues2.put("perf_stat", w81Var3.h);
                                                        String str29 = str12;
                                                        G3.a().insert("records", str29, contentValues2);
                                                        if (cd1Var2.c >= i26) {
                                                            y01 y01Var4 = a11.f10a;
                                                            le leVar = new le(activityPowerBench4, null);
                                                            heVar4.f = activityPowerBench4;
                                                            heVar4.g = null;
                                                            heVar4.h = null;
                                                            heVar4.i = null;
                                                            heVar4.j = null;
                                                            heVar4.k = null;
                                                            heVar4.l = null;
                                                            heVar4.m = null;
                                                            heVar4.n = null;
                                                            heVar4.o = null;
                                                            heVar4.y = 9;
                                                            break;
                                                        } else {
                                                            r122 = iArr2;
                                                            str2322 = str26;
                                                            str12 = str29;
                                                            str = str27;
                                                            str18 = str28;
                                                            heVar622 = heVar4;
                                                            ydVar722 = ydVar4;
                                                            cd1Var722 = cd1Var2;
                                                            i15 = i26;
                                                            i20 = i25;
                                                            arrayList822 = arrayList9;
                                                            neVar722 = neVar9;
                                                            str8 = str15;
                                                            j4 = j7;
                                                            neVar722.b();
                                                            ydVar722.b();
                                                            int i44222 = i20;
                                                            str17 = str8;
                                                            xk1.z(arrayList822, str17);
                                                            it2 = ww.T2(arrayList822).iterator();
                                                            hasNext = it2.hasNext();
                                                            str15 = str17;
                                                            rt rtVar3222 = activityPowerBench4.F;
                                                            if (!hasNext) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            return m00Var5;
                                        }
                                        int i53 = i21;
                                        av0 av0Var4 = (av0) it2.next();
                                        int i54 = i15;
                                        yd ydVar9 = ydVar722;
                                        if (hashSet4.contains(new Integer(av0Var4.f31a))) {
                                            int i55 = av0Var4.f31a;
                                            String str30 = str5;
                                            rtVar3222.w(str30, i55);
                                            rtVar3222.v(String.valueOf((int) r122[i55]), i55);
                                            str5 = str30;
                                            i15 = i54;
                                            i21 = i53;
                                            str17 = str15;
                                            ydVar722 = ydVar9;
                                        } else {
                                            ydVar722 = ydVar9;
                                            i15 = i54;
                                            i21 = i53;
                                            str17 = str15;
                                        }
                                    }
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        xk1.D(rawQuery, th);
                                        throw th2;
                                    }
                                }
                            }
                        }
                        return m00Var;
                    case 1:
                        int i56 = heVar4.u;
                        int i57 = heVar4.t;
                        int i58 = heVar4.s;
                        int i59 = heVar4.r;
                        long j9 = heVar4.v;
                        int i60 = heVar4.q;
                        int i61 = heVar4.p;
                        ?? r0 = heVar4.n;
                        int[] iArr5 = (int[]) heVar4.m;
                        cd1 cd1Var9 = (cd1) heVar4.l;
                        HashSet hashSet7 = (HashSet) heVar4.k;
                        ArrayList arrayList10 = (ArrayList) heVar4.j;
                        String str31 = (String) heVar4.i;
                        String str32 = heVar4.h;
                        boolean[] zArr8 = heVar4.g;
                        activityPowerBench2 = heVar4.f;
                        xk1.B1(obj3);
                        i4 = i59;
                        str = "cpu-bench";
                        j = j9;
                        i7 = i61;
                        str5 = "0";
                        str6 = "";
                        i6 = i56;
                        jw0Var = str31;
                        str2 = str32;
                        cd1Var = cd1Var9;
                        str3 = " ";
                        i5 = i58;
                        i3 = i60;
                        zArr5 = zArr8;
                        iArr = iArr5;
                        i8 = i57;
                        heVar2 = heVar4;
                        d = arrayList10;
                        str7 = "1";
                        neVar = r0;
                        str4 = "clusters";
                        hashSet = hashSet7;
                        m00Var2 = m00Var8;
                        int i322 = i5;
                        yd ydVar52 = new yd(activityPowerBench2, 9);
                        heVar2.f = activityPowerBench2;
                        heVar2.g = zArr5;
                        heVar2.h = str2;
                        heVar2.i = jw0Var;
                        heVar2.j = d;
                        heVar2.k = hashSet;
                        heVar2.l = cd1Var;
                        heVar2.m = iArr;
                        heVar2.n = neVar;
                        heVar2.o = ydVar52;
                        heVar2.p = i7;
                        heVar2.q = i3;
                        heVar2.v = j;
                        i9 = i4;
                        heVar2.r = i9;
                        ActivityPowerBench activityPowerBench62 = activityPowerBench2;
                        heVar2.s = i322;
                        heVar2.t = i8;
                        heVar2.u = i6;
                        heVar2.y = 2;
                        int i332 = i7;
                        m00Var = m00Var2;
                        if (q30.I(2000L, heVar2) != m00Var) {
                        }
                        return m00Var;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        int i62 = heVar4.u;
                        int i63 = heVar4.t;
                        int i64 = heVar4.s;
                        int i65 = heVar4.r;
                        long j10 = heVar4.v;
                        int i66 = heVar4.q;
                        int i67 = heVar4.p;
                        ydVar = (lr0) heVar4.o;
                        ?? r02 = heVar4.n;
                        int[] iArr6 = (int[]) heVar4.m;
                        cd1 cd1Var10 = (cd1) heVar4.l;
                        HashSet hashSet8 = (HashSet) heVar4.k;
                        ArrayList arrayList11 = (ArrayList) heVar4.j;
                        String str33 = (String) heVar4.i;
                        String str34 = heVar4.h;
                        boolean[] zArr9 = heVar4.g;
                        ActivityPowerBench activityPowerBench8 = heVar4.f;
                        xk1.B1(obj3);
                        i14 = i63;
                        str = "cpu-bench";
                        heVar2 = heVar4;
                        i11 = i67;
                        str6 = "";
                        i13 = i62;
                        cd1Var = cd1Var10;
                        str2 = str34;
                        str3 = " ";
                        i12 = i66;
                        m00Var3 = m00Var8;
                        zArr5 = zArr9;
                        activityPowerBench3 = activityPowerBench8;
                        str7 = "1";
                        str5 = "0";
                        neVar = r02;
                        arrayList = arrayList11;
                        i9 = i65;
                        j = j10;
                        str4 = "clusters";
                        hashSet = hashSet8;
                        jw0Var = str33;
                        i10 = i64;
                        iArr = iArr6;
                        ydVar.b();
                        int i342 = i10;
                        String str212 = str4;
                        xk1.z(arrayList, str212);
                        it = ww.T2(arrayList).iterator();
                        while (it.hasNext()) {
                        }
                        str8 = str212;
                        int i392 = i12;
                        int i402 = i9;
                        ym1 ym1Var3 = jt0.c;
                        if (!jt0.a()) {
                        }
                        heVar2.f = activityPowerBench3;
                        heVar2.g = zArr5;
                        heVar2.h = str2;
                        heVar2.i = jw0Var;
                        heVar2.j = arrayList;
                        heVar2.k = hashSet;
                        heVar2.l = cd1Var;
                        heVar2.m = iArr;
                        heVar2.n = neVar;
                        ydVar2 = ydVar;
                        heVar2.o = ydVar2;
                        heVar2.p = i11;
                        i15 = i392;
                        heVar2.q = i15;
                        heVar2.v = j;
                        ArrayList arrayList52 = arrayList;
                        heVar2.r = i402;
                        heVar2.s = i342;
                        heVar2.t = i14;
                        heVar2.u = i13;
                        heVar2.y = 3;
                        H = activityPowerBench3.H(max, heVar2);
                        m00Var4 = m00Var3;
                        if (H != m00Var4) {
                        }
                        break;
                    case 3:
                        int i68 = heVar4.t;
                        int i69 = heVar4.s;
                        int i70 = heVar4.r;
                        long j11 = heVar4.v;
                        int i71 = heVar4.q;
                        int i72 = heVar4.p;
                        ?? r123 = (lr0) heVar4.o;
                        neVar2 = heVar4.n;
                        int[] iArr7 = (int[]) heVar4.m;
                        cd1 cd1Var11 = (cd1) heVar4.l;
                        hashSet3 = (HashSet) heVar4.k;
                        arrayList2 = (ArrayList) heVar4.j;
                        str9 = (String) heVar4.i;
                        String str35 = heVar4.h;
                        zArr2 = heVar4.g;
                        activityPowerBench4 = heVar4.f;
                        xk1.B1(obj3);
                        str = "cpu-bench";
                        i16 = i72;
                        str5 = "0";
                        str6 = "";
                        str2 = str35;
                        i15 = i71;
                        j2 = j11;
                        str8 = "clusters";
                        m00Var4 = m00Var8;
                        i18 = i70;
                        str7 = "1";
                        iArr = iArr7;
                        i19 = i69;
                        heVar2 = heVar4;
                        ydVar2 = r123;
                        cd1Var = cd1Var11;
                        obj = obj3;
                        i17 = i68;
                        str3 = " ";
                        w81Var = (w81) obj;
                        i20 = w81Var.c;
                        y81 G4 = activityPowerBench4.G();
                        y81 G22 = activityPowerBench4.G();
                        int progress52 = activityPowerBench4.v().getProgress();
                        he heVar52 = heVar2;
                        int[] iArr42 = iArr;
                        int progress62 = ((SeekBar) activityPowerBench4.k.a(ex0VarArr[8])).getProgress();
                        int i412 = i17 * 1000;
                        yd ydVar62 = ydVar2;
                        cd1 cd1Var62 = cd1Var;
                        int i422 = (int) (j2 / 1000);
                        boolean[] zArr62 = activityPowerBench4.S;
                        ym1 ym1Var22 = jt0.c;
                        boolean a22 = jt0.a();
                        G22.getClass();
                        int i432 = i19;
                        xk1.A(str2, "method");
                        m00 m00Var92 = m00Var4;
                        xk1.A(zArr62, "cpus");
                        long j62 = j2;
                        ContentValues contentValues3 = new ContentValues();
                        w81Var2 = w81Var;
                        contentValues3.put("time", Long.valueOf(System.currentTimeMillis()));
                        contentValues3.put("method", str2);
                        contentValues3.put("thread_count", Integer.valueOf(progress52));
                        contentValues3.put("target_load", Integer.valueOf(i18));
                        contentValues3.put("load_period_ms", Integer.valueOf(progress62));
                        contentValues3.put("step_duration", Integer.valueOf(i422));
                        ArrayList arrayList62 = new ArrayList(zArr62.length);
                        while (r4 < r3) {
                        }
                        contentValues3.put("cpus", ww.B2(arrayList62, ",", null, null, null, 62));
                        contentValues3.put("cpu_min_freq", Integer.valueOf(i16));
                        contentValues3.put("cpu_max_freq", Integer.valueOf(i15));
                        contentValues3.put("ddr_min_freq", Integer.valueOf(i412));
                        contentValues3.put("idle_power", Integer.valueOf(i20));
                        contentValues3.put("charging", Integer.valueOf(a22 ? 1 : 0));
                        str10 = str18;
                        str11 = str6;
                        j3 = G22.a().insert(str10, str11, contentValues3);
                        rawQuery = G4.a().rawQuery("select * from session where id = ?", new String[]{String.valueOf(j3)});
                        if (rawQuery.moveToNext()) {
                        }
                        xk1.x(x81Var);
                        activityPowerBench4.I = x81Var;
                        xk1.d(activityPowerBench4.u(), activityPowerBench4.getString(R.string.pb_idle_power) + "#I     " + i20 + "mW\n");
                        ArrayList<w81> arrayList7222 = activityPowerBench4.H;
                        arrayList7222.clear();
                        arrayList7222.add(w81Var2);
                        activityPowerBench4.t().setSamples(arrayList7222);
                        xk1.d(activityPowerBench4.u(), activityPowerBench4.C());
                        ?? r1222 = iArr42;
                        cd1 cd1Var7222 = cd1Var62;
                        str18 = str10;
                        str12 = str11;
                        yd ydVar7222 = ydVar62;
                        ne neVar7222 = neVar2;
                        hashSet4 = hashSet3;
                        ArrayList arrayList8222 = arrayList2;
                        String str23222 = str9;
                        zArr3 = zArr2;
                        i21 = i432;
                        he heVar6222 = heVar52;
                        m00Var5 = m00Var92;
                        j4 = j62;
                        neVar7222.b();
                        ydVar7222.b();
                        int i442222 = i20;
                        str17 = str8;
                        xk1.z(arrayList8222, str17);
                        it2 = ww.T2(arrayList8222).iterator();
                        while (true) {
                            hasNext = it2.hasNext();
                            str15 = str17;
                            rt rtVar32222 = activityPowerBench4.F;
                            if (!hasNext) {
                            }
                        }
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                    case 7:
                    case 8:
                        xk1.B1(obj3);
                        return ur1Var;
                    case 5:
                        int i73 = heVar4.r;
                        int i74 = heVar4.q;
                        long j12 = heVar4.v;
                        int i75 = heVar4.p;
                        ?? r8 = heVar4.n;
                        ?? r9 = (lr0) heVar4.m;
                        int[] iArr8 = (int[]) heVar4.l;
                        cd1 cd1Var12 = (cd1) heVar4.k;
                        HashSet hashSet9 = (HashSet) heVar4.j;
                        ArrayList arrayList12 = (ArrayList) heVar4.i;
                        String str36 = heVar4.h;
                        boolean[] zArr10 = heVar4.g;
                        ActivityPowerBench activityPowerBench9 = heVar4.f;
                        xk1.B1(obj3);
                        str13 = "cpu-bench";
                        str5 = "0";
                        str12 = "";
                        m00Var6 = m00Var8;
                        hashSet4 = hashSet9;
                        i22 = i75;
                        cd1Var2 = cd1Var12;
                        obj2 = obj3;
                        i23 = i74;
                        heVar3 = heVar4;
                        activityPowerBench5 = activityPowerBench9;
                        r11 = iArr8;
                        i24 = i73;
                        arrayList3 = arrayList12;
                        str14 = str36;
                        str3 = " ";
                        zArr4 = zArr10;
                        str15 = "clusters";
                        neVar3 = r9;
                        j4 = j12;
                        ydVar3 = r8;
                        w81 w81Var42 = (w81) obj2;
                        int i502 = i23;
                        w81Var42.d = w81Var42.c - i24;
                        heVar3.f = activityPowerBench5;
                        heVar3.g = zArr4;
                        heVar3.h = str14;
                        heVar3.i = arrayList3;
                        heVar3.j = hashSet4;
                        heVar3.k = cd1Var2;
                        heVar3.l = r11;
                        heVar3.m = neVar3;
                        heVar3.n = ydVar3;
                        heVar3.o = w81Var42;
                        heVar3.p = i22;
                        heVar3.v = j4;
                        heVar3.q = i502;
                        heVar3.r = i24;
                        int i512 = i24;
                        heVar3.y = 6;
                        activityPowerBench4 = activityPowerBench5;
                        boolean[] zArr72 = zArr4;
                        m00Var7 = m00Var6;
                        if (q30.I(3000L, heVar3) != m00Var7) {
                        }
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        int i76 = heVar4.r;
                        int i77 = heVar4.q;
                        long j13 = heVar4.v;
                        int i78 = heVar4.p;
                        w81Var3 = (w81) heVar4.o;
                        ?? r82 = heVar4.n;
                        ?? r92 = (lr0) heVar4.m;
                        int[] iArr9 = (int[]) heVar4.l;
                        i25 = i76;
                        cd1 cd1Var13 = (cd1) heVar4.k;
                        HashSet hashSet10 = (HashSet) heVar4.j;
                        ArrayList arrayList13 = (ArrayList) heVar4.i;
                        String str37 = heVar4.h;
                        boolean[] zArr11 = heVar4.g;
                        activityPowerBench4 = heVar4.f;
                        xk1.B1(obj3);
                        str13 = "cpu-bench";
                        str5 = "0";
                        str12 = "";
                        m00Var5 = m00Var8;
                        cd1Var2 = cd1Var13;
                        hashSet4 = hashSet10;
                        iArr2 = iArr9;
                        ydVar4 = r82;
                        neVar4 = r92;
                        i21 = i77;
                        arrayList4 = arrayList13;
                        zArr3 = zArr11;
                        str3 = " ";
                        str16 = str37;
                        str15 = "clusters";
                        i26 = i78;
                        j4 = j13;
                        f30 f30Var42 = f30.f142a;
                        String str262 = str16;
                        ArrayList arrayList92 = arrayList4;
                        ne neVar92 = neVar4;
                        long j72 = j4;
                        String str272 = str13;
                        jw0 jw0Var22 = new jw0(f30.M(str272, "score", null));
                        w81Var3.f = jw0Var22.d("score");
                        w81Var3.h = jw0Var22.h("perfStat");
                        activityPowerBench4.H.add(w81Var3);
                        if (w81Var3.e >= i21) {
                        }
                        break;
                    case 9:
                        activityPowerBench4 = heVar4.f;
                        xk1.B1(obj3);
                        activityPowerBench4.E().post(new vd(activityPowerBench4, 1));
                        return ur1Var;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        heVar = new he(activityPowerBench, kzVar);
        he heVar42 = heVar;
        Object obj32 = heVar42.w;
        m00 m00Var82 = m00.c;
        i = heVar42.y;
        ur1 ur1Var2 = ur1.f627a;
        ex0[] ex0VarArr2 = U;
        String str182 = "session";
        switch (i) {
        }
    }

    public static String r(String str, int i) {
        int max = Math.max(0, i - str.length());
        if (max < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + max + '.').toString());
        }
        String str2 = "";
        if (max != 0) {
            if (max != 1) {
                int length = " ".length();
                if (length != 0) {
                    if (length != 1) {
                        StringBuilder sb = new StringBuilder(" ".length() * max);
                        pv0 it = new qv0(1, max, 1).iterator();
                        while (it.e) {
                            it.b();
                            sb.append((CharSequence) " ");
                        }
                        str2 = sb.toString();
                        xk1.z(str2, "{\n                    va…tring()\n                }");
                    } else {
                        char charAt = " ".charAt(0);
                        char[] cArr = new char[max];
                        for (int i2 = 0; i2 < max; i2++) {
                            cArr[i2] = charAt;
                        }
                        str2 = new String(cArr);
                    }
                }
            } else {
                str2 = " ".toString();
            }
        }
        return wk1.e(str, str2);
    }

    public static String s(ActivityPowerBench activityPowerBench, int i) {
        activityPowerBench.getClass();
        return r(String.valueOf(i), 11);
    }

    public final List B() {
        return (List) this.N.a();
    }

    public final String C() {
        StringBuilder sb = new StringBuilder();
        this.F.getClass();
        ArrayList d = rt.d();
        xk1.z(d, "cpuUtil.clusterInfo");
        Iterator it = ww.T2(d).iterator();
        while (it.hasNext()) {
            sb.append(r("cluster" + ((av0) it.next()).f31a, 11));
        }
        sb.append(r("Power(mW)", 11));
        sb.append(r("-#I(mW)", 11));
        sb.append(r("Score", 11));
        sb.append(r("CPU(°C)", 11));
        sb.append(r("Score/mW", 11));
        sb.append(r("Cycles/mW", 11));
        sb.append("\n");
        String sb2 = sb.toString();
        xk1.z(sb2, "headers.toString()");
        return sb2;
    }

    public final String D(x81 x81Var) {
        String str = x81Var.e;
        boolean[] zArr = x81Var.f;
        if (zArr == null) {
            xk1.C1("cpus");
            throw null;
        }
        String A = A(zArr);
        int i = x81Var.c;
        int i2 = x81Var.d;
        String e = (xk1.g(str, "int") || xk1.g(str, "float")) ? wk1.e(getString(R.string.pb_random_mem_access), " 10    ") : "";
        String str2 = (String) ((Map) this.P.a()).get(str);
        return ((String) this.E.a()) + "     " + str2 + "     " + x81Var.b + getString(R.string.pb_threads) + "    " + e + "CPU " + A + "    " + getString(R.string.pb_target_load) + " " + i + "    " + getString(R.string.pb_ddr_min) + " " + i2;
    }

    public final LinearLayout E() {
        return (LinearLayout) this.d.a(U[0]);
    }

    public final String F(boolean[] zArr, w81 w81Var) {
        StringBuilder sb = new StringBuilder();
        this.F.getClass();
        ArrayList d = rt.d();
        int i = 0;
        if (w81Var.h.length() > 0) {
            int size = d.size() + 6;
            for (int i2 = 0; i2 < size; i2++) {
                sb.append(r("--------", 11));
            }
        }
        sb.append("\n");
        Iterator it = d.iterator();
        while (it.hasNext()) {
            String[] strArr = (String[]) it.next();
            ArrayList b = w81Var.b();
            String str = strArr[0];
            xk1.z(str, "cluster[0]");
            Object obj = b.get(Integer.parseInt(str));
            xk1.z(obj, "stat.frequencies[cluster[0].toInt()]");
            sb.append(s(this, ((Number) obj).intValue()));
        }
        sb.append(s(this, w81Var.c));
        sb.append(s(this, w81Var.d));
        sb.append(s(this, w81Var.f));
        sb.append(s(this, w81Var.e));
        Iterator it2 = ww.T2(w81Var.a()).iterator();
        while (it2.hasNext()) {
            av0 av0Var = (av0) it2.next();
            if (zArr[av0Var.f31a]) {
                i += ((Number) av0Var.b).intValue();
            }
        }
        int i3 = w81Var.d;
        if (i3 > 0) {
            double d2 = i3;
            String format = String.format(" %.2f", Arrays.copyOf(new Object[]{Double.valueOf(w81Var.f / d2)}, 1));
            xk1.z(format, "format(format, *args)");
            sb.append(r(format, 11));
            String format2 = String.format(" %.2f", Arrays.copyOf(new Object[]{Double.valueOf(i / d2)}, 1));
            xk1.z(format2, "format(format, *args)");
            sb.append(r(format2, 11));
        }
        if (w81Var.h.length() > 0) {
            sb.append("\n");
            sb.append(w81Var.h);
        }
        String sb2 = sb.toString();
        xk1.z(sb2, "text.toString()");
        return sb2;
    }

    public final y81 G() {
        return (y81) this.T.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0268 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x030b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x030c -> B:13:0x0317). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H(int i, kz kzVar) {
        ge geVar;
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer[] numArr;
        qt[] i3;
        ArrayList arrayList3;
        Integer[] numArr2;
        Integer[] numArr3;
        String str;
        String str2;
        int i4;
        int i5;
        ActivityPowerBench activityPowerBench;
        int i6;
        ArrayList arrayList4;
        int i7;
        Integer[] numArr4;
        qt[] qtVarArr;
        ArrayList arrayList5;
        String str3;
        Integer[] numArr5;
        qt[] qtVarArr2;
        ArrayList arrayList6;
        Integer[] numArr6;
        Integer[] numArr7;
        ArrayList arrayList7;
        long j;
        int i8;
        ActivityPowerBench activityPowerBench2;
        ArrayList arrayList8;
        Iterator it;
        m00 m00Var;
        long currentTimeMillis;
        ArrayList arrayList9;
        Integer[] numArr8;
        ArrayList arrayList10;
        qt[] qtVarArr3;
        long j2;
        int i9;
        boolean z;
        if (kzVar instanceof ge) {
            geVar = (ge) kzVar;
            int i10 = geVar.t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                geVar.t = i10 - Integer.MIN_VALUE;
                Object obj = geVar.r;
                m00 m00Var2 = m00.c;
                i2 = geVar.t;
                String str4 = "cpu";
                String str5 = "clusterFreq[cluster.index].cur";
                String str6 = "cpuUtil.clusterInfo";
                if (i2 != 0) {
                    xk1.B1(obj);
                    arrayList = new ArrayList();
                    arrayList2 = new ArrayList();
                    rt rtVar = this.F;
                    rtVar.getClass();
                    int f = rt.f();
                    numArr = new Integer[f];
                    for (int i11 = 0; i11 < f; i11++) {
                        numArr[i11] = new Integer(0);
                    }
                    i3 = rtVar.i();
                    arrayList3 = new ArrayList();
                    int f2 = rt.f();
                    numArr2 = new Integer[f2];
                    for (int i12 = 0; i12 < f2; i12++) {
                        numArr2[i12] = new Integer(0);
                    }
                    int f3 = rt.f();
                    numArr3 = new Integer[f3];
                    int i13 = 0;
                    while (i13 < f3) {
                        numArr3[i13] = new Integer(0);
                        i13++;
                        f3 = f3;
                    }
                    ArrayList d = rt.d();
                    xk1.z(d, "cpuUtil.clusterInfo");
                    Iterator it2 = ww.T2(d).iterator();
                    while (it2.hasNext()) {
                        av0 av0Var = (av0) it2.next();
                        String str7 = i3[av0Var.f31a].c;
                        xk1.z(str7, str5);
                        Iterator it3 = it2;
                        int parseInt = Integer.parseInt(str7) / 1000;
                        Object obj2 = av0Var.b;
                        String str8 = str5;
                        xk1.z(obj2, "cluster.value");
                        String[] strArr = (String[]) obj2;
                        int length = strArr.length;
                        String str9 = str6;
                        int i14 = 0;
                        while (i14 < length) {
                            int i15 = length;
                            String str10 = strArr[i14];
                            xk1.z(str10, "cpu");
                            numArr2[Integer.parseInt(str10)] = new Integer(parseInt);
                            numArr3[Integer.parseInt(str10)] = new Integer(parseInt * 1400);
                            i14++;
                            length = i15;
                            parseInt = parseInt;
                            strArr = strArr;
                        }
                        arrayList3.add(rt.r(av0Var.f31a));
                        it2 = it3;
                        str5 = str8;
                        str6 = str9;
                    }
                    str = str5;
                    str2 = str6;
                    geVar.f = this;
                    geVar.g = arrayList;
                    geVar.h = arrayList2;
                    geVar.i = numArr;
                    geVar.j = i3;
                    geVar.k = arrayList3;
                    geVar.l = numArr2;
                    geVar.m = numArr3;
                    i4 = i;
                    geVar.o = i4;
                    i5 = 1;
                    geVar.t = 1;
                    if (q30.I(2000L, geVar) == m00Var2) {
                        return m00Var2;
                    }
                    activityPowerBench = this;
                } else if (i2 == 1) {
                    int i16 = geVar.o;
                    numArr3 = geVar.m;
                    numArr2 = geVar.l;
                    arrayList3 = geVar.k;
                    i3 = geVar.j;
                    numArr = geVar.i;
                    arrayList2 = geVar.h;
                    arrayList = geVar.g;
                    activityPowerBench = geVar.f;
                    xk1.B1(obj);
                    i4 = i16;
                    str = "clusterFreq[cluster.index].cur";
                    str2 = "cpuUtil.clusterInfo";
                    i5 = 1;
                } else if (i2 == 2) {
                    j2 = geVar.q;
                    int i17 = geVar.p;
                    i7 = geVar.o;
                    ArrayList arrayList11 = geVar.n;
                    Integer[] numArr9 = geVar.m;
                    numArr4 = geVar.l;
                    ArrayList arrayList12 = geVar.k;
                    qt[] qtVarArr4 = geVar.j;
                    Integer[] numArr10 = geVar.i;
                    ArrayList arrayList13 = geVar.h;
                    ArrayList arrayList14 = geVar.g;
                    activityPowerBench2 = geVar.f;
                    xk1.B1(obj);
                    i9 = i17;
                    str3 = "cpu";
                    qtVarArr3 = qtVarArr4;
                    arrayList9 = arrayList12;
                    arrayList = arrayList14;
                    str2 = "cpuUtil.clusterInfo";
                    numArr8 = numArr9;
                    numArr = numArr10;
                    str = "clusterFreq[cluster.index].cur";
                    arrayList10 = arrayList11;
                    arrayList5 = arrayList13;
                    arrayList10.add(obj);
                    f30 f30Var = f30.f142a;
                    geVar.f = activityPowerBench2;
                    geVar.g = arrayList;
                    geVar.h = arrayList5;
                    geVar.i = numArr;
                    geVar.j = qtVarArr3;
                    geVar.k = arrayList9;
                    geVar.l = numArr4;
                    geVar.m = numArr8;
                    geVar.n = null;
                    geVar.o = i7;
                    geVar.p = i9;
                    geVar.q = j2;
                    geVar.t = 3;
                    obj = f30Var.n(geVar);
                    if (obj != m00Var2) {
                    }
                } else if (i2 == 3) {
                    long j3 = geVar.q;
                    int i18 = geVar.p;
                    i7 = geVar.o;
                    numArr7 = geVar.m;
                    numArr6 = geVar.l;
                    arrayList6 = geVar.k;
                    qtVarArr2 = geVar.j;
                    numArr5 = geVar.i;
                    ArrayList arrayList15 = geVar.h;
                    ArrayList arrayList16 = geVar.g;
                    activityPowerBench2 = geVar.f;
                    xk1.B1(obj);
                    str2 = "cpuUtil.clusterInfo";
                    arrayList8 = arrayList15;
                    arrayList7 = arrayList16;
                    str3 = "cpu";
                    str = "clusterFreq[cluster.index].cur";
                    j = j3;
                    i8 = i18;
                    it = ww.T2((Iterable) obj).iterator();
                    while (it.hasNext()) {
                    }
                    m00Var = m00Var2;
                    int i19 = i8;
                    currentTimeMillis = 1000 - (System.currentTimeMillis() - j);
                    geVar.f = activityPowerBench2;
                    geVar.g = arrayList7;
                    geVar.h = arrayList8;
                    geVar.i = numArr5;
                    geVar.j = qtVarArr2;
                    geVar.k = arrayList6;
                    geVar.l = numArr6;
                    geVar.m = numArr7;
                    geVar.o = i7;
                    geVar.p = i19;
                    geVar.t = 4;
                    if (q30.I(currentTimeMillis, geVar) != m00Var) {
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i20 = geVar.p;
                    int i21 = geVar.o;
                    numArr7 = geVar.m;
                    Integer[] numArr11 = geVar.l;
                    ArrayList arrayList17 = geVar.k;
                    qt[] qtVarArr5 = geVar.j;
                    Integer[] numArr12 = geVar.i;
                    ArrayList arrayList18 = geVar.h;
                    ArrayList arrayList19 = geVar.g;
                    ActivityPowerBench activityPowerBench3 = geVar.f;
                    xk1.B1(obj);
                    arrayList4 = arrayList17;
                    str3 = "cpu";
                    str = "clusterFreq[cluster.index].cur";
                    str2 = "cpuUtil.clusterInfo";
                    Integer[] numArr13 = numArr11;
                    qtVarArr = qtVarArr5;
                    arrayList = arrayList19;
                    activityPowerBench = activityPowerBench3;
                    numArr = numArr12;
                    int i22 = 1;
                    int i23 = i21;
                    i7 = i23 + i22;
                    i6 = i20;
                    numArr3 = numArr7;
                    arrayList5 = arrayList18;
                    str4 = str3;
                    numArr4 = numArr13;
                    if (i7 >= i6) {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        arrayList.add(new Double(jt0.h * jt0.g));
                        f30 f30Var2 = f30.f142a;
                        geVar.f = activityPowerBench;
                        geVar.g = arrayList;
                        geVar.h = arrayList5;
                        geVar.i = numArr;
                        geVar.j = qtVarArr;
                        geVar.k = arrayList4;
                        geVar.l = numArr4;
                        geVar.m = numArr3;
                        geVar.n = arrayList5;
                        geVar.o = i7;
                        geVar.p = i6;
                        geVar.q = currentTimeMillis2;
                        geVar.t = 2;
                        int i24 = i6;
                        Object t = f30.f142a.t(str4, null, geVar);
                        if (t == m00Var2) {
                            return m00Var2;
                        }
                        activityPowerBench2 = activityPowerBench;
                        arrayList9 = arrayList4;
                        obj = t;
                        i9 = i24;
                        str3 = str4;
                        qtVarArr3 = qtVarArr;
                        numArr8 = numArr3;
                        j2 = currentTimeMillis2;
                        arrayList10 = arrayList5;
                        arrayList10.add(obj);
                        f30 f30Var3 = f30.f142a;
                        geVar.f = activityPowerBench2;
                        geVar.g = arrayList;
                        geVar.h = arrayList5;
                        geVar.i = numArr;
                        geVar.j = qtVarArr3;
                        geVar.k = arrayList9;
                        geVar.l = numArr4;
                        geVar.m = numArr8;
                        geVar.n = null;
                        geVar.o = i7;
                        geVar.p = i9;
                        geVar.q = j2;
                        geVar.t = 3;
                        obj = f30Var3.n(geVar);
                        if (obj != m00Var2) {
                            return m00Var2;
                        }
                        long j4 = j2;
                        i8 = i9;
                        arrayList8 = arrayList5;
                        numArr7 = numArr8;
                        arrayList7 = arrayList;
                        qtVarArr2 = qtVarArr3;
                        j = j4;
                        ArrayList arrayList20 = arrayList9;
                        numArr5 = numArr;
                        numArr6 = numArr4;
                        arrayList6 = arrayList20;
                        it = ww.T2((Iterable) obj).iterator();
                        while (it.hasNext()) {
                            av0 av0Var2 = (av0) it.next();
                            Iterator it4 = it;
                            int intValue = ((Number) av0Var2.b).intValue();
                            m00 m00Var3 = m00Var2;
                            int i25 = av0Var2.f31a;
                            int i26 = i8;
                            if (intValue > numArr7[i25].intValue()) {
                                numArr5[i25] = new Integer(numArr6[i25].intValue() + numArr5[i25].intValue());
                            } else {
                                numArr5[i25] = new Integer(((Number) av0Var2.b).intValue() + numArr5[i25].intValue());
                            }
                            it = it4;
                            m00Var2 = m00Var3;
                            i8 = i26;
                        }
                        m00Var = m00Var2;
                        int i192 = i8;
                        currentTimeMillis = 1000 - (System.currentTimeMillis() - j);
                        geVar.f = activityPowerBench2;
                        geVar.g = arrayList7;
                        geVar.h = arrayList8;
                        geVar.i = numArr5;
                        geVar.j = qtVarArr2;
                        geVar.k = arrayList6;
                        geVar.l = numArr6;
                        geVar.m = numArr7;
                        geVar.o = i7;
                        geVar.p = i192;
                        geVar.t = 4;
                        if (q30.I(currentTimeMillis, geVar) != m00Var) {
                            return m00Var;
                        }
                        m00Var2 = m00Var;
                        qtVarArr = qtVarArr2;
                        i20 = i192;
                        arrayList = arrayList7;
                        arrayList4 = arrayList6;
                        arrayList18 = arrayList8;
                        numArr13 = numArr6;
                        numArr = numArr5;
                        activityPowerBench = activityPowerBench2;
                        i23 = i7;
                        i22 = 1;
                        i7 = i23 + i22;
                        i6 = i20;
                        numArr3 = numArr7;
                        arrayList5 = arrayList18;
                        str4 = str3;
                        numArr4 = numArr13;
                        if (i7 >= i6) {
                            activityPowerBench.F.getClass();
                            ArrayList d2 = rt.d();
                            xk1.z(d2, str2);
                            Iterator it5 = ww.T2(d2).iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    z = true;
                                    break;
                                }
                                av0 av0Var3 = (av0) it5.next();
                                int i27 = av0Var3.f31a;
                                activityPowerBench.F.getClass();
                                HashMap r = rt.r(i27);
                                int i28 = av0Var3.f31a;
                                Object obj3 = arrayList4.get(i28);
                                xk1.z(obj3, "cpuTimeStat[cluster.index]");
                                HashMap hashMap = (HashMap) obj3;
                                HashMap hashMap2 = new HashMap();
                                for (Map.Entry entry : r.entrySet()) {
                                    Object key = entry.getKey();
                                    xk1.z(key, "item.key");
                                    long longValue = ((Number) entry.getValue()).longValue();
                                    Object obj4 = hashMap.get(entry.getKey());
                                    xk1.x(obj4);
                                    hashMap2.put(key, new Long(longValue - ((Number) obj4).longValue()));
                                }
                                Collection values = hashMap2.values();
                                xk1.z(values, "durations.values");
                                Iterator it6 = values.iterator();
                                long j5 = 0;
                                while (it6.hasNext()) {
                                    j5 += ((Number) it6.next()).longValue();
                                }
                                String str11 = qtVarArr[i28].c;
                                String str12 = str;
                                xk1.z(str11, str12);
                                xk1.x(hashMap2.get(new Integer(Integer.parseInt(str11))));
                                if ((((int) ((Number) r2).longValue()) * 100) / j5 < 95) {
                                    z = false;
                                    break;
                                }
                                str = str12;
                            }
                            w81 w81Var = new w81();
                            w81Var.c = -((int) ww.s2(arrayList));
                            ArrayList arrayList21 = new ArrayList(numArr.length);
                            for (Integer num : numArr) {
                                arrayList21.add(new Integer((num.intValue() / 1000) / arrayList.size()));
                            }
                            w81Var.f675a = new ArrayList(ww.P2(arrayList21));
                            double s2 = ww.s2(arrayList5);
                            if (Double.isNaN(s2)) {
                                throw new IllegalArgumentException("Cannot round NaN value.");
                            }
                            w81Var.e = s2 > 2.147483647E9d ? Integer.MAX_VALUE : s2 < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(s2);
                            w81Var.b = new ArrayList(sq.n2(numArr4));
                            w81Var.g = z;
                            return w81Var;
                        }
                    }
                }
                i6 = i4 - i5;
                arrayList4 = arrayList3;
                i7 = 2;
                ArrayList arrayList22 = arrayList2;
                numArr4 = numArr2;
                qtVarArr = i3;
                arrayList5 = arrayList22;
                if (i7 >= i6) {
                }
            }
        }
        geVar = new ge(this, kzVar);
        Object obj5 = geVar.r;
        m00 m00Var22 = m00.c;
        i2 = geVar.t;
        String str42 = "cpu";
        String str52 = "clusterFreq[cluster.index].cur";
        String str62 = "cpuUtil.clusterInfo";
        if (i2 != 0) {
        }
        i6 = i4 - i5;
        arrayList4 = arrayList3;
        i7 = 2;
        ArrayList arrayList222 = arrayList2;
        numArr4 = numArr2;
        qtVarArr = i3;
        arrayList5 = arrayList222;
        if (i7 >= i6) {
        }
    }

    public final void I() {
        Object obj;
        HashSet hashSet = new HashSet();
        this.F.getClass();
        ArrayList d = rt.d();
        xk1.z(d, "cpuUtil.clusterInfo");
        Iterator it = ww.T2(d).iterator();
        while (true) {
            if (!it.hasNext()) {
                this.R = ww.L2(ww.P2(hashSet), new vz(25));
                SeekBar x = x();
                x.setFormatter(new be(this, 6));
                x.setMax(this.R.size() - 1);
                x.setMin(0);
                x.setProgress(0);
                SeekBar w = w();
                w.setFormatter(new be(this, 7));
                w.setMax(this.R.size() - 1);
                w.setMin(0);
                w.setProgress(w.getMax());
                return;
            }
            av0 av0Var = (av0) it.next();
            Object obj2 = av0Var.b;
            xk1.z(obj2, "cluster.value");
            Object[] objArr = (Object[]) obj2;
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj3 : objArr) {
                String str = (String) obj3;
                xk1.z(str, "it");
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (this.S[((Number) obj).intValue()]) {
                    break;
                }
            }
            if (obj != null) {
                String[] c = rt.c(av0Var.f31a);
                xk1.z(c, "cpuUtil.getAvailableFrequencies(cluster.index)");
                for (String str2 : c) {
                    xk1.z(str2, "freq");
                    hashSet.add(Integer.valueOf(Integer.parseInt(str2)));
                }
            }
        }
    }

    public final void J() {
        lw0 lw0Var = this.K;
        if (lw0Var != null) {
            q30.k(lw0Var);
        }
        this.K = null;
        int i = 0;
        y().setVisibility(0);
        z().setVisibility(0);
        f30 f30Var = f30.f142a;
        p4 p4Var = p4.l;
        xw0 xw0Var = new xw0();
        p4Var.i(xw0Var);
        String jw0Var = xw0Var.toString();
        xk1.z(jw0Var, "json {\n            \"dura…to 1\n        }.toString()");
        f30.M("cpu-bench", jw0Var, null);
        rt rtVar = this.F;
        rtVar.getClass();
        ArrayList d = rt.d();
        xk1.z(d, "cpuUtil.clusterInfo");
        Iterator it = ww.T2(d).iterator();
        while (it.hasNext()) {
            av0 av0Var = (av0) it.next();
            rt.u(this.G, av0Var.f31a);
            Object obj = av0Var.b;
            xk1.z(obj, "cluster.value");
            Object d2 = sq.d2((Object[]) obj);
            xk1.z(d2, "cluster.value.first()");
            rtVar.v(String.valueOf(rt.h(Integer.parseInt((String) d2))), av0Var.f31a);
        }
        E().post(new vd(this, i));
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_power_bench);
        I();
        ex0[] ex0VarArr = U;
        final int i = 2;
        TextView textView = (TextView) this.f.a(ex0VarArr[2]);
        String string = getString(R.string.pb_more);
        xk1.z(string, "getString(R.string.pb_more)");
        xk1.a(textView, string, new yd(this, 8));
        int i2 = 5;
        Tags tags = (Tags) this.h.a(ex0VarArr[5]);
        Collection values = ((LinkedHashMap) this.O.a()).values();
        xk1.z(values, "calcOptions.values");
        final int i3 = 0;
        final int i4 = 1;
        tags.a((String[]) values.toArray(new String[0]), 0).b = new be(this, i4);
        SeekBar v = v();
        boolean[] zArr = this.S;
        ArrayList arrayList = new ArrayList();
        for (boolean z : zArr) {
            if (z) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        v.setMax(arrayList.size());
        v.setProgress(v.getMax());
        SeekBar seekBar = (SeekBar) this.r.a(ex0VarArr[16]);
        seekBar.setMax(B().size() - 1);
        seekBar.setMin(0);
        seekBar.setProgress(seekBar.getMin());
        this.F.getClass();
        final int i5 = 3;
        if (mz.I()) {
            seekBar.setFormatter(new be(this, i));
        } else {
            seekBar.setFormatter(new be(this, i5));
        }
        SeekBar seekBar2 = (SeekBar) this.s.a(ex0VarArr[17]);
        kq1 kq1Var = new kq1();
        if (((Boolean) ((ym1) ((xx0) kq1Var.f)).a()).booleanValue() && kq1Var.d()) {
            seekBar2.setProgress(104);
        }
        x().setOnChange(new be(this, 4));
        w().setOnChange(new be(this, i2));
        ArrayList arrayList2 = new ArrayList();
        for (int i6 = 0; i6 < this.J; i6++) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = wk1.d("CPU ", i6);
            StringBuilder sb = new StringBuilder();
            sb.append(i6);
            mj1Var.c = sb.toString();
            mj1Var.d = true;
            arrayList2.add(mj1Var);
        }
        ((TextView) this.o.a(ex0VarArr[13])).setOnClickListener(new zj(this, 23, arrayList2));
        TextView u = u();
        File file = new File("/system/fonts/DroidSansMono.ttf");
        if (file.exists()) {
            u.setTypeface(Typeface.createFromFile(file));
        }
        ((Button) this.u.a(ex0VarArr[20])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ud
            public final /* synthetic */ ActivityPowerBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i3;
                int i8 = 0;
                ActivityPowerBench activityPowerBench = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        p5.fullScreen$default(activityPowerBench, false, 1, null);
                        fq fqVar = Scene.e;
                        if (nv1.E().getBoolean("dynamic_control", false)) {
                            int i9 = w80.f674a;
                            String string2 = activityPowerBench.getString(R.string.warn);
                            xk1.z(string2, "getString(R.string.warn)");
                            String string3 = activityPowerBench.getString(R.string.pb_perf_control);
                            xk1.z(string3, "getString(R.string.pb_perf_control)");
                            nv1.G(activityPowerBench, string2, string3, null).b(false);
                            return;
                        }
                        if (SystemClock.elapsedRealtime() < 300000) {
                            int i10 = w80.f674a;
                            String string4 = activityPowerBench.getString(R.string.pb_wait_idle);
                            xk1.z(string4, "getString(R.string.pb_wait_idle)");
                            String string5 = activityPowerBench.getString(R.string.pb_wait_idle_full);
                            xk1.z(string5, "getString(R.string.pb_wait_idle_full)");
                            nv1.G(activityPowerBench, string4, string5, null).b(false);
                            return;
                        }
                        yd ydVar = new yd(activityPowerBench, 7);
                        ym1 ym1Var = jt0.c;
                        if (!jt0.a()) {
                            ydVar.b();
                            return;
                        }
                        int i11 = w80.f674a;
                        String string6 = activityPowerBench.getString(R.string.pb_power_invalid);
                        xk1.z(string6, "getString(R.string.pb_power_invalid)");
                        String string7 = activityPowerBench.getString(R.string.pb_power_invalid_full);
                        xk1.z(string7, "getString(R.string.pb_power_invalid_full)");
                        nv1.j(activityPowerBench, string6, string7, new wd(ydVar, i8), null);
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        CyclesPowerView t = activityPowerBench.t();
                        t.setShowFreq(true ^ t.getShowFreq());
                        ((TextView) activityPowerBench.x.a(ActivityPowerBench.U[23])).setText(t.getShowFreq() ? "(MHz)" : "(M Cycles)");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        y81 G = activityPowerBench.G();
                        G.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Cursor query = G.a().query("session", null, null, null, null, null, "time desc");
                        while (query.moveToNext()) {
                            try {
                                arrayList3.add(y81.c(query));
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    xk1.D(query, th);
                                    throw th2;
                                }
                            }
                        }
                        xk1.D(query, null);
                        ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            x81 x81Var = (x81) it.next();
                            mj1 mj1Var2 = new mj1(activityPowerBench.D(x81Var), String.valueOf(x81Var.f703a));
                            mj1Var2.e = x81Var;
                            arrayList4.add(mj1Var2);
                        }
                        a90 a90Var = new a90(activityPowerBench.getThemeMode().f553a, arrayList4, false, new ae(activityPowerBench, i8), 7);
                        if (a90Var.v0) {
                            a90Var.v0 = false;
                            View view2 = a90Var.H;
                            if (view2 != null) {
                                view2.post(new lx(11, a90Var));
                            }
                        }
                        be beVar = new be(activityPowerBench, i8);
                        a90Var.x0 = beVar;
                        dk dkVar = (dk) xk1.f0(a90Var.s0);
                        if (dkVar != null) {
                            dkVar.k = beVar;
                        }
                        a90Var.W(activityPowerBench.getSupportFragmentManager(), "PowerBenchSessions");
                        return;
                    default:
                        ex0[] ex0VarArr5 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        if (activityPowerBench.H.size() < 2) {
                            fq fqVar2 = Scene.e;
                            String string8 = activityPowerBench.getString(R.string.pb_need_more);
                            xk1.z(string8, "getString(R.string.pb_need_more)");
                            nv1.Y(string8, 0);
                            return;
                        }
                        x81 x81Var2 = activityPowerBench.I;
                        if (x81Var2 == null) {
                            xk1.C1("session");
                            throw null;
                        }
                        String D = activityPowerBench.D(x81Var2);
                        String string9 = activityPowerBench.getString(R.string.fps_export_type_img);
                        xk1.z(string9, "getString(R.string.fps_export_type_img)");
                        String string10 = activityPowerBench.getString(R.string.fps_export_type_csv);
                        xk1.z(string10, "getString(R.string.fps_export_type_csv)");
                        nv1.U(activityPowerBench, new String[]{string9, string10}, 0, new ef1(activityPowerBench, 9, D)).c();
                        return;
                }
            }
        });
        ((ImageView) this.y.a(ex0VarArr[24])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ud
            public final /* synthetic */ ActivityPowerBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i4;
                int i8 = 0;
                ActivityPowerBench activityPowerBench = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        p5.fullScreen$default(activityPowerBench, false, 1, null);
                        fq fqVar = Scene.e;
                        if (nv1.E().getBoolean("dynamic_control", false)) {
                            int i9 = w80.f674a;
                            String string2 = activityPowerBench.getString(R.string.warn);
                            xk1.z(string2, "getString(R.string.warn)");
                            String string3 = activityPowerBench.getString(R.string.pb_perf_control);
                            xk1.z(string3, "getString(R.string.pb_perf_control)");
                            nv1.G(activityPowerBench, string2, string3, null).b(false);
                            return;
                        }
                        if (SystemClock.elapsedRealtime() < 300000) {
                            int i10 = w80.f674a;
                            String string4 = activityPowerBench.getString(R.string.pb_wait_idle);
                            xk1.z(string4, "getString(R.string.pb_wait_idle)");
                            String string5 = activityPowerBench.getString(R.string.pb_wait_idle_full);
                            xk1.z(string5, "getString(R.string.pb_wait_idle_full)");
                            nv1.G(activityPowerBench, string4, string5, null).b(false);
                            return;
                        }
                        yd ydVar = new yd(activityPowerBench, 7);
                        ym1 ym1Var = jt0.c;
                        if (!jt0.a()) {
                            ydVar.b();
                            return;
                        }
                        int i11 = w80.f674a;
                        String string6 = activityPowerBench.getString(R.string.pb_power_invalid);
                        xk1.z(string6, "getString(R.string.pb_power_invalid)");
                        String string7 = activityPowerBench.getString(R.string.pb_power_invalid_full);
                        xk1.z(string7, "getString(R.string.pb_power_invalid_full)");
                        nv1.j(activityPowerBench, string6, string7, new wd(ydVar, i8), null);
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        CyclesPowerView t = activityPowerBench.t();
                        t.setShowFreq(true ^ t.getShowFreq());
                        ((TextView) activityPowerBench.x.a(ActivityPowerBench.U[23])).setText(t.getShowFreq() ? "(MHz)" : "(M Cycles)");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        y81 G = activityPowerBench.G();
                        G.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Cursor query = G.a().query("session", null, null, null, null, null, "time desc");
                        while (query.moveToNext()) {
                            try {
                                arrayList3.add(y81.c(query));
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    xk1.D(query, th);
                                    throw th2;
                                }
                            }
                        }
                        xk1.D(query, null);
                        ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            x81 x81Var = (x81) it.next();
                            mj1 mj1Var2 = new mj1(activityPowerBench.D(x81Var), String.valueOf(x81Var.f703a));
                            mj1Var2.e = x81Var;
                            arrayList4.add(mj1Var2);
                        }
                        a90 a90Var = new a90(activityPowerBench.getThemeMode().f553a, arrayList4, false, new ae(activityPowerBench, i8), 7);
                        if (a90Var.v0) {
                            a90Var.v0 = false;
                            View view2 = a90Var.H;
                            if (view2 != null) {
                                view2.post(new lx(11, a90Var));
                            }
                        }
                        be beVar = new be(activityPowerBench, i8);
                        a90Var.x0 = beVar;
                        dk dkVar = (dk) xk1.f0(a90Var.s0);
                        if (dkVar != null) {
                            dkVar.k = beVar;
                        }
                        a90Var.W(activityPowerBench.getSupportFragmentManager(), "PowerBenchSessions");
                        return;
                    default:
                        ex0[] ex0VarArr5 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        if (activityPowerBench.H.size() < 2) {
                            fq fqVar2 = Scene.e;
                            String string8 = activityPowerBench.getString(R.string.pb_need_more);
                            xk1.z(string8, "getString(R.string.pb_need_more)");
                            nv1.Y(string8, 0);
                            return;
                        }
                        x81 x81Var2 = activityPowerBench.I;
                        if (x81Var2 == null) {
                            xk1.C1("session");
                            throw null;
                        }
                        String D = activityPowerBench.D(x81Var2);
                        String string9 = activityPowerBench.getString(R.string.fps_export_type_img);
                        xk1.z(string9, "getString(R.string.fps_export_type_img)");
                        String string10 = activityPowerBench.getString(R.string.fps_export_type_csv);
                        xk1.z(string10, "getString(R.string.fps_export_type_csv)");
                        nv1.U(activityPowerBench, new String[]{string9, string10}, 0, new ef1(activityPowerBench, 9, D)).c();
                        return;
                }
            }
        });
        ((TextView) this.x.a(ex0VarArr[23])).setText(t().getShowFreq() ? "(MHz)" : "(M Cycles)");
        ArrayList d = new kx(2).d();
        ArrayList d2 = rt.d();
        xk1.z(d2, "cpuUtil.clusterInfo");
        Iterator it = d2.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                xk1.A1();
                throw null;
            }
            String[] strArr = (String[]) next;
            String str = strArr.length > 1 ? "■ CPU " + sq.d2(strArr) + "~" + sq.h2(strArr) + "  " : "■ CPU " + sq.d2(strArr) + "  ";
            TextView textView2 = (TextView) this.C.a(ex0VarArr[28]);
            SpannableString spannableString = new SpannableString(str);
            Object obj = d.get(i7);
            xk1.z(obj, "colors.get(cIndex)");
            spannableString.setSpan(new ForegroundColorSpan(((Number) obj).intValue()), 0, spannableString.length(), 33);
            textView2.append(spannableString);
            i7 = i8;
        }
        ((ImageView) this.A.a(ex0VarArr[26])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ud
            public final /* synthetic */ ActivityPowerBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i72 = i;
                int i82 = 0;
                ActivityPowerBench activityPowerBench = this.d;
                switch (i72) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        p5.fullScreen$default(activityPowerBench, false, 1, null);
                        fq fqVar = Scene.e;
                        if (nv1.E().getBoolean("dynamic_control", false)) {
                            int i9 = w80.f674a;
                            String string2 = activityPowerBench.getString(R.string.warn);
                            xk1.z(string2, "getString(R.string.warn)");
                            String string3 = activityPowerBench.getString(R.string.pb_perf_control);
                            xk1.z(string3, "getString(R.string.pb_perf_control)");
                            nv1.G(activityPowerBench, string2, string3, null).b(false);
                            return;
                        }
                        if (SystemClock.elapsedRealtime() < 300000) {
                            int i10 = w80.f674a;
                            String string4 = activityPowerBench.getString(R.string.pb_wait_idle);
                            xk1.z(string4, "getString(R.string.pb_wait_idle)");
                            String string5 = activityPowerBench.getString(R.string.pb_wait_idle_full);
                            xk1.z(string5, "getString(R.string.pb_wait_idle_full)");
                            nv1.G(activityPowerBench, string4, string5, null).b(false);
                            return;
                        }
                        yd ydVar = new yd(activityPowerBench, 7);
                        ym1 ym1Var = jt0.c;
                        if (!jt0.a()) {
                            ydVar.b();
                            return;
                        }
                        int i11 = w80.f674a;
                        String string6 = activityPowerBench.getString(R.string.pb_power_invalid);
                        xk1.z(string6, "getString(R.string.pb_power_invalid)");
                        String string7 = activityPowerBench.getString(R.string.pb_power_invalid_full);
                        xk1.z(string7, "getString(R.string.pb_power_invalid_full)");
                        nv1.j(activityPowerBench, string6, string7, new wd(ydVar, i82), null);
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        CyclesPowerView t = activityPowerBench.t();
                        t.setShowFreq(true ^ t.getShowFreq());
                        ((TextView) activityPowerBench.x.a(ActivityPowerBench.U[23])).setText(t.getShowFreq() ? "(MHz)" : "(M Cycles)");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        y81 G = activityPowerBench.G();
                        G.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Cursor query = G.a().query("session", null, null, null, null, null, "time desc");
                        while (query.moveToNext()) {
                            try {
                                arrayList3.add(y81.c(query));
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    xk1.D(query, th);
                                    throw th2;
                                }
                            }
                        }
                        xk1.D(query, null);
                        ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            x81 x81Var = (x81) it2.next();
                            mj1 mj1Var2 = new mj1(activityPowerBench.D(x81Var), String.valueOf(x81Var.f703a));
                            mj1Var2.e = x81Var;
                            arrayList4.add(mj1Var2);
                        }
                        a90 a90Var = new a90(activityPowerBench.getThemeMode().f553a, arrayList4, false, new ae(activityPowerBench, i82), 7);
                        if (a90Var.v0) {
                            a90Var.v0 = false;
                            View view2 = a90Var.H;
                            if (view2 != null) {
                                view2.post(new lx(11, a90Var));
                            }
                        }
                        be beVar = new be(activityPowerBench, i82);
                        a90Var.x0 = beVar;
                        dk dkVar = (dk) xk1.f0(a90Var.s0);
                        if (dkVar != null) {
                            dkVar.k = beVar;
                        }
                        a90Var.W(activityPowerBench.getSupportFragmentManager(), "PowerBenchSessions");
                        return;
                    default:
                        ex0[] ex0VarArr5 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        if (activityPowerBench.H.size() < 2) {
                            fq fqVar2 = Scene.e;
                            String string8 = activityPowerBench.getString(R.string.pb_need_more);
                            xk1.z(string8, "getString(R.string.pb_need_more)");
                            nv1.Y(string8, 0);
                            return;
                        }
                        x81 x81Var2 = activityPowerBench.I;
                        if (x81Var2 == null) {
                            xk1.C1("session");
                            throw null;
                        }
                        String D = activityPowerBench.D(x81Var2);
                        String string9 = activityPowerBench.getString(R.string.fps_export_type_img);
                        xk1.z(string9, "getString(R.string.fps_export_type_img)");
                        String string10 = activityPowerBench.getString(R.string.fps_export_type_csv);
                        xk1.z(string10, "getString(R.string.fps_export_type_csv)");
                        nv1.U(activityPowerBench, new String[]{string9, string10}, 0, new ef1(activityPowerBench, 9, D)).c();
                        return;
                }
            }
        });
        ((ImageView) this.z.a(ex0VarArr[25])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ud
            public final /* synthetic */ ActivityPowerBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i72 = i5;
                int i82 = 0;
                ActivityPowerBench activityPowerBench = this.d;
                switch (i72) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        p5.fullScreen$default(activityPowerBench, false, 1, null);
                        fq fqVar = Scene.e;
                        if (nv1.E().getBoolean("dynamic_control", false)) {
                            int i9 = w80.f674a;
                            String string2 = activityPowerBench.getString(R.string.warn);
                            xk1.z(string2, "getString(R.string.warn)");
                            String string3 = activityPowerBench.getString(R.string.pb_perf_control);
                            xk1.z(string3, "getString(R.string.pb_perf_control)");
                            nv1.G(activityPowerBench, string2, string3, null).b(false);
                            return;
                        }
                        if (SystemClock.elapsedRealtime() < 300000) {
                            int i10 = w80.f674a;
                            String string4 = activityPowerBench.getString(R.string.pb_wait_idle);
                            xk1.z(string4, "getString(R.string.pb_wait_idle)");
                            String string5 = activityPowerBench.getString(R.string.pb_wait_idle_full);
                            xk1.z(string5, "getString(R.string.pb_wait_idle_full)");
                            nv1.G(activityPowerBench, string4, string5, null).b(false);
                            return;
                        }
                        yd ydVar = new yd(activityPowerBench, 7);
                        ym1 ym1Var = jt0.c;
                        if (!jt0.a()) {
                            ydVar.b();
                            return;
                        }
                        int i11 = w80.f674a;
                        String string6 = activityPowerBench.getString(R.string.pb_power_invalid);
                        xk1.z(string6, "getString(R.string.pb_power_invalid)");
                        String string7 = activityPowerBench.getString(R.string.pb_power_invalid_full);
                        xk1.z(string7, "getString(R.string.pb_power_invalid_full)");
                        nv1.j(activityPowerBench, string6, string7, new wd(ydVar, i82), null);
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        CyclesPowerView t = activityPowerBench.t();
                        t.setShowFreq(true ^ t.getShowFreq());
                        ((TextView) activityPowerBench.x.a(ActivityPowerBench.U[23])).setText(t.getShowFreq() ? "(MHz)" : "(M Cycles)");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        y81 G = activityPowerBench.G();
                        G.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Cursor query = G.a().query("session", null, null, null, null, null, "time desc");
                        while (query.moveToNext()) {
                            try {
                                arrayList3.add(y81.c(query));
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    xk1.D(query, th);
                                    throw th2;
                                }
                            }
                        }
                        xk1.D(query, null);
                        ArrayList arrayList4 = new ArrayList(sq.Y1(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            x81 x81Var = (x81) it2.next();
                            mj1 mj1Var2 = new mj1(activityPowerBench.D(x81Var), String.valueOf(x81Var.f703a));
                            mj1Var2.e = x81Var;
                            arrayList4.add(mj1Var2);
                        }
                        a90 a90Var = new a90(activityPowerBench.getThemeMode().f553a, arrayList4, false, new ae(activityPowerBench, i82), 7);
                        if (a90Var.v0) {
                            a90Var.v0 = false;
                            View view2 = a90Var.H;
                            if (view2 != null) {
                                view2.post(new lx(11, a90Var));
                            }
                        }
                        be beVar = new be(activityPowerBench, i82);
                        a90Var.x0 = beVar;
                        dk dkVar = (dk) xk1.f0(a90Var.s0);
                        if (dkVar != null) {
                            dkVar.k = beVar;
                        }
                        a90Var.W(activityPowerBench.getSupportFragmentManager(), "PowerBenchSessions");
                        return;
                    default:
                        ex0[] ex0VarArr5 = ActivityPowerBench.U;
                        xk1.A(activityPowerBench, "this$0");
                        if (activityPowerBench.H.size() < 2) {
                            fq fqVar2 = Scene.e;
                            String string8 = activityPowerBench.getString(R.string.pb_need_more);
                            xk1.z(string8, "getString(R.string.pb_need_more)");
                            nv1.Y(string8, 0);
                            return;
                        }
                        x81 x81Var2 = activityPowerBench.I;
                        if (x81Var2 == null) {
                            xk1.C1("session");
                            throw null;
                        }
                        String D = activityPowerBench.D(x81Var2);
                        String string9 = activityPowerBench.getString(R.string.fps_export_type_img);
                        xk1.z(string9, "getString(R.string.fps_export_type_img)");
                        String string10 = activityPowerBench.getString(R.string.fps_export_type_csv);
                        xk1.z(string10, "getString(R.string.fps_export_type_csv)");
                        nv1.U(activityPowerBench, new String[]{string9, string10}, 0, new ef1(activityPowerBench, 9, D)).c();
                        return;
                }
            }
        });
        q30.K0(q30.b(za0.b), null, new fe(this, null), 3);
        getOnBackPressedDispatcher().a(this, new ho0(this, 10));
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
        J();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        p5.fullScreen$default(this, false, 1, null);
    }

    public final CyclesPowerView t() {
        return (CyclesPowerView) this.B.a(U[27]);
    }

    public final TextView u() {
        return (TextView) this.D.a(U[29]);
    }

    public final SeekBar v() {
        return (SeekBar) this.i.a(U[6]);
    }

    public final SeekBar w() {
        return (SeekBar) this.q.a(U[15]);
    }

    public final SeekBar x() {
        return (SeekBar) this.p.a(U[14]);
    }

    public final BlurViewLinearLayout y() {
        return (BlurViewLinearLayout) this.g.a(U[3]);
    }

    public final BlurView z() {
        return (BlurView) this.e.a(U[1]);
    }
}
