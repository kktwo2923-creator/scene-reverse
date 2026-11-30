package com.omarea.vtools.activities;

import a.am1;
import a.ch;
import a.eh;
import a.ex0;
import a.f30;
import a.fd1;
import a.fq;
import a.gu1;
import a.lx0;
import a.ms;
import a.mz;
import a.nv1;
import a.p5;
import a.p80;
import a.pb1;
import a.sm1;
import a.sq;
import a.ta1;
import a.u80;
import a.va1;
import a.w80;
import a.xk1;
import a.zg;
import a.zj;
import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPerfOptions;
import com.omarea.vtools.activities.ActivitySwap;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ActivitySwap extends p5 {
    public static final /* synthetic */ ex0[] X;
    public final gu1 A;
    public final gu1 B;
    public final gu1 C;
    public final gu1 D;
    public final gu1 E;
    public final gu1 F;
    public final gu1 G;
    public final gu1 H;
    public final gu1 I;
    public final gu1 J;
    public final gu1 K;
    public final gu1 L;
    public final gu1 M;
    public ta1 N;
    public SharedPreferences O;
    public int P;
    public final sm1 Q;
    public final mz R;
    public final String S;
    public Timer T;
    public LinkedHashMap U;
    public final ch V;
    public final ch W;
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
    public final gu1 u;
    public final gu1 v;
    public final gu1 w;
    public final gu1 x;
    public final gu1 y;
    public final gu1 z;

    static {
        va1 va1Var = new va1(ActivitySwap.class, "layout_app_bar", "getLayout_app_bar()Landroid/view/View;");
        fd1.f150a.getClass();
        X = new ex0[]{va1Var, new va1(ActivitySwap.class, "swap_module_installed", "getSwap_module_installed()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_module_uninstalled", "getSwap_module_uninstalled()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_module_downloadable", "getSwap_module_downloadable()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_module_bench", "getSwap_module_bench()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_lmk_enhanced", "getSwap_lmk_enhanced()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivitySwap.class, "swap_lmk_enhanced_desc", "getSwap_lmk_enhanced_desc()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_usage", "getSwap_usage()Lcom/omarea/ui/ZRamStateView;"), new va1(ActivitySwap.class, "swap_usage_ratio", "getSwap_usage_ratio()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swap_state", "getSwap_state()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_swap_size_display", "getTxt_swap_size_display()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_swap_auto_start", "getTxt_swap_auto_start()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "btn_swap_create", "getBtn_swap_create()Landroid/widget/Button;"), new va1(ActivitySwap.class, "btn_swap_close", "getBtn_swap_close()Landroid/widget/Button;"), new va1(ActivitySwap.class, "swap_config_zram", "getSwap_config_zram()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivitySwap.class, "zram_usage", "getZram_usage()Lcom/omarea/ui/ZRamStateView;"), new va1(ActivitySwap.class, "zram_usage_ratio", "getZram_usage_ratio()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "zram_state", "getZram_state()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_zram_size_display", "getTxt_zram_size_display()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "zram_compact_algorithm", "getZram_compact_algorithm()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_zram_auto_start", "getTxt_zram_auto_start()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "btn_zram_resize", "getBtn_zram_resize()Landroid/widget/Button;"), new va1(ActivitySwap.class, "swap_swappiness_display", "getSwap_swappiness_display()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "extra_free_view", "getExtra_free_view()Landroid/widget/LinearLayout;"), new va1(ActivitySwap.class, "extra_free_kbytes_display", "getExtra_free_kbytes_display()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "watermark_scale_factor_display", "getWatermark_scale_factor_display()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "swappiness_adj", "getSwappiness_adj()Landroid/widget/Button;"), new va1(ActivitySwap.class, "swap_io_info", "getSwap_io_info()Landroid/view/View;"), new va1(ActivitySwap.class, "swap_auto_lmk_wrap", "getSwap_auto_lmk_wrap()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivitySwap.class, "swap_auto_lmk", "getSwap_auto_lmk()Landroid/widget/Switch;"), new va1(ActivitySwap.class, "swap_lmk_current", "getSwap_lmk_current()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "list_swaps", "getList_swaps()Landroid/widget/ListView;"), new va1(ActivitySwap.class, "zram_stat", "getZram_stat()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivitySwap.class, "zram_stat_title", "getZram_stat_title()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "zram0_stat", "getZram0_stat()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "zram_stat_desc", "getZram_stat_desc()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_swap_io", "getTxt_swap_io()Landroid/widget/TextView;"), new va1(ActivitySwap.class, "txt_mem", "getTxt_mem()Landroid/widget/TextView;")};
    }

    public ActivitySwap() {
        xk1.o(this, R.id.layout_app_bar);
        this.d = xk1.o(this, R.id.swap_module_installed);
        this.e = xk1.o(this, R.id.swap_module_uninstalled);
        this.f = xk1.o(this, R.id.swap_module_downloadable);
        this.g = xk1.o(this, R.id.swap_module_bench);
        this.h = xk1.o(this, R.id.swap_lmk_enhanced);
        xk1.o(this, R.id.swap_lmk_enhanced_desc);
        this.i = xk1.o(this, R.id.swap_usage);
        this.j = xk1.o(this, R.id.swap_usage_ratio);
        this.k = xk1.o(this, R.id.swap_state);
        this.l = xk1.o(this, R.id.txt_swap_size_display);
        this.m = xk1.o(this, R.id.txt_swap_auto_start);
        this.n = xk1.o(this, R.id.btn_swap_create);
        this.o = xk1.o(this, R.id.btn_swap_close);
        this.p = xk1.o(this, R.id.swap_config_zram);
        this.q = xk1.o(this, R.id.zram_usage);
        this.r = xk1.o(this, R.id.zram_usage_ratio);
        this.s = xk1.o(this, R.id.zram_state);
        this.t = xk1.o(this, R.id.txt_zram_size_display);
        this.u = xk1.o(this, R.id.zram_compact_algorithm);
        this.v = xk1.o(this, R.id.txt_zram_auto_start);
        this.w = xk1.o(this, R.id.btn_zram_resize);
        this.x = xk1.o(this, R.id.swap_swappiness_display);
        this.y = xk1.o(this, R.id.extra_free_view);
        this.z = xk1.o(this, R.id.extra_free_kbytes_display);
        this.A = xk1.o(this, R.id.watermark_scale_factor_display);
        this.B = xk1.o(this, R.id.swappiness_adj);
        this.C = xk1.o(this, R.id.swap_io_info);
        this.D = xk1.o(this, R.id.swap_auto_lmk_wrap);
        this.E = xk1.o(this, R.id.swap_auto_lmk);
        this.F = xk1.o(this, R.id.swap_lmk_current);
        this.G = xk1.o(this, R.id.list_swaps);
        this.H = xk1.o(this, R.id.zram_stat);
        this.I = xk1.o(this, R.id.zram_stat_title);
        this.J = xk1.o(this, R.id.zram0_stat);
        this.K = xk1.o(this, R.id.zram_stat_desc);
        this.L = xk1.o(this, R.id.txt_swap_io);
        this.M = xk1.o(this, R.id.txt_mem);
        this.P = 2048;
        fq fqVar = Scene.e;
        this.Q = new sm1(nv1.u());
        this.R = new mz();
        this.S = "addin/alive_benchmark.sh";
        this.V = new ch(this, 0);
        this.W = new ch(this, 1);
    }

    public static final TextView p(ActivitySwap activitySwap) {
        return (TextView) activitySwap.k.a(X[9]);
    }

    public static final String q(ActivitySwap activitySwap) {
        String string;
        lx0 lx0Var = lx0.f363a;
        String d = lx0.d("/proc/vmstat");
        StringBuilder sb = new StringBuilder();
        try {
            for (String str : am1.w2(d, new String[]{"\n"}, 0, 6)) {
                if (am1.z2(str, "pswpin")) {
                    string = activitySwap.getString(R.string.swap_read);
                    xk1.z(string, "getString(R.string.swap_read)");
                } else if (am1.z2(str, "pswpout")) {
                    string = activitySwap.getString(R.string.swap_write);
                    xk1.z(string, "getString(R.string.swap_write)");
                }
                String str2 = (String) am1.w2(str, new String[]{" "}, 0, 6).get(1);
                sb.append(string);
                long parseLong = (Long.parseLong(str2) * 4) / 1024;
                if (parseLong > 10240) {
                    String format = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(parseLong / 1024.0f)}, 1));
                    xk1.z(format, "format(format, *args)");
                    sb.append(format);
                    sb.append("GB\n");
                } else {
                    sb.append(parseLong);
                    sb.append("MB\n");
                }
            }
        } catch (Exception unused) {
        }
        String sb2 = sb.toString();
        xk1.z(sb2, "text.toString()");
        return am1.D2(sb2).toString();
    }

    public static String v(String str) {
        try {
            long j = 1024;
            return ((Long.parseLong(str) / j) / j) + "MB";
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        String obj;
        int parseInt;
        String string;
        String property;
        super.onCreate(bundle);
        setContentView(R.layout.activity_swap);
        setBackArrow();
        SharedPreferences sharedPreferences = getSharedPreferences("swap", 0);
        xk1.z(sharedPreferences, "getSharedPreferences(Spf…PF, Context.MODE_PRIVATE)");
        this.O = sharedPreferences;
        Object systemService = getSystemService("activity");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ((ActivityManager) systemService).getMemoryInfo(new ActivityManager.MemoryInfo());
        this.P = (int) ((r1.totalMem / 1024) / 1024.0f);
        this.N = new ta1(this, null);
        String str = Build.MANUFACTURER;
        xk1.z(str, "MANUFACTURER");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        boolean Z1 = sq.Z1(new String[]{"vivo", "iqoo"}, lowerCase);
        gu1 gu1Var = this.e;
        gu1 gu1Var2 = this.d;
        final int i = 1;
        final int i2 = 2;
        ex0[] ex0VarArr = X;
        if (Z1 || !xk1.L0()) {
            ((TextView) gu1Var2.a(ex0VarArr[1])).setVisibility(8);
            ((TextView) gu1Var.a(ex0VarArr[2])).setVisibility(0);
            t().setVisibility(8);
        } else {
            this.R.getClass();
            if (mz.x()) {
                ((TextView) gu1Var2.a(ex0VarArr[1])).setVisibility(0);
                ((TextView) gu1Var.a(ex0VarArr[2])).setVisibility(8);
            } else {
                ((TextView) gu1Var2.a(ex0VarArr[1])).setVisibility(8);
                ((TextView) gu1Var.a(ex0VarArr[2])).setVisibility(0);
            }
            try {
                property = System.getProperty("vtools.swap.module");
            } catch (Exception unused) {
            }
            if (property != null && property.length() != 0) {
                obj = am1.E2(property).toString();
                if (xk1.g(obj, "error")) {
                    if (!xk1.g(obj, "")) {
                        try {
                            parseInt = Integer.parseInt(obj);
                        } catch (Exception unused2) {
                        }
                    }
                    parseInt = 0;
                } else {
                    parseInt = Integer.MAX_VALUE;
                }
                string = getString(R.string.config_swap_module_version);
                xk1.z(string, "getString(R.string.config_swap_module_version)");
                if (parseInt >= Integer.parseInt(string)) {
                    t().setVisibility(0);
                    t().setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
                        public final /* synthetic */ ActivitySwap d;

                        {
                            this.d = this;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
                        
                            if (a.xk1.g(r2, "none") == false) goto L161;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
                        
                            r2 = true;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
                        
                            if (r2.compareTo("0") > 0) goto L161;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
                        /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
                        @Override // android.view.View.OnClickListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void onClick(View view) {
                            String obj2;
                            boolean p;
                            String str2;
                            String obj3;
                            String str3;
                            boolean z;
                            String property2;
                            int i3;
                            int i4;
                            int parseInt2;
                            SharedPreferences sharedPreferences2;
                            String str4;
                            long j;
                            TypefaceSpan typefaceSpan;
                            ActivitySwap activitySwap;
                            Long l;
                            List list;
                            int i5;
                            int i6;
                            int i7 = r2;
                            String str5 = "";
                            String str6 = "MB";
                            String str7 = "zram";
                            int i8 = 1;
                            final ActivitySwap activitySwap2 = this.d;
                            switch (i7) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    ex0[] ex0VarArr2 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                                    int i9 = w80.f674a;
                                    xk1.z(inflate, "view");
                                    u80 m = nv1.m(activitySwap2, inflate, true);
                                    inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                                    inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                                    return;
                                case 1:
                                    ex0[] ex0VarArr3 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    String str8 = sg0.f545a;
                                    String str9 = activitySwap2.S;
                                    String j2 = sg0.j(activitySwap2, str9, str9);
                                    if (j2 == null) {
                                        j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                                    }
                                    String concat = "sh ".concat(j2);
                                    RunnableNode runnableNode = new RunnableNode("");
                                    runnableNode.setTitle("KeepAlive Benchmark");
                                    runnableNode.setDesc(concat);
                                    mz mzVar = l90.A0;
                                    nt ntVar = new nt(17);
                                    nt ntVar2 = new nt(18);
                                    mzVar.getClass();
                                    l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                                    h.V(false);
                                    h.W(activitySwap2.getSupportFragmentManager(), "");
                                    return;
                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                    ex0[] ex0VarArr4 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "$context");
                                    fc0 fc0Var = ActivityPerfOptions.f;
                                    sx0 sx0Var = new sx0(activitySwap2);
                                    try {
                                        property2 = System.getProperty("ro.mi.os.version.code");
                                    } catch (Exception unused3) {
                                    }
                                    if (property2 != null && property2.length() != 0) {
                                        obj2 = am1.E2(property2).toString();
                                        if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                            lx0 lx0Var = lx0.f363a;
                                            String d = lx0.d("/sys/block/zram0/backing_dev");
                                            if (d.length() > 0) {
                                                break;
                                            }
                                            p = false;
                                        } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                            p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                                        } else {
                                            lx0 lx0Var2 = lx0.f363a;
                                            y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                            if (a2 != null && (str3 = (String) a2.d) != null) {
                                                str5 = str3;
                                            }
                                            String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                            String str11 = (str10 == null || (str2 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str2).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                            if (str11 != null) {
                                                break;
                                            }
                                            p = false;
                                        }
                                        int i10 = Build.VERSION.SDK_INT;
                                        if (i10 >= 28) {
                                            lx0 lx0Var3 = lx0.f363a;
                                            if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                                z = true;
                                                int i11 = 1;
                                                ww0 ww0Var = new ww0(new ox0(p, sx0Var, i11), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i11));
                                                String string2 = activitySwap2.getString(R.string.lmk_enhanced);
                                                xk1.z(string2, "context.getString(R.string.lmk_enhanced)");
                                                fc0Var.getClass();
                                                fc0.s(activitySwap2, ww0Var, "features/lmk_enhanced.conf", string2);
                                                return;
                                            }
                                        }
                                        z = false;
                                        int i112 = 1;
                                        ww0 ww0Var2 = new ww0(new ox0(p, sx0Var, i112), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112));
                                        String string22 = activitySwap2.getString(R.string.lmk_enhanced);
                                        xk1.z(string22, "context.getString(R.string.lmk_enhanced)");
                                        fc0Var.getClass();
                                        fc0.s(activitySwap2, ww0Var2, "features/lmk_enhanced.conf", string22);
                                        return;
                                    }
                                    f30 f30Var = f30.f142a;
                                    String M = f30.M("get-prop", "ro.mi.os.version.code", null);
                                    obj2 = xk1.g(M, "error") ? "" : am1.E2(M).toString();
                                    if (xk1.g(obj2, "2")) {
                                    }
                                    if (mz.p("/dev/memcg/memory.force_swapout")) {
                                    }
                                    break;
                                case 3:
                                    ex0[] ex0VarArr5 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    activitySwap2.Q.getClass();
                                    int g = sm1.g();
                                    if (g > 500) {
                                        lx0 lx0Var4 = lx0.f363a;
                                        if (!lx0.h()) {
                                            int i12 = w80.f674a;
                                            String string3 = activitySwap2.getString(R.string.swap_reboot);
                                            xk1.z(string3, "getString(R.string.swap_reboot)");
                                            String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                            xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                            nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                            return;
                                        }
                                    }
                                    View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                                    SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                                    int i13 = w80.f674a;
                                    u80 m2 = nv1.m(activitySwap2, inflate2, true);
                                    inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                                    inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                                    return;
                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                    ex0[] ex0VarArr6 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                                    final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                                    TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                                    int i14 = w80.f674a;
                                    final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                                    xk1.z(seekBar, "swapSize");
                                    xk1.z(textView, "swapSizeText");
                                    ea1 ea1Var = new ea1(128, 1);
                                    seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                                    textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                                    sm1 sm1Var = activitySwap2.Q;
                                    if (sm1Var.e()) {
                                        i3 = sm1Var.f();
                                    } else {
                                        SharedPreferences sharedPreferences3 = activitySwap2.O;
                                        if (sharedPreferences3 == null) {
                                            xk1.C1("swapConfig");
                                            throw null;
                                        }
                                        i3 = sharedPreferences3.getInt("swap_size", 0);
                                    }
                                    seekBar.setProgress(i3 / 128);
                                    textView.setText((seekBar.getProgress() * 128) + "MB");
                                    inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                                    inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view2) {
                                            ex0[] ex0VarArr7 = ActivitySwap.X;
                                            u80 u80Var = u80.this;
                                            xk1.A(u80Var, "$dialog");
                                            ActivitySwap activitySwap3 = activitySwap2;
                                            xk1.A(activitySwap3, "this$0");
                                            u80Var.a();
                                            int progress = seekBar.getProgress() * 128;
                                            if (progress < 1) {
                                                fq fqVar = Scene.e;
                                                String string5 = activitySwap3.getString(R.string.swap_size_require);
                                                xk1.z(string5, "getString(R.string.swap_size_require)");
                                                nv1.Y(string5, 0);
                                                return;
                                            }
                                            if (progress != activitySwap3.Q.f()) {
                                                new Thread(new le1(progress, 6, activitySwap3)).start();
                                                return;
                                            }
                                            SharedPreferences sharedPreferences4 = activitySwap3.O;
                                            if (sharedPreferences4 == null) {
                                                xk1.C1("swapConfig");
                                                throw null;
                                            }
                                            sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                            activitySwap3.u();
                                        }
                                    });
                                    return;
                                case 5:
                                    ex0[] ex0VarArr7 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                                    SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                                    SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                                    TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                                    TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                                    SharedPreferences sharedPreferences4 = activitySwap2.O;
                                    if (sharedPreferences4 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                                    activitySwap2.Q.getClass();
                                    lx0 lx0Var5 = lx0.f363a;
                                    List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                                    ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                                    Iterator it = w2.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                                    }
                                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                                    ed1 ed1Var = new ed1();
                                    SharedPreferences sharedPreferences5 = activitySwap2.O;
                                    if (sharedPreferences5 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                                    ed1Var.c = string5;
                                    xk1.x(string5);
                                    if (!sq.Z1(strArr, string5)) {
                                        ed1Var.c = sm1.a();
                                        SharedPreferences sharedPreferences6 = activitySwap2.O;
                                        if (sharedPreferences6 == null) {
                                            xk1.C1("swapConfig");
                                            throw null;
                                        }
                                        sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                                    }
                                    textView2.setText((CharSequence) ed1Var.c);
                                    textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                                    xk1.z(seekBar2, "zramSizeBar");
                                    xk1.z(textView3, "zramSizeText");
                                    p4 p4Var = p4.p;
                                    seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                                    textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                                    int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                                    seekBar2.setMax(ceil / 128);
                                    SharedPreferences sharedPreferences7 = activitySwap2.O;
                                    if (sharedPreferences7 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    int i15 = sharedPreferences7.getInt("zram_size", 0);
                                    if (i15 <= ceil) {
                                        ceil = i15;
                                    }
                                    seekBar2.setProgress(ceil / 128);
                                    int i16 = w80.f674a;
                                    u80 m4 = nv1.m(activitySwap2, inflate4, true);
                                    inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                                    inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                                    return;
                                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                    ex0[] ex0VarArr8 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                                    SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                                    TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                                    SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                                    TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                                    SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                                    TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                                    View findViewById = inflate5.findViewById(R.id.extra_free_view);
                                    if (findViewById != null) {
                                        findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                                    }
                                    lx0 lx0Var6 = lx0.f363a;
                                    seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                                    SharedPreferences sharedPreferences8 = activitySwap2.O;
                                    if (sharedPreferences8 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                                    textView4.setText(String.valueOf(seekBar3.getProgress()));
                                    try {
                                        parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                                        sharedPreferences2 = activitySwap2.O;
                                    } catch (Exception unused4) {
                                        SharedPreferences sharedPreferences9 = activitySwap2.O;
                                        if (sharedPreferences9 == null) {
                                            xk1.C1("swapConfig");
                                            throw null;
                                        }
                                        i4 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                                    }
                                    if (sharedPreferences2 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    i4 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                                    seekBar4.setProgress(i4);
                                    textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                                    SharedPreferences sharedPreferences10 = activitySwap2.O;
                                    if (sharedPreferences10 == null) {
                                        xk1.C1("swapConfig");
                                        throw null;
                                    }
                                    seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                                    int progress = seekBar5.getProgress();
                                    textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                                    seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                                    mz.e(seekBar3, textView4, p4.m);
                                    mz.e(seekBar4, textView5, p4.n);
                                    mz.e(seekBar5, textView6, p4.o);
                                    int i17 = w80.f674a;
                                    u80 m5 = nv1.m(activitySwap2, inflate5, true);
                                    inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                                    inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                                    return;
                                default:
                                    ex0[] ex0VarArr9 = ActivitySwap.X;
                                    xk1.A(activitySwap2, "this$0");
                                    sm1 sm1Var2 = activitySwap2.Q;
                                    sm1Var2.getClass();
                                    lx0 lx0Var7 = lx0.f363a;
                                    long j3 = 0;
                                    try {
                                        j = 0;
                                        for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                            try {
                                                if (am1.z2(str12, "pswpin")) {
                                                    j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                                } else if (am1.z2(str12, "pswpout")) {
                                                    j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                                    str6 = str6;
                                                    i8 = 1;
                                                }
                                            } catch (Exception unused5) {
                                            }
                                        }
                                        str4 = str6;
                                    } catch (Exception unused6) {
                                        str4 = "MB";
                                        j = 0;
                                    }
                                    Long valueOf = Long.valueOf(j3);
                                    Long valueOf2 = Long.valueOf(j);
                                    long j4 = 1024;
                                    StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                                    String[] strArr2 = (String[]) sm1Var2.k.a();
                                    int length = strArr2.length;
                                    int i18 = 0;
                                    int i19 = 0;
                                    int i20 = 0;
                                    while (i18 < length) {
                                        String str13 = strArr2[i18];
                                        xk1.A(str13, str7);
                                        lx0 lx0Var8 = lx0.f363a;
                                        String[] strArr3 = strArr2;
                                        int i21 = length;
                                        String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                                        Pattern compile = Pattern.compile(" +");
                                        String str14 = str7;
                                        xk1.z(compile, "compile(pattern)");
                                        xk1.A(d2, "input");
                                        am1.u2(0);
                                        Matcher matcher = compile.matcher(d2);
                                        if (matcher.find()) {
                                            activitySwap = activitySwap2;
                                            ArrayList arrayList2 = new ArrayList(10);
                                            l = valueOf2;
                                            int i22 = 0;
                                            do {
                                                arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                                i22 = matcher.end();
                                            } while (matcher.find());
                                            arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                            list = arrayList2;
                                        } else {
                                            list = xk1.D0(d2.toString());
                                            l = valueOf2;
                                            activitySwap = activitySwap2;
                                        }
                                        if (list.size() > 1) {
                                            i6 = Integer.parseInt((String) list.get(2)) / 2;
                                            i5 = Integer.parseInt((String) list.get(6)) / 2;
                                        } else {
                                            i5 = 0;
                                            i6 = 0;
                                        }
                                        Integer valueOf3 = Integer.valueOf(i6);
                                        Integer valueOf4 = Integer.valueOf(i5);
                                        i19 += valueOf3.intValue();
                                        i20 += valueOf4.intValue();
                                        sb.append("\n");
                                        String substring = str13.substring(1);
                                        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                        sb.append(substring);
                                        sb.append("   R:");
                                        sb.append(valueOf3.intValue() / 1024);
                                        sb.append("MB    W:");
                                        sb.append(valueOf4.intValue() / 1024);
                                        sb.append("MB\n");
                                        i18++;
                                        strArr2 = strArr3;
                                        length = i21;
                                        valueOf2 = l;
                                        str7 = str14;
                                        activitySwap2 = activitySwap;
                                    }
                                    ActivitySwap activitySwap3 = activitySwap2;
                                    sb.append("\n???     R:");
                                    sb.append((valueOf.longValue() - i19) / j4);
                                    sb.append("MB    W:");
                                    sb.append((valueOf2.longValue() - i20) / j4);
                                    sb.append(str4);
                                    int i23 = w80.f674a;
                                    String string6 = activitySwap3.getString(R.string.swap_io);
                                    xk1.z(string6, "getString(R.string.swap_io)");
                                    String sb2 = sb.toString();
                                    xk1.z(sb2, "sb.toString()");
                                    SpannableString spannableString = new SpannableString(sb2);
                                    if (Build.VERSION.SDK_INT >= 28) {
                                        File file = new File("/system/fonts/DroidSansMono.ttf");
                                        typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan = new TypefaceSpan("monospace");
                                    }
                                    spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                                    nv1.G(activitySwap3, string6, spannableString, null);
                                    return;
                            }
                        }
                    });
                } else {
                    t().setVisibility(8);
                }
            }
            f30 f30Var = f30.f142a;
            String M = f30.M("get-prop", "vtools.swap.module", null);
            obj = xk1.g(M, "error") ? "" : am1.E2(M).toString();
            if (xk1.g(obj, "error")) {
            }
            string = getString(R.string.config_swap_module_version);
            xk1.z(string, "getString(R.string.config_swap_module_version)");
            if (parseInt >= Integer.parseInt(string)) {
            }
        }
        final int i3 = 4;
        if (!mz.p("/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh")) {
            String str2 = this.S;
            xk1.A(str2, "fileName");
            try {
                getAssets().open(str2).close();
            } catch (Exception unused3) {
            }
        }
        ex0 ex0Var = ex0VarArr[4];
        gu1 gu1Var3 = this.g;
        ((TextView) gu1Var3.a(ex0Var)).setVisibility(0);
        ((TextView) gu1Var3.a(ex0VarArr[4])).setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i4;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i5;
                int i6;
                int i7 = i;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var2 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i112 = 1;
                                    ww0 ww0Var2 = new ww0(new ox0(p, sx0Var, i112), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112));
                                    String string22 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string22, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var2, "features/lmk_enhanced.conf", string22);
                                    return;
                                }
                            }
                            z = false;
                            int i1122 = 1;
                            ww0 ww0Var22 = new ww0(new ox0(p, sx0Var, i1122), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i1122));
                            String string222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var22, "features/lmk_enhanced.conf", string222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var = activitySwap2.Q;
                        if (sm1Var.e()) {
                            i32 = sm1Var.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i4 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i4 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i4);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var2 = activitySwap2.Q;
                        sm1Var2.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var2.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i6 = Integer.parseInt((String) list.get(2)) / 2;
                                i5 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i5 = 0;
                                i6 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i6);
                            Integer valueOf4 = Integer.valueOf(i5);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        final int i4 = 5;
        BlurViewLinearLayout blurViewLinearLayout = (BlurViewLinearLayout) this.h.a(ex0VarArr[5]);
        blurViewLinearLayout.setVisibility(Build.VERSION.SDK_INT < 29 ? 8 : 0);
        blurViewLinearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i5;
                int i6;
                int i7 = i2;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var2 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i1122 = 1;
                                    ww0 ww0Var22 = new ww0(new ox0(p, sx0Var, i1122), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i1122));
                                    String string222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var22, "features/lmk_enhanced.conf", string222);
                                    return;
                                }
                            }
                            z = false;
                            int i11222 = 1;
                            ww0 ww0Var222 = new ww0(new ox0(p, sx0Var, i11222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i11222));
                            String string2222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string2222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var222, "features/lmk_enhanced.conf", string2222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var = activitySwap2.Q;
                        if (sm1Var.e()) {
                            i32 = sm1Var.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var2 = activitySwap2.Q;
                        sm1Var2.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var2.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i6 = Integer.parseInt((String) list.get(2)) / 2;
                                i5 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i5 = 0;
                                i6 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i6);
                            Integer valueOf4 = Integer.valueOf(i5);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        final int i5 = 3;
        r().setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i52;
                int i6;
                int i7 = i5;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var2 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i11222 = 1;
                                    ww0 ww0Var222 = new ww0(new ox0(p, sx0Var, i11222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i11222));
                                    String string2222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string2222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var222, "features/lmk_enhanced.conf", string2222);
                                    return;
                                }
                            }
                            z = false;
                            int i112222 = 1;
                            ww0 ww0Var2222 = new ww0(new ox0(p, sx0Var, i112222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112222));
                            String string22222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string22222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var2222, "features/lmk_enhanced.conf", string22222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var = activitySwap2.Q;
                        if (sm1Var.e()) {
                            i32 = sm1Var.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var2 = activitySwap2.Q;
                        sm1Var2.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var2.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i6 = Integer.parseInt((String) list.get(2)) / 2;
                                i52 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i52 = 0;
                                i6 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i6);
                            Integer valueOf4 = Integer.valueOf(i52);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        ((Switch) this.E.a(ex0VarArr[29])).setOnClickListener(new zj(this, 25, this));
        sm1 sm1Var = this.Q;
        sm1Var.getClass();
        if (!mz.J("/dev/block/zram0")) {
            lx0 lx0Var = lx0.f363a;
            lx0.d("/sys/class/zram-control/hot_add");
            if (!mz.J("/dev/block/zram0")) {
                ((BlurViewLinearLayout) this.p.a(ex0VarArr[14])).setVisibility(8);
                if (!sm1Var.b()) {
                    ((BlurViewLinearLayout) this.H.a(ex0VarArr[32])).setVisibility(8);
                }
            }
        }
        s().setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i52;
                int i6;
                int i7 = i3;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var2 = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var22 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i112222 = 1;
                                    ww0 ww0Var2222 = new ww0(new ox0(p, sx0Var, i112222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112222));
                                    String string22222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string22222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var2222, "features/lmk_enhanced.conf", string22222);
                                    return;
                                }
                            }
                            z = false;
                            int i1122222 = 1;
                            ww0 ww0Var22222 = new ww0(new ox0(p, sx0Var, i1122222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i1122222));
                            String string222222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string222222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var22222, "features/lmk_enhanced.conf", string222222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var2 = activitySwap2.Q;
                        if (sm1Var2.e()) {
                            i32 = sm1Var2.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var22 = activitySwap2.Q;
                        sm1Var22.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var22.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i6 = Integer.parseInt((String) list.get(2)) / 2;
                                i52 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i52 = 0;
                                i6 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i6);
                            Integer valueOf4 = Integer.valueOf(i52);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        ((Button) this.w.a(ex0VarArr[21])).setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i52;
                int i6;
                int i7 = i4;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var2 = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var22 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i1122222 = 1;
                                    ww0 ww0Var22222 = new ww0(new ox0(p, sx0Var, i1122222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i1122222));
                                    String string222222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string222222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var22222, "features/lmk_enhanced.conf", string222222);
                                    return;
                                }
                            }
                            z = false;
                            int i11222222 = 1;
                            ww0 ww0Var222222 = new ww0(new ox0(p, sx0Var, i11222222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i11222222));
                            String string2222222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string2222222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var222222, "features/lmk_enhanced.conf", string2222222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var2 = activitySwap2.Q;
                        if (sm1Var2.e()) {
                            i32 = sm1Var2.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var22 = activitySwap2.Q;
                        sm1Var22.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var22.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i6 = Integer.parseInt((String) list.get(2)) / 2;
                                i52 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i52 = 0;
                                i6 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i6);
                            Integer valueOf4 = Integer.valueOf(i52);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        final int i6 = 6;
        ((Button) this.B.a(ex0VarArr[26])).setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i52;
                int i62;
                int i7 = i6;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var2 = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var22 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i11222222 = 1;
                                    ww0 ww0Var222222 = new ww0(new ox0(p, sx0Var, i11222222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i11222222));
                                    String string2222222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string2222222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var222222, "features/lmk_enhanced.conf", string2222222);
                                    return;
                                }
                            }
                            z = false;
                            int i112222222 = 1;
                            ww0 ww0Var2222222 = new ww0(new ox0(p, sx0Var, i112222222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112222222));
                            String string22222222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string22222222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var2222222, "features/lmk_enhanced.conf", string22222222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var2 = activitySwap2.Q;
                        if (sm1Var2.e()) {
                            i32 = sm1Var2.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var22 = activitySwap2.Q;
                        sm1Var22.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var22.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i62 = Integer.parseInt((String) list.get(2)) / 2;
                                i52 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i52 = 0;
                                i62 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i62);
                            Integer valueOf4 = Integer.valueOf(i52);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        final int i7 = 7;
        this.C.a(ex0VarArr[27]).setOnClickListener(new View.OnClickListener(this) { // from class: a.wg
            public final /* synthetic */ ActivitySwap d;

            {
                this.d = this;
            }

            /* JADX WARN: Code restructure failed: missing block: B:156:0x06d4, code lost:
            
                if (a.xk1.g(r2, "none") == false) goto L161;
             */
            /* JADX WARN: Code restructure failed: missing block: B:157:0x073e, code lost:
            
                r2 = true;
             */
            /* JADX WARN: Code restructure failed: missing block: B:185:0x073c, code lost:
            
                if (r2.compareTo("0") > 0) goto L161;
             */
            /* JADX WARN: Removed duplicated region for block: B:171:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x0742  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view) {
                String obj2;
                boolean p;
                String str22;
                String obj3;
                String str3;
                boolean z;
                String property2;
                int i32;
                int i42;
                int parseInt2;
                SharedPreferences sharedPreferences2;
                String str4;
                long j;
                TypefaceSpan typefaceSpan;
                ActivitySwap activitySwap;
                Long l;
                List list;
                int i52;
                int i62;
                int i72 = i7;
                String str5 = "";
                String str6 = "MB";
                String str7 = "zram";
                int i8 = 1;
                final ActivitySwap activitySwap2 = this.d;
                switch (i72) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_module, (ViewGroup) null);
                        int i9 = w80.f674a;
                        xk1.z(inflate, "view");
                        u80 m = nv1.m(activitySwap2, inflate, true);
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 5));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zj(m, 26, activitySwap2));
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        String str8 = sg0.f545a;
                        String str9 = activitySwap2.S;
                        String j2 = sg0.j(activitySwap2, str9, str9);
                        if (j2 == null) {
                            j2 = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String concat = "sh ".concat(j2);
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(concat);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(17);
                        nt ntVar2 = new nt(18);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, concat, null, false);
                        h.V(false);
                        h.W(activitySwap2.getSupportFragmentManager(), "");
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivitySwap.X;
                        xk1.A(activitySwap2, "$context");
                        fc0 fc0Var = ActivityPerfOptions.f;
                        sx0 sx0Var = new sx0(activitySwap2);
                        try {
                            property2 = System.getProperty("ro.mi.os.version.code");
                        } catch (Exception unused32) {
                        }
                        if (property2 != null && property2.length() != 0) {
                            obj2 = am1.E2(property2).toString();
                            if (xk1.g(obj2, "2") && mz.p("/sys/block/zram0/writeback")) {
                                lx0 lx0Var2 = lx0.f363a;
                                String d = lx0.d("/sys/block/zram0/backing_dev");
                                if (d.length() > 0) {
                                    break;
                                }
                                p = false;
                            } else if (mz.p("/dev/memcg/memory.force_swapout")) {
                                p = mz.p("/dev/memcg/memory.force_reclaim_zram");
                            } else {
                                lx0 lx0Var22 = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/block/zram0/smartswap_meminfo", "/sys/block/zram0/hybridswap_meminfo"});
                                if (a2 != null && (str3 = (String) a2.d) != null) {
                                    str5 = str3;
                                }
                                String str10 = (String) ww.y2(am1.w2(str5, new String[]{"\n"}, 0, 6));
                                String str11 = (str10 == null || (str22 = (String) ww.E2(am1.w2(str10, new String[]{":"}, 0, 6))) == null || (obj3 = am1.D2(str22).toString()) == null) ? null : (String) ww.y2(am1.w2(obj3, new String[]{" "}, 0, 6));
                                if (str11 != null) {
                                    break;
                                }
                                p = false;
                            }
                            int i10 = Build.VERSION.SDK_INT;
                            if (i10 >= 28) {
                                lx0 lx0Var3 = lx0.f363a;
                                if (lx0.a(new String[]{"/sys/fs/cgroup/system/uid_1000/cgroup.threads", "/sys/fs/cgroup/uid_1000/cgroup.threads"}) != null || i10 >= 29) {
                                    z = true;
                                    int i112222222 = 1;
                                    ww0 ww0Var2222222 = new ww0(new ox0(p, sx0Var, i112222222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i112222222));
                                    String string22222222 = activitySwap2.getString(R.string.lmk_enhanced);
                                    xk1.z(string22222222, "context.getString(R.string.lmk_enhanced)");
                                    fc0Var.getClass();
                                    fc0.s(activitySwap2, ww0Var2222222, "features/lmk_enhanced.conf", string22222222);
                                    return;
                                }
                            }
                            z = false;
                            int i1122222222 = 1;
                            ww0 ww0Var22222222 = new ww0(new ox0(p, sx0Var, i1122222222), new ox0(z, sx0Var, 2), new px0(sx0Var, 10), new rx0(sx0Var, p, z, i1122222222));
                            String string222222222 = activitySwap2.getString(R.string.lmk_enhanced);
                            xk1.z(string222222222, "context.getString(R.string.lmk_enhanced)");
                            fc0Var.getClass();
                            fc0.s(activitySwap2, ww0Var22222222, "features/lmk_enhanced.conf", string222222222);
                            return;
                        }
                        f30 f30Var2 = f30.f142a;
                        String M2 = f30.M("get-prop", "ro.mi.os.version.code", null);
                        obj2 = xk1.g(M2, "error") ? "" : am1.E2(M2).toString();
                        if (xk1.g(obj2, "2")) {
                        }
                        if (mz.p("/dev/memcg/memory.force_swapout")) {
                        }
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        activitySwap2.Q.getClass();
                        int g = sm1.g();
                        if (g > 500) {
                            lx0 lx0Var4 = lx0.f363a;
                            if (!lx0.h()) {
                                int i12 = w80.f674a;
                                String string3 = activitySwap2.getString(R.string.swap_reboot);
                                xk1.z(string3, "getString(R.string.swap_reboot)");
                                String string4 = activitySwap2.getString(R.string.swap_reboot_reason);
                                xk1.z(string4, "getString(R.string.swap_reboot_reason)");
                                nv1.j(activitySwap2, string3, dl1.m(new Object[]{Integer.valueOf(g)}, 1, string4, "format(this, *args)"), new yg(activitySwap2, 0), null);
                                return;
                            }
                        }
                        View inflate2 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_delete, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate2.findViewById(R.id.swap_delete_file);
                        int i13 = w80.f674a;
                        u80 m2 = nv1.m(activitySwap2, inflate2, true);
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 9));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new vh(m2, switchOptionItemView, activitySwap2, 15));
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate3 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swap_create, (ViewGroup) null);
                        final SeekBar seekBar = (SeekBar) inflate3.findViewById(R.id.swap_size);
                        TextView textView = (TextView) inflate3.findViewById(R.id.swap_size_text);
                        int i14 = w80.f674a;
                        final u80 m3 = nv1.m(activitySwap2, inflate3, true);
                        xk1.z(seekBar, "swapSize");
                        xk1.z(textView, "swapSizeText");
                        ea1 ea1Var = new ea1(128, 1);
                        seekBar.setOnSeekBarChangeListener(new n71(textView, ea1Var, 1));
                        textView.setText((CharSequence) ea1Var.i(Integer.valueOf(seekBar.getProgress())));
                        sm1 sm1Var2 = activitySwap2.Q;
                        if (sm1Var2.e()) {
                            i32 = sm1Var2.f();
                        } else {
                            SharedPreferences sharedPreferences3 = activitySwap2.O;
                            if (sharedPreferences3 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i32 = sharedPreferences3.getInt("swap_size", 0);
                        }
                        seekBar.setProgress(i32 / 128);
                        textView.setText((seekBar.getProgress() * 128) + "MB");
                        inflate3.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m3, 6));
                        inflate3.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.xg
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                ex0[] ex0VarArr7 = ActivitySwap.X;
                                u80 u80Var = u80.this;
                                xk1.A(u80Var, "$dialog");
                                ActivitySwap activitySwap3 = activitySwap2;
                                xk1.A(activitySwap3, "this$0");
                                u80Var.a();
                                int progress = seekBar.getProgress() * 128;
                                if (progress < 1) {
                                    fq fqVar = Scene.e;
                                    String string5 = activitySwap3.getString(R.string.swap_size_require);
                                    xk1.z(string5, "getString(R.string.swap_size_require)");
                                    nv1.Y(string5, 0);
                                    return;
                                }
                                if (progress != activitySwap3.Q.f()) {
                                    new Thread(new le1(progress, 6, activitySwap3)).start();
                                    return;
                                }
                                SharedPreferences sharedPreferences4 = activitySwap3.O;
                                if (sharedPreferences4 == null) {
                                    xk1.C1("swapConfig");
                                    throw null;
                                }
                                sharedPreferences4.edit().putInt("swap_size", progress).apply();
                                activitySwap3.u();
                            }
                        });
                        return;
                    case 5:
                        ex0[] ex0VarArr7 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate4 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_zram_resize, (ViewGroup) null);
                        SeekBar seekBar2 = (SeekBar) inflate4.findViewById(R.id.zram_size);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate4.findViewById(R.id.zram_auto_start);
                        TextView textView2 = (TextView) inflate4.findViewById(R.id.zram_compact_algorithm);
                        TextView textView3 = (TextView) inflate4.findViewById(R.id.zram_size_text);
                        SharedPreferences sharedPreferences4 = activitySwap2.O;
                        if (sharedPreferences4 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        switchOptionItemView2.setChecked(sharedPreferences4.getBoolean("zram", false));
                        activitySwap2.Q.getClass();
                        lx0 lx0Var5 = lx0.f363a;
                        List w2 = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6);
                        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
                        Iterator it = w2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(am1.t2(am1.t2((String) it.next(), "[", ""), "]", ""));
                        }
                        String[] strArr = (String[]) arrayList.toArray(new String[0]);
                        ed1 ed1Var = new ed1();
                        SharedPreferences sharedPreferences5 = activitySwap2.O;
                        if (sharedPreferences5 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        String string5 = sharedPreferences5.getString("comp_algorithm", sm1.a());
                        ed1Var.c = string5;
                        xk1.x(string5);
                        if (!sq.Z1(strArr, string5)) {
                            ed1Var.c = sm1.a();
                            SharedPreferences sharedPreferences6 = activitySwap2.O;
                            if (sharedPreferences6 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            sharedPreferences6.edit().putString("comp_algorithm", (String) ed1Var.c).apply();
                        }
                        textView2.setText((CharSequence) ed1Var.c);
                        textView2.setOnClickListener(new vh(activitySwap2, strArr, ed1Var, 14));
                        xk1.z(seekBar2, "zramSizeBar");
                        xk1.z(textView3, "zramSizeText");
                        p4 p4Var = p4.p;
                        seekBar2.setOnSeekBarChangeListener(new n71(textView3, p4Var, 1));
                        textView3.setText((CharSequence) p4Var.i(Integer.valueOf(seekBar2.getProgress())));
                        int ceil = (int) (Math.ceil(activitySwap2.P / 2048.0d) * 2048);
                        seekBar2.setMax(ceil / 128);
                        SharedPreferences sharedPreferences7 = activitySwap2.O;
                        if (sharedPreferences7 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        int i15 = sharedPreferences7.getInt("zram_size", 0);
                        if (i15 <= ceil) {
                            ceil = i15;
                        }
                        seekBar2.setProgress(ceil / 128);
                        int i16 = w80.f674a;
                        u80 m4 = nv1.m(activitySwap2, inflate4, true);
                        inflate4.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m4, 7));
                        inflate4.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m4, seekBar2, switchOptionItemView2, textView2, activitySwap2, 4));
                        return;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        View inflate5 = activitySwap2.getLayoutInflater().inflate(R.layout.dialog_swappines, (ViewGroup) null);
                        SeekBar seekBar3 = (SeekBar) inflate5.findViewById(R.id.seekbar_swap_swappiness);
                        TextView textView4 = (TextView) inflate5.findViewById(R.id.txt_zramstus_swappiness);
                        SeekBar seekBar4 = (SeekBar) inflate5.findViewById(R.id.seekbar_extra_free_kbytes);
                        TextView textView5 = (TextView) inflate5.findViewById(R.id.text_extra_free_kbytes);
                        SeekBar seekBar5 = (SeekBar) inflate5.findViewById(R.id.seekbar_watermark_scale_factor);
                        TextView textView6 = (TextView) inflate5.findViewById(R.id.text_watermark_scale_factor);
                        View findViewById = inflate5.findViewById(R.id.extra_free_view);
                        if (findViewById != null) {
                            findViewById.setVisibility(((LinearLayout) activitySwap2.y.a(ActivitySwap.X[23])).getVisibility());
                        }
                        lx0 lx0Var6 = lx0.f363a;
                        seekBar3.setMax((lx0.h() || Integer.parseInt(lx0.d("/proc/sys/vm/swappiness")) > 100) ? 200 : 100);
                        SharedPreferences sharedPreferences8 = activitySwap2.O;
                        if (sharedPreferences8 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar3.setProgress(sharedPreferences8.getInt("swappiness", 100));
                        textView4.setText(String.valueOf(seekBar3.getProgress()));
                        try {
                            parseInt2 = Integer.parseInt(lx0.d("/proc/sys/vm/extra_free_kbytes"));
                            sharedPreferences2 = activitySwap2.O;
                        } catch (Exception unused4) {
                            SharedPreferences sharedPreferences9 = activitySwap2.O;
                            if (sharedPreferences9 == null) {
                                xk1.C1("swapConfig");
                                throw null;
                            }
                            i42 = sharedPreferences9.getInt("extra_free_kbytes", 29615);
                        }
                        if (sharedPreferences2 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        i42 = sharedPreferences2.getInt("extra_free_kbytes", parseInt2);
                        seekBar4.setProgress(i42);
                        textView5.setText(seekBar4.getProgress() + "(" + (seekBar4.getProgress() / 1024) + "MB)");
                        SharedPreferences sharedPreferences10 = activitySwap2.O;
                        if (sharedPreferences10 == null) {
                            xk1.C1("swapConfig");
                            throw null;
                        }
                        seekBar5.setProgress(sharedPreferences10.getInt("watermark_scale", 100));
                        int progress = seekBar5.getProgress();
                        textView6.setText(progress + "(" + (progress / 100.0f) + "%)");
                        seekBar5.setEnabled(mz.p("/proc/sys/vm/watermark_scale_factor"));
                        mz.e(seekBar3, textView4, p4.m);
                        mz.e(seekBar4, textView5, p4.n);
                        mz.e(seekBar5, textView6, p4.o);
                        int i17 = w80.f674a;
                        u80 m5 = nv1.m(activitySwap2, inflate5, true);
                        inflate5.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m5, 8));
                        inflate5.findViewById(R.id.btn_confirm).setOnClickListener(new a9(m5, seekBar3, seekBar4, seekBar5, activitySwap2, 5));
                        return;
                    default:
                        ex0[] ex0VarArr9 = ActivitySwap.X;
                        xk1.A(activitySwap2, "this$0");
                        sm1 sm1Var22 = activitySwap2.Q;
                        sm1Var22.getClass();
                        lx0 lx0Var7 = lx0.f363a;
                        long j3 = 0;
                        try {
                            j = 0;
                            for (String str12 : am1.w2(lx0.d("/proc/vmstat"), new String[]{"\n"}, 0, 6)) {
                                try {
                                    if (am1.z2(str12, "pswpin")) {
                                        j3 = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                    } else if (am1.z2(str12, "pswpout")) {
                                        j = Long.parseLong((String) am1.w2(str12, new String[]{" "}, 0, 6).get(i8)) * 4;
                                        str6 = str6;
                                        i8 = 1;
                                    }
                                } catch (Exception unused5) {
                                }
                            }
                            str4 = str6;
                        } catch (Exception unused6) {
                            str4 = "MB";
                            j = 0;
                        }
                        Long valueOf = Long.valueOf(j3);
                        Long valueOf2 = Long.valueOf(j);
                        long j4 = 1024;
                        StringBuilder sb = new StringBuilder("vmstat pswpout:" + (valueOf2.longValue() / j4) + "MB    pswpin:" + (valueOf.longValue() / j4) + "MB\n");
                        String[] strArr2 = (String[]) sm1Var22.k.a();
                        int length = strArr2.length;
                        int i18 = 0;
                        int i19 = 0;
                        int i20 = 0;
                        while (i18 < length) {
                            String str13 = strArr2[i18];
                            xk1.A(str13, str7);
                            lx0 lx0Var8 = lx0.f363a;
                            String[] strArr3 = strArr2;
                            int i21 = length;
                            String d2 = lx0.d("/sys/block/" + str13 + "/stat");
                            Pattern compile = Pattern.compile(" +");
                            String str14 = str7;
                            xk1.z(compile, "compile(pattern)");
                            xk1.A(d2, "input");
                            am1.u2(0);
                            Matcher matcher = compile.matcher(d2);
                            if (matcher.find()) {
                                activitySwap = activitySwap2;
                                ArrayList arrayList2 = new ArrayList(10);
                                l = valueOf2;
                                int i22 = 0;
                                do {
                                    arrayList2.add(d2.subSequence(i22, matcher.start()).toString());
                                    i22 = matcher.end();
                                } while (matcher.find());
                                arrayList2.add(d2.subSequence(i22, d2.length()).toString());
                                list = arrayList2;
                            } else {
                                list = xk1.D0(d2.toString());
                                l = valueOf2;
                                activitySwap = activitySwap2;
                            }
                            if (list.size() > 1) {
                                i62 = Integer.parseInt((String) list.get(2)) / 2;
                                i52 = Integer.parseInt((String) list.get(6)) / 2;
                            } else {
                                i52 = 0;
                                i62 = 0;
                            }
                            Integer valueOf3 = Integer.valueOf(i62);
                            Integer valueOf4 = Integer.valueOf(i52);
                            i19 += valueOf3.intValue();
                            i20 += valueOf4.intValue();
                            sb.append("\n");
                            String substring = str13.substring(1);
                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                            sb.append(substring);
                            sb.append("   R:");
                            sb.append(valueOf3.intValue() / 1024);
                            sb.append("MB    W:");
                            sb.append(valueOf4.intValue() / 1024);
                            sb.append("MB\n");
                            i18++;
                            strArr2 = strArr3;
                            length = i21;
                            valueOf2 = l;
                            str7 = str14;
                            activitySwap2 = activitySwap;
                        }
                        ActivitySwap activitySwap3 = activitySwap2;
                        sb.append("\n???     R:");
                        sb.append((valueOf.longValue() - i19) / j4);
                        sb.append("MB    W:");
                        sb.append((valueOf2.longValue() - i20) / j4);
                        sb.append(str4);
                        int i23 = w80.f674a;
                        String string6 = activitySwap3.getString(R.string.swap_io);
                        xk1.z(string6, "getString(R.string.swap_io)");
                        String sb2 = sb.toString();
                        xk1.z(sb2, "sb.toString()");
                        SpannableString spannableString = new SpannableString(sb2);
                        if (Build.VERSION.SDK_INT >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                        nv1.G(activitySwap3, string6, spannableString, null);
                        return;
                }
            }
        });
        TextView textView = (TextView) this.M.a(ex0VarArr[37]);
        File file = new File("/system/fonts/DroidSansMono.ttf");
        if (file.exists()) {
            textView.setTypeface(Typeface.createFromFile(file));
        }
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        ta1 ta1Var = this.N;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        super.onDestroy();
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        Timer timer = this.T;
        if (timer != null) {
            timer.cancel();
        }
        this.T = null;
        SharedPreferences sharedPreferences = this.O;
        if (sharedPreferences == null) {
            xk1.C1("swapConfig");
            throw null;
        }
        this.R.getClass();
        mz.R(sharedPreferences);
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_swap));
        SharedPreferences sharedPreferences = this.O;
        if (sharedPreferences == null) {
            xk1.C1("swapConfig");
            throw null;
        }
        this.R.getClass();
        if (mz.x()) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            lx0 lx0Var = lx0.f363a;
            List w2 = am1.w2(lx0.d("/data/swap_config.conf"), new String[]{"\n"}, 0, 6);
            try {
                edit.putBoolean("swap", xk1.g(mz.C("swap", w2), "true"));
                edit.putInt("swap_size", Integer.parseInt(mz.C("swap_size", w2)));
                edit.putInt("swap_priority", Integer.parseInt(mz.C("swap_priority", w2)));
                edit.putBoolean("swap_use_loop", xk1.g(mz.C("swap_use_loop", w2), "true"));
            } catch (Exception unused) {
            }
            try {
                edit.putBoolean("zram", xk1.g(mz.C("zram", w2), "true"));
                edit.putInt("zram_size", Integer.parseInt(mz.C("zram_size", w2)));
                edit.putString("comp_algorithm", mz.C("comp_algorithm", w2));
            } catch (Exception unused2) {
            }
            try {
                edit.putInt("swappiness", Integer.parseInt(mz.C("swappiness", w2)));
                edit.putInt("extra_free_kbytes", Integer.parseInt(mz.C("extra_free_kbytes", w2)));
            } catch (Exception unused3) {
            }
            try {
                edit.putInt("watermark_scale", Integer.parseInt(mz.C("watermark_scale_factor", w2)));
            } catch (Exception unused4) {
            }
            edit.apply();
        }
        Timer timer = this.T;
        if (timer != null) {
            timer.cancel();
        }
        this.T = null;
        Timer timer2 = new Timer("ActivitySwaps");
        timer2.schedule(new ms(5, this), 0L, 5000L);
        this.T = timer2;
    }

    public final Button r() {
        return (Button) this.o.a(X[13]);
    }

    public final Button s() {
        return (Button) this.n.a(X[12]);
    }

    public final TextView t() {
        return (TextView) this.f.a(X[3]);
    }

    public final void u() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_swap_active, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        u80 m = nv1.m(this, inflate, true);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.swap_priority_high);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.swap_priority_middle);
        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.swap_priority_low);
        SwitchOptionItemView switchOptionItemView4 = (SwitchOptionItemView) inflate.findViewById(R.id.swap_auto_start);
        SwitchOptionItemView switchOptionItemView5 = (SwitchOptionItemView) inflate.findViewById(R.id.swap_mount_loop);
        pb1 pb1Var = new pb1(switchOptionItemView, switchOptionItemView2, switchOptionItemView3);
        SharedPreferences sharedPreferences = this.O;
        if (sharedPreferences == null) {
            xk1.C1("swapConfig");
            throw null;
        }
        int i2 = sharedPreferences.getInt("swap_priority", -2);
        if (i2 == 0) {
            pb1Var.d(1);
        } else if (i2 != 5) {
            pb1Var.d(2);
        } else {
            pb1Var.d(0);
        }
        SharedPreferences sharedPreferences2 = this.O;
        if (sharedPreferences2 == null) {
            xk1.C1("swapConfig");
            throw null;
        }
        switchOptionItemView5.setChecked(sharedPreferences2.getBoolean("swap_use_loop", false));
        SharedPreferences sharedPreferences3 = this.O;
        if (sharedPreferences3 == null) {
            xk1.C1("swapConfig");
            throw null;
        }
        switchOptionItemView4.setChecked(sharedPreferences3.getBoolean("swap", false));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 10));
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new zg(m, pb1Var, switchOptionItemView, switchOptionItemView2, switchOptionItemView3, this, switchOptionItemView5, switchOptionItemView4));
    }

    public final Timer w() {
        Timer timer = new Timer("ZramOFF");
        this.Q.getClass();
        timer.schedule(new eh(this, sm1.j(), System.currentTimeMillis(), 1), 0L, 1000L);
        return timer;
    }
}
