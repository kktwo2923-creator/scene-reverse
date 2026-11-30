package a;

import android.app.ActivityManager;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.common.ui.OverScrollGridView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.CpuCoreInfo;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.CpuBigBarView;
import com.omarea.ui.CpuChartView;
import com.omarea.ui.MemoryChartView;
import com.omarea.ui.RamBarView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityChargeStat;
import com.omarea.vtools.activities.ActivityPowerStat;
import com.omarea.vtools.activities.ActivitySwap;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes.dex */
public final class do0 extends tm0 {
    public static final /* synthetic */ ex0[] X0;
    public Timer J0;
    public String L0;
    public final boolean M0;
    public final ym1 N0;
    public final ym1 O0;
    public final int P0;
    public BatteryManager Q0;
    public ActivityManager R0;
    public final ql S0;
    public final ym1 T0;
    public int U0;
    public final ym1 V0;
    public final l41 W0;
    public final gu1 W = xk1.n(R.id.adapter_view1, this);
    public final gu1 X = xk1.n(R.id.adapter_view2, this);
    public final gu1 Y = xk1.n(R.id.adapter_view2_1, this);
    public final gu1 Z = xk1.n(R.id.adapter_view3, this);
    public final gu1 a0 = xk1.n(R.id.adapter_views, this);
    public final gu1 b0 = xk1.n(R.id.cpu_core_list, this);
    public final gu1 c0 = xk1.n(R.id.cpu_core_total_load, this);
    public final gu1 d0 = xk1.n(R.id.cpu_soc_platform, this);
    public final gu1 e0 = xk1.n(R.id.cput_temperature, this);
    public final gu1 f0 = xk1.n(R.id.home_battery, this);
    public final gu1 g0 = xk1.n(R.id.home_battery_capacity, this);
    public final gu1 h0 = xk1.n(R.id.home_battery_edit, this);
    public final gu1 i0 = xk1.n(R.id.home_battery_now, this);
    public final gu1 j0 = xk1.n(R.id.home_battery_temperature, this);
    public final gu1 k0 = xk1.n(R.id.home_cpu, this);
    public final gu1 l0 = xk1.n(R.id.home_cpu_chat, this);
    public final gu1 m0 = xk1.n(R.id.home_device_name, this);
    public final gu1 n0 = xk1.n(R.id.home_gpu, this);
    public final gu1 o0 = xk1.n(R.id.home_gpu_chat, this);
    public final gu1 p0 = xk1.n(R.id.home_gpu_freq, this);
    public final gu1 q0 = xk1.n(R.id.home_gpu_info, this);
    public final gu1 r0 = xk1.n(R.id.home_gpu_info_text, this);
    public final gu1 s0 = xk1.n(R.id.home_gpu_load, this);
    public final gu1 t0 = xk1.n(R.id.home_help, this);
    public final gu1 u0 = xk1.n(R.id.home_mainview, this);
    public final gu1 v0 = xk1.n(R.id.home_memory, this);
    public final gu1 w0 = xk1.n(R.id.home_memory_clear, this);
    public final gu1 x0 = xk1.n(R.id.home_memory_compact, this);
    public final gu1 y0 = xk1.n(R.id.home_memory_ratio, this);
    public final gu1 z0 = xk1.n(R.id.home_memory_total, this);
    public final gu1 A0 = xk1.n(R.id.home_process_list, this);
    public final gu1 B0 = xk1.n(R.id.home_raminfo_text, this);
    public final gu1 C0 = xk1.n(R.id.home_ramstat, this);
    public final gu1 D0 = xk1.n(R.id.home_root, this);
    public final gu1 E0 = xk1.n(R.id.home_running_time, this);
    public final gu1 F0 = xk1.n(R.id.home_swap_cached, this);
    public final gu1 G0 = xk1.n(R.id.home_swapstat, this);
    public final gu1 H0 = xk1.n(R.id.home_zramsize_text, this);
    public final rt I0 = new rt();
    public final k21 K0 = new k21();

