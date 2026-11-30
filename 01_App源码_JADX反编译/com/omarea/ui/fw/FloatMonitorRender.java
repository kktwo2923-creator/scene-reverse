package com.omarea.ui.fw;

import a.ad1;
import a.am1;
import a.bi;
import a.cd1;
import a.d41;
import a.dl1;
import a.ex0;
import a.f30;
import a.fd1;
import a.fq;
import a.g41;
import a.gu1;
import a.h41;
import a.i21;
import a.j41;
import a.jt0;
import a.jw0;
import a.k21;
import a.kz;
import a.l41;
import a.ls0;
import a.lx0;
import a.m00;
import a.mz;
import a.ni0;
import a.nv1;
import a.oi0;
import a.pi0;
import a.q30;
import a.qi0;
import a.ri0;
import a.rt;
import a.si0;
import a.sl1;
import a.sm1;
import a.sq;
import a.ur1;
import a.va1;
import a.wk1;
import a.ww;
import a.xk1;
import a.y61;
import a.yl1;
import a.ym1;
import a.za0;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.ui.fw.FloatMonitorRender;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class FloatMonitorRender extends LinearLayout {
    public static final /* synthetic */ ex0[] T;
    public static final ForegroundColorSpan U;
    public static final StyleSpan V;
    public final ym1 A;
    public final ym1 B;
    public final ActivityManager.MemoryInfo C;
    public final boolean D;
    public final ym1 E;
    public sl1 F;
    public int G;
    public ArrayList H;
    public Integer[] I;
    public final StringBuilder J;
    public int K;
    public d41[] L;
    public SpannableString M;
    public long N;
    public String O;
    public long P;
    public int Q;
    public float R;
    public int S;
    public final gu1 c;
    public final gu1 d;
    public final gu1 e;
    public final gu1 f;
    public final gu1 g;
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
    public LinearLayout u;
    public LinearLayout v;
    public final l41 w;
    public final rt x;
    public final ls0 y;
    public final k21 z;

    static {
        va1 va1Var = new va1(FloatMonitorRender.class, "fw_cpu", "getFw_cpu()Landroid/view/View;");
        fd1.f150a.getClass();
        T = new ex0[]{va1Var, new va1(FloatMonitorRender.class, "fw_gpu", "getFw_gpu()Landroid/view/View;"), new va1(FloatMonitorRender.class, "fw_battery", "getFw_battery()Landroid/view/View;"), new va1(FloatMonitorRender.class, "fw_chart_list", "getFw_chart_list()Landroid/widget/LinearLayout;"), new va1(FloatMonitorRender.class, "fw_other_info", "getFw_other_info()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_perf_event", "getFw_perf_event()Landroid/widget/LinearLayout;"), new va1(FloatMonitorRender.class, "fw_perf_event_text", "getFw_perf_event_text()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_perf_event_cores", "getFw_perf_event_cores()Landroid/widget/LinearLayout;"), new va1(FloatMonitorRender.class, "fw_cpu_load", "getFw_cpu_load()Lcom/omarea/ui/fw/FloatMonitorChartView;"), new va1(FloatMonitorRender.class, "fw_cpu_freq", "getFw_cpu_freq()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_gpu_load", "getFw_gpu_load()Lcom/omarea/ui/fw/FloatMonitorChartView;"), new va1(FloatMonitorRender.class, "fw_gpu_freq", "getFw_gpu_freq()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_battery_chart", "getFw_battery_chart()Lcom/omarea/ui/fw/FloatMonitorBatteryView;"), new va1(FloatMonitorRender.class, "fw_battery_level", "getFw_battery_level()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_battery_temp", "getFw_battery_temp()Landroid/widget/TextView;"), new va1(FloatMonitorRender.class, "fw_mem", "getFw_mem()Landroid/view/View;"), new va1(FloatMonitorRender.class, "fw_mem_ratio_chart", "getFw_mem_ratio_chart()Lcom/omarea/ui/fw/FloatMonitorChartView;"), new va1(FloatMonitorRender.class, "fw_mem_ratio_text", "getFw_mem_ratio_text()Landroid/widget/TextView;")};
        U = new ForegroundColorSpan(-1);
        V = new StyleSpan(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatMonitorRender(Context context, int i) {
        super(context);
        xk1.A(context, "context");
        this.c = xk1.p(this, R.id.fw_cpu);
        this.d = xk1.p(this, R.id.fw_gpu);
        this.e = xk1.p(this, R.id.fw_battery);
        this.f = xk1.p(this, R.id.fw_chart_list);
        this.g = xk1.p(this, R.id.fw_other_info);
        this.h = xk1.p(this, R.id.fw_perf_event);
        this.i = xk1.p(this, R.id.fw_perf_event_text);
        this.j = xk1.p(this, R.id.fw_perf_event_cores);
        this.k = xk1.p(this, R.id.fw_cpu_load);
        this.l = xk1.p(this, R.id.fw_cpu_freq);
        this.m = xk1.p(this, R.id.fw_gpu_load);
        this.n = xk1.p(this, R.id.fw_gpu_freq);
        this.o = xk1.p(this, R.id.fw_battery_chart);
        this.p = xk1.p(this, R.id.fw_battery_level);
        this.q = xk1.p(this, R.id.fw_battery_temp);
        this.r = xk1.p(this, R.id.fw_mem);
        this.s = xk1.p(this, R.id.fw_mem_ratio_chart);
        this.t = xk1.p(this, R.id.fw_mem_ratio_text);
        this.w = new l41();
        this.x = new rt();
        this.y = new ls0();
        this.z = new k21();
        this.A = new ym1(new ni0(this, 1));
        this.B = new ym1(new ni0(this, 0));
        this.C = new ActivityManager.MemoryInfo();
        f30 f30Var = f30.f142a;
        this.D = xk1.g(f30.u(), "root");
        this.E = new ym1(qi0.d);
        this.G = -1;
        this.H = new ArrayList();
        this.J = new StringBuilder();
        this.K = -1;
        fq fqVar = Scene.e;
        this.Q = nv1.E().getInt("monitor_general2_flags", 6391);
        this.R = nv1.E().getFloat("monitor_general2_lh", 1.0f);
        int i2 = nv1.E().getInt("monitor_general2_refresh", 1000);
        this.S = i2 < 100 ? 100 : i2;
        this.Q = i;
        setLayout(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatMonitorRender(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.c = xk1.p(this, R.id.fw_cpu);
        this.d = xk1.p(this, R.id.fw_gpu);
        this.e = xk1.p(this, R.id.fw_battery);
        this.f = xk1.p(this, R.id.fw_chart_list);
        this.g = xk1.p(this, R.id.fw_other_info);
        this.h = xk1.p(this, R.id.fw_perf_event);
        this.i = xk1.p(this, R.id.fw_perf_event_text);
        this.j = xk1.p(this, R.id.fw_perf_event_cores);
        this.k = xk1.p(this, R.id.fw_cpu_load);
        this.l = xk1.p(this, R.id.fw_cpu_freq);
        this.m = xk1.p(this, R.id.fw_gpu_load);
        this.n = xk1.p(this, R.id.fw_gpu_freq);
        this.o = xk1.p(this, R.id.fw_battery_chart);
        this.p = xk1.p(this, R.id.fw_battery_level);
        this.q = xk1.p(this, R.id.fw_battery_temp);
        this.r = xk1.p(this, R.id.fw_mem);
        this.s = xk1.p(this, R.id.fw_mem_ratio_chart);
        this.t = xk1.p(this, R.id.fw_mem_ratio_text);
        this.w = new l41();
        this.x = new rt();
        this.y = new ls0();
        this.z = new k21();
        this.A = new ym1(new ni0(this, 1));
        this.B = new ym1(new ni0(this, 0));
        this.C = new ActivityManager.MemoryInfo();
        f30 f30Var = f30.f142a;
        this.D = xk1.g(f30.u(), "root");
        this.E = new ym1(qi0.d);
        this.G = -1;
        this.H = new ArrayList();
        this.J = new StringBuilder();
        this.K = -1;
        fq fqVar = Scene.e;
        this.Q = nv1.E().getInt("monitor_general2_flags", 6391);
        this.R = nv1.E().getFloat("monitor_general2_lh", 1.0f);
        int i = nv1.E().getInt("monitor_general2_refresh", 1000);
        this.S = i < 100 ? 100 : i;
        setLayout(context);
    }

    public static void a(FloatMonitorRender floatMonitorRender, int i, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, j41 j41Var, ad1 ad1Var, cd1 cd1Var, Integer num, int i2, int i3, double d, boolean z, int i4) {
        String str;
        int i5;
        xk1.A(floatMonitorRender, "this$0");
        xk1.A(ad1Var, "$cpuLoad");
        xk1.A(cd1Var, "$maxFreq");
        if (floatMonitorRender.isAttachedToWindow()) {
            if (l(i, 983024)) {
                floatMonitorRender.getFw_other_info().setText(spannableStringBuilder);
            }
            if (l(i, 65536)) {
                if (floatMonitorRender.getFw_perf_event_cores().getChildCount() <= 0 && (i5 = floatMonitorRender.G) > 0) {
                    int i6 = -1;
                    for (i5 = floatMonitorRender.G; i6 < i5; i5 = i5) {
                        CharSequence valueOf = i6 < 0 ? "#" : String.valueOf(i6);
                        LinearLayout fw_perf_event_cores = floatMonitorRender.getFw_perf_event_cores();
                        TextView textView = new TextView(floatMonitorRender.getContext());
                        textView.setText(valueOf);
                        textView.setTextSize(1, 5.0f);
                        textView.setGravity(17);
                        floatMonitorRender.r(textView, i6 == floatMonitorRender.K);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(xk1.W(textView, 10.4f), xk1.W(textView, 10.4f));
                        layoutParams.setMarginEnd(xk1.W(textView, 0.5f));
                        textView.setLayoutParams(layoutParams);
                        textView.setOnClickListener(new bi(i6, 2, floatMonitorRender));
                        fw_perf_event_cores.addView(textView);
                        i6++;
                    }
                }
                floatMonitorRender.getFw_perf_event_text().setText(charSequence == null ? "#PERF" : charSequence);
            }
            if (!l(i, 1) || j41Var == null) {
                str = "MHz";
            } else {
                floatMonitorRender.getFw_cpu_load().a(100.0f, (float) (100 - ad1Var.c));
                TextView fw_cpu_freq = floatMonitorRender.getFw_cpu_freq();
                String valueOf2 = String.valueOf(cd1Var.c);
                if (valueOf2.length() > 3) {
                    valueOf2 = valueOf2.substring(0, valueOf2.length() - 3);
                    xk1.z(valueOf2, "this as java.lang.String…ing(startIndex, endIndex)");
                } else if (valueOf2.length() == 0) {
                    valueOf2 = "0";
                }
                str = "MHz";
                fw_cpu_freq.setText(valueOf2.concat(str));
            }
            if (l(i, 2) && num != null) {
                floatMonitorRender.getFw_gpu_freq().setText(num + str);
                if (i2 > -1) {
                    floatMonitorRender.getFw_gpu_load().a(100.0f, 100.0f - i2);
                }
            }
            if (l(i, 4)) {
                FloatMonitorBatteryView fw_battery_chart = floatMonitorRender.getFw_battery_chart();
                fw_battery_chart.getClass();
                int i7 = 100 - ((int) (((100.0d - i3) * 100.0d) / 100.0d));
                fw_battery_chart.l = i7;
                fw_battery_chart.t = d;
                fw_battery_chart.m = i7;
                fw_battery_chart.invalidate();
                floatMonitorRender.getFw_battery_temp().setText(d + "℃");
                floatMonitorRender.getFw_battery_level().setText(i3 + "%" + (z ? "+" : ""));
            }
            if (i4 >= 0) {
                floatMonitorRender.getFw_mem_ratio_chart().a(100.0f, 100 - i4);
                floatMonitorRender.getFw_mem_ratio_text().setText(i4 + "%");
            }
        }
    }

    public static void b(FloatMonitorRender floatMonitorRender, int i) {
        xk1.A(floatMonitorRender, "this$0");
        floatMonitorRender.K = i;
        int childCount = floatMonitorRender.getFw_perf_event_cores().getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = floatMonitorRender.getFw_perf_event_cores().getChildAt(i2);
            xk1.y(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) childAt;
            boolean z = true;
            if ((i2 != 0 || floatMonitorRender.K >= 0) && i2 != floatMonitorRender.K + 1) {
                z = false;
            }
            floatMonitorRender.r(textView, z);
        }
        d41[] d41VarArr = floatMonitorRender.L;
        if (d41VarArr != null) {
            floatMonitorRender.getFw_perf_event_text().setText(floatMonitorRender.h(d41VarArr));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x045d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(FloatMonitorRender floatMonitorRender, kz kzVar) {
        si0 si0Var;
        int i;
        int i2;
        j41 j41Var;
        h41 h41Var;
        m00 m00Var;
        h41 h41Var2;
        ur1 ur1Var;
        Object obj;
        final ad1 ad1Var;
        final cd1 cd1Var;
        final SpannableStringBuilder spannableStringBuilder;
        Object i3;
        ad1 ad1Var2;
        cd1 cd1Var2;
        Double[] dArr;
        Iterator it;
        j41 c;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        final CharSequence charSequence2;
        d41[] d41VarArr;
        List x2;
        d41 d41Var;
        Integer Z1;
        Integer Z12;
        Integer Z13;
        Integer Z14;
        Integer Z15;
        Integer Z16;
        Integer Z17;
        Integer Z18;
        FloatMonitorRender floatMonitorRender2 = floatMonitorRender;
        floatMonitorRender.getClass();
        if (kzVar instanceof si0) {
            si0Var = (si0) kzVar;
            int i4 = si0Var.m;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                si0Var.m = i4 - Integer.MIN_VALUE;
                Object obj2 = si0Var.k;
                m00 m00Var2 = m00.c;
                i = si0Var.m;
                ur1 ur1Var2 = ur1.f627a;
                int i5 = 0;
                if (i != 0) {
                    xk1.B1(obj2);
                    i2 = floatMonitorRender2.Q;
                    if (i2 == 0) {
                        return ur1Var2;
                    }
                    if (floatMonitorRender2.G < 1) {
                        floatMonitorRender2.x.getClass();
                        floatMonitorRender2.G = rt.f();
                        ArrayList d = rt.d();
                        xk1.z(d, "cpuUtil.clusterInfo");
                        floatMonitorRender2.H = d;
                        int size = d.size();
                        Integer[] numArr = new Integer[size];
                        for (int i6 = 0; i6 < size; i6++) {
                            numArr[i6] = 0;
                        }
                        floatMonitorRender2.I = numArr;
                    }
                    boolean l = l(i2, 133331);
                    boolean l2 = l(i2, 131152);
                    l41 l41Var = floatMonitorRender2.w;
                    if (l) {
                        if (l2) {
                            l41Var.getClass();
                            c = l41.b();
                        } else {
                            l41Var.getClass();
                            c = l41.c();
                        }
                        j41Var = c;
                    } else {
                        j41Var = null;
                    }
                    if (l(i2, 529412)) {
                        jt0.g(5000L);
                    }
                    int i7 = 312064 & i2;
                    if (i7 != 0) {
                        l41Var.getClass();
                        f30 f30Var = f30.f142a;
                        String M = f30.M("adb-monitor-full2", String.valueOf(i7), null);
                        if (!xk1.g(M, "error") && M.length() > 0) {
                            jw0 jw0Var = new jw0(M);
                            h41Var = new h41();
                            h41Var.f270a = jw0Var.i("cpu_load") ? new Double[0] : xk1.i0(jw0Var);
                            h41Var.g = jw0Var.i("cpu_cycles") ? new Integer[0] : xk1.k0(jw0Var, "cpu_cycles");
                            h41Var.h = jw0Var.i("cpu_instructions") ? new Integer[0] : xk1.k0(jw0Var, "cpu_instructions");
                            h41Var.b = jw0Var.i("cpu_freq") ? new Integer[0] : xk1.k0(jw0Var, "cpu_freq");
                            h41Var.c = jw0Var.d("gpu_freq") / 1000;
                            h41Var.d = jw0Var.d("gpu_load");
                            h41Var.f = jw0Var.d("ddr_freq");
                            double d2 = 10;
                            h41Var.i = ((int) (jw0Var.c("cpu_temp") * d2)) / 10.0d;
                            h41Var.e = ((int) (jw0Var.c("fps") * d2)) / 10.0d;
                            h41Var.n = ((int) (jw0Var.c("gpu_temp") * d2)) / 10.0d;
                            h41Var.o = ((int) (jw0Var.c("ddr_temp") * d2)) / 10.0d;
                            jw0Var.c("bat_temp");
                            h41Var.j = jw0Var.d("disk_read");
                            h41Var.k = jw0Var.d("disk_write");
                            h41Var.l = jw0Var.d("net_send");
                            h41Var.m = jw0Var.d("net_recv");
                            Object obj3 = jw0Var.f295a.get("soc_power");
                            jw0 jw0Var2 = obj3 instanceof jw0 ? (jw0) obj3 : null;
                            if (jw0Var2 != null) {
                                HashMap hashMap = new HashMap();
                                Iterator j = jw0Var2.j();
                                xk1.z(j, "keys()");
                                while (j.hasNext()) {
                                    String str = (String) j.next();
                                    xk1.z(str, "key");
                                    hashMap.put(str, Integer.valueOf(jw0Var2.d(str)));
                                }
                                h41Var.p = hashMap;
                            }
                            ad1 ad1Var3 = new ad1();
                            cd1 cd1Var3 = new cd1();
                            if (j41Var != null) {
                                Double[] dArr2 = j41Var.f270a;
                                if (!(dArr2.length == 0)) {
                                    obj = "error";
                                    double d3 = 0.0d;
                                    for (Double d4 : dArr2) {
                                        d3 = d4.doubleValue() + d3;
                                    }
                                    double length = d3 / dArr2.length;
                                    ad1Var3.c = length;
                                    if (length < 0.0d) {
                                        ad1Var3.c = 0.0d;
                                    }
                                    if (!floatMonitorRender2.H.isEmpty()) {
                                        if (!(j41Var.b.length == 0)) {
                                            Iterator it2 = floatMonitorRender2.H.iterator();
                                            int i8 = 0;
                                            while (it2.hasNext()) {
                                                int i9 = i8 + 1;
                                                String[] strArr = (String[]) it2.next();
                                                Integer[] numArr2 = j41Var.b;
                                                if (i8 >= numArr2.length) {
                                                    break;
                                                }
                                                int intValue = numArr2[i8].intValue();
                                                int length2 = strArr.length;
                                                m00 m00Var3 = m00Var2;
                                                h41 h41Var3 = h41Var;
                                                double d5 = 0.0d;
                                                while (i5 < length2) {
                                                    ur1 ur1Var3 = ur1Var2;
                                                    int parseInt = Integer.parseInt(strArr[i5]);
                                                    String[] strArr2 = strArr;
                                                    if (parseInt < 0 || parseInt >= dArr2.length) {
                                                        dArr = dArr2;
                                                        it = it2;
                                                    } else {
                                                        dArr = dArr2;
                                                        it = it2;
                                                        d5 = Math.max(d5, dArr2[parseInt].doubleValue());
                                                    }
                                                    i5++;
                                                    dArr2 = dArr;
                                                    strArr = strArr2;
                                                    ur1Var2 = ur1Var3;
                                                    it2 = it;
                                                }
                                                ur1 ur1Var4 = ur1Var2;
                                                Double[] dArr3 = dArr2;
                                                Iterator it3 = it2;
                                                int i10 = cd1Var3.c;
                                                if ((i10 == 0 || d5 >= 2.0d) && intValue > i10) {
                                                    cd1Var3.c = intValue;
                                                }
                                                Integer[] numArr3 = floatMonitorRender2.I;
                                                if (numArr3 == null) {
                                                    xk1.C1("clustersFreq");
                                                    throw null;
                                                }
                                                if (i8 < numArr3.length) {
                                                    numArr3[i8] = new Integer(intValue);
                                                }
                                                dArr2 = dArr3;
                                                i8 = i9;
                                                m00Var2 = m00Var3;
                                                h41Var = h41Var3;
                                                ur1Var2 = ur1Var4;
                                                it2 = it3;
                                                i5 = 0;
                                            }
                                        }
                                    }
                                    m00Var = m00Var2;
                                    h41Var2 = h41Var;
                                    ur1Var = ur1Var2;
                                    if (!l(i2, 983024)) {
                                        ad1Var = ad1Var3;
                                        cd1Var = cd1Var3;
                                        spannableStringBuilder = null;
                                        floatMonitorRender2.getClass();
                                        if (l(i2, 65536)) {
                                            floatMonitorRender2.w.getClass();
                                            f30 f30Var2 = f30.f142a;
                                            charSequence = null;
                                            String M2 = f30.M("perf-mem", "", null);
                                            if (xk1.g(M2, obj) || M2.length() <= 0) {
                                                z = false;
                                            } else {
                                                try {
                                                    ArrayList arrayList = new ArrayList();
                                                    try {
                                                        char[] cArr = new char[1];
                                                        try {
                                                            cArr[0] = '\n';
                                                            Iterator it4 = am1.x2(M2, cArr).iterator();
                                                            boolean z3 = false;
                                                            while (it4.hasNext()) {
                                                                try {
                                                                    String obj4 = am1.D2((String) it4.next()).toString();
                                                                    if (obj4.length() != 0) {
                                                                        if (z3) {
                                                                            try {
                                                                                char[] cArr2 = new char[1];
                                                                                try {
                                                                                    cArr2[0] = ',';
                                                                                    x2 = am1.x2(obj4, cArr2);
                                                                                    d41Var = new d41();
                                                                                    String str2 = (String) ww.z2(x2, 0);
                                                                                    d41Var.f98a = (str2 == null || (Z18 = yl1.Z1(str2)) == null) ? 0 : Z18.intValue();
                                                                                    z2 = true;
                                                                                } catch (Exception unused) {
                                                                                    z2 = true;
                                                                                    z = false;
                                                                                }
                                                                            } catch (Exception unused2) {
                                                                                z2 = true;
                                                                                z = false;
                                                                                d41VarArr = null;
                                                                                if (d41VarArr != null) {
                                                                                }
                                                                                charSequence2 = charSequence;
                                                                                final double d6 = jt0.f292a;
                                                                                final int i11 = jt0.f;
                                                                                if (jt0.i != 2) {
                                                                                }
                                                                                if (j41Var == null) {
                                                                                }
                                                                                if (j41Var == null) {
                                                                                }
                                                                                final int physicalMemPercent = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
                                                                                fq fqVar = Scene.e;
                                                                                final FloatMonitorRender floatMonitorRender3 = floatMonitorRender2;
                                                                                final int i12 = i2;
                                                                                final j41 j41Var2 = j41Var;
                                                                                nv1.M(new Runnable() { // from class: a.mi0
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        FloatMonitorRender.a(FloatMonitorRender.this, i12, spannableStringBuilder, charSequence2, j41Var2, ad1Var, cd1Var, r8, r9, i11, d6, r13, physicalMemPercent);
                                                                                    }
                                                                                });
                                                                                return ur1Var;
                                                                            }
                                                                            try {
                                                                                String str3 = (String) ww.z2(x2, 1);
                                                                                d41Var.b = (str3 == null || (Z17 = yl1.Z1(str3)) == null) ? 0 : Z17.intValue();
                                                                                String str4 = (String) ww.z2(x2, 2);
                                                                                d41Var.c = (str4 == null || (Z16 = yl1.Z1(str4)) == null) ? 0 : Z16.intValue();
                                                                                String str5 = (String) ww.z2(x2, 3);
                                                                                d41Var.d = (str5 == null || (Z15 = yl1.Z1(str5)) == null) ? 0 : Z15.intValue();
                                                                                String str6 = (String) ww.z2(x2, 4);
                                                                                d41Var.e = (str6 == null || (Z14 = yl1.Z1(str6)) == null) ? 0 : Z14.intValue();
                                                                                String str7 = (String) ww.z2(x2, 5);
                                                                                d41Var.f = (str7 == null || (Z13 = yl1.Z1(str7)) == null) ? 0 : Z13.intValue();
                                                                                String str8 = (String) ww.z2(x2, 6);
                                                                                d41Var.g = (str8 == null || (Z12 = yl1.Z1(str8)) == null) ? 0 : Z12.intValue();
                                                                                String str9 = (String) ww.z2(x2, 7);
                                                                                d41Var.h = (str9 == null || (Z1 = yl1.Z1(str9)) == null) ? 0 : Z1.intValue();
                                                                                arrayList.add(d41Var);
                                                                            } catch (Exception unused3) {
                                                                                z = false;
                                                                                d41VarArr = null;
                                                                                if (d41VarArr != null) {
                                                                                }
                                                                                charSequence2 = charSequence;
                                                                                final double d62 = jt0.f292a;
                                                                                final int i112 = jt0.f;
                                                                                if (jt0.i != 2) {
                                                                                }
                                                                                if (j41Var == null) {
                                                                                }
                                                                                if (j41Var == null) {
                                                                                }
                                                                                final int physicalMemPercent2 = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
                                                                                fq fqVar2 = Scene.e;
                                                                                final FloatMonitorRender floatMonitorRender32 = floatMonitorRender2;
                                                                                final int i122 = i2;
                                                                                final j41 j41Var22 = j41Var;
                                                                                nv1.M(new Runnable() { // from class: a.mi0
                                                                                    @Override // java.lang.Runnable
                                                                                    public final void run() {
                                                                                        FloatMonitorRender.a(FloatMonitorRender.this, i122, spannableStringBuilder, charSequence2, j41Var22, ad1Var, cd1Var, r8, r9, i112, d62, r13, physicalMemPercent2);
                                                                                    }
                                                                                });
                                                                                return ur1Var;
                                                                            }
                                                                        } else {
                                                                            z3 = true;
                                                                        }
                                                                    }
                                                                } catch (Exception unused4) {
                                                                    z2 = true;
                                                                }
                                                            }
                                                            z2 = true;
                                                            if (arrayList.isEmpty()) {
                                                                d41VarArr = null;
                                                                z = false;
                                                            } else {
                                                                z = false;
                                                                try {
                                                                    d41VarArr = (d41[]) arrayList.toArray(new d41[0]);
                                                                } catch (Exception unused5) {
                                                                }
                                                            }
                                                        } catch (Exception unused6) {
                                                            z = false;
                                                        }
                                                    } catch (Exception unused7) {
                                                        z2 = true;
                                                    }
                                                } catch (Exception unused8) {
                                                    z = false;
                                                }
                                                if (d41VarArr != null) {
                                                    floatMonitorRender2.L = d41VarArr;
                                                    charSequence2 = floatMonitorRender2.h(d41VarArr);
                                                    final double d622 = jt0.f292a;
                                                    final int i1122 = jt0.f;
                                                    final boolean z4 = jt0.i != 2 ? z2 : z;
                                                    final Integer num = j41Var == null ? new Integer(j41Var.c) : charSequence;
                                                    final int i13 = j41Var == null ? j41Var.d : -1;
                                                    final int physicalMemPercent22 = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
                                                    fq fqVar22 = Scene.e;
                                                    final FloatMonitorRender floatMonitorRender322 = floatMonitorRender2;
                                                    final int i1222 = i2;
                                                    final j41 j41Var222 = j41Var;
                                                    nv1.M(new Runnable() { // from class: a.mi0
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            FloatMonitorRender.a(FloatMonitorRender.this, i1222, spannableStringBuilder, charSequence2, j41Var222, ad1Var, cd1Var, num, i13, i1122, d622, z4, physicalMemPercent22);
                                                        }
                                                    });
                                                    return ur1Var;
                                                }
                                            }
                                            z2 = true;
                                            d41VarArr = null;
                                            if (d41VarArr != null) {
                                            }
                                        } else {
                                            z = false;
                                            charSequence = null;
                                            z2 = true;
                                        }
                                        charSequence2 = charSequence;
                                        final double d6222 = jt0.f292a;
                                        final int i11222 = jt0.f;
                                        if (jt0.i != 2) {
                                        }
                                        if (j41Var == null) {
                                        }
                                        if (j41Var == null) {
                                        }
                                        final int physicalMemPercent222 = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
                                        fq fqVar222 = Scene.e;
                                        final FloatMonitorRender floatMonitorRender3222 = floatMonitorRender2;
                                        final int i12222 = i2;
                                        final j41 j41Var2222 = j41Var;
                                        nv1.M(new Runnable() { // from class: a.mi0
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                FloatMonitorRender.a(FloatMonitorRender.this, i12222, spannableStringBuilder, charSequence2, j41Var2222, ad1Var, cd1Var, num, i13, i11222, d6222, z4, physicalMemPercent222);
                                            }
                                        });
                                        return ur1Var;
                                    }
                                    si0Var.f = floatMonitorRender2;
                                    si0Var.g = j41Var;
                                    si0Var.h = ad1Var3;
                                    si0Var.i = cd1Var3;
                                    si0Var.j = i2;
                                    si0Var.m = 1;
                                    i3 = floatMonitorRender2.i(i2, j41Var, h41Var2, si0Var);
                                    m00 m00Var4 = m00Var;
                                    if (i3 == m00Var4) {
                                        return m00Var4;
                                    }
                                    ad1Var2 = ad1Var3;
                                    cd1Var2 = cd1Var3;
                                }
                            }
                            m00Var = m00Var2;
                            h41Var2 = h41Var;
                            ur1Var = ur1Var2;
                            obj = "error";
                            if (!l(i2, 983024)) {
                            }
                        }
                    }
                    h41Var = null;
                    ad1 ad1Var32 = new ad1();
                    cd1 cd1Var32 = new cd1();
                    if (j41Var != null) {
                    }
                    m00Var = m00Var2;
                    h41Var2 = h41Var;
                    ur1Var = ur1Var2;
                    obj = "error";
                    if (!l(i2, 983024)) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i14 = si0Var.j;
                    cd1Var2 = si0Var.i;
                    ad1Var2 = si0Var.h;
                    j41Var = si0Var.g;
                    FloatMonitorRender floatMonitorRender4 = si0Var.f;
                    xk1.B1(obj2);
                    ur1Var = ur1Var2;
                    obj = "error";
                    i2 = i14;
                    floatMonitorRender2 = floatMonitorRender4;
                    i3 = obj2;
                }
                spannableStringBuilder = (SpannableStringBuilder) i3;
                cd1Var = cd1Var2;
                ad1Var = ad1Var2;
                floatMonitorRender2.getClass();
                if (l(i2, 65536)) {
                }
                charSequence2 = charSequence;
                final double d62222 = jt0.f292a;
                final int i112222 = jt0.f;
                if (jt0.i != 2) {
                }
                if (j41Var == null) {
                }
                if (j41Var == null) {
                }
                final int physicalMemPercent2222 = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
                fq fqVar2222 = Scene.e;
                final FloatMonitorRender floatMonitorRender32222 = floatMonitorRender2;
                final int i122222 = i2;
                final j41 j41Var22222 = j41Var;
                nv1.M(new Runnable() { // from class: a.mi0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FloatMonitorRender.a(FloatMonitorRender.this, i122222, spannableStringBuilder, charSequence2, j41Var22222, ad1Var, cd1Var, num, i13, i112222, d62222, z4, physicalMemPercent2222);
                    }
                });
                return ur1Var;
            }
        }
        si0Var = new si0(floatMonitorRender2, kzVar);
        Object obj22 = si0Var.k;
        m00 m00Var22 = m00.c;
        i = si0Var.m;
        ur1 ur1Var22 = ur1.f627a;
        int i52 = 0;
        if (i != 0) {
        }
        spannableStringBuilder = (SpannableStringBuilder) i3;
        cd1Var = cd1Var2;
        ad1Var = ad1Var2;
        floatMonitorRender2.getClass();
        if (l(i2, 65536)) {
        }
        charSequence2 = charSequence;
        final double d622222 = jt0.f292a;
        final int i1122222 = jt0.f;
        if (jt0.i != 2) {
        }
        if (j41Var == null) {
        }
        if (j41Var == null) {
        }
        final int physicalMemPercent22222 = l(i2, 8) ? floatMonitorRender2.getPhysicalMemPercent() : -1;
        fq fqVar22222 = Scene.e;
        final FloatMonitorRender floatMonitorRender322222 = floatMonitorRender2;
        final int i1222222 = i2;
        final j41 j41Var222222 = j41Var;
        nv1.M(new Runnable() { // from class: a.mi0
            @Override // java.lang.Runnable
            public final void run() {
                FloatMonitorRender.a(FloatMonitorRender.this, i1222222, spannableStringBuilder, charSequence2, j41Var222222, ad1Var, cd1Var, num, i13, i1122222, d622222, z4, physicalMemPercent22222);
            }
        });
        return ur1Var;
    }

    public static void d(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence) {
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append("\n");
        }
        if (charSequence instanceof SpannableString) {
            spannableStringBuilder.append(charSequence);
            return;
        }
        String obj = charSequence.toString();
        SpannableString spannableString = new SpannableString(obj);
        spannableString.setSpan(U, 0, obj.length(), 33);
        spannableString.setSpan(V, 0, obj.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
    }

    public static void e(SpannableStringBuilder spannableStringBuilder, String str, int i, String str2) {
        if (i <= 0) {
            return;
        }
        String j = (str2 == null || str2.length() == 0) ? j(i) : wk1.f(j(i), " ", str2);
        d(spannableStringBuilder, str);
        spannableStringBuilder.append("\n ");
        spannableStringBuilder.append((CharSequence) j);
    }

    public static String g(String str, int i) {
        if (100 <= i && i < 10000) {
            return p(i / 1000.0d);
        }
        String valueOf = String.valueOf(i / 1024);
        return valueOf.length() > 2 ? valueOf : valueOf.concat(str);
    }

    private final ActivityManager getActivityManager() {
        return (ActivityManager) this.B.a();
    }

    private final View getFw_battery() {
        return this.e.a(T[2]);
    }

    private final FloatMonitorBatteryView getFw_battery_chart() {
        return (FloatMonitorBatteryView) this.o.a(T[12]);
    }

    private final TextView getFw_battery_level() {
        return (TextView) this.p.a(T[13]);
    }

    private final TextView getFw_battery_temp() {
        return (TextView) this.q.a(T[14]);
    }

    private final LinearLayout getFw_chart_list() {
        return (LinearLayout) this.f.a(T[3]);
    }

    private final View getFw_cpu() {
        return this.c.a(T[0]);
    }

    private final TextView getFw_cpu_freq() {
        return (TextView) this.l.a(T[9]);
    }

    private final FloatMonitorChartView getFw_cpu_load() {
        return (FloatMonitorChartView) this.k.a(T[8]);
    }

    private final View getFw_gpu() {
        return this.d.a(T[1]);
    }

    private final TextView getFw_gpu_freq() {
        return (TextView) this.n.a(T[11]);
    }

    private final FloatMonitorChartView getFw_gpu_load() {
        return (FloatMonitorChartView) this.m.a(T[10]);
    }

    private final View getFw_mem() {
        return this.r.a(T[15]);
    }

    private final FloatMonitorChartView getFw_mem_ratio_chart() {
        return (FloatMonitorChartView) this.s.a(T[16]);
    }

    private final TextView getFw_mem_ratio_text() {
        return (TextView) this.t.a(T[17]);
    }

    private final TextView getFw_other_info() {
        return (TextView) this.g.a(T[4]);
    }

    private final LinearLayout getFw_perf_event() {
        return (LinearLayout) this.h.a(T[5]);
    }

    private final LinearLayout getFw_perf_event_cores() {
        return (LinearLayout) this.j.a(T[7]);
    }

    private final TextView getFw_perf_event_text() {
        return (TextView) this.i.a(T[6]);
    }

    private final String getGpuMemoryText() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.P <= 2000) {
            return this.O;
        }
        this.y.getClass();
        f30 f30Var = f30.f142a;
        String str = null;
        if (f30.u().equals("root")) {
            if (ls0.j()) {
                if (ls0.b == null) {
                    ls0.b = "";
                    if (ls0.l(f30.l(2000L, "cat /proc/mali/memory_usage | grep \"Total\" | cut -f2 -d \"(\" | cut -f1 -d \" \""))) {
                        ls0.b = "cat /proc/mali/memory_usage | grep \"Total\" | cut -f2 -d \"(\" | cut -f1 -d \" \"";
                    } else if (ls0.l(ls0.a())) {
                        ls0.b = "/proc/mtk_mali/gpu_memory";
                    } else if (ls0.l(ls0.b())) {
                        ls0.b = "/proc/mali/memory_usage";
                    }
                }
                if (!ls0.b.isEmpty()) {
                    try {
                        if ("/proc/mtk_mali/gpu_memory".equals(ls0.b)) {
                            String a2 = ls0.a();
                            if (ls0.l(a2)) {
                                str = ((Long.parseLong(a2) * 4) / 1024) + "MB";
                            }
                        } else if ("/proc/mali/memory_usage".equals(ls0.b)) {
                            String b = ls0.b();
                            if (ls0.l(b)) {
                                str = ((Long.parseLong(b) / 1024) / 1024) + "MB";
                            }
                        } else {
                            String str2 = ls0.b;
                            xk1.A(str2, "cmd");
                            String l = f30.l(2000L, str2);
                            if (ls0.l(l)) {
                                str = ((Long.parseLong(l) / 1024) / 1024) + "MB";
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                str = "?MB";
            } else if (ls0.d) {
                lx0 lx0Var = lx0.f363a;
                try {
                    str = ((Long.parseLong(lx0.d("/sys/devices/virtual/kgsl/kgsl/page_alloc")) / 1024) / 1024) + "MB";
                } catch (Exception unused2) {
                    ls0.d = false;
                }
            }
        }
        this.O = str;
        this.P = currentTimeMillis;
        return str;
    }

    private final boolean getKernelMemInfo() {
        return ((Boolean) this.E.a()).booleanValue();
    }

    private final int getPhysicalMemPercent() {
        ActivityManager activityManager = getActivityManager();
        ActivityManager.MemoryInfo memoryInfo = this.C;
        activityManager.getMemoryInfo(memoryInfo);
        long j = memoryInfo.totalMem;
        if (j <= 0) {
            return 0;
        }
        return (int) (((j - memoryInfo.availMem) * 100) / j);
    }

    private final sm1 getSwapUtils() {
        return (sm1) this.A.a();
    }

    public static String j(int i) {
        long j = i;
        return j >= 1000000 ? wk1.e(p(i / 1000000.0d), "G") : j >= 10000 ? wk1.e(p(i / 1000.0d), "M") : dl1.d(i, "K");
    }

    public static boolean l(int i, int i2) {
        return (i & i2) != 0;
    }

    public static void n(View view, LinearLayout linearLayout) {
        ViewParent parent = view.getParent();
        if (parent == linearLayout) {
            return;
        }
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        linearLayout.addView(view);
    }

    public static String p(double d) {
        int i = (int) ((d * 10) + 0.5d);
        int i2 = i / 10;
        int i3 = i % 10;
        if (i3 == 0) {
            return String.valueOf(i2);
        }
        return i2 + "." + i3;
    }

    public static String q(double d) {
        int floor = (int) Math.floor(d * 10);
        return (floor / 10) + "." + (floor % 10);
    }

    private final void setChartGridEnabled(boolean z) {
        ViewGroup viewGroup;
        if (!z) {
            if (this.u == null && this.v == null) {
                return;
            }
            View[] viewArr = {getFw_cpu(), getFw_gpu(), getFw_battery(), getFw_mem()};
            for (int i = 0; i < 4; i++) {
                n(viewArr[i], getFw_chart_list());
            }
            LinearLayout linearLayout = this.u;
            if (linearLayout != null) {
                ViewParent parent = linearLayout.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(linearLayout);
                }
            }
            LinearLayout linearLayout2 = this.v;
            if (linearLayout2 != null) {
                ViewParent parent2 = linearLayout2.getParent();
                viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup != null) {
                    viewGroup.removeView(linearLayout2);
                    return;
                }
                return;
            }
            return;
        }
        int i2 = (int) ((getResources().getDisplayMetrics().density * 3.0f) + 0.5f);
        LinearLayout linearLayout3 = this.u;
        if (linearLayout3 == null) {
            linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.bottomMargin = i2;
            linearLayout3.setLayoutParams(layoutParams);
            this.u = linearLayout3;
        }
        LinearLayout linearLayout4 = this.v;
        if (linearLayout4 == null) {
            linearLayout4 = new LinearLayout(getContext());
            linearLayout4.setOrientation(0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.bottomMargin = 0;
            linearLayout4.setLayoutParams(layoutParams2);
            this.v = linearLayout4;
        }
        n(getFw_cpu(), linearLayout3);
        n(getFw_gpu(), linearLayout3);
        n(getFw_battery(), linearLayout4);
        n(getFw_mem(), linearLayout4);
        if (linearLayout3.getParent() != getFw_chart_list()) {
            ViewParent parent3 = linearLayout3.getParent();
            ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(linearLayout3);
            }
            getFw_chart_list().addView(linearLayout3, 0);
        }
        if (linearLayout4.getParent() != getFw_chart_list()) {
            ViewParent parent4 = linearLayout4.getParent();
            viewGroup = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
            if (viewGroup != null) {
                viewGroup.removeView(linearLayout4);
            }
            getFw_chart_list().addView(linearLayout4, 1);
        }
    }

    private final void setLayout(Context context) {
        LayoutInflater.from(context).inflate(R.layout.fw_monitor2, (ViewGroup) this, true);
        File file = new File("/system/fonts/DroidSansMono.ttf");
        if (file.exists()) {
            getFw_other_info().setTypeface(Typeface.createFromFile(file));
            getFw_perf_event_text().setTypeface(Typeface.createFromFile(file));
        }
        fq fqVar = Scene.e;
        setLineSpacingMultiplier(nv1.E().getFloat("monitor_general2_lh", 1.0f));
        f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [boolean, int] */
    public final void f() {
        if (getChildCount() == 0) {
            return;
        }
        getFw_cpu().setVisibility(m(1) ? 0 : 8);
        getFw_gpu().setVisibility(m(2) ? 0 : 8);
        getFw_battery().setVisibility(m(4) ? 0 : 8);
        getFw_mem().setVisibility(m(8) ? 0 : 8);
        boolean m = m(15);
        boolean m2 = m(983024);
        boolean m3 = m(65536);
        getFw_chart_list().setVisibility(m ? 0 : 8);
        getFw_other_info().setVisibility(m2 ? 0 : 8);
        getFw_perf_event().setVisibility(m3 ? 0 : 8);
        getFw_other_info().setText((CharSequence) null);
        getFw_perf_event_text().setText((CharSequence) null);
        TextView fw_other_info = getFw_other_info();
        ViewGroup.LayoutParams layoutParams = getFw_other_info().getLayoutParams();
        xk1.y(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.width = (m(16384) || m(32768)) ? xk1.W(this, 72.0f) : m(32) ? xk1.W(this, 69.0f) : xk1.W(this, 65.0f);
        fw_other_info.setLayoutParams(layoutParams2);
        View childAt = getChildAt(0);
        xk1.y(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) childAt;
        ?? r0 = (Integer.bitCount(15 & this.Q) != 4 || m2) ? 0 : 1;
        setChartGridEnabled(r0);
        if (m && (m2 || m3)) {
            linearLayout.setOrientation(0);
            getFw_chart_list().setOrientation(1);
        } else {
            linearLayout.setOrientation(1);
            getFw_chart_list().setOrientation(r0);
        }
        requestLayout();
    }

    public final int getFlags() {
        return this.Q;
    }

    public final float getLineSpacingMultiplier() {
        return this.R;
    }

    public final int getRefreshInterval() {
        return this.S;
    }

    public final CharSequence h(d41[] d41VarArr) {
        d41 d41Var;
        if (d41VarArr.length == 0) {
            return "#PERF";
        }
        int length = d41VarArr.length;
        int i = this.K;
        if (i < 0 || i >= length) {
            d41 d41Var2 = new d41();
            for (d41 d41Var3 : d41VarArr) {
                d41Var2.f98a += d41Var3.f98a;
                d41Var2.b += d41Var3.b;
                d41Var2.c += d41Var3.c;
                d41Var2.d += d41Var3.d;
                d41Var2.e += d41Var3.e;
                d41Var2.f += d41Var3.f;
                d41Var2.g += d41Var3.g;
                d41Var2.h += d41Var3.h;
            }
            int i2 = this.G;
            if (i2 < 1) {
                i2 = 1;
            }
            d41Var2.f98a /= i2;
            d41Var2.b /= i2;
            d41Var2.c /= i2;
            d41Var2.d /= i2;
            d41Var2.e /= i2;
            d41Var2.f /= i2;
            d41Var2.g /= i2;
            d41Var2.h /= i2;
            d41Var = d41Var2;
        } else {
            d41Var = d41VarArr[i];
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i3 = d41Var.b;
        int i4 = d41Var.f98a;
        e(spannableStringBuilder, "cache-misses", i3, ((long) i4) <= 0 ? null : wk1.e(p((i3 * 100.0d) / i4), "%"));
        e(spannableStringBuilder, "mem-access", d41Var.c, null);
        e(spannableStringBuilder, "raw-stall", d41Var.d, null);
        e(spannableStringBuilder, "stall-backend", d41Var.e, null);
        e(spannableStringBuilder, "stall-backend-membound", d41Var.f, null);
        e(spannableStringBuilder, "stall-frontend", d41Var.g, null);
        e(spannableStringBuilder, "stall-frontend-membound", d41Var.h, null);
        return spannableStringBuilder.length() == 0 ? "#PERF" : spannableStringBuilder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x00f2, code lost:
    
        if (r13 > 0.0d) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02b6 A[Catch: Exception -> 0x0226, TRY_ENTER, TRY_LEAVE, TryCatch #7 {Exception -> 0x0226, blocks: (B:113:0x038d, B:133:0x02b6, B:173:0x0392), top: B:112:0x038d }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0320 A[Catch: Exception -> 0x02d7, TryCatch #6 {Exception -> 0x02d7, blocks: (B:88:0x033a, B:90:0x033e, B:92:0x0354, B:94:0x0359, B:96:0x035f, B:102:0x0373, B:103:0x0376, B:106:0x0380, B:139:0x02d3, B:140:0x02e4, B:143:0x02f1, B:145:0x0306, B:147:0x0326, B:149:0x030c, B:153:0x02e1, B:154:0x0320), top: B:87:0x033a }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03bc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x041c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0439 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x046b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, j41 j41Var, h41 h41Var, kz kzVar) {
        oi0 oi0Var;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        j41 j41Var2;
        h41 h41Var2;
        FloatMonitorRender floatMonitorRender;
        Object k;
        SpannableStringBuilder spannableStringBuilder2;
        h41 h41Var3;
        j41 j41Var3;
        FloatMonitorRender floatMonitorRender2;
        double d;
        String gpuMemoryText;
        int i3;
        CharSequence charSequence;
        h41 h41Var4;
        h41 h41Var5;
        String q;
        y61 y61Var;
        Integer Z1;
        boolean z;
        boolean z2;
        boolean z3;
        Iterator it;
        Integer[] numArr;
        String str;
        boolean z4;
        FloatMonitorRender floatMonitorRender3;
        h41 h41Var6;
        SpannableStringBuilder spannableStringBuilder3;
        Double d2;
        SpannableStringBuilder spannableStringBuilder4;
        double d3;
        double d4;
        int length;
        int i4;
        int length2;
        int i5;
        int i6 = i;
        if (kzVar instanceof oi0) {
            oi0Var = (oi0) kzVar;
            int i7 = oi0Var.m;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                oi0Var.m = i7 - Integer.MIN_VALUE;
                Object obj = oi0Var.k;
                m00 m00Var = m00.c;
                i2 = oi0Var.m;
                if (i2 != 0) {
                    xk1.B1(obj);
                    spannableStringBuilder = new SpannableStringBuilder();
                    if (!l(i6, 32)) {
                        j41Var2 = j41Var;
                        h41Var2 = h41Var;
                        floatMonitorRender = this;
                        floatMonitorRender.getClass();
                        if (l(i6, 64) && (j41Var2 instanceof g41) && (i3 = ((g41) j41Var2).f) > -1) {
                            d(spannableStringBuilder, "#DDR  " + i3);
                        }
                        if (l(i6, 8192) && (gpuMemoryText = floatMonitorRender.getGpuMemoryText()) != null && gpuMemoryText.length() != 0) {
                            d(spannableStringBuilder, "#GMEM ".concat(gpuMemoryText));
                        }
                        if (l(i6, 128)) {
                            if (j41Var2 instanceof g41) {
                                d = ((g41) j41Var2).i;
                            }
                            f30 f30Var = f30.f142a;
                            Double d5 = new Double(-1.0d);
                            oi0Var.f = floatMonitorRender;
                            oi0Var.g = j41Var2;
                            oi0Var.h = h41Var2;
                            oi0Var.i = spannableStringBuilder;
                            oi0Var.j = i6;
                            oi0Var.m = 2;
                            Object t = f30Var.t("cpu", d5, oi0Var);
                            if (t == m00Var) {
                                return m00Var;
                            }
                            spannableStringBuilder2 = spannableStringBuilder;
                            h41Var3 = h41Var2;
                            FloatMonitorRender floatMonitorRender4 = floatMonitorRender;
                            j41Var3 = j41Var2;
                            obj = t;
                            floatMonitorRender2 = floatMonitorRender4;
                            d = ((Number) obj).doubleValue();
                            h41Var2 = h41Var3;
                            j41Var2 = j41Var3;
                            floatMonitorRender = floatMonitorRender2;
                            spannableStringBuilder = spannableStringBuilder2;
                            if (d > -1.0d) {
                            }
                        }
                        floatMonitorRender.getClass();
                        if (l(i6, 256)) {
                        }
                        if (l(i6, 512)) {
                        }
                        String str2 = "#BAT  ";
                        if (!l(i6, 1024)) {
                        }
                        if (l(i6, 16)) {
                            boolean l = l(i6, 131072);
                            StringBuilder sb = floatMonitorRender.J;
                            Double[] dArr = j41Var2.f270a;
                            z = floatMonitorRender.D;
                            if (z) {
                                length2 = ((g41) j41Var2).g.length;
                                i5 = floatMonitorRender.G;
                                if (length2 >= i5) {
                                    z2 = true;
                                    if (z) {
                                    }
                                    z3 = false;
                                    it = floatMonitorRender.H.iterator();
                                    int i8 = 0;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            z2 = false;
                            if (z) {
                            }
                            z3 = false;
                            it = floatMonitorRender.H.iterator();
                            int i82 = 0;
                            while (it.hasNext()) {
                            }
                        }
                        String str3 = str2;
                        h41Var4 = h41Var2;
                        if (l(i6, 262144)) {
                        }
                        h41Var5 = h41Var4;
                        if (l(i6, 2048)) {
                            d(spannableStringBuilder, "#FPS  " + j41Var2.e);
                        }
                        if (l(i6, 16384)) {
                            d(spannableStringBuilder, "#UFS  " + g("R", h41Var5.j) + " " + g("W", h41Var5.k));
                        }
                        if (l(i6, 32768)) {
                            d(spannableStringBuilder, "#NET  " + g("↑", h41Var5.l) + " " + g("↓", h41Var5.m));
                        }
                        if (l(i6, 4096)) {
                        }
                        if (l(i6, 524288)) {
                        }
                        return spannableStringBuilder;
                    }
                    oi0Var.f = this;
                    j41Var2 = j41Var;
                    oi0Var.g = j41Var2;
                    oi0Var.h = h41Var;
                    oi0Var.i = spannableStringBuilder;
                    oi0Var.j = i6;
                    oi0Var.m = 1;
                    k = k(oi0Var);
                    if (k == m00Var) {
                        return m00Var;
                    }
                    h41Var2 = h41Var;
                    floatMonitorRender = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i6 = oi0Var.j;
                        spannableStringBuilder2 = oi0Var.i;
                        h41Var3 = oi0Var.h;
                        j41Var3 = oi0Var.g;
                        floatMonitorRender2 = oi0Var.f;
                        xk1.B1(obj);
                        d = ((Number) obj).doubleValue();
                        h41Var2 = h41Var3;
                        j41Var2 = j41Var3;
                        floatMonitorRender = floatMonitorRender2;
                        spannableStringBuilder = spannableStringBuilder2;
                        if (d > -1.0d) {
                            floatMonitorRender.getClass();
                            d(spannableStringBuilder, "#CPU  " + d + "℃");
                        }
                        floatMonitorRender.getClass();
                        if (l(i6, 256)) {
                            double d6 = h41Var2 != null ? h41Var2.n : -1.0d;
                            if (d6 > 0.0d) {
                                d(spannableStringBuilder, "#GPU  " + d6 + "℃");
                            }
                        }
                        if (l(i6, 512)) {
                            double d7 = h41Var2 != null ? h41Var2.o : -1.0d;
                            if (d7 > 0.0d) {
                                d(spannableStringBuilder, "#DDR  " + d7 + "℃");
                            }
                        }
                        String str22 = "#BAT  ";
                        if (!l(i6, 1024)) {
                            double d8 = jt0.f292a;
                            if (d8 > -1.0d) {
                                d(spannableStringBuilder, "#BAT  " + d8 + "℃");
                            }
                        }
                        if (l(i6, 16) && j41Var2 != null) {
                            boolean l2 = l(i6, 131072);
                            StringBuilder sb2 = floatMonitorRender.J;
                            Double[] dArr2 = j41Var2.f270a;
                            z = floatMonitorRender.D;
                            if (z && (j41Var2 instanceof g41)) {
                                length2 = ((g41) j41Var2).g.length;
                                i5 = floatMonitorRender.G;
                                if (length2 >= i5 && i5 > 0) {
                                    z2 = true;
                                    if (z && l2 && (j41Var2 instanceof g41)) {
                                        length = ((g41) j41Var2).h.length;
                                        i4 = floatMonitorRender.G;
                                        if (length >= i4 && i4 > 0) {
                                            z3 = true;
                                            it = floatMonitorRender.H.iterator();
                                            int i822 = 0;
                                            while (it.hasNext()) {
                                                int i9 = i822 + 1;
                                                String[] strArr = (String[]) it.next();
                                                Iterator it2 = it;
                                                if (strArr.length != 0) {
                                                    try {
                                                        numArr = floatMonitorRender.I;
                                                    } catch (Exception unused) {
                                                    }
                                                    if (numArr != null) {
                                                        floatMonitorRender3 = floatMonitorRender;
                                                        try {
                                                            int intValue = i822 < numArr.length ? numArr[i822].intValue() / 1000 : 0;
                                                            String str4 = strArr[0];
                                                            String str5 = strArr[strArr.length - 1];
                                                            str = str22;
                                                            try {
                                                                StringBuilder sb3 = new StringBuilder();
                                                                h41Var6 = h41Var2;
                                                                try {
                                                                    sb3.append("#");
                                                                    sb3.append(str4);
                                                                    sb3.append("~");
                                                                    sb3.append(str5);
                                                                    sb3.append("  ");
                                                                    sb3.append(intValue);
                                                                    sb3.append("MHz");
                                                                    d(spannableStringBuilder, sb3.toString());
                                                                    sb2.setLength(0);
                                                                    if ((z2 || z3) && (j41Var2 instanceof g41)) {
                                                                        int length3 = strArr.length;
                                                                        int i10 = 0;
                                                                        while (i10 < length3) {
                                                                            String str6 = strArr[i10];
                                                                            sb2.append("\n");
                                                                            int parseInt = Integer.parseInt(str6);
                                                                            try {
                                                                                xk1.A(dArr2, "<this>");
                                                                                if (parseInt >= 0) {
                                                                                    z4 = z2;
                                                                                    try {
                                                                                        if (parseInt <= dArr2.length - 1) {
                                                                                            d2 = dArr2[parseInt];
                                                                                            if (d2 == null) {
                                                                                                d4 = 0.0d;
                                                                                                spannableStringBuilder4 = spannableStringBuilder;
                                                                                                d3 = d2.doubleValue();
                                                                                            } else {
                                                                                                spannableStringBuilder4 = spannableStringBuilder;
                                                                                                d3 = -1.0d;
                                                                                                d4 = 0.0d;
                                                                                            }
                                                                                            if (d3 < d4) {
                                                                                                if (d3 < 10.0d) {
                                                                                                    sb2.append("  ");
                                                                                                } else if (d3 < 100.0d) {
                                                                                                    sb2.append(" ");
                                                                                                }
                                                                                                sb2.append((int) d3);
                                                                                                sb2.append("%  ");
                                                                                                if (z3) {
                                                                                                    sb2.append(((g41) j41Var2).h[parseInt].intValue() / 1000);
                                                                                                    sb2.append("M");
                                                                                                    if (parseInt == 0) {
                                                                                                        sb2.append(" INST");
                                                                                                    }
                                                                                                } else {
                                                                                                    sb2.append(((g41) j41Var2).g[parseInt].intValue() / 1000);
                                                                                                    sb2.append("M");
                                                                                                }
                                                                                            } else {
                                                                                                sb2.append("  ");
                                                                                                sb2.append("×");
                                                                                            }
                                                                                            i10++;
                                                                                            z2 = z4;
                                                                                            spannableStringBuilder = spannableStringBuilder4;
                                                                                        }
                                                                                    } catch (Exception unused2) {
                                                                                        spannableStringBuilder3 = spannableStringBuilder;
                                                                                        spannableStringBuilder = spannableStringBuilder3;
                                                                                        it = it2;
                                                                                        floatMonitorRender = floatMonitorRender3;
                                                                                        i822 = i9;
                                                                                        str22 = str;
                                                                                        h41Var2 = h41Var6;
                                                                                        z2 = z4;
                                                                                    }
                                                                                } else {
                                                                                    z4 = z2;
                                                                                }
                                                                                d2 = null;
                                                                                if (d2 == null) {
                                                                                }
                                                                                if (d3 < d4) {
                                                                                }
                                                                                i10++;
                                                                                z2 = z4;
                                                                                spannableStringBuilder = spannableStringBuilder4;
                                                                            } catch (Exception unused3) {
                                                                                spannableStringBuilder3 = spannableStringBuilder;
                                                                                z4 = z2;
                                                                            }
                                                                        }
                                                                        z4 = z2;
                                                                    } else {
                                                                        spannableStringBuilder3 = spannableStringBuilder;
                                                                        z4 = z2;
                                                                        try {
                                                                            for (String str7 : strArr) {
                                                                                sb2.append("\nCPU");
                                                                                sb2.append(str7);
                                                                                sb2.append("  ");
                                                                                int parseInt2 = Integer.parseInt(str7);
                                                                                xk1.A(dArr2, "<this>");
                                                                                Double d9 = (parseInt2 < 0 || parseInt2 > dArr2.length - 1) ? null : dArr2[parseInt2];
                                                                                double doubleValue = d9 != null ? d9.doubleValue() : -1.0d;
                                                                                if (doubleValue >= 0.0d) {
                                                                                    if (doubleValue < 10.0d) {
                                                                                        sb2.append(" ");
                                                                                    }
                                                                                    sb2.append((int) doubleValue);
                                                                                    sb2.append("%");
                                                                                } else {
                                                                                    sb2.append("  ");
                                                                                    sb2.append("×");
                                                                                }
                                                                            }
                                                                            spannableStringBuilder = spannableStringBuilder3;
                                                                        } catch (Exception unused4) {
                                                                            spannableStringBuilder = spannableStringBuilder3;
                                                                            it = it2;
                                                                            floatMonitorRender = floatMonitorRender3;
                                                                            i822 = i9;
                                                                            str22 = str;
                                                                            h41Var2 = h41Var6;
                                                                            z2 = z4;
                                                                        }
                                                                    }
                                                                    try {
                                                                        spannableStringBuilder.append((CharSequence) sb2);
                                                                    } catch (Exception unused5) {
                                                                    }
                                                                } catch (Exception unused6) {
                                                                    z4 = z2;
                                                                }
                                                            } catch (Exception unused7) {
                                                                z4 = z2;
                                                                h41Var6 = h41Var2;
                                                                it = it2;
                                                                floatMonitorRender = floatMonitorRender3;
                                                                i822 = i9;
                                                                str22 = str;
                                                                h41Var2 = h41Var6;
                                                                z2 = z4;
                                                            }
                                                        } catch (Exception unused8) {
                                                            str = str22;
                                                        }
                                                        it = it2;
                                                        floatMonitorRender = floatMonitorRender3;
                                                        i822 = i9;
                                                        str22 = str;
                                                        h41Var2 = h41Var6;
                                                        z2 = z4;
                                                    } else {
                                                        str = str22;
                                                        z4 = z2;
                                                        floatMonitorRender3 = floatMonitorRender;
                                                        h41Var6 = h41Var2;
                                                        xk1.C1("clustersFreq");
                                                        try {
                                                            throw null;
                                                        } catch (Exception unused9) {
                                                            continue;
                                                        }
                                                    }
                                                }
                                                str = str22;
                                                z4 = z2;
                                                floatMonitorRender3 = floatMonitorRender;
                                                h41Var6 = h41Var2;
                                                it = it2;
                                                floatMonitorRender = floatMonitorRender3;
                                                i822 = i9;
                                                str22 = str;
                                                h41Var2 = h41Var6;
                                                z2 = z4;
                                            }
                                        }
                                    }
                                    z3 = false;
                                    it = floatMonitorRender.H.iterator();
                                    int i8222 = 0;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            z2 = false;
                            if (z) {
                                length = ((g41) j41Var2).h.length;
                                i4 = floatMonitorRender.G;
                                if (length >= i4) {
                                    z3 = true;
                                    it = floatMonitorRender.H.iterator();
                                    int i82222 = 0;
                                    while (it.hasNext()) {
                                    }
                                }
                            }
                            z3 = false;
                            it = floatMonitorRender.H.iterator();
                            int i822222 = 0;
                            while (it.hasNext()) {
                            }
                        }
                        String str32 = str22;
                        h41Var4 = h41Var2;
                        if (l(i6, 262144) || h41Var4 == null) {
                            h41Var5 = h41Var4;
                        } else {
                            h41Var5 = h41Var4;
                            Map map = h41Var5.p;
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    spannableStringBuilder.append((CharSequence) "\n").append((CharSequence) am1.o2(entry.getKey() + " ", 5, ' ')).append((CharSequence) String.valueOf(((Number) entry.getValue()).intValue())).append((CharSequence) "mW");
                                }
                            }
                        }
                        if (l(i6, 2048) && j41Var2 != null) {
                            d(spannableStringBuilder, "#FPS  " + j41Var2.e);
                        }
                        if (l(i6, 16384) && h41Var5 != null) {
                            d(spannableStringBuilder, "#UFS  " + g("R", h41Var5.j) + " " + g("W", h41Var5.k));
                        }
                        if (l(i6, 32768) && h41Var5 != null) {
                            d(spannableStringBuilder, "#NET  " + g("↑", h41Var5.l) + " " + g("↓", h41Var5.m));
                        }
                        if (l(i6, 4096)) {
                            ym1 ym1Var = jt0.c;
                            d(spannableStringBuilder, "#PWR  ".concat(jt0.e()));
                        }
                        if (l(i6, 524288)) {
                            f30 f30Var2 = f30.f142a;
                            if (!xk1.g(f30.u(), "basic") && mz.p("/sys/class/oplus_chg/battery/aging_ffc_data")) {
                                lx0 lx0Var = lx0.f363a;
                                String d10 = lx0.d("/sys/class/oplus_chg/battery/aging_ffc_data");
                                if (d10.length() != 0) {
                                    List w2 = am1.w2(d10, new String[]{","}, 0, 6);
                                    ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                                    Iterator it3 = w2.iterator();
                                    while (it3.hasNext()) {
                                        arrayList.add(am1.D2((String) it3.next()).toString());
                                    }
                                    if (arrayList.size() > 1 && xk1.g(arrayList.get(1), "2")) {
                                        f30 f30Var3 = f30.f142a;
                                        if (!xk1.g(f30.u(), "basic") && mz.p("/sys/class/oplus_chg/battery/bcc_parms")) {
                                            lx0 lx0Var2 = lx0.f363a;
                                            String d11 = lx0.d("/sys/class/oplus_chg/battery/bcc_parms");
                                            if (d11.length() != 0) {
                                                List w22 = am1.w2(d11, new String[]{","}, 0, 6);
                                                ArrayList arrayList2 = new ArrayList(sq.Y1(w22, 10));
                                                Iterator it4 = w22.iterator();
                                                while (it4.hasNext()) {
                                                    arrayList2.add(am1.D2((String) it4.next()).toString());
                                                }
                                                if (arrayList2.size() > 11 && (Z1 = yl1.Z1((String) arrayList2.get(6))) != null) {
                                                    int intValue2 = Z1.intValue();
                                                    Integer Z12 = yl1.Z1((String) arrayList2.get(11));
                                                    if (Z12 != null) {
                                                        int intValue3 = Z12.intValue();
                                                        if (intValue2 > 0 && intValue3 > 0) {
                                                            y61Var = new y61(Integer.valueOf(intValue2), Integer.valueOf(intValue3));
                                                            q = y61Var == null ? wk1.f(q(((Number) y61Var.c).doubleValue() / 1000.0d), "/", q(((Number) y61Var.d).doubleValue() / 1000.0d)) : "??.?/??.?";
                                                            d(spannableStringBuilder, str32 + q + "v");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        y61Var = null;
                                        if (y61Var == null) {
                                        }
                                        d(spannableStringBuilder, str32 + q + "v");
                                    }
                                }
                            }
                            ym1 ym1Var2 = jt0.c;
                            q = jt0.g > 0.0d ? q(jt0.f()) : "??.?";
                            d(spannableStringBuilder, str32 + q + "v");
                        }
                        return spannableStringBuilder;
                    }
                    i6 = oi0Var.j;
                    spannableStringBuilder = oi0Var.i;
                    h41Var2 = oi0Var.h;
                    j41 j41Var4 = oi0Var.g;
                    FloatMonitorRender floatMonitorRender5 = oi0Var.f;
                    xk1.B1(obj);
                    k = obj;
                    j41Var2 = j41Var4;
                    floatMonitorRender = floatMonitorRender5;
                }
                charSequence = (CharSequence) k;
                if (charSequence.length() > 0) {
                    floatMonitorRender.getClass();
                    d(spannableStringBuilder, charSequence);
                }
                floatMonitorRender.getClass();
                if (l(i6, 64)) {
                    d(spannableStringBuilder, "#DDR  " + i3);
                }
                if (l(i6, 8192)) {
                    d(spannableStringBuilder, "#GMEM ".concat(gpuMemoryText));
                }
                if (l(i6, 128)) {
                }
                floatMonitorRender.getClass();
                if (l(i6, 256)) {
                }
                if (l(i6, 512)) {
                }
                String str222 = "#BAT  ";
                if (!l(i6, 1024)) {
                }
                if (l(i6, 16)) {
                }
                String str322 = str222;
                h41Var4 = h41Var2;
                if (l(i6, 262144)) {
                }
                h41Var5 = h41Var4;
                if (l(i6, 2048)) {
                }
                if (l(i6, 16384)) {
                }
                if (l(i6, 32768)) {
                }
                if (l(i6, 4096)) {
                }
                if (l(i6, 524288)) {
                }
                return spannableStringBuilder;
            }
        }
        oi0Var = new oi0(this, kzVar);
        Object obj2 = oi0Var.k;
        m00 m00Var2 = m00.c;
        i2 = oi0Var.m;
        if (i2 != 0) {
        }
        charSequence = (CharSequence) k;
        if (charSequence.length() > 0) {
        }
        floatMonitorRender.getClass();
        if (l(i6, 64)) {
        }
        if (l(i6, 8192)) {
        }
        if (l(i6, 128)) {
        }
        floatMonitorRender.getClass();
        if (l(i6, 256)) {
        }
        if (l(i6, 512)) {
        }
        String str2222 = "#BAT  ";
        if (!l(i6, 1024)) {
        }
        if (l(i6, 16)) {
        }
        String str3222 = str2222;
        h41Var4 = h41Var2;
        if (l(i6, 262144)) {
        }
        h41Var5 = h41Var4;
        if (l(i6, 2048)) {
        }
        if (l(i6, 16384)) {
        }
        if (l(i6, 32768)) {
        }
        if (l(i6, 4096)) {
        }
        if (l(i6, 524288)) {
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(kz kzVar) {
        pi0 pi0Var;
        int i;
        long currentTimeMillis;
        String f;
        FloatMonitorRender floatMonitorRender;
        int i2;
        if (kzVar instanceof pi0) {
            pi0Var = (pi0) kzVar;
            int i3 = pi0Var.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pi0Var.k = i3 - Integer.MIN_VALUE;
                Object obj = pi0Var.i;
                m00 m00Var = m00.c;
                i = pi0Var.k;
                if (i != 0) {
                    xk1.B1(obj);
                    currentTimeMillis = System.currentTimeMillis();
                    SpannableString spannableString = this.M;
                    if (spannableString != null && currentTimeMillis - this.N <= 5000) {
                        return spannableString;
                    }
                    getActivityManager().getMemoryInfo(this.C);
                    int i4 = (int) (r2.totalMem / 1024.0f);
                    if (i4 == 0) {
                        SpannableString spannableString2 = this.M;
                        return spannableString2 != null ? spannableString2 : "";
                    }
                    f30 f30Var = f30.f142a;
                    if (xk1.g(f30.u(), "basic")) {
                        f = dl1.f("#RAM  ", ((i4 - ((int) (r2.availMem / 1024.0f))) * 100) / i4, "%");
                        floatMonitorRender = this;
                        SpannableString spannableString3 = new SpannableString(f);
                        spannableString3.setSpan(U, 0, f.length(), 33);
                        spannableString3.setSpan(V, 0, f.length(), 33);
                        floatMonitorRender.M = spannableString3;
                        floatMonitorRender.N = currentTimeMillis;
                        return spannableString3;
                    }
                    pi0Var.f = this;
                    pi0Var.g = currentTimeMillis;
                    pi0Var.h = i4;
                    pi0Var.k = 1;
                    Object b = this.z.b(pi0Var);
                    if (b == m00Var) {
                        return m00Var;
                    }
                    i2 = i4;
                    obj = b;
                    floatMonitorRender = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i2 = pi0Var.h;
                    currentTimeMillis = pi0Var.g;
                    floatMonitorRender = pi0Var.f;
                    xk1.B1(obj);
                }
                i21 i21Var = (i21) obj;
                int i5 = !floatMonitorRender.getKernelMemInfo() ? i21Var.b + i21Var.c : (int) (floatMonitorRender.C.availMem / 1024.0f);
                String d = dl1.d((int) ((((((i21Var.d + i2) - i5) - i21Var.e) - (floatMonitorRender.getSwapUtils().i() == null ? r5.longValue() : 0L)) / i2) * 100.0f), "%");
                f = "#RAM  " + (((i2 - i5) * 100) / i2) + "% " + d;
                SpannableString spannableString32 = new SpannableString(f);
                spannableString32.setSpan(U, 0, f.length(), 33);
                spannableString32.setSpan(V, 0, f.length(), 33);
                floatMonitorRender.M = spannableString32;
                floatMonitorRender.N = currentTimeMillis;
                return spannableString32;
            }
        }
        pi0Var = new pi0(this, kzVar);
        Object obj2 = pi0Var.i;
        m00 m00Var2 = m00.c;
        i = pi0Var.k;
        if (i != 0) {
        }
        i21 i21Var2 = (i21) obj2;
        if (!floatMonitorRender.getKernelMemInfo()) {
        }
        String d2 = dl1.d((int) ((((((i21Var2.d + i2) - i5) - i21Var2.e) - (floatMonitorRender.getSwapUtils().i() == null ? r5.longValue() : 0L)) / i2) * 100.0f), "%");
        f = "#RAM  " + (((i2 - i5) * 100) / i2) + "% " + d2;
        SpannableString spannableString322 = new SpannableString(f);
        spannableString322.setSpan(U, 0, f.length(), 33);
        spannableString322.setSpan(V, 0, f.length(), 33);
        floatMonitorRender.M = spannableString322;
        floatMonitorRender.N = currentTimeMillis;
        return spannableString322;
    }

    public final boolean m(int i) {
        return (i & this.Q) != 0;
    }

    public final void o() {
        sl1 sl1Var = this.F;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        this.F = null;
        long j = this.S;
        if (j < 100) {
            j = 100;
        }
        this.F = q30.K0(q30.b(za0.b), null, new ri0(this, j, null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        sl1 sl1Var = this.F;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        this.F = null;
        super.onDetachedFromWindow();
    }

    public final void r(TextView textView, boolean z) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(xk1.W(this, 1.5f));
        gradientDrawable.setColor(z ? -855638017 : 1157627903);
        textView.setBackground(gradientDrawable);
        textView.setTextColor(z ? -16777216 : -1);
    }

    public final void setFlags(int i) {
        this.Q = i;
        f();
    }

    public final void setLineSpacingMultiplier(float f) {
        this.R = f;
        getFw_other_info().setLineSpacing(0.0f, f);
        getFw_perf_event_text().setLineSpacing(0.0f, f);
    }

    public final void setRefreshInterval(int i) {
        if (i < 100) {
            i = 100;
        }
        if (this.S == i) {
            return;
        }
        this.S = i;
        if (!isAttachedToWindow() || isInEditMode()) {
            return;
        }
        o();
    }
}