    static {
        va1 va1Var = new va1(do0.class, "adapter_view1", "getAdapter_view1()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        X0 = new ex0[]{va1Var, new va1(do0.class, "adapter_view2", "getAdapter_view2()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(do0.class, "adapter_view2_1", "getAdapter_view2_1()Landroid/widget/LinearLayout;"), new va1(do0.class, "adapter_view3", "getAdapter_view3()Landroid/widget/LinearLayout;"), new va1(do0.class, "adapter_views", "getAdapter_views()Landroid/widget/LinearLayout;"), new va1(do0.class, "cpu_core_list", "getCpu_core_list()Lcom/omarea/common/ui/OverScrollGridView;"), new va1(do0.class, "cpu_core_total_load", "getCpu_core_total_load()Landroid/widget/TextView;"), new va1(do0.class, "cpu_soc_platform", "getCpu_soc_platform()Landroid/widget/TextView;"), new va1(do0.class, "cput_temperature", "getCput_temperature()Landroid/widget/TextView;"), new va1(do0.class, "home_battery", "getHome_battery()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(do0.class, "home_battery_capacity", "getHome_battery_capacity()Landroid/widget/TextView;"), new va1(do0.class, "home_battery_edit", "getHome_battery_edit()Landroid/widget/ImageView;"), new va1(do0.class, "home_battery_now", "getHome_battery_now()Landroid/widget/TextView;"), new va1(do0.class, "home_battery_temperature", "getHome_battery_temperature()Landroid/widget/TextView;"), new va1(do0.class, "home_cpu", "getHome_cpu()Landroid/widget/RelativeLayout;"), new va1(do0.class, "home_cpu_chat", "getHome_cpu_chat()Lcom/omarea/ui/CpuBigBarView;"), new va1(do0.class, "home_device_name", "getHome_device_name()Landroid/widget/TextView;"), new va1(do0.class, "home_gpu", "getHome_gpu()Landroid/widget/LinearLayout;"), new va1(do0.class, "home_gpu_chat", "getHome_gpu_chat()Lcom/omarea/ui/CpuChartView;"), new va1(do0.class, "home_gpu_freq", "getHome_gpu_freq()Landroid/widget/TextView;"), new va1(do0.class, "home_gpu_info", "getHome_gpu_info()Landroid/widget/FrameLayout;"), new va1(do0.class, "home_gpu_info_text", "getHome_gpu_info_text()Landroid/widget/TextView;"), new va1(do0.class, "home_gpu_load", "getHome_gpu_load()Landroid/widget/TextView;"), new va1(do0.class, "home_help", "getHome_help()Landroid/widget/LinearLayout;"), new va1(do0.class, "home_mainview", "getHome_mainview()Landroid/widget/LinearLayout;"), new va1(do0.class, "home_memory", "getHome_memory()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(do0.class, "home_memory_clear", "getHome_memory_clear()Landroid/widget/ImageButton;"), new va1(do0.class, "home_memory_compact", "getHome_memory_compact()Landroid/widget/ImageButton;"), new va1(do0.class, "home_memory_ratio", "getHome_memory_ratio()Landroid/widget/TextView;"), new va1(do0.class, "home_memory_total", "getHome_memory_total()Lcom/omarea/ui/MemoryChartView;"), new va1(do0.class, "home_process_list", "getHome_process_list()Landroid/widget/ListView;"), new va1(do0.class, "home_raminfo_text", "getHome_raminfo_text()Landroid/widget/TextView;"), new va1(do0.class, "home_ramstat", "getHome_ramstat()Lcom/omarea/ui/RamBarView;"), new va1(do0.class, "home_root", "getHome_root()Lcom/omarea/common/ui/OverScrollView;"), new va1(do0.class, "home_running_time", "getHome_running_time()Landroid/widget/TextView;"), new va1(do0.class, "home_swap_cached", "getHome_swap_cached()Landroid/widget/TextView;"), new va1(do0.class, "home_swapstat", "getHome_swapstat()Lcom/omarea/ui/RamBarView;"), new va1(do0.class, "home_zramsize_text", "getHome_zramsize_text()Landroid/widget/TextView;")};
    }

    public do0() {
        fq fqVar = Scene.e;
        this.L0 = nv1.F("gpu_info", "");
        f30 f30Var = f30.f142a;
        this.M0 = xk1.g(f30.u(), "basic");
        this.N0 = new ym1(new on0(this, 2));
        int i = 0;
        this.O0 = new ym1(new on0(this, 0));
        String n = new od(this, nv1.u()).n();
        if (n != null && n.length() != 0) {
            i = Integer.parseInt(n);
        }
        this.P0 = i;
        this.S0 = new ql(nv1.u(), 14);
        this.T0 = new ym1(hn0.f);
        this.V0 = new ym1(new on0(this, 1));
        this.W0 = new l41();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r1v25, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object T(do0 do0Var, kz kzVar) {
        xn0 xn0Var;
        int i;
        i41 i41Var;
        ArrayList arrayList;
        double length;
        ur1 ur1Var;
        String str;
        String e;
        double f;
        final i41 i41Var2;
        final int i2;
        final double d;
        int i3;
        Integer Z1;
        Integer Z12;
        Integer Z13;
        String obj;
        String str2;
        String str3;
        String property;
        do0 do0Var2 = do0Var;
        do0Var.getClass();
        if (kzVar instanceof xn0) {
            xn0Var = (xn0) kzVar;
            int i4 = xn0Var.p;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                xn0Var.p = i4 - Integer.MIN_VALUE;
                Object obj2 = xn0Var.n;
                m00 m00Var = m00.c;
                i = xn0Var.p;
                ur1 ur1Var2 = ur1.f627a;
                String str4 = "";
                if (i != 0) {
                    xk1.B1(obj2);
                    l41 l41Var = do0Var2.W0;
                    l41Var.getClass();
                    f30 f30Var = f30.f142a;
                    if (xk1.g(f30.u(), "basic")) {
                        i41 i41Var3 = new i41();
                        ym1 ym1Var = l41Var.b;
                        qt[] i5 = ((rt) ym1Var.a()).i();
                        ArrayList arrayList2 = new ArrayList(i5.length);
                        for (qt qtVar : i5) {
                            String str5 = qtVar.c;
                            arrayList2.add(Integer.valueOf((str5 == null || (Z13 = yl1.Z1(str5)) == null) ? 0 : Z13.intValue()));
                        }
                        Integer[] numArr = (Integer[]) arrayList2.toArray(new Integer[0]);
                        xk1.A(numArr, "<set-?>");
                        i41Var3.b = numArr;
                        ArrayList arrayList3 = new ArrayList(i5.length);
                        for (qt qtVar2 : i5) {
                            String str6 = qtVar2.f500a;
                            arrayList3.add(Integer.valueOf((str6 == null || (Z12 = yl1.Z1(str6)) == null) ? 0 : Z12.intValue()));
                        }
                        Integer[] numArr2 = (Integer[]) arrayList3.toArray(new Integer[0]);
                        xk1.A(numArr2, "<set-?>");
                        i41Var3.k = numArr2;
                        ArrayList arrayList4 = new ArrayList(i5.length);
                        for (qt qtVar3 : i5) {
                            String str7 = qtVar3.b;
                            arrayList4.add(Integer.valueOf((str7 == null || (Z1 = yl1.Z1(str7)) == null) ? 0 : Z1.intValue()));
                        }
                        Integer[] numArr3 = (Integer[]) arrayList4.toArray(new Integer[0]);
                        xk1.A(numArr3, "<set-?>");
                        i41Var3.j = numArr3;
                        ((rt) ym1Var.a()).getClass();
                        int f2 = rt.f();
                        if (f2 < 8) {
                            f2 = 8;
                        }
                        Double[] dArr = new Double[f2];
                        for (int i6 = 0; i6 < f2; i6++) {
                            dArr[i6] = Double.valueOf(0.0d);
                        }
                        i41Var3.f270a = dArr;
                        i41Var3.c = -1;
                        i41Var3.d = -1;
                        i41Var = i41Var3;
                    } else {
                        String M = f30.M("adb-monitor-home", "", null);
                        if (M.length() <= 0 || xk1.g(M, "error")) {
                            i41Var = null;
                        } else {
                            jw0 jw0Var = new jw0(M);
                            i41Var = new i41();
                            i41Var.f270a = xk1.i0(jw0Var);
                            i41Var.g = xk1.k0(jw0Var, "cpu_cycles");
                            i41Var.h = xk1.k0(jw0Var, "cpu_instructions");
                            i41Var.b = xk1.k0(jw0Var, "cpu_freq");
                            i41Var.j = xk1.k0(jw0Var, "cpu_freq_min");
                            i41Var.k = xk1.k0(jw0Var, "cpu_freq_max");
                            i41Var.c = jw0Var.d("gpu_freq") / 1000;
                            i41Var.d = jw0Var.d("gpu_load");
                            i41Var.i = ((int) (jw0Var.c("cpu_temp") * 10)) / 10.0d;
                        }
                    }
                    if (i41Var == null) {
                        return ur1Var2;
                    }
                    arrayList = new ArrayList();
                    double d2 = 0.0d;
                    for (Double d3 : i41Var.f270a) {
                        d2 += d3.doubleValue();
                    }
                    length = d2 / i41Var.f270a.length;
                    do0Var2.I0.getClass();
                    Iterator it = rt.d().iterator();
                    int i7 = 0;
                    int i8 = 0;
                    while (it.hasNext()) {
                        int i9 = i7 + 1;
                        String[] strArr = (String[]) it.next();
                        int length2 = i41Var.f270a.length;
                        Iterator it2 = it;
                        xk1.z(strArr, "cpus");
                        int length3 = strArr.length;
                        ur1 ur1Var3 = ur1Var2;
                        int i10 = 0;
                        while (i10 < length3) {
                            String str8 = strArr[i10];
                            int i11 = length3;
                            CpuCoreInfo cpuCoreInfo = new CpuCoreInfo(i8);
                            String str9 = str4;
                            cpuCoreInfo.maxFreq = String.valueOf(i41Var.k[i7].intValue());
                            cpuCoreInfo.minFreq = String.valueOf(i41Var.j[i7].intValue());
                            cpuCoreInfo.currentFreq = String.valueOf(i41Var.b[i7].intValue());
                            int i12 = cpuCoreInfo.coreIndex;
                            int i13 = i7;
                            if (i12 < length2) {
                                Double d4 = i41Var.f270a[i12];
                                i3 = length2;
                                cpuCoreInfo.loadRatio = d4.doubleValue();
                            } else {
                                i3 = length2;
                            }
                            arrayList.add(cpuCoreInfo);
                            i8++;
                            i10++;
                            length2 = i3;
                            length3 = i11;
                            str4 = str9;
                            i7 = i13;
                        }
                        i7 = i9;
                        it = it2;
                        ur1Var2 = ur1Var3;
                    }
                    ur1Var = ur1Var2;
                    str = str4;
                    int i14 = i41Var.c;
                    e = wk1.e(i14 < 0 ? "--" : String.valueOf(i14), "MHz");
                    BatteryManager batteryManager = do0Var2.Q0;
                    if (batteryManager == null) {
                        xk1.C1("batteryManager");
                        throw null;
                    }
                    int intProperty = batteryManager.getIntProperty(4);
                    ym1 ym1Var2 = jt0.c;
                    jt0.f = intProperty;
                    f = ((int) (jt0.f() * 100)) / 100.0d;
                    double d5 = jt0.f292a;
                    xn0Var.f = do0Var2;
                    xn0Var.g = i41Var;
                    xn0Var.h = arrayList;
                    xn0Var.i = e;
                    xn0Var.j = length;
                    xn0Var.m = intProperty;
                    xn0Var.k = f;
                    xn0Var.l = d5;
                    xn0Var.p = 1;
                    if (do0Var2.c0(xn0Var) == m00Var) {
                        return m00Var;
                    }
                    i41Var2 = i41Var;
                    i2 = intProperty;
                    d = d5;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    double d6 = xn0Var.l;
                    f = xn0Var.k;
                    int i15 = xn0Var.m;
                    length = xn0Var.j;
                    e = xn0Var.i;
                    arrayList = xn0Var.h;
                    i41 i41Var4 = xn0Var.g;
                    do0 do0Var3 = xn0Var.f;
                    xk1.B1(obj2);
                    i2 = i15;
                    do0Var2 = do0Var3;
                    d = d6;
                    ur1Var = ur1Var2;
                    i41Var2 = i41Var4;
                    str = "";
                }
                final double d7 = f;
                final double d8 = length;
                final String str10 = e;
                final ArrayList arrayList5 = arrayList;
                if (q30.M == null) {
                    try {
                        property = System.getProperty("ro.soc.model");
                    } catch (Exception unused) {
                    }
                    if (property != null && property.length() != 0) {
                        obj = am1.E2(property).toString();
                        q30.M = obj;
                        if (obj != null || obj.length() == 0) {
                            q30.M = mz.B();
                        }
                        str2 = q30.M;
                        if (str2 == null) {
                            Locale locale = Locale.getDefault();
                            xk1.z(locale, "getDefault()");
                            str3 = str2.toUpperCase(locale);
                            xk1.z(str3, "this as java.lang.String).toUpperCase(locale)");
                        } else {
                            str3 = null;
                        }
                        q30.M = str3;
                    }
                    f30 f30Var2 = f30.f142a;
                    String M2 = f30.M("get-prop", "ro.soc.model", null);
                    obj = xk1.g(M2, "error") ? str : am1.E2(M2).toString();
                    q30.M = obj;
                    if (obj != null) {
                    }
                    q30.M = mz.B();
                    str2 = q30.M;
                    if (str2 == null) {
                    }
                    q30.M = str3;
                }
                String str11 = q30.M;
                final String str12 = str11 != null ? str : str11;
                if (do0Var2.U0 % 2 == 0 && !do0Var2.M0) {
                    q30.K0(q30.c0(do0Var2), za0.b, new yn0(do0Var2, null), 2);
                }
                fq fqVar = Scene.e;
                final do0 do0Var4 = do0Var2;
                nv1.M(new Runnable() { // from class: a.kn0
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str13;
                        int V;
                        int i16 = i2;
                        double d9 = d7;
                        double d10 = d;
                        double d11 = d8;
                        ex0[] ex0VarArr = do0.X0;
                        do0 do0Var5 = do0.this;
                        xk1.A(do0Var5, "this$0");
                        String str14 = str10;
                        xk1.A(str14, "$gpuFreq");
                        i41 i41Var5 = i41Var2;
                        xk1.A(i41Var5, "$data");
                        ArrayList arrayList6 = arrayList5;
                        xk1.A(arrayList6, "$cores");
                        String str15 = str12;
                        xk1.A(str15, "$soc");
                        try {
                            ex0[] ex0VarArr2 = do0.X0;
                            ((TextView) do0Var5.E0.a(ex0VarArr2[34])).setText(do0.V());
                            TextView textView = (TextView) do0Var5.i0.a(ex0VarArr2[12]);
                            ym1 ym1Var3 = jt0.c;
                            textView.setText(jt0.e());
                            ((TextView) do0Var5.g0.a(ex0VarArr2[10])).setText(i16 + "%  " + d9 + "v");
                            TextView textView2 = (TextView) do0Var5.j0.a(ex0VarArr2[13]);
                            StringBuilder sb = new StringBuilder();
                            sb.append(d10);
                            sb.append("℃");
                            textView2.setText(sb.toString());
                            ((TextView) do0Var5.p0.a(ex0VarArr2[19])).setText(str14);
                            double d12 = i41Var5.d;
                            gu1 gu1Var = do0Var5.s0;
                            if (d12 >= 0.0d) {
                                ((TextView) gu1Var.a(ex0VarArr2[22])).setText(do0Var5.m(R.string.home_utilization) + i41Var5.d + "%");
                            } else {
                                ((TextView) gu1Var.a(ex0VarArr2[22])).setText(do0Var5.m(R.string.home_utilization) + "--%");
                            }
                            if (i41Var5.d > -1) {
                                ((CpuChartView) do0Var5.o0.a(ex0VarArr2[18])).a(100.0f, 100 - i41Var5.d);
                            }
                            TextView textView3 = (TextView) do0Var5.e0.a(ex0VarArr2[8]);
                            double d13 = i41Var5.i;
                            if (d13 > 0.0d) {
                                str13 = String.format("%.1f℃", Arrays.copyOf(new Object[]{Double.valueOf(d13)}, 1));
                                xk1.z(str13, "format(format, *args)");
                            } else {
                                str13 = "";
                            }
                            textView3.setText(str13);
                            int i17 = (int) d11;
                            ((TextView) do0Var5.c0.a(ex0VarArr2[6])).setText(do0Var5.m(R.string.home_utilization) + i17 + "%");
                            CpuBigBarView cpuBigBarView = (CpuBigBarView) do0Var5.l0.a(ex0VarArr2[15]);
                            float f3 = (float) (100 - i17);
                            LinkedBlockingQueue linkedBlockingQueue = cpuBigBarView.o;
                            linkedBlockingQueue.put(Integer.valueOf(100 - ((int) ((((double) f3) * 100.0d) / ((double) 100.0f)))));
                            if (linkedBlockingQueue.size() > cpuBigBarView.n) {
                                linkedBlockingQueue.poll();
                            }
                            cpuBigBarView.invalidate();
                            if (do0Var5.a0().getAdapter() == null) {
                                ViewGroup.LayoutParams layoutParams = do0Var5.a0().getLayoutParams();
                                if (arrayList6.size() < 6) {
                                    do0Var5.a0().setNumColumns(2);
                                    V = xk1.V(do0Var5.M(), 170.0f);
                                } else {
                                    V = arrayList6.size() > 12 ? xk1.V(do0Var5.M(), 340.0f) : arrayList6.size() > 8 ? xk1.V(do0Var5.M(), 255.0f) : xk1.V(do0Var5.M(), 170.0f);
                                }
                                layoutParams.height = V;
                                do0Var5.a0().setLayoutParams(layoutParams);
                                do0Var5.a0().setAdapter((ListAdapter) new oj(do0Var5.M(), arrayList6));
                            } else {
                                ListAdapter adapter = do0Var5.a0().getAdapter();
                                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterCpuCores");
                                oj ojVar = (oj) adapter;
                                ArrayList arrayList7 = ojVar.d;
                                xk1.x(arrayList7);
                                arrayList7.clear();
                                arrayList7.addAll(arrayList6);
                                ojVar.notifyDataSetChanged();
                            }
                            ((TextView) do0Var5.r0.a(ex0VarArr2[21])).setText(do0Var5.L0);
                            TextView textView4 = (TextView) do0Var5.d0.a(ex0VarArr2[7]);
                            Object a2 = do0Var5.V0.a();
                            xk1.z(a2, "<get-socScheme>(...)");
                            textView4.setText(str15 + " (" + ((String) a2) + ")");
                        } catch (Exception unused2) {
                        }
                    }
                });
                do0Var2.U0++;
                return ur1Var;
            }
        }
        xn0Var = new xn0(do0Var2, kzVar);
        Object obj22 = xn0Var.n;
        m00 m00Var2 = m00.c;
        i = xn0Var.p;
        ur1 ur1Var22 = ur1.f627a;
        String str42 = "";
        if (i != 0) {
        }
        final double d72 = f;
        final double d82 = length;
        final String str102 = e;
        final ArrayList arrayList52 = arrayList;
        if (q30.M == null) {
        }
        String str112 = q30.M;
        if (str112 != null) {
        }
        if (do0Var2.U0 % 2 == 0) {
            q30.K0(q30.c0(do0Var2), za0.b, new yn0(do0Var2, null), 2);
        }
        fq fqVar2 = Scene.e;
        final do0 do0Var42 = do0Var2;
        nv1.M(new Runnable() { // from class: a.kn0
            @Override // java.lang.Runnable
            public final void run() {
                String str13;
                int V;
                int i16 = i2;
                double d9 = d72;
                double d10 = d;
                double d11 = d82;
                ex0[] ex0VarArr = do0.X0;
                do0 do0Var5 = do0.this;
                xk1.A(do0Var5, "this$0");
                String str14 = str102;
                xk1.A(str14, "$gpuFreq");
                i41 i41Var5 = i41Var2;
                xk1.A(i41Var5, "$data");
                ArrayList arrayList6 = arrayList52;
                xk1.A(arrayList6, "$cores");
                String str15 = str12;
                xk1.A(str15, "$soc");
                try {
                    ex0[] ex0VarArr2 = do0.X0;
                    ((TextView) do0Var5.E0.a(ex0VarArr2[34])).setText(do0.V());
                    TextView textView = (TextView) do0Var5.i0.a(ex0VarArr2[12]);
                    ym1 ym1Var3 = jt0.c;
                    textView.setText(jt0.e());
                    ((TextView) do0Var5.g0.a(ex0VarArr2[10])).setText(i16 + "%  " + d9 + "v");
                    TextView textView2 = (TextView) do0Var5.j0.a(ex0VarArr2[13]);
                    StringBuilder sb = new StringBuilder();
                    sb.append(d10);
                    sb.append("℃");
                    textView2.setText(sb.toString());
                    ((TextView) do0Var5.p0.a(ex0VarArr2[19])).setText(str14);
                    double d12 = i41Var5.d;
                    gu1 gu1Var = do0Var5.s0;
                    if (d12 >= 0.0d) {
                        ((TextView) gu1Var.a(ex0VarArr2[22])).setText(do0Var5.m(R.string.home_utilization) + i41Var5.d + "%");
                    } else {
                        ((TextView) gu1Var.a(ex0VarArr2[22])).setText(do0Var5.m(R.string.home_utilization) + "--%");
                    }
                    if (i41Var5.d > -1) {
                        ((CpuChartView) do0Var5.o0.a(ex0VarArr2[18])).a(100.0f, 100 - i41Var5.d);
                    }
                    TextView textView3 = (TextView) do0Var5.e0.a(ex0VarArr2[8]);
                    double d13 = i41Var5.i;
                    if (d13 > 0.0d) {
                        str13 = String.format("%.1f℃", Arrays.copyOf(new Object[]{Double.valueOf(d13)}, 1));
                        xk1.z(str13, "format(format, *args)");
                    } else {
                        str13 = "";
                    }
                    textView3.setText(str13);
                    int i17 = (int) d11;
                    ((TextView) do0Var5.c0.a(ex0VarArr2[6])).setText(do0Var5.m(R.string.home_utilization) + i17 + "%");
                    CpuBigBarView cpuBigBarView = (CpuBigBarView) do0Var5.l0.a(ex0VarArr2[15]);
                    float f3 = (float) (100 - i17);
                    LinkedBlockingQueue linkedBlockingQueue = cpuBigBarView.o;
                    linkedBlockingQueue.put(Integer.valueOf(100 - ((int) ((((double) f3) * 100.0d) / ((double) 100.0f)))));
                    if (linkedBlockingQueue.size() > cpuBigBarView.n) {
                        linkedBlockingQueue.poll();
                    }
                    cpuBigBarView.invalidate();
                    if (do0Var5.a0().getAdapter() == null) {
                        ViewGroup.LayoutParams layoutParams = do0Var5.a0().getLayoutParams();
                        if (arrayList6.size() < 6) {
                            do0Var5.a0().setNumColumns(2);
                            V = xk1.V(do0Var5.M(), 170.0f);
                        } else {
                            V = arrayList6.size() > 12 ? xk1.V(do0Var5.M(), 340.0f) : arrayList6.size() > 8 ? xk1.V(do0Var5.M(), 255.0f) : xk1.V(do0Var5.M(), 170.0f);
                        }
                        layoutParams.height = V;
                        do0Var5.a0().setLayoutParams(layoutParams);
                        do0Var5.a0().setAdapter((ListAdapter) new oj(do0Var5.M(), arrayList6));
                    } else {
                        ListAdapter adapter = do0Var5.a0().getAdapter();
                        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterCpuCores");
                        oj ojVar = (oj) adapter;
                        ArrayList arrayList7 = ojVar.d;
                        xk1.x(arrayList7);
                        arrayList7.clear();
                        arrayList7.addAll(arrayList6);
                        ojVar.notifyDataSetChanged();
                    }
                    ((TextView) do0Var5.r0.a(ex0VarArr2[21])).setText(do0Var5.L0);
                    TextView textView4 = (TextView) do0Var5.d0.a(ex0VarArr2[7]);
                    Object a2 = do0Var5.V0.a();
                    xk1.z(a2, "<get-socScheme>(...)");
                    textView4.setText(str15 + " (" + ((String) a2) + ")");
                } catch (Exception unused2) {
                }
            }
        });
        do0Var2.U0++;
        return ur1Var;
    }

    public static String V() {
        long elapsedRealtime = SystemClock.elapsedRealtime() / 1000;
        long j = 3600;
        long j2 = 60;
        return dl1.m(new Object[]{Long.valueOf(elapsedRealtime / j), Long.valueOf((elapsedRealtime % j) / j2), Long.valueOf(elapsedRealtime % j2)}, 3, "%02d:%02d:%02d", "format(format, *args)");
    }

    /* JADX WARN: Type inference failed for: r3v17, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    @Override // a.tm0
    public final void D(View view, Bundle bundle) {
        xk1.A(view, "view");
        U(null);
        Object systemService = M().getSystemService("activity");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        this.R0 = (ActivityManager) systemService;
        Object systemService2 = M().getSystemService("batterymanager");
        xk1.y(systemService2, "null cannot be cast to non-null type android.os.BatteryManager");
        this.Q0 = (BatteryManager) systemService2;
        ex0[] ex0VarArr = X0;
        ex0 ex0Var = ex0VarArr[26];
        gu1 gu1Var = this.w0;
        final int i = 0;
        ((ImageButton) gu1Var.a(ex0Var)).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
            public final /* synthetic */ do0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                int i3 = 4;
                do0 do0Var = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                        fq fqVar = Scene.e;
                        nv1.d(new qn0(do0Var, null));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        int i4 = jt0.i;
                        if (i4 != 3 && i4 != 4) {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                            break;
                        } else {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                        Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                        fq fqVar2 = Scene.e;
                        nv1.d(new rn0(do0Var, null));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        try {
                            do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                            return;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        new ql(22, 0).Q(do0Var.M());
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                        break;
                    default:
                        ex0[] ex0VarArr8 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        p5 p5Var = (p5) do0Var.d();
                        if (p5Var != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i5 = 0; i5 < do0Var.P0; i5++) {
                                mj1 mj1Var = new mj1();
                                mj1Var.f378a = wk1.d("CPU ", i5);
                                StringBuilder sb = new StringBuilder();
                                sb.append(i5);
                                mj1Var.c = sb.toString();
                                do0Var.I0.getClass();
                                lx0 lx0Var = lx0.f363a;
                                mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i5)).equals("1");
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i3), 999);
                            String m = do0Var.m(R.string.home_core_switch);
                            xk1.z(m, "getString(R.string.home_core_switch)");
                            a90Var.t0 = m;
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                            break;
                        }
                        break;
                }
            }
        });
        ex0 ex0Var2 = ex0VarArr[27];
        gu1 gu1Var2 = this.x0;
        final int i2 = 2;
        ((ImageButton) gu1Var2.a(ex0Var2)).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
            public final /* synthetic */ do0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i2;
                int i3 = 4;
                do0 do0Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                        fq fqVar = Scene.e;
                        nv1.d(new qn0(do0Var, null));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        int i4 = jt0.i;
                        if (i4 != 3 && i4 != 4) {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                            break;
                        } else {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                        Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                        fq fqVar2 = Scene.e;
                        nv1.d(new rn0(do0Var, null));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        try {
                            do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                            return;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        new ql(22, 0).Q(do0Var.M());
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                        break;
                    default:
                        ex0[] ex0VarArr8 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        p5 p5Var = (p5) do0Var.d();
                        if (p5Var != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i5 = 0; i5 < do0Var.P0; i5++) {
                                mj1 mj1Var = new mj1();
                                mj1Var.f378a = wk1.d("CPU ", i5);
                                StringBuilder sb = new StringBuilder();
                                sb.append(i5);
                                mj1Var.c = sb.toString();
                                do0Var.I0.getClass();
                                lx0 lx0Var = lx0.f363a;
                                mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i5)).equals("1");
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i3), 999);
                            String m = do0Var.m(R.string.home_core_switch);
                            xk1.z(m, "getString(R.string.home_core_switch)");
                            a90Var.t0 = m;
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageButton) gu1Var2.a(ex0VarArr[27])).setOnLongClickListener(new bz0(i2, this));
        final int i3 = 3;
        ((LinearLayout) this.t0.a(ex0VarArr[23])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
            public final /* synthetic */ do0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i3;
                int i32 = 4;
                do0 do0Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                        fq fqVar = Scene.e;
                        nv1.d(new qn0(do0Var, null));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        int i4 = jt0.i;
                        if (i4 != 3 && i4 != 4) {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                            break;
                        } else {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                        Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                        fq fqVar2 = Scene.e;
                        nv1.d(new rn0(do0Var, null));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        try {
                            do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                            return;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        new ql(22, 0).Q(do0Var.M());
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                        break;
                    default:
                        ex0[] ex0VarArr8 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        p5 p5Var = (p5) do0Var.d();
                        if (p5Var != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i5 = 0; i5 < do0Var.P0; i5++) {
                                mj1 mj1Var = new mj1();
                                mj1Var.f378a = wk1.d("CPU ", i5);
                                StringBuilder sb = new StringBuilder();
                                sb.append(i5);
                                mj1Var.c = sb.toString();
                                do0Var.I0.getClass();
                                lx0 lx0Var = lx0.f363a;
                                mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i5)).equals("1");
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i32), 999);
                            String m = do0Var.m(R.string.home_core_switch);
                            xk1.z(m, "getString(R.string.home_core_switch)");
                            a90Var.t0 = m;
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                            break;
                        }
                        break;
                }
            }
        });
        final int i4 = 4;
        ((ImageView) this.h0.a(ex0VarArr[11])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
            public final /* synthetic */ do0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i4;
                int i32 = 4;
                do0 do0Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                        fq fqVar = Scene.e;
                        nv1.d(new qn0(do0Var, null));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        int i42 = jt0.i;
                        if (i42 != 3 && i42 != 4) {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                            break;
                        } else {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                        Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                        fq fqVar2 = Scene.e;
                        nv1.d(new rn0(do0Var, null));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        try {
                            do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                            return;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        new ql(22, 0).Q(do0Var.M());
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                        break;
                    default:
                        ex0[] ex0VarArr8 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        p5 p5Var = (p5) do0Var.d();
                        if (p5Var != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i5 = 0; i5 < do0Var.P0; i5++) {
                                mj1 mj1Var = new mj1();
                                mj1Var.f378a = wk1.d("CPU ", i5);
                                StringBuilder sb = new StringBuilder();
                                sb.append(i5);
                                mj1Var.c = sb.toString();
                                do0Var.I0.getClass();
                                lx0 lx0Var = lx0.f363a;
                                mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i5)).equals("1");
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i32), 999);
                            String m = do0Var.m(R.string.home_core_switch);
                            xk1.z(m, "getString(R.string.home_core_switch)");
                            a90Var.t0 = m;
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                            break;
                        }
                        break;
                }
            }
        });
        final int i5 = 5;
        a0().setOnItemClickListener(new nj1(i5, this));
        ar0 ar0Var = this.R;
        if (ar0Var == null) {
            throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        }
        q30.K0(q30.c0(ar0Var), null, new vn0(this, null), 3);
        ListView listView = (ListView) this.A0.a(ex0VarArr[30]);
        uk ukVar = new uk(M());
        final int i6 = 1;
        ukVar.g = 1;
        ukVar.c();
        listView.setAdapter((ListAdapter) ukVar);
        listView.setOnTouchListener(new ac0(i2, this));
        listView.setOnItemClickListener(new dn0(listView, i6, this));
        ((TextView) this.m0.a(ex0VarArr[16])).setText(q30.s1(Build.VERSION.SDK_INT));
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            ((BlurViewLinearLayout) this.v0.a(ex0VarArr[25])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
                public final /* synthetic */ do0 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i22 = i5;
                    int i32 = 4;
                    do0 do0Var = this.d;
                    switch (i22) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                            fq fqVar = Scene.e;
                            nv1.d(new qn0(do0Var, null));
                            break;
                        case 1:
                            ex0[] ex0VarArr3 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            int i42 = jt0.i;
                            if (i42 != 3 && i42 != 4) {
                                do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                                break;
                            } else {
                                do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                                break;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr4 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                            Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                            fq fqVar2 = Scene.e;
                            nv1.d(new rn0(do0Var, null));
                            break;
                        case 3:
                            ex0[] ex0VarArr5 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            try {
                                do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                                break;
                            } catch (Exception unused) {
                                Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                                return;
                            }
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr6 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            new ql(22, 0).Q(do0Var.M());
                            break;
                        case 5:
                            ex0[] ex0VarArr7 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                            break;
                        default:
                            ex0[] ex0VarArr8 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            p5 p5Var = (p5) do0Var.d();
                            if (p5Var != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i52 = 0; i52 < do0Var.P0; i52++) {
                                    mj1 mj1Var = new mj1();
                                    mj1Var.f378a = wk1.d("CPU ", i52);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i52);
                                    mj1Var.c = sb.toString();
                                    do0Var.I0.getClass();
                                    lx0 lx0Var = lx0.f363a;
                                    mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i52)).equals("1");
                                    arrayList.add(mj1Var);
                                }
                                a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i32), 999);
                                String m = do0Var.m(R.string.home_core_switch);
                                xk1.z(m, "getString(R.string.home_core_switch)");
                                a90Var.t0 = m;
                                a90Var.Z();
                                a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                                break;
                            }
                            break;
                    }
                }
            });
            final int i7 = 6;
            ((RelativeLayout) this.k0.a(ex0VarArr[14])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
                public final /* synthetic */ do0 d;

                {
                    this.d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i22 = i7;
                    int i32 = 4;
                    do0 do0Var = this.d;
                    switch (i22) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                            fq fqVar = Scene.e;
                            nv1.d(new qn0(do0Var, null));
                            break;
                        case 1:
                            ex0[] ex0VarArr3 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            int i42 = jt0.i;
                            if (i42 != 3 && i42 != 4) {
                                do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                                break;
                            } else {
                                do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                                break;
                            }
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr4 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                            Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                            fq fqVar2 = Scene.e;
                            nv1.d(new rn0(do0Var, null));
                            break;
                        case 3:
                            ex0[] ex0VarArr5 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            try {
                                do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                                break;
                            } catch (Exception unused) {
                                Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                                return;
                            }
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr6 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            new ql(22, 0).Q(do0Var.M());
                            break;
                        case 5:
                            ex0[] ex0VarArr7 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                            break;
                        default:
                            ex0[] ex0VarArr8 = do0.X0;
                            xk1.A(do0Var, "this$0");
                            p5 p5Var = (p5) do0Var.d();
                            if (p5Var != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i52 = 0; i52 < do0Var.P0; i52++) {
                                    mj1 mj1Var = new mj1();
                                    mj1Var.f378a = wk1.d("CPU ", i52);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(i52);
                                    mj1Var.c = sb.toString();
                                    do0Var.I0.getClass();
                                    lx0 lx0Var = lx0.f363a;
                                    mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i52)).equals("1");
                                    arrayList.add(mj1Var);
                                }
                                a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i32), 999);
                                String m = do0Var.m(R.string.home_core_switch);
                                xk1.z(m, "getString(R.string.home_core_switch)");
                                a90Var.t0 = m;
                                a90Var.Z();
                                a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                                break;
                            }
                            break;
                    }
                }
            });
        } else {
            ((ImageButton) gu1Var.a(ex0VarArr[26])).setVisibility(8);
            ((ImageButton) gu1Var2.a(ex0VarArr[27])).setVisibility(8);
        }
        ((BlurViewLinearLayout) this.f0.a(ex0VarArr[9])).setOnClickListener(new View.OnClickListener(this) { // from class: a.ln0
            public final /* synthetic */ do0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i6;
                int i32 = 4;
                do0 do0Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.B0.a(do0.X0[31])).setText(do0Var.m(R.string.please_wait));
                        fq fqVar = Scene.e;
                        nv1.d(new qn0(do0Var, null));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        int i42 = jt0.i;
                        if (i42 != 3 && i42 != 4) {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityChargeStat.class));
                            break;
                        } else {
                            do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivityPowerStat.class));
                            break;
                        }
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                        Toast.makeText(do0Var.M(), R.string.home_shell_begin, 0).show();
                        fq fqVar2 = Scene.e;
                        nv1.d(new rn0(do0Var, null));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        try {
                            do0Var.S(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(do0Var.M(), R.string.home_browser_error, 0).show();
                            return;
                        }
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        new ql(22, 0).Q(do0Var.M());
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        do0Var.S(new Intent(do0Var.f(), (Class<?>) ActivitySwap.class));
                        break;
                    default:
                        ex0[] ex0VarArr8 = do0.X0;
                        xk1.A(do0Var, "this$0");
                        p5 p5Var = (p5) do0Var.d();
                        if (p5Var != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i52 = 0; i52 < do0Var.P0; i52++) {
                                mj1 mj1Var = new mj1();
                                mj1Var.f378a = wk1.d("CPU ", i52);
                                StringBuilder sb = new StringBuilder();
                                sb.append(i52);
                                mj1Var.c = sb.toString();
                                do0Var.I0.getClass();
                                lx0 lx0Var = lx0.f363a;
                                mj1Var.d = lx0.d("/sys/devices/system/cpu/cpu0/online".replace("cpu0", "cpu" + i52)).equals("1");
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(p5Var.getThemeMode().f553a, arrayList, true, new q4(p5Var, do0Var, i32), 999);
                            String m = do0Var.m(R.string.home_core_switch);
                            xk1.z(m, "getString(R.string.home_core_switch)");
                            a90Var.t0 = m;
                            a90Var.Z();
                            a90Var.W(p5Var.getSupportFragmentManager(), "home-cpu-control");
                            break;
                        }
                        break;
                }
            }
        });
    }

    public final void U(Configuration configuration) {
        if (configuration == null) {
            configuration = j().getConfiguration();
        }
        ym1 ym1Var = to1.f592a;
        float f = to1.f(L());
        int i = configuration.orientation;
        gu1 gu1Var = this.u0;
        gu1 gu1Var2 = this.a0;
        ex0[] ex0VarArr = X0;
        if (i != 2 || f > 0.5625d) {
            ((LinearLayout) gu1Var2.a(ex0VarArr[4])).setOrientation(1);
            LinearLayout W = W();
            ViewGroup.LayoutParams layoutParams = W().getLayoutParams();
            xk1.y(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            layoutParams2.weight = 0.0f;
            W.setLayoutParams(layoutParams2);
            BlurViewLinearLayout X = X();
            ViewGroup.LayoutParams layoutParams3 = X().getLayoutParams();
            xk1.y(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.width = -1;
            layoutParams4.height = -2;
            layoutParams4.weight = 0.0f;
            X.setLayoutParams(layoutParams4);
            LinearLayout Y = Y();
            ViewGroup.LayoutParams layoutParams5 = Y().getLayoutParams();
            xk1.y(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
            layoutParams6.topMargin = 0;
            layoutParams6.bottomMargin = 0;
            Y.setLayoutParams(layoutParams6);
            try {
                W().removeView(Z());
                ((LinearLayout) gu1Var.a(ex0VarArr[24])).addView(Z());
                return;
            } catch (Throwable th) {
                xk1.R(th);
                return;
            }
        }
        ((LinearLayout) gu1Var2.a(ex0VarArr[4])).setOrientation(0);
        LinearLayout W2 = W();
        ViewGroup.LayoutParams layoutParams7 = W().getLayoutParams();
        xk1.y(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        layoutParams8.width = 0;
        layoutParams8.height = -1;
        layoutParams8.weight = 1.0f;
        W2.setLayoutParams(layoutParams8);
        BlurViewLinearLayout X2 = X();
        ViewGroup.LayoutParams layoutParams9 = X().getLayoutParams();
        xk1.y(layoutParams9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams10 = (LinearLayout.LayoutParams) layoutParams9;
        layoutParams10.width = 0;
        layoutParams10.height = -1;
        layoutParams10.weight = 1.0f;
        X2.setLayoutParams(layoutParams10);
        LinearLayout Y2 = Y();
        ViewGroup.LayoutParams layoutParams11 = Y().getLayoutParams();
        xk1.y(layoutParams11, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams12 = (LinearLayout.LayoutParams) layoutParams11;
        layoutParams12.topMargin = xk1.V(M(), 16.0f);
        layoutParams12.bottomMargin = xk1.V(M(), 16.0f);
        Y2.setLayoutParams(layoutParams12);
        try {
            ((LinearLayout) gu1Var.a(ex0VarArr[24])).removeView(Z());
            W().addView(Z());
        } catch (Throwable th2) {
            xk1.R(th2);
        }
    }

    public final LinearLayout W() {
        return (LinearLayout) this.W.a(X0[0]);
    }

    public final BlurViewLinearLayout X() {
        return (BlurViewLinearLayout) this.X.a(X0[1]);
    }

    public final LinearLayout Y() {
        return (LinearLayout) this.Y.a(X0[2]);
    }

    public final LinearLayout Z() {
        return (LinearLayout) this.Z.a(X0[3]);
    }

    public final OverScrollGridView a0() {
        return (OverScrollGridView) this.b0.a(X0[5]);
    }

    public final TextView b0() {
        return (TextView) this.y0.a(X0[28]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(6:5|6|7|(1:(3:10|11|12)(2:27|28))(3:29|30|(1:32)(1:33))|13|(6:15|(2:17|(4:19|20|21|22))|24|20|21|22)(2:25|26)))|35|6|7|(0)(0)|13|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:11:0x0025, B:13:0x0043, B:15:0x004f, B:17:0x006f, B:20:0x0080, B:25:0x009e, B:26:0x00a4, B:30:0x0035), top: B:7:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e A[Catch: Exception -> 0x00a5, TryCatch #0 {Exception -> 0x00a5, blocks: (B:11:0x0025, B:13:0x0043, B:15:0x004f, B:17:0x006f, B:20:0x0080, B:25:0x009e, B:26:0x00a4, B:30:0x0035), top: B:7:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c0(kz kzVar) {
        zn0 zn0Var;
        int i;
        final do0 do0Var;
        ActivityManager activityManager;
        final long j;
        if (kzVar instanceof zn0) {
            zn0Var = (zn0) kzVar;
            int i2 = zn0Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zn0Var.i = i2 - Integer.MIN_VALUE;
                Object obj = zn0Var.g;
                m00 m00Var = m00.c;
                i = zn0Var.i;
                if (i != 0) {
                    xk1.B1(obj);
                    k21 k21Var = this.K0;
                    zn0Var.f = this;
                    zn0Var.i = 1;
                    obj = k21Var.b(zn0Var);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                    do0Var = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    do0 do0Var2 = zn0Var.f;
                    xk1.B1(obj);
                    do0Var = do0Var2;
                }
                final i21 i21Var = (i21) obj;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager = do0Var.R0;
                if (activityManager != null) {
                    xk1.C1("activityManager");
                    throw null;
                }
                activityManager.getMemoryInfo(memoryInfo);
                long j2 = 1024;
                final long j3 = memoryInfo.totalMem / j2;
                final long j4 = i21Var.b + i21Var.c;
                final long j5 = memoryInfo.availMem / j2;
                if (((Boolean) do0Var.T0.a()).booleanValue()) {
                    f30 f30Var = f30.f142a;
                    if (!xk1.g(f30.u(), "basic")) {
                        j = j4;
                        final int i3 = i21Var.d - i21Var.e;
                        final Long i4 = ((sm1) do0Var.N0.a()).i();
                        fq fqVar = Scene.e;
                        nv1.M(new Runnable() { // from class: a.mn0
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i5;
                                String str;
                                String str2;
                                String str3;
                                RoundingMode roundingMode;
                                String str4;
                                i21 i21Var2;
                                String str5;
                                long j6 = j3;
                                long j7 = j;
                                long j8 = j5;
                                long j9 = j4;
                                ex0[] ex0VarArr = do0.X0;
                                do0 do0Var3 = do0.this;
                                xk1.A(do0Var3, "this$0");
                                i21 i21Var3 = i21Var;
                                xk1.A(i21Var3, "$kMemInfo");
                                try {
                                    ex0[] ex0VarArr2 = do0.X0;
                                    ((TextView) do0Var3.F0.a(ex0VarArr2[35])).setText((i21Var3.c / 1024) + "MB");
                                    long j10 = j6 - j7;
                                    long j11 = (long) 100;
                                    long j12 = (j10 * j11) / j6;
                                    TextView textView = (TextView) do0Var3.B0.a(ex0VarArr2[31]);
                                    BigDecimal bigDecimal = new BigDecimal(j6 / 1048576.0d);
                                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                    BigDecimal scale = bigDecimal.setScale(1, roundingMode2);
                                    xk1.z(scale, "bd.setScale(1, RoundingMode.HALF_UP)");
                                    String bigDecimal2 = scale.toString();
                                    xk1.z(bigDecimal2, "bd.toString()");
                                    textView.setText(j12 + "% (" + bigDecimal2 + "GB)");
                                    float f = (float) j6;
                                    ((RamBarView) do0Var3.C0.a(ex0VarArr2[32])).b(f, (float) j8, 0.0f, (float) j9);
                                    RamBarView ramBarView = (RamBarView) do0Var3.G0.a(ex0VarArr2[36]);
                                    float f2 = i21Var3.d;
                                    int i6 = i3;
                                    ramBarView.b(f2, r3 - i6, 5.0f, 0.0f);
                                    boolean booleanValue = ((Boolean) do0Var3.O0.a()).booleanValue();
                                    gu1 gu1Var = do0Var3.z0;
                                    if (booleanValue) {
                                        try {
                                            lx0 lx0Var = lx0.f363a;
                                            try {
                                                i5 = i6;
                                                List w2 = am1.w2(lx0.d(((sm1) do0Var3.N0.a()).f), new String[]{" "}, 0, 6);
                                                str = "GB)";
                                                long j13 = 1024;
                                                long parseLong = Long.parseLong((String) w2.get(0)) / j13;
                                                float f3 = parseLong + f;
                                                str2 = "% (";
                                                long parseLong2 = (Long.parseLong((String) w2.get(1)) / j13) / j13;
                                                long parseLong3 = Long.parseLong((String) w2.get(2)) / j13;
                                                long j14 = (j6 + parseLong) - j7;
                                                ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f3, f3 - j14, f);
                                                TextView b0 = do0Var3.b0();
                                                b0.setText(((j14 * j11) / j6) + "%");
                                                str3 = "bd.setScale(1, RoundingMode.HALF_UP)";
                                                roundingMode = roundingMode2;
                                                str4 = "bd.toString()";
                                                i21Var2 = i21Var3;
                                                xk1.a(b0, "(" + ((int) ((((f3 - ((float) parseLong3)) - ((float) j7)) * ((float) 100)) / f)) + "%)", new ao0(j6, parseLong, j7, parseLong3, do0Var3));
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } catch (Exception unused2) {
                                            return;
                                        }
                                    } else {
                                        str3 = "bd.setScale(1, RoundingMode.HALF_UP)";
                                        str4 = "bd.toString()";
                                        i5 = i6;
                                        i21Var2 = i21Var3;
                                        str = "GB)";
                                        str2 = "% (";
                                        roundingMode = roundingMode2;
                                        long j15 = i21Var2.d + j6;
                                        float f4 = j15;
                                        long j16 = (j15 - j7) - i21Var2.e;
                                        Long l = i4;
                                        if (l != null) {
                                            long longValue = j16 - l.longValue();
                                            ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f4, f4 - j16, f);
                                            TextView b02 = do0Var3.b0();
                                            b02.setText(((j16 * j11) / j6) + "%");
                                            xk1.a(b02, "(" + ((int) (((float) (longValue * j11)) / f)) + "%)", new bo0(j6, i21Var2, j7, l, do0Var3));
                                        } else {
                                            ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f4, f4 - j16, f);
                                            do0Var3.b0().setText(((int) ((j16 * j11) / f)) + "%");
                                            xk1.a(do0Var3.b0(), "( ≤ )", new co0(j6, i21Var2, j7, do0Var3));
                                        }
                                    }
                                    int i7 = (int) ((i5 * 100.0d) / i21Var2.d);
                                    TextView textView2 = (TextView) do0Var3.H0.a(ex0VarArr2[37]);
                                    int i8 = i21Var2.d;
                                    if (i8 >= 1048576) {
                                        BigDecimal scale2 = new BigDecimal(i8 / 1048576.0d).setScale(1, roundingMode);
                                        xk1.z(scale2, str3);
                                        String bigDecimal3 = scale2.toString();
                                        xk1.z(bigDecimal3, str4);
                                        str5 = i7 + str2 + bigDecimal3 + str;
                                    } else {
                                        str5 = i7 + str2 + (i8 / 1024) + "MB)";
                                    }
                                    textView2.setText(str5);
                                } catch (Exception unused3) {
                                }
                            }
                        });
                        return ur1.f627a;
                    }
                }
                j = j5;
                final int i32 = i21Var.d - i21Var.e;
                final Long i42 = ((sm1) do0Var.N0.a()).i();
                fq fqVar2 = Scene.e;
                nv1.M(new Runnable() { // from class: a.mn0
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i5;
                        String str;
                        String str2;
                        String str3;
                        RoundingMode roundingMode;
                        String str4;
                        i21 i21Var2;
                        String str5;
                        long j6 = j3;
                        long j7 = j;
                        long j8 = j5;
                        long j9 = j4;
                        ex0[] ex0VarArr = do0.X0;
                        do0 do0Var3 = do0.this;
                        xk1.A(do0Var3, "this$0");
                        i21 i21Var3 = i21Var;
                        xk1.A(i21Var3, "$kMemInfo");
                        try {
                            ex0[] ex0VarArr2 = do0.X0;
                            ((TextView) do0Var3.F0.a(ex0VarArr2[35])).setText((i21Var3.c / 1024) + "MB");
                            long j10 = j6 - j7;
                            long j11 = (long) 100;
                            long j12 = (j10 * j11) / j6;
                            TextView textView = (TextView) do0Var3.B0.a(ex0VarArr2[31]);
                            BigDecimal bigDecimal = new BigDecimal(j6 / 1048576.0d);
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            BigDecimal scale = bigDecimal.setScale(1, roundingMode2);
                            xk1.z(scale, "bd.setScale(1, RoundingMode.HALF_UP)");
                            String bigDecimal2 = scale.toString();
                            xk1.z(bigDecimal2, "bd.toString()");
                            textView.setText(j12 + "% (" + bigDecimal2 + "GB)");
                            float f = (float) j6;
                            ((RamBarView) do0Var3.C0.a(ex0VarArr2[32])).b(f, (float) j8, 0.0f, (float) j9);
                            RamBarView ramBarView = (RamBarView) do0Var3.G0.a(ex0VarArr2[36]);
                            float f2 = i21Var3.d;
                            int i6 = i32;
                            ramBarView.b(f2, r3 - i6, 5.0f, 0.0f);
                            boolean booleanValue = ((Boolean) do0Var3.O0.a()).booleanValue();
                            gu1 gu1Var = do0Var3.z0;
                            if (booleanValue) {
                                try {
                                    lx0 lx0Var = lx0.f363a;
                                    try {
                                        i5 = i6;
                                        List w2 = am1.w2(lx0.d(((sm1) do0Var3.N0.a()).f), new String[]{" "}, 0, 6);
                                        str = "GB)";
                                        long j13 = 1024;
                                        long parseLong = Long.parseLong((String) w2.get(0)) / j13;
                                        float f3 = parseLong + f;
                                        str2 = "% (";
                                        long parseLong2 = (Long.parseLong((String) w2.get(1)) / j13) / j13;
                                        long parseLong3 = Long.parseLong((String) w2.get(2)) / j13;
                                        long j14 = (j6 + parseLong) - j7;
                                        ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f3, f3 - j14, f);
                                        TextView b0 = do0Var3.b0();
                                        b0.setText(((j14 * j11) / j6) + "%");
                                        str3 = "bd.setScale(1, RoundingMode.HALF_UP)";
                                        roundingMode = roundingMode2;
                                        str4 = "bd.toString()";
                                        i21Var2 = i21Var3;
                                        xk1.a(b0, "(" + ((int) ((((f3 - ((float) parseLong3)) - ((float) j7)) * ((float) 100)) / f)) + "%)", new ao0(j6, parseLong, j7, parseLong3, do0Var3));
                                    } catch (Exception unused) {
                                        return;
                                    }
                                } catch (Exception unused2) {
                                    return;
                                }
                            } else {
                                str3 = "bd.setScale(1, RoundingMode.HALF_UP)";
                                str4 = "bd.toString()";
                                i5 = i6;
                                i21Var2 = i21Var3;
                                str = "GB)";
                                str2 = "% (";
                                roundingMode = roundingMode2;
                                long j15 = i21Var2.d + j6;
                                float f4 = j15;
                                long j16 = (j15 - j7) - i21Var2.e;
                                Long l = i42;
                                if (l != null) {
                                    long longValue = j16 - l.longValue();
                                    ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f4, f4 - j16, f);
                                    TextView b02 = do0Var3.b0();
                                    b02.setText(((j16 * j11) / j6) + "%");
                                    xk1.a(b02, "(" + ((int) (((float) (longValue * j11)) / f)) + "%)", new bo0(j6, i21Var2, j7, l, do0Var3));
                                } else {
                                    ((MemoryChartView) gu1Var.a(ex0VarArr2[29])).a(f4, f4 - j16, f);
                                    do0Var3.b0().setText(((int) ((j16 * j11) / f)) + "%");
                                    xk1.a(do0Var3.b0(), "( ≤ )", new co0(j6, i21Var2, j7, do0Var3));
                                }
                            }
                            int i7 = (int) ((i5 * 100.0d) / i21Var2.d);
                            TextView textView2 = (TextView) do0Var3.H0.a(ex0VarArr2[37]);
                            int i8 = i21Var2.d;
                            if (i8 >= 1048576) {
                                BigDecimal scale2 = new BigDecimal(i8 / 1048576.0d).setScale(1, roundingMode);
                                xk1.z(scale2, str3);
                                String bigDecimal3 = scale2.toString();
                                xk1.z(bigDecimal3, str4);
                                str5 = i7 + str2 + bigDecimal3 + str;
                            } else {
                                str5 = i7 + str2 + (i8 / 1024) + "MB)";
                            }
                            textView2.setText(str5);
                        } catch (Exception unused3) {
                        }
                    }
                });
                return ur1.f627a;
            }
        }
        zn0Var = new zn0(this, kzVar);
        Object obj2 = zn0Var.g;
        m00 m00Var2 = m00.c;
        i = zn0Var.i;
        if (i != 0) {
        }
        final i21 i21Var2 = (i21) obj2;
        ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
        activityManager = do0Var.R0;
        if (activityManager != null) {
        }
    }

    @Override // a.tm0, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        this.F = true;
        U(configuration);
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
    }

    @Override // a.tm0
    public final void y() {
        Timer timer = this.J0;
        if (timer != null) {
            this.U0 = 0;
            timer.cancel();
            this.J0 = null;
        }
        this.F = true;
    }

    @Override // a.tm0
    public final void z() {
        this.F = true;
        if (this.C) {
            return;
        }
        L().setTitle(m(R.string.app_name));
        Timer timer = this.J0;
        if (timer != null) {
            this.U0 = 0;
            timer.cancel();
            this.J0 = null;
        }
        this.U0 = 0;
        Timer timer2 = new Timer("HomeMonitor");
        timer2.schedule(new ms(6, this), 0L, 1500L);
        this.J0 = timer2;
    }
}
