package com.omarea.vtools.activities;

import a.a11;
import a.a9;
import a.am1;
import a.d9;
import a.dl1;
import a.ex0;
import a.f30;
import a.f9;
import a.fd1;
import a.fq;
import a.g9;
import a.ga1;
import a.gu1;
import a.gz;
import a.h81;
import a.kv;
import a.lh1;
import a.lr0;
import a.lx0;
import a.mh1;
import a.mj1;
import a.nv1;
import a.o9;
import a.p5;
import a.p9;
import a.q30;
import a.sg0;
import a.sq;
import a.t10;
import a.u9;
import a.va1;
import a.vh;
import a.w9;
import a.wf1;
import a.ww;
import a.x8;
import a.xk1;
import a.xw0;
import a.y61;
import a.yc0;
import a.yi1;
import a.z30;
import a.za0;
import a.zj;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FpsWatchSession;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.BlurViewRelativeLayout;
import com.omarea.ui.fps.BatteryIOView;
import com.omarea.ui.fps.CpuCyclesView;
import com.omarea.ui.fps.CpuFrequencyStat;
import com.omarea.ui.fps.CpuFrequencyView;
import com.omarea.ui.fps.CpuInstructionsView;
import com.omarea.ui.fps.CpuLoadsView;
import com.omarea.ui.fps.CpuTemperatureView;
import com.omarea.ui.fps.DDRView;
import com.omarea.ui.fps.FpsDataView;
import com.omarea.ui.fps.FpsJankView;
import com.omarea.ui.fps.FrameTimeView;
import com.omarea.ui.fps.GpuLoadView;
import com.omarea.ui.fps.PowerView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class ActivityFpsSession extends p5 {
    public static final /* synthetic */ ex0[] R0;
    public final gu1 A;
    public final gu1 A0;
    public final gu1 B;
    public final gu1 B0;
    public final gu1 C;
    public final gu1 C0;
    public final gu1 D;
    public final gu1 D0;
    public final gu1 E;
    public final gu1 E0;
    public final gu1 F;
    public final gu1 F0;
    public final gu1 G;
    public final gu1 G0;
    public final gu1 H;
    public final gu1 H0;
    public final gu1 I;
    public final gu1 I0;
    public final gu1 J;
    public final gu1 J0;
    public final gu1 K;
    public final gu1 K0;
    public final gu1 L;
    public final gu1 L0;
    public final gu1 M;
    public final h81 M0;
    public final gu1 N;
    public String N0;
    public final gu1 O;
    public String O0;
    public final gu1 P;
    public lr0 P0;
    public final gu1 Q;
    public final kv Q0;
    public final gu1 R;
    public final gu1 S;
    public final gu1 T;
    public final gu1 U;
    public final gu1 V;
    public final gu1 W;
    public final gu1 X;
    public final gu1 Y;
    public final gu1 Z;
    public final gu1 a0;
    public final gu1 b0;
    public final gu1 c0;
    public final gu1 d;
    public final gu1 d0;
    public final gu1 e;
    public final gu1 e0;
    public final gu1 f;
    public final gu1 f0;
    public final gu1 g;
    public final gu1 g0;
    public final gu1 h;
    public final gu1 h0;
    public final gu1 i;
    public final gu1 i0;
    public final gu1 j;
    public final gu1 j0;
    public final gu1 k;
    public final gu1 k0;
    public final gu1 l;
    public final gu1 l0;
    public final gu1 m;
    public final gu1 m0;
    public final gu1 n;
    public final gu1 n0;
    public final gu1 o;
    public final gu1 o0;
    public final gu1 p;
    public final gu1 p0;
    public final gu1 q;
    public final gu1 q0;
    public final gu1 r;
    public final gu1 r0;
    public final gu1 s;
    public final gu1 s0;
    public final gu1 t;
    public final gu1 t0;
    public final gu1 u;
    public final gu1 u0;
    public final gu1 v;
    public final gu1 v0;
    public final gu1 w;
    public final gu1 w0;
    public final gu1 x;
    public final gu1 x0;
    public final gu1 y;
    public final gu1 y0;
    public final gu1 z;
    public final gu1 z0;

    static {
        va1 va1Var = new va1(ActivityFpsSession.class, "layout_app_bar", "getLayout_app_bar()Landroid/view/View;");
        fd1.f150a.getClass();
        R0 = new ex0[]{va1Var, new va1(ActivityFpsSession.class, "module_filter", "getModule_filter()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "module_compare", "getModule_compare()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "module_share", "getModule_share()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "module_export", "getModule_export()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "session_detail", "getSession_detail()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "fps_warning_container", "getFps_warning_container()Lcom/omarea/ui/BlurView;"), new va1(ActivityFpsSession.class, "fps_warning", "getFps_warning()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_info", "getChart_info()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityFpsSession.class, "chart_platform", "getChart_platform()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_phone", "getChart_phone()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_os", "getChart_os()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_mode", "getChart_mode()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "fps_remark_hint", "getFps_remark_hint()Landroid/widget/EditText;"), new va1(ActivityFpsSession.class, "session_logo", "getSession_logo()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_session_time", "getChart_session_time()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_session_name", "getChart_session_name()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_view_size", "getChart_view_size()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_fps_overview", "getChart_fps_overview()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_fps_max", "getChart_fps_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_fps_min", "getChart_fps_min()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_fps_avg", "getChart_fps_avg()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_fps_cv", "getChart_fps_cv()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_other_overview", "getChart_other_overview()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_low_fps", "getChart_low_fps()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_soc_temp", "getChart_soc_temp()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_temp_max", "getChart_temp_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_power_avg", "getChart_power_avg()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_dimension", "getChart_dimension()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_right", "getChart_right()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "fps_stat_option", "getFps_stat_option()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_right_icon", "getChart_right_icon()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_session", "getChart_session()Lcom/omarea/ui/fps/FpsDataView;"), new va1(ActivityFpsSession.class, "chart_jank", "getChart_jank()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension_jank", "getChart_dimension_jank()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_jank_view", "getChart_jank_view()Lcom/omarea/ui/fps/FpsJankView;"), new va1(ActivityFpsSession.class, "jank", "getJank()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "big_jank", "getBig_jank()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_ftime", "getChart_ftime()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension_ftime", "getChart_dimension_ftime()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_ftime_view", "getChart_ftime_view()Lcom/omarea/ui/fps/FrameTimeView;"), new va1(ActivityFpsSession.class, "ftime_max", "getFtime_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_2", "getChart_2()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension2", "getChart_dimension2()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "cpu_load_stat", "getCpu_load_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "cpu_core_options", "getCpu_core_options()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_cpu_loads", "getChart_cpu_loads()Lcom/omarea/ui/fps/CpuLoadsView;"), new va1(ActivityFpsSession.class, "chart_cpu_loads_legend", "getChart_cpu_loads_legend()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_3", "getChart_3()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension3", "getChart_dimension3()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "cpu_freq_stat", "getCpu_freq_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "cpu_core_options4", "getCpu_core_options4()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "cpu_stat_switch", "getCpu_stat_switch()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_cpu_frequencies", "getChart_cpu_frequencies()Lcom/omarea/ui/fps/CpuFrequencyView;"), new va1(ActivityFpsSession.class, "chart_cpu_frequencies_stat", "getChart_cpu_frequencies_stat()Lcom/omarea/ui/fps/CpuFrequencyStat;"), new va1(ActivityFpsSession.class, "chart_cpu_frequencies_legend", "getChart_cpu_frequencies_legend()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_cycles", "getChart_cycles()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension_cycles", "getChart_dimension_cycles()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "cpu_cycles_stat", "getCpu_cycles_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_cpu_cycles", "getChart_cpu_cycles()Lcom/omarea/ui/fps/CpuCyclesView;"), new va1(ActivityFpsSession.class, "chart_cpu_cycles_legend", "getChart_cpu_cycles_legend()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_instructions", "getChart_instructions()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension_instructions", "getChart_dimension_instructions()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_cpu_instructions_toggle", "getChart_cpu_instructions_toggle()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_cpu_instructions_title", "getChart_cpu_instructions_title()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "cpu_instructions_stat", "getCpu_instructions_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_cpu_instructions", "getChart_cpu_instructions()Lcom/omarea/ui/fps/CpuInstructionsView;"), new va1(ActivityFpsSession.class, "chart_cpu_instructions_legend", "getChart_cpu_instructions_legend()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_gpu", "getChart_gpu()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension4", "getChart_dimension4()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "gpu_freq_stat", "getGpu_freq_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "gpu_usage_stat", "getGpu_usage_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_gpu_frequency", "getChart_gpu_frequency()Lcom/omarea/ui/fps/GpuLoadView;"), new va1(ActivityFpsSession.class, "chart_ddr", "getChart_ddr()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension_ddr", "getChart_dimension_ddr()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "ddr_freq_stat", "getDdr_freq_stat()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_ddr_frequency", "getChart_ddr_frequency()Lcom/omarea/ui/fps/DDRView;"), new va1(ActivityFpsSession.class, "chart_power", "getChart_power()Landroid/widget/FrameLayout;"), new va1(ActivityFpsSession.class, "chart_power_mA", "getChart_power_mA()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension5", "getChart_dimension5()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_toggle_w_text", "getChart_toggle_w_text()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_toggle_w", "getChart_toggle_w()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_battery_io", "getChart_battery_io()Lcom/omarea/ui/fps/BatteryIOView;"), new va1(ActivityFpsSession.class, "chart_battery_legend", "getChart_battery_legend()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "battery_io_max", "getBattery_io_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "battery_io_min", "getBattery_io_min()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "battery_io_avg", "getBattery_io_avg()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_power_watt", "getChart_power_watt()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension5_2", "getChart_dimension5_2()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_toggle_ma_text", "getChart_toggle_ma_text()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_toggle_ma", "getChart_toggle_ma()Landroid/widget/ImageView;"), new va1(ActivityFpsSession.class, "chart_power_w", "getChart_power_w()Lcom/omarea/ui/fps/PowerView;"), new va1(ActivityFpsSession.class, "chart_power_legend", "getChart_power_legend()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "power_max", "getPower_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "power_min", "getPower_min()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "power_avg", "getPower_avg()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_cpu_t", "getChart_cpu_t()Lcom/omarea/ui/BlurViewRelativeLayout;"), new va1(ActivityFpsSession.class, "chart_dimension6", "getChart_dimension6()Landroid/widget/LinearLayout;"), new va1(ActivityFpsSession.class, "chart_cpu_temperature", "getChart_cpu_temperature()Lcom/omarea/ui/fps/CpuTemperatureView;"), new va1(ActivityFpsSession.class, "cpu_temperature_max", "getCpu_temperature_max()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "cpu_temperature_min", "getCpu_temperature_min()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "cpu_temperature_avg", "getCpu_temperature_avg()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "chart_shell", "getChart_shell()Landroid/view/ViewGroup;"), new va1(ActivityFpsSession.class, "chart_shell_logs", "getChart_shell_logs()Landroid/widget/TextView;"), new va1(ActivityFpsSession.class, "session_threads", "getSession_threads()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityFpsSession.class, "clip_warn", "getClip_warn()Landroid/widget/TextView;")};
    }

    public ActivityFpsSession() {
        xk1.o(this, R.id.layout_app_bar);
        this.d = xk1.o(this, R.id.module_filter);
        this.e = xk1.o(this, R.id.module_compare);
        this.f = xk1.o(this, R.id.module_share);
        this.g = xk1.o(this, R.id.module_export);
        this.h = xk1.o(this, R.id.session_detail);
        this.i = xk1.o(this, R.id.fps_warning_container);
        this.j = xk1.o(this, R.id.fps_warning);
        this.k = xk1.o(this, R.id.chart_info);
        this.l = xk1.o(this, R.id.chart_platform);
        this.m = xk1.o(this, R.id.chart_phone);
        this.n = xk1.o(this, R.id.chart_os);
        this.o = xk1.o(this, R.id.chart_mode);
        this.p = xk1.o(this, R.id.fps_remark_hint);
        this.q = xk1.o(this, R.id.chart_session_logo);
        this.r = xk1.o(this, R.id.chart_session_time);
        this.s = xk1.o(this, R.id.chart_session_name);
        this.t = xk1.o(this, R.id.chart_view_size);
        xk1.o(this, R.id.chart_fps_overview);
        this.u = xk1.o(this, R.id.chart_fps_max);
        this.v = xk1.o(this, R.id.chart_fps_min);
        this.w = xk1.o(this, R.id.chart_fps_avg);
        this.x = xk1.o(this, R.id.chart_fps_cv);
        xk1.o(this, R.id.chart_other_overview);
        this.y = xk1.o(this, R.id.chart_low_fps);
        this.z = xk1.o(this, R.id.chart_soc_temp);
        this.A = xk1.o(this, R.id.chart_temp_max);
        this.B = xk1.o(this, R.id.chart_power_avg);
        xk1.o(this, R.id.chart_dimension);
        this.C = xk1.o(this, R.id.chart_right);
        this.D = xk1.o(this, R.id.fps_stat_option);
        this.E = xk1.o(this, R.id.chart_right_icon);
        this.F = xk1.o(this, R.id.chart_session);
        this.G = xk1.o(this, R.id.chart_jank);
        xk1.o(this, R.id.chart_dimension_jank);
        this.H = xk1.o(this, R.id.chart_jank_view);
        this.I = xk1.o(this, R.id.jank);
        this.J = xk1.o(this, R.id.big_jank);
        this.K = xk1.o(this, R.id.chart_ftime);
        xk1.o(this, R.id.chart_dimension_ftime);
        this.L = xk1.o(this, R.id.chart_ftime_view);
        this.M = xk1.o(this, R.id.ftime_max);
        xk1.o(this, R.id.chart_2);
        xk1.o(this, R.id.chart_dimension2);
        this.N = xk1.o(this, R.id.cpu_load_stat);
        this.O = xk1.o(this, R.id.cpu_core_options);
        this.P = xk1.o(this, R.id.chart_cpu_loads);
        this.Q = xk1.o(this, R.id.chart_cpu_loads_legend);
        xk1.o(this, R.id.chart_3);
        xk1.o(this, R.id.chart_dimension3);
        this.R = xk1.o(this, R.id.cpu_freq_stat);
        this.S = xk1.o(this, R.id.cpu_core_options4);
        this.T = xk1.o(this, R.id.cpu_stat_switch);
        this.U = xk1.o(this, R.id.chart_cpu_frequencies);
        this.V = xk1.o(this, R.id.chart_cpu_frequencies_stat);
        this.W = xk1.o(this, R.id.chart_cpu_frequencies_legend);
        this.X = xk1.o(this, R.id.chart_cycles);
        xk1.o(this, R.id.chart_dimension_cycles);
        this.Y = xk1.o(this, R.id.cpu_cycles_stat);
        this.Z = xk1.o(this, R.id.chart_cpu_cycles);
        this.a0 = xk1.o(this, R.id.chart_cpu_cycles_legend);
        this.b0 = xk1.o(this, R.id.chart_instructions);
        xk1.o(this, R.id.chart_dimension_instructions);
        this.c0 = xk1.o(this, R.id.chart_cpu_instructions_toggle);
        this.d0 = xk1.o(this, R.id.chart_cpu_instructions_title);
        this.e0 = xk1.o(this, R.id.cpu_instructions_stat);
        this.f0 = xk1.o(this, R.id.chart_cpu_instructions);
        this.g0 = xk1.o(this, R.id.chart_cpu_instructions_legend);
        this.h0 = xk1.o(this, R.id.chart_gpu);
        xk1.o(this, R.id.chart_dimension4);
        this.i0 = xk1.o(this, R.id.gpu_freq_stat);
        this.j0 = xk1.o(this, R.id.gpu_usage_stat);
        this.k0 = xk1.o(this, R.id.chart_gpu_frequency);
        this.l0 = xk1.o(this, R.id.chart_ddr);
        xk1.o(this, R.id.chart_dimension_ddr);
        this.m0 = xk1.o(this, R.id.ddr_freq_stat);
        this.n0 = xk1.o(this, R.id.chart_ddr_frequency);
        this.o0 = xk1.o(this, R.id.chart_power);
        this.p0 = xk1.o(this, R.id.chart_power_mA);
        xk1.o(this, R.id.chart_dimension5);
        this.q0 = xk1.o(this, R.id.chart_toggle_w_text);
        this.r0 = xk1.o(this, R.id.chart_toggle_w);
        this.s0 = xk1.o(this, R.id.chart_battery_io);
        xk1.o(this, R.id.chart_battery_legend);
        this.t0 = xk1.o(this, R.id.battery_io_max);
        this.u0 = xk1.o(this, R.id.battery_io_min);
        this.v0 = xk1.o(this, R.id.battery_io_avg);
        this.w0 = xk1.o(this, R.id.chart_power_watt);
        xk1.o(this, R.id.chart_dimension5_2);
        this.x0 = xk1.o(this, R.id.chart_toggle_ma_text);
        this.y0 = xk1.o(this, R.id.chart_toggle_ma);
        this.z0 = xk1.o(this, R.id.chart_power_w);
        xk1.o(this, R.id.chart_power_legend);
        this.A0 = xk1.o(this, R.id.power_max);
        this.B0 = xk1.o(this, R.id.power_min);
        this.C0 = xk1.o(this, R.id.power_avg);
        this.D0 = xk1.o(this, R.id.chart_cpu_t);
        xk1.o(this, R.id.chart_dimension6);
        this.E0 = xk1.o(this, R.id.chart_cpu_temperature);
        this.F0 = xk1.o(this, R.id.cpu_temperature_max);
        this.G0 = xk1.o(this, R.id.cpu_temperature_min);
        this.H0 = xk1.o(this, R.id.cpu_temperature_avg);
        this.I0 = xk1.o(this, R.id.chart_shell);
        this.J0 = xk1.o(this, R.id.chart_shell_logs);
        this.K0 = xk1.o(this, R.id.session_threads);
        this.L0 = xk1.o(this, R.id.clip_warn);
        fq fqVar = Scene.e;
        this.M0 = new h81(nv1.u());
        this.N0 = "";
        this.Q0 = new kv();
    }

    public static final void p(final ActivityFpsSession activityFpsSession, final long j) {
        activityFpsSession.getClass();
        wf1 wf1Var = new wf1(20, activityFpsSession);
        wf1Var.b();
        x8 x8Var = new x8(activityFpsSession, 4);
        ex0[] ex0VarArr = R0;
        final int i = 0;
        ((ImageView) activityFpsSession.D.a(ex0VarArr[30])).setOnClickListener(new View.OnClickListener(activityFpsSession) { // from class: a.z8
            public final /* synthetic */ ActivityFpsSession d;

            {
                this.d = activityFpsSession;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TypefaceSpan typefaceSpan;
                TypefaceSpan typefaceSpan2;
                TypefaceSpan typefaceSpan3;
                TypefaceSpan typefaceSpan4;
                TypefaceSpan typefaceSpan5;
                TypefaceSpan typefaceSpan6;
                y00 y00Var;
                String str;
                TypefaceSpan typefaceSpan7;
                String str2;
                TypefaceSpan typefaceSpan8;
                int i2;
                y00 y00Var2;
                ArrayList[] arrayListArr;
                ArrayList arrayList;
                int i3;
                Integer num;
                Integer num2;
                TypefaceSpan typefaceSpan9;
                TypefaceSpan typefaceSpan10;
                int i4 = i;
                String str3 = "text";
                String str4 = "text.toString()";
                long j2 = j;
                ActivityFpsSession activityFpsSession2 = this.d;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        xk1.z(view, "it");
                        xk1.y1(activityFpsSession2, view, R.menu.menu_fps_clip, new d9(activityFpsSession2, j2, 0));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList v = activityFpsSession2.M0.v(j2);
                        int size = ((ArrayList) ww.w2(v)).size();
                        Float[] fArr = new Float[size];
                        for (int i5 = 0; i5 < size; i5++) {
                            fArr[i5] = Float.valueOf(0.0f);
                        }
                        Iterator it = v.iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList2 = (ArrayList) it.next();
                            xk1.z(arrayList2, "row");
                            Iterator it2 = ww.T2(arrayList2).iterator();
                            while (it2.hasNext()) {
                                av0 av0Var = (av0) it2.next();
                                Iterator it3 = it;
                                int i6 = av0Var.f31a;
                                fArr[i6] = Float.valueOf(((Number) av0Var.b).floatValue() + fArr[i6].floatValue());
                                it = it3;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        int size2 = v.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            sb.append("CPU" + i7 + "   " + ((int) (fArr[i7].floatValue() / size2)) + "\n");
                        }
                        WeakHashMap weakHashMap = jq1.f289a;
                        ImageView imageView = (ImageView) activityFpsSession2.N.a(ActivityFpsSession.R0[44]);
                        String sb2 = sb.toString();
                        xk1.z(sb2, "text.toString()");
                        String obj = am1.E2(sb2).toString();
                        xk1.A(obj, "text");
                        SpannableString spannableString = new SpannableString(obj);
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, obj.length(), 18);
                        SpannableString spannableString2 = new SpannableString("CPU    AVG");
                        if (i8 >= 28) {
                            File file2 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan2 = new TypefaceSpan("monospace");
                        }
                        spannableString2.setSpan(typefaceSpan2, 0, 10, 18);
                        nv1.S(imageView, spannableString, spannableString2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList t = activityFpsSession2.M0.t(j2);
                        int size3 = ((ArrayList) ww.w2(t)).size();
                        Integer[] numArr = new Integer[size3];
                        for (int i9 = 0; i9 < size3; i9++) {
                            numArr[i9] = 0;
                        }
                        Iterator it4 = t.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList3 = (ArrayList) it4.next();
                            xk1.z(arrayList3, "row");
                            Iterator it5 = ww.T2(arrayList3).iterator();
                            while (it5.hasNext()) {
                                av0 av0Var2 = (av0) it5.next();
                                Iterator it6 = it4;
                                int i10 = av0Var2.f31a;
                                numArr[i10] = Integer.valueOf(((Number) av0Var2.b).intValue() + numArr[i10].intValue());
                                it4 = it6;
                            }
                        }
                        StringBuilder sb3 = new StringBuilder();
                        int size4 = t.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            sb3.append("CPU" + i11 + "   " + (numArr[i11].intValue() / size4) + "\n");
                        }
                        WeakHashMap weakHashMap2 = jq1.f289a;
                        ImageView imageView2 = (ImageView) activityFpsSession2.R.a(ActivityFpsSession.R0[50]);
                        String sb4 = sb3.toString();
                        xk1.z(sb4, "text.toString()");
                        String obj2 = am1.E2(sb4).toString();
                        xk1.A(obj2, "text");
                        SpannableString spannableString3 = new SpannableString(obj2);
                        int i12 = Build.VERSION.SDK_INT;
                        if (i12 >= 28) {
                            File file3 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan3 = new TypefaceSpan("monospace");
                        }
                        spannableString3.setSpan(typefaceSpan3, 0, obj2.length(), 18);
                        SpannableString spannableString4 = new SpannableString("CPU    AVG");
                        if (i12 >= 28) {
                            File file4 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan4 = b0.m(file4.exists() ? Typeface.createFromFile(file4) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan4 = new TypefaceSpan("monospace");
                        }
                        spannableString4.setSpan(typefaceSpan4, 0, 10, 18);
                        nv1.S(imageView2, spannableString3, spannableString4);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList s = activityFpsSession2.M0.s(j2);
                        int size5 = ((ArrayList) ww.w2(s)).size();
                        Integer[] numArr2 = new Integer[size5];
                        for (int i13 = 0; i13 < size5; i13++) {
                            numArr2[i13] = 0;
                        }
                        Iterator it7 = s.iterator();
                        while (it7.hasNext()) {
                            ArrayList arrayList4 = (ArrayList) it7.next();
                            xk1.z(arrayList4, "row");
                            Iterator it8 = ww.T2(arrayList4).iterator();
                            while (it8.hasNext()) {
                                av0 av0Var3 = (av0) it8.next();
                                int i14 = av0Var3.f31a;
                                numArr2[i14] = Integer.valueOf(((Number) av0Var3.b).intValue() + numArr2[i14].intValue());
                            }
                        }
                        StringBuilder sb5 = new StringBuilder();
                        int size6 = s.size();
                        for (int i15 = 0; i15 < size5; i15++) {
                            sb5.append("CPU" + i15 + "   " + (numArr2[i15].intValue() / size6) + "\n");
                        }
                        WeakHashMap weakHashMap3 = jq1.f289a;
                        ImageView imageView3 = (ImageView) activityFpsSession2.Y.a(ActivityFpsSession.R0[58]);
                        String sb6 = sb5.toString();
                        xk1.z(sb6, "text.toString()");
                        String obj3 = am1.E2(sb6).toString();
                        xk1.A(obj3, "text");
                        SpannableString spannableString5 = new SpannableString(obj3);
                        int i16 = Build.VERSION.SDK_INT;
                        if (i16 >= 28) {
                            File file5 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan5 = b0.m(file5.exists() ? Typeface.createFromFile(file5) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan5 = new TypefaceSpan("monospace");
                        }
                        spannableString5.setSpan(typefaceSpan5, 0, obj3.length(), 18);
                        SpannableString spannableString6 = new SpannableString("CPU    AVG");
                        if (i16 >= 28) {
                            File file6 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan6 = b0.m(file6.exists() ? Typeface.createFromFile(file6) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan6 = new TypefaceSpan("monospace");
                        }
                        spannableString6.setSpan(typefaceSpan6, 0, 10, 18);
                        nv1.S(imageView3, spannableString5, spannableString6);
                        break;
                    default:
                        ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        h81 h81Var = activityFpsSession2.M0;
                        ArrayList u = h81Var.u(j2);
                        ArrayList s2 = h81Var.s(j2);
                        y00 displayMode = activityFpsSession2.v().getDisplayMode();
                        boolean isEmpty = u.isEmpty();
                        y00 y00Var3 = y00.d;
                        gu1 gu1Var = activityFpsSession2.e0;
                        if (isEmpty) {
                            WeakHashMap weakHashMap4 = jq1.f289a;
                            ImageView imageView4 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            SpannableString spannableString7 = new SpannableString("No data");
                            int i17 = Build.VERSION.SDK_INT;
                            if (i17 >= 28) {
                                File file7 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan9 = b0.m(file7.exists() ? Typeface.createFromFile(file7) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan9 = new TypefaceSpan("monospace");
                            }
                            spannableString7.setSpan(typefaceSpan9, 0, 7, 18);
                            String str5 = displayMode == y00Var3 ? "IPC Distribution" : "CPU    AVG";
                            SpannableString spannableString8 = new SpannableString(str5);
                            if (i17 >= 28) {
                                File file8 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan10 = b0.m(file8.exists() ? Typeface.createFromFile(file8) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan10 = new TypefaceSpan("monospace");
                            }
                            spannableString8.setSpan(typefaceSpan10, 0, str5.length(), 18);
                            nv1.S(imageView4, spannableString7, spannableString8);
                            break;
                        } else {
                            int size7 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr3 = new Integer[size7];
                            for (int i18 = 0; i18 < size7; i18++) {
                                numArr3[i18] = 0;
                            }
                            int size8 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr4 = new Integer[size8];
                            for (int i19 = 0; i19 < size8; i19++) {
                                numArr4[i19] = 0;
                            }
                            Iterator it9 = u.iterator();
                            int i20 = 0;
                            while (it9.hasNext()) {
                                int i21 = i20 + 1;
                                ArrayList arrayList5 = (ArrayList) it9.next();
                                ArrayList arrayList6 = (ArrayList) ww.z2(s2, i20);
                                Iterator it10 = ww.T2(arrayList5).iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = it9;
                                    av0 av0Var4 = (av0) it10.next();
                                    String str6 = str3;
                                    int i22 = av0Var4.f31a;
                                    String str7 = str4;
                                    numArr3[i22] = Integer.valueOf(((Number) av0Var4.b).intValue() + numArr3[i22].intValue());
                                    int i23 = av0Var4.f31a;
                                    numArr4[i23] = Integer.valueOf(numArr4[i23].intValue() + ((arrayList6 == null || (num2 = (Integer) ww.z2(arrayList6, i23)) == null) ? 0 : num2.intValue()));
                                    str3 = str6;
                                    it9 = it11;
                                    str4 = str7;
                                }
                                i20 = i21;
                            }
                            String str8 = str3;
                            String str9 = str4;
                            StringBuilder sb7 = new StringBuilder();
                            int size9 = u.size();
                            if (displayMode == y00Var3) {
                                ArrayList<Integer> excludedCores = activityFpsSession2.v().getExcludedCores();
                                int size10 = ((ArrayList) ww.w2(u)).size();
                                ArrayList[] arrayListArr2 = new ArrayList[size10];
                                for (int i24 = 0; i24 < size10; i24++) {
                                    arrayListArr2[i24] = new ArrayList();
                                }
                                Iterator it12 = u.iterator();
                                int i25 = 0;
                                while (it12.hasNext()) {
                                    int i26 = i25 + 1;
                                    ArrayList arrayList7 = (ArrayList) it12.next();
                                    ArrayList arrayList8 = (ArrayList) ww.z2(s2, i25);
                                    Iterator it13 = arrayList7.iterator();
                                    int i27 = 0;
                                    while (it13.hasNext()) {
                                        int i28 = i27 + 1;
                                        int intValue = ((Number) it13.next()).intValue();
                                        if (!excludedCores.contains(Integer.valueOf(i27))) {
                                            int intValue2 = (arrayList8 == null || (num = (Integer) ww.z2(arrayList8, i27)) == null) ? 0 : num.intValue();
                                            if (intValue2 > 0) {
                                                arrayList = arrayList8;
                                                i3 = i26;
                                                arrayListArr2[i27].add(Double.valueOf(intValue / intValue2));
                                                i27 = i28;
                                                i26 = i3;
                                                arrayList8 = arrayList;
                                            }
                                        }
                                        arrayList = arrayList8;
                                        i3 = i26;
                                        i27 = i28;
                                        i26 = i3;
                                        arrayList8 = arrayList;
                                    }
                                    i25 = i26;
                                }
                                int i29 = 0;
                                boolean z = false;
                                while (i29 < size10) {
                                    if (!excludedCores.contains(Integer.valueOf(i29))) {
                                        ArrayList arrayList9 = arrayListArr2[i29];
                                        if (arrayList9.isEmpty()) {
                                            String format = String.format("C%-2d  --    --    --    --\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29)}, 1));
                                            xk1.z(format, "format(format, *args)");
                                            sb7.append(format);
                                        } else {
                                            i2 = size10;
                                            y00Var2 = y00Var3;
                                            arrayListArr = arrayListArr2;
                                            String format2 = String.format(" %-2d  %4.2f  %4.2f  %4.2f  %4.2f\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29), Double.valueOf(ww.s2(arrayList9)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.1d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.5d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.95d))}, 5));
                                            xk1.z(format2, "format(format, *args)");
                                            sb7.append(format2);
                                            z = true;
                                            i29++;
                                            size10 = i2;
                                            arrayListArr2 = arrayListArr;
                                            y00Var3 = y00Var2;
                                        }
                                    }
                                    i2 = size10;
                                    y00Var2 = y00Var3;
                                    arrayListArr = arrayListArr2;
                                    i29++;
                                    size10 = i2;
                                    arrayListArr2 = arrayListArr;
                                    y00Var3 = y00Var2;
                                }
                                y00Var = y00Var3;
                                if (!z) {
                                    sb7.setLength(0);
                                    sb7.append("No valid IPC samples");
                                }
                            } else {
                                y00Var = y00Var3;
                                for (int i30 = 0; i30 < size7; i30++) {
                                    sb7.append("CPU" + i30 + "   " + (numArr3[i30].intValue() / size9) + "\n");
                                }
                            }
                            WeakHashMap weakHashMap5 = jq1.f289a;
                            ImageView imageView5 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            String sb8 = sb7.toString();
                            xk1.z(sb8, str9);
                            String obj4 = am1.E2(sb8).toString();
                            xk1.A(obj4, str8);
                            SpannableString spannableString9 = new SpannableString(obj4);
                            int i31 = Build.VERSION.SDK_INT;
                            if (i31 >= 28) {
                                str = "/system/fonts/DroidSansMono.ttf";
                                File file9 = new File(str);
                                typefaceSpan7 = b0.m(file9.exists() ? Typeface.createFromFile(file9) : Typeface.MONOSPACE);
                                str2 = "monospace";
                            } else {
                                str = "/system/fonts/DroidSansMono.ttf";
                                str2 = "monospace";
                                typefaceSpan7 = new TypefaceSpan(str2);
                            }
                            spannableString9.setSpan(typefaceSpan7, 0, obj4.length(), 18);
                            String str10 = displayMode == y00Var ? "CPU  AVG   P10   P50   P95" : "CPU    AVG";
                            SpannableString spannableString10 = new SpannableString(str10);
                            if (i31 >= 28) {
                                File file10 = new File(str);
                                typefaceSpan8 = b0.m(file10.exists() ? Typeface.createFromFile(file10) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan8 = new TypefaceSpan(str2);
                            }
                            spannableString10.setSpan(typefaceSpan8, 0, str10.length(), 18);
                            nv1.S(imageView5, spannableString9, spannableString10);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) activityFpsSession.E.a(ex0VarArr[31])).setOnClickListener(x8Var);
        ((ImageView) activityFpsSession.O.a(ex0VarArr[45])).setOnClickListener(new x8(activityFpsSession, 5));
        final int i2 = 1;
        ((ImageView) activityFpsSession.N.a(ex0VarArr[44])).setOnClickListener(new View.OnClickListener(activityFpsSession) { // from class: a.z8
            public final /* synthetic */ ActivityFpsSession d;

            {
                this.d = activityFpsSession;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TypefaceSpan typefaceSpan;
                TypefaceSpan typefaceSpan2;
                TypefaceSpan typefaceSpan3;
                TypefaceSpan typefaceSpan4;
                TypefaceSpan typefaceSpan5;
                TypefaceSpan typefaceSpan6;
                y00 y00Var;
                String str;
                TypefaceSpan typefaceSpan7;
                String str2;
                TypefaceSpan typefaceSpan8;
                int i22;
                y00 y00Var2;
                ArrayList[] arrayListArr;
                ArrayList arrayList;
                int i3;
                Integer num;
                Integer num2;
                TypefaceSpan typefaceSpan9;
                TypefaceSpan typefaceSpan10;
                int i4 = i2;
                String str3 = "text";
                String str4 = "text.toString()";
                long j2 = j;
                ActivityFpsSession activityFpsSession2 = this.d;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        xk1.z(view, "it");
                        xk1.y1(activityFpsSession2, view, R.menu.menu_fps_clip, new d9(activityFpsSession2, j2, 0));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList v = activityFpsSession2.M0.v(j2);
                        int size = ((ArrayList) ww.w2(v)).size();
                        Float[] fArr = new Float[size];
                        for (int i5 = 0; i5 < size; i5++) {
                            fArr[i5] = Float.valueOf(0.0f);
                        }
                        Iterator it = v.iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList2 = (ArrayList) it.next();
                            xk1.z(arrayList2, "row");
                            Iterator it2 = ww.T2(arrayList2).iterator();
                            while (it2.hasNext()) {
                                av0 av0Var = (av0) it2.next();
                                Iterator it3 = it;
                                int i6 = av0Var.f31a;
                                fArr[i6] = Float.valueOf(((Number) av0Var.b).floatValue() + fArr[i6].floatValue());
                                it = it3;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        int size2 = v.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            sb.append("CPU" + i7 + "   " + ((int) (fArr[i7].floatValue() / size2)) + "\n");
                        }
                        WeakHashMap weakHashMap = jq1.f289a;
                        ImageView imageView = (ImageView) activityFpsSession2.N.a(ActivityFpsSession.R0[44]);
                        String sb2 = sb.toString();
                        xk1.z(sb2, "text.toString()");
                        String obj = am1.E2(sb2).toString();
                        xk1.A(obj, "text");
                        SpannableString spannableString = new SpannableString(obj);
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, obj.length(), 18);
                        SpannableString spannableString2 = new SpannableString("CPU    AVG");
                        if (i8 >= 28) {
                            File file2 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan2 = new TypefaceSpan("monospace");
                        }
                        spannableString2.setSpan(typefaceSpan2, 0, 10, 18);
                        nv1.S(imageView, spannableString, spannableString2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList t = activityFpsSession2.M0.t(j2);
                        int size3 = ((ArrayList) ww.w2(t)).size();
                        Integer[] numArr = new Integer[size3];
                        for (int i9 = 0; i9 < size3; i9++) {
                            numArr[i9] = 0;
                        }
                        Iterator it4 = t.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList3 = (ArrayList) it4.next();
                            xk1.z(arrayList3, "row");
                            Iterator it5 = ww.T2(arrayList3).iterator();
                            while (it5.hasNext()) {
                                av0 av0Var2 = (av0) it5.next();
                                Iterator it6 = it4;
                                int i10 = av0Var2.f31a;
                                numArr[i10] = Integer.valueOf(((Number) av0Var2.b).intValue() + numArr[i10].intValue());
                                it4 = it6;
                            }
                        }
                        StringBuilder sb3 = new StringBuilder();
                        int size4 = t.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            sb3.append("CPU" + i11 + "   " + (numArr[i11].intValue() / size4) + "\n");
                        }
                        WeakHashMap weakHashMap2 = jq1.f289a;
                        ImageView imageView2 = (ImageView) activityFpsSession2.R.a(ActivityFpsSession.R0[50]);
                        String sb4 = sb3.toString();
                        xk1.z(sb4, "text.toString()");
                        String obj2 = am1.E2(sb4).toString();
                        xk1.A(obj2, "text");
                        SpannableString spannableString3 = new SpannableString(obj2);
                        int i12 = Build.VERSION.SDK_INT;
                        if (i12 >= 28) {
                            File file3 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan3 = new TypefaceSpan("monospace");
                        }
                        spannableString3.setSpan(typefaceSpan3, 0, obj2.length(), 18);
                        SpannableString spannableString4 = new SpannableString("CPU    AVG");
                        if (i12 >= 28) {
                            File file4 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan4 = b0.m(file4.exists() ? Typeface.createFromFile(file4) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan4 = new TypefaceSpan("monospace");
                        }
                        spannableString4.setSpan(typefaceSpan4, 0, 10, 18);
                        nv1.S(imageView2, spannableString3, spannableString4);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList s = activityFpsSession2.M0.s(j2);
                        int size5 = ((ArrayList) ww.w2(s)).size();
                        Integer[] numArr2 = new Integer[size5];
                        for (int i13 = 0; i13 < size5; i13++) {
                            numArr2[i13] = 0;
                        }
                        Iterator it7 = s.iterator();
                        while (it7.hasNext()) {
                            ArrayList arrayList4 = (ArrayList) it7.next();
                            xk1.z(arrayList4, "row");
                            Iterator it8 = ww.T2(arrayList4).iterator();
                            while (it8.hasNext()) {
                                av0 av0Var3 = (av0) it8.next();
                                int i14 = av0Var3.f31a;
                                numArr2[i14] = Integer.valueOf(((Number) av0Var3.b).intValue() + numArr2[i14].intValue());
                            }
                        }
                        StringBuilder sb5 = new StringBuilder();
                        int size6 = s.size();
                        for (int i15 = 0; i15 < size5; i15++) {
                            sb5.append("CPU" + i15 + "   " + (numArr2[i15].intValue() / size6) + "\n");
                        }
                        WeakHashMap weakHashMap3 = jq1.f289a;
                        ImageView imageView3 = (ImageView) activityFpsSession2.Y.a(ActivityFpsSession.R0[58]);
                        String sb6 = sb5.toString();
                        xk1.z(sb6, "text.toString()");
                        String obj3 = am1.E2(sb6).toString();
                        xk1.A(obj3, "text");
                        SpannableString spannableString5 = new SpannableString(obj3);
                        int i16 = Build.VERSION.SDK_INT;
                        if (i16 >= 28) {
                            File file5 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan5 = b0.m(file5.exists() ? Typeface.createFromFile(file5) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan5 = new TypefaceSpan("monospace");
                        }
                        spannableString5.setSpan(typefaceSpan5, 0, obj3.length(), 18);
                        SpannableString spannableString6 = new SpannableString("CPU    AVG");
                        if (i16 >= 28) {
                            File file6 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan6 = b0.m(file6.exists() ? Typeface.createFromFile(file6) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan6 = new TypefaceSpan("monospace");
                        }
                        spannableString6.setSpan(typefaceSpan6, 0, 10, 18);
                        nv1.S(imageView3, spannableString5, spannableString6);
                        break;
                    default:
                        ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        h81 h81Var = activityFpsSession2.M0;
                        ArrayList u = h81Var.u(j2);
                        ArrayList s2 = h81Var.s(j2);
                        y00 displayMode = activityFpsSession2.v().getDisplayMode();
                        boolean isEmpty = u.isEmpty();
                        y00 y00Var3 = y00.d;
                        gu1 gu1Var = activityFpsSession2.e0;
                        if (isEmpty) {
                            WeakHashMap weakHashMap4 = jq1.f289a;
                            ImageView imageView4 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            SpannableString spannableString7 = new SpannableString("No data");
                            int i17 = Build.VERSION.SDK_INT;
                            if (i17 >= 28) {
                                File file7 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan9 = b0.m(file7.exists() ? Typeface.createFromFile(file7) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan9 = new TypefaceSpan("monospace");
                            }
                            spannableString7.setSpan(typefaceSpan9, 0, 7, 18);
                            String str5 = displayMode == y00Var3 ? "IPC Distribution" : "CPU    AVG";
                            SpannableString spannableString8 = new SpannableString(str5);
                            if (i17 >= 28) {
                                File file8 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan10 = b0.m(file8.exists() ? Typeface.createFromFile(file8) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan10 = new TypefaceSpan("monospace");
                            }
                            spannableString8.setSpan(typefaceSpan10, 0, str5.length(), 18);
                            nv1.S(imageView4, spannableString7, spannableString8);
                            break;
                        } else {
                            int size7 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr3 = new Integer[size7];
                            for (int i18 = 0; i18 < size7; i18++) {
                                numArr3[i18] = 0;
                            }
                            int size8 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr4 = new Integer[size8];
                            for (int i19 = 0; i19 < size8; i19++) {
                                numArr4[i19] = 0;
                            }
                            Iterator it9 = u.iterator();
                            int i20 = 0;
                            while (it9.hasNext()) {
                                int i21 = i20 + 1;
                                ArrayList arrayList5 = (ArrayList) it9.next();
                                ArrayList arrayList6 = (ArrayList) ww.z2(s2, i20);
                                Iterator it10 = ww.T2(arrayList5).iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = it9;
                                    av0 av0Var4 = (av0) it10.next();
                                    String str6 = str3;
                                    int i222 = av0Var4.f31a;
                                    String str7 = str4;
                                    numArr3[i222] = Integer.valueOf(((Number) av0Var4.b).intValue() + numArr3[i222].intValue());
                                    int i23 = av0Var4.f31a;
                                    numArr4[i23] = Integer.valueOf(numArr4[i23].intValue() + ((arrayList6 == null || (num2 = (Integer) ww.z2(arrayList6, i23)) == null) ? 0 : num2.intValue()));
                                    str3 = str6;
                                    it9 = it11;
                                    str4 = str7;
                                }
                                i20 = i21;
                            }
                            String str8 = str3;
                            String str9 = str4;
                            StringBuilder sb7 = new StringBuilder();
                            int size9 = u.size();
                            if (displayMode == y00Var3) {
                                ArrayList<Integer> excludedCores = activityFpsSession2.v().getExcludedCores();
                                int size10 = ((ArrayList) ww.w2(u)).size();
                                ArrayList[] arrayListArr2 = new ArrayList[size10];
                                for (int i24 = 0; i24 < size10; i24++) {
                                    arrayListArr2[i24] = new ArrayList();
                                }
                                Iterator it12 = u.iterator();
                                int i25 = 0;
                                while (it12.hasNext()) {
                                    int i26 = i25 + 1;
                                    ArrayList arrayList7 = (ArrayList) it12.next();
                                    ArrayList arrayList8 = (ArrayList) ww.z2(s2, i25);
                                    Iterator it13 = arrayList7.iterator();
                                    int i27 = 0;
                                    while (it13.hasNext()) {
                                        int i28 = i27 + 1;
                                        int intValue = ((Number) it13.next()).intValue();
                                        if (!excludedCores.contains(Integer.valueOf(i27))) {
                                            int intValue2 = (arrayList8 == null || (num = (Integer) ww.z2(arrayList8, i27)) == null) ? 0 : num.intValue();
                                            if (intValue2 > 0) {
                                                arrayList = arrayList8;
                                                i3 = i26;
                                                arrayListArr2[i27].add(Double.valueOf(intValue / intValue2));
                                                i27 = i28;
                                                i26 = i3;
                                                arrayList8 = arrayList;
                                            }
                                        }
                                        arrayList = arrayList8;
                                        i3 = i26;
                                        i27 = i28;
                                        i26 = i3;
                                        arrayList8 = arrayList;
                                    }
                                    i25 = i26;
                                }
                                int i29 = 0;
                                boolean z = false;
                                while (i29 < size10) {
                                    if (!excludedCores.contains(Integer.valueOf(i29))) {
                                        ArrayList arrayList9 = arrayListArr2[i29];
                                        if (arrayList9.isEmpty()) {
                                            String format = String.format("C%-2d  --    --    --    --\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29)}, 1));
                                            xk1.z(format, "format(format, *args)");
                                            sb7.append(format);
                                        } else {
                                            i22 = size10;
                                            y00Var2 = y00Var3;
                                            arrayListArr = arrayListArr2;
                                            String format2 = String.format(" %-2d  %4.2f  %4.2f  %4.2f  %4.2f\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29), Double.valueOf(ww.s2(arrayList9)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.1d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.5d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.95d))}, 5));
                                            xk1.z(format2, "format(format, *args)");
                                            sb7.append(format2);
                                            z = true;
                                            i29++;
                                            size10 = i22;
                                            arrayListArr2 = arrayListArr;
                                            y00Var3 = y00Var2;
                                        }
                                    }
                                    i22 = size10;
                                    y00Var2 = y00Var3;
                                    arrayListArr = arrayListArr2;
                                    i29++;
                                    size10 = i22;
                                    arrayListArr2 = arrayListArr;
                                    y00Var3 = y00Var2;
                                }
                                y00Var = y00Var3;
                                if (!z) {
                                    sb7.setLength(0);
                                    sb7.append("No valid IPC samples");
                                }
                            } else {
                                y00Var = y00Var3;
                                for (int i30 = 0; i30 < size7; i30++) {
                                    sb7.append("CPU" + i30 + "   " + (numArr3[i30].intValue() / size9) + "\n");
                                }
                            }
                            WeakHashMap weakHashMap5 = jq1.f289a;
                            ImageView imageView5 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            String sb8 = sb7.toString();
                            xk1.z(sb8, str9);
                            String obj4 = am1.E2(sb8).toString();
                            xk1.A(obj4, str8);
                            SpannableString spannableString9 = new SpannableString(obj4);
                            int i31 = Build.VERSION.SDK_INT;
                            if (i31 >= 28) {
                                str = "/system/fonts/DroidSansMono.ttf";
                                File file9 = new File(str);
                                typefaceSpan7 = b0.m(file9.exists() ? Typeface.createFromFile(file9) : Typeface.MONOSPACE);
                                str2 = "monospace";
                            } else {
                                str = "/system/fonts/DroidSansMono.ttf";
                                str2 = "monospace";
                                typefaceSpan7 = new TypefaceSpan(str2);
                            }
                            spannableString9.setSpan(typefaceSpan7, 0, obj4.length(), 18);
                            String str10 = displayMode == y00Var ? "CPU  AVG   P10   P50   P95" : "CPU    AVG";
                            SpannableString spannableString10 = new SpannableString(str10);
                            if (i31 >= 28) {
                                File file10 = new File(str);
                                typefaceSpan8 = b0.m(file10.exists() ? Typeface.createFromFile(file10) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan8 = new TypefaceSpan(str2);
                            }
                            spannableString10.setSpan(typefaceSpan8, 0, str10.length(), 18);
                            nv1.S(imageView5, spannableString9, spannableString10);
                            break;
                        }
                        break;
                }
            }
        });
        ((ImageView) activityFpsSession.S.a(ex0VarArr[51])).setOnClickListener(new x8(activityFpsSession, 6));
        ((ImageView) activityFpsSession.T.a(ex0VarArr[52])).setOnClickListener(new x8(activityFpsSession, 7));
        final int i3 = 2;
        ((ImageView) activityFpsSession.R.a(ex0VarArr[50])).setOnClickListener(new View.OnClickListener(activityFpsSession) { // from class: a.z8
            public final /* synthetic */ ActivityFpsSession d;

            {
                this.d = activityFpsSession;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TypefaceSpan typefaceSpan;
                TypefaceSpan typefaceSpan2;
                TypefaceSpan typefaceSpan3;
                TypefaceSpan typefaceSpan4;
                TypefaceSpan typefaceSpan5;
                TypefaceSpan typefaceSpan6;
                y00 y00Var;
                String str;
                TypefaceSpan typefaceSpan7;
                String str2;
                TypefaceSpan typefaceSpan8;
                int i22;
                y00 y00Var2;
                ArrayList[] arrayListArr;
                ArrayList arrayList;
                int i32;
                Integer num;
                Integer num2;
                TypefaceSpan typefaceSpan9;
                TypefaceSpan typefaceSpan10;
                int i4 = i3;
                String str3 = "text";
                String str4 = "text.toString()";
                long j2 = j;
                ActivityFpsSession activityFpsSession2 = this.d;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        xk1.z(view, "it");
                        xk1.y1(activityFpsSession2, view, R.menu.menu_fps_clip, new d9(activityFpsSession2, j2, 0));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList v = activityFpsSession2.M0.v(j2);
                        int size = ((ArrayList) ww.w2(v)).size();
                        Float[] fArr = new Float[size];
                        for (int i5 = 0; i5 < size; i5++) {
                            fArr[i5] = Float.valueOf(0.0f);
                        }
                        Iterator it = v.iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList2 = (ArrayList) it.next();
                            xk1.z(arrayList2, "row");
                            Iterator it2 = ww.T2(arrayList2).iterator();
                            while (it2.hasNext()) {
                                av0 av0Var = (av0) it2.next();
                                Iterator it3 = it;
                                int i6 = av0Var.f31a;
                                fArr[i6] = Float.valueOf(((Number) av0Var.b).floatValue() + fArr[i6].floatValue());
                                it = it3;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        int size2 = v.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            sb.append("CPU" + i7 + "   " + ((int) (fArr[i7].floatValue() / size2)) + "\n");
                        }
                        WeakHashMap weakHashMap = jq1.f289a;
                        ImageView imageView = (ImageView) activityFpsSession2.N.a(ActivityFpsSession.R0[44]);
                        String sb2 = sb.toString();
                        xk1.z(sb2, "text.toString()");
                        String obj = am1.E2(sb2).toString();
                        xk1.A(obj, "text");
                        SpannableString spannableString = new SpannableString(obj);
                        int i8 = Build.VERSION.SDK_INT;
                        if (i8 >= 28) {
                            File file = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan = new TypefaceSpan("monospace");
                        }
                        spannableString.setSpan(typefaceSpan, 0, obj.length(), 18);
                        SpannableString spannableString2 = new SpannableString("CPU    AVG");
                        if (i8 >= 28) {
                            File file2 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan2 = new TypefaceSpan("monospace");
                        }
                        spannableString2.setSpan(typefaceSpan2, 0, 10, 18);
                        nv1.S(imageView, spannableString, spannableString2);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList t = activityFpsSession2.M0.t(j2);
                        int size3 = ((ArrayList) ww.w2(t)).size();
                        Integer[] numArr = new Integer[size3];
                        for (int i9 = 0; i9 < size3; i9++) {
                            numArr[i9] = 0;
                        }
                        Iterator it4 = t.iterator();
                        while (it4.hasNext()) {
                            ArrayList arrayList3 = (ArrayList) it4.next();
                            xk1.z(arrayList3, "row");
                            Iterator it5 = ww.T2(arrayList3).iterator();
                            while (it5.hasNext()) {
                                av0 av0Var2 = (av0) it5.next();
                                Iterator it6 = it4;
                                int i10 = av0Var2.f31a;
                                numArr[i10] = Integer.valueOf(((Number) av0Var2.b).intValue() + numArr[i10].intValue());
                                it4 = it6;
                            }
                        }
                        StringBuilder sb3 = new StringBuilder();
                        int size4 = t.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            sb3.append("CPU" + i11 + "   " + (numArr[i11].intValue() / size4) + "\n");
                        }
                        WeakHashMap weakHashMap2 = jq1.f289a;
                        ImageView imageView2 = (ImageView) activityFpsSession2.R.a(ActivityFpsSession.R0[50]);
                        String sb4 = sb3.toString();
                        xk1.z(sb4, "text.toString()");
                        String obj2 = am1.E2(sb4).toString();
                        xk1.A(obj2, "text");
                        SpannableString spannableString3 = new SpannableString(obj2);
                        int i12 = Build.VERSION.SDK_INT;
                        if (i12 >= 28) {
                            File file3 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan3 = new TypefaceSpan("monospace");
                        }
                        spannableString3.setSpan(typefaceSpan3, 0, obj2.length(), 18);
                        SpannableString spannableString4 = new SpannableString("CPU    AVG");
                        if (i12 >= 28) {
                            File file4 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan4 = b0.m(file4.exists() ? Typeface.createFromFile(file4) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan4 = new TypefaceSpan("monospace");
                        }
                        spannableString4.setSpan(typefaceSpan4, 0, 10, 18);
                        nv1.S(imageView2, spannableString3, spannableString4);
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        ArrayList s = activityFpsSession2.M0.s(j2);
                        int size5 = ((ArrayList) ww.w2(s)).size();
                        Integer[] numArr2 = new Integer[size5];
                        for (int i13 = 0; i13 < size5; i13++) {
                            numArr2[i13] = 0;
                        }
                        Iterator it7 = s.iterator();
                        while (it7.hasNext()) {
                            ArrayList arrayList4 = (ArrayList) it7.next();
                            xk1.z(arrayList4, "row");
                            Iterator it8 = ww.T2(arrayList4).iterator();
                            while (it8.hasNext()) {
                                av0 av0Var3 = (av0) it8.next();
                                int i14 = av0Var3.f31a;
                                numArr2[i14] = Integer.valueOf(((Number) av0Var3.b).intValue() + numArr2[i14].intValue());
                            }
                        }
                        StringBuilder sb5 = new StringBuilder();
                        int size6 = s.size();
                        for (int i15 = 0; i15 < size5; i15++) {
                            sb5.append("CPU" + i15 + "   " + (numArr2[i15].intValue() / size6) + "\n");
                        }
                        WeakHashMap weakHashMap3 = jq1.f289a;
                        ImageView imageView3 = (ImageView) activityFpsSession2.Y.a(ActivityFpsSession.R0[58]);
                        String sb6 = sb5.toString();
                        xk1.z(sb6, "text.toString()");
                        String obj3 = am1.E2(sb6).toString();
                        xk1.A(obj3, "text");
                        SpannableString spannableString5 = new SpannableString(obj3);
                        int i16 = Build.VERSION.SDK_INT;
                        if (i16 >= 28) {
                            File file5 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan5 = b0.m(file5.exists() ? Typeface.createFromFile(file5) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan5 = new TypefaceSpan("monospace");
                        }
                        spannableString5.setSpan(typefaceSpan5, 0, obj3.length(), 18);
                        SpannableString spannableString6 = new SpannableString("CPU    AVG");
                        if (i16 >= 28) {
                            File file6 = new File("/system/fonts/DroidSansMono.ttf");
                            typefaceSpan6 = b0.m(file6.exists() ? Typeface.createFromFile(file6) : Typeface.MONOSPACE);
                        } else {
                            typefaceSpan6 = new TypefaceSpan("monospace");
                        }
                        spannableString6.setSpan(typefaceSpan6, 0, 10, 18);
                        nv1.S(imageView3, spannableString5, spannableString6);
                        break;
                    default:
                        ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                        xk1.A(activityFpsSession2, "this$0");
                        h81 h81Var = activityFpsSession2.M0;
                        ArrayList u = h81Var.u(j2);
                        ArrayList s2 = h81Var.s(j2);
                        y00 displayMode = activityFpsSession2.v().getDisplayMode();
                        boolean isEmpty = u.isEmpty();
                        y00 y00Var3 = y00.d;
                        gu1 gu1Var = activityFpsSession2.e0;
                        if (isEmpty) {
                            WeakHashMap weakHashMap4 = jq1.f289a;
                            ImageView imageView4 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            SpannableString spannableString7 = new SpannableString("No data");
                            int i17 = Build.VERSION.SDK_INT;
                            if (i17 >= 28) {
                                File file7 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan9 = b0.m(file7.exists() ? Typeface.createFromFile(file7) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan9 = new TypefaceSpan("monospace");
                            }
                            spannableString7.setSpan(typefaceSpan9, 0, 7, 18);
                            String str5 = displayMode == y00Var3 ? "IPC Distribution" : "CPU    AVG";
                            SpannableString spannableString8 = new SpannableString(str5);
                            if (i17 >= 28) {
                                File file8 = new File("/system/fonts/DroidSansMono.ttf");
                                typefaceSpan10 = b0.m(file8.exists() ? Typeface.createFromFile(file8) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan10 = new TypefaceSpan("monospace");
                            }
                            spannableString8.setSpan(typefaceSpan10, 0, str5.length(), 18);
                            nv1.S(imageView4, spannableString7, spannableString8);
                            break;
                        } else {
                            int size7 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr3 = new Integer[size7];
                            for (int i18 = 0; i18 < size7; i18++) {
                                numArr3[i18] = 0;
                            }
                            int size8 = ((ArrayList) ww.w2(u)).size();
                            Integer[] numArr4 = new Integer[size8];
                            for (int i19 = 0; i19 < size8; i19++) {
                                numArr4[i19] = 0;
                            }
                            Iterator it9 = u.iterator();
                            int i20 = 0;
                            while (it9.hasNext()) {
                                int i21 = i20 + 1;
                                ArrayList arrayList5 = (ArrayList) it9.next();
                                ArrayList arrayList6 = (ArrayList) ww.z2(s2, i20);
                                Iterator it10 = ww.T2(arrayList5).iterator();
                                while (it10.hasNext()) {
                                    Iterator it11 = it9;
                                    av0 av0Var4 = (av0) it10.next();
                                    String str6 = str3;
                                    int i222 = av0Var4.f31a;
                                    String str7 = str4;
                                    numArr3[i222] = Integer.valueOf(((Number) av0Var4.b).intValue() + numArr3[i222].intValue());
                                    int i23 = av0Var4.f31a;
                                    numArr4[i23] = Integer.valueOf(numArr4[i23].intValue() + ((arrayList6 == null || (num2 = (Integer) ww.z2(arrayList6, i23)) == null) ? 0 : num2.intValue()));
                                    str3 = str6;
                                    it9 = it11;
                                    str4 = str7;
                                }
                                i20 = i21;
                            }
                            String str8 = str3;
                            String str9 = str4;
                            StringBuilder sb7 = new StringBuilder();
                            int size9 = u.size();
                            if (displayMode == y00Var3) {
                                ArrayList<Integer> excludedCores = activityFpsSession2.v().getExcludedCores();
                                int size10 = ((ArrayList) ww.w2(u)).size();
                                ArrayList[] arrayListArr2 = new ArrayList[size10];
                                for (int i24 = 0; i24 < size10; i24++) {
                                    arrayListArr2[i24] = new ArrayList();
                                }
                                Iterator it12 = u.iterator();
                                int i25 = 0;
                                while (it12.hasNext()) {
                                    int i26 = i25 + 1;
                                    ArrayList arrayList7 = (ArrayList) it12.next();
                                    ArrayList arrayList8 = (ArrayList) ww.z2(s2, i25);
                                    Iterator it13 = arrayList7.iterator();
                                    int i27 = 0;
                                    while (it13.hasNext()) {
                                        int i28 = i27 + 1;
                                        int intValue = ((Number) it13.next()).intValue();
                                        if (!excludedCores.contains(Integer.valueOf(i27))) {
                                            int intValue2 = (arrayList8 == null || (num = (Integer) ww.z2(arrayList8, i27)) == null) ? 0 : num.intValue();
                                            if (intValue2 > 0) {
                                                arrayList = arrayList8;
                                                i32 = i26;
                                                arrayListArr2[i27].add(Double.valueOf(intValue / intValue2));
                                                i27 = i28;
                                                i26 = i32;
                                                arrayList8 = arrayList;
                                            }
                                        }
                                        arrayList = arrayList8;
                                        i32 = i26;
                                        i27 = i28;
                                        i26 = i32;
                                        arrayList8 = arrayList;
                                    }
                                    i25 = i26;
                                }
                                int i29 = 0;
                                boolean z = false;
                                while (i29 < size10) {
                                    if (!excludedCores.contains(Integer.valueOf(i29))) {
                                        ArrayList arrayList9 = arrayListArr2[i29];
                                        if (arrayList9.isEmpty()) {
                                            String format = String.format("C%-2d  --    --    --    --\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29)}, 1));
                                            xk1.z(format, "format(format, *args)");
                                            sb7.append(format);
                                        } else {
                                            i22 = size10;
                                            y00Var2 = y00Var3;
                                            arrayListArr = arrayListArr2;
                                            String format2 = String.format(" %-2d  %4.2f  %4.2f  %4.2f  %4.2f\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29), Double.valueOf(ww.s2(arrayList9)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.1d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.5d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.95d))}, 5));
                                            xk1.z(format2, "format(format, *args)");
                                            sb7.append(format2);
                                            z = true;
                                            i29++;
                                            size10 = i22;
                                            arrayListArr2 = arrayListArr;
                                            y00Var3 = y00Var2;
                                        }
                                    }
                                    i22 = size10;
                                    y00Var2 = y00Var3;
                                    arrayListArr = arrayListArr2;
                                    i29++;
                                    size10 = i22;
                                    arrayListArr2 = arrayListArr;
                                    y00Var3 = y00Var2;
                                }
                                y00Var = y00Var3;
                                if (!z) {
                                    sb7.setLength(0);
                                    sb7.append("No valid IPC samples");
                                }
                            } else {
                                y00Var = y00Var3;
                                for (int i30 = 0; i30 < size7; i30++) {
                                    sb7.append("CPU" + i30 + "   " + (numArr3[i30].intValue() / size9) + "\n");
                                }
                            }
                            WeakHashMap weakHashMap5 = jq1.f289a;
                            ImageView imageView5 = (ImageView) gu1Var.a(ActivityFpsSession.R0[65]);
                            String sb8 = sb7.toString();
                            xk1.z(sb8, str9);
                            String obj4 = am1.E2(sb8).toString();
                            xk1.A(obj4, str8);
                            SpannableString spannableString9 = new SpannableString(obj4);
                            int i31 = Build.VERSION.SDK_INT;
                            if (i31 >= 28) {
                                str = "/system/fonts/DroidSansMono.ttf";
                                File file9 = new File(str);
                                typefaceSpan7 = b0.m(file9.exists() ? Typeface.createFromFile(file9) : Typeface.MONOSPACE);
                                str2 = "monospace";
                            } else {
                                str = "/system/fonts/DroidSansMono.ttf";
                                str2 = "monospace";
                                typefaceSpan7 = new TypefaceSpan(str2);
                            }
                            spannableString9.setSpan(typefaceSpan7, 0, obj4.length(), 18);
                            String str10 = displayMode == y00Var ? "CPU  AVG   P10   P50   P95" : "CPU    AVG";
                            SpannableString spannableString10 = new SpannableString(str10);
                            if (i31 >= 28) {
                                File file10 = new File(str);
                                typefaceSpan8 = b0.m(file10.exists() ? Typeface.createFromFile(file10) : Typeface.MONOSPACE);
                            } else {
                                typefaceSpan8 = new TypefaceSpan(str2);
                            }
                            spannableString10.setSpan(typefaceSpan8, 0, str10.length(), 18);
                            nv1.S(imageView5, spannableString9, spannableString10);
                            break;
                        }
                        break;
                }
            }
        });
        ex0 ex0Var = ex0VarArr[47];
        gu1 gu1Var = activityFpsSession.Q;
        TextView textView = (TextView) gu1Var.a(ex0Var);
        SpannableString spannableString = new SpannableString("■ Total  ");
        spannableString.setSpan(new ForegroundColorSpan(activityFpsSession.w().getMainColor()), 0, spannableString.length(), 33);
        textView.append(spannableString);
        CpuLoadsView w = activityFpsSession.w();
        ArrayList<Integer> colors = w.getColors();
        ArrayList<String[]> clusters = w.getClusters();
        String str = "clusters";
        xk1.z(clusters, "clusters");
        Iterator it = clusters.iterator();
        int i4 = 0;
        while (true) {
            boolean hasNext = it.hasNext();
            gu1 gu1Var2 = activityFpsSession.a0;
            if (!hasNext) {
                TextView textView2 = (TextView) gu1Var2.a(ex0VarArr[60]);
                SpannableString spannableString2 = new SpannableString("  ■ TEMP(℃)");
                spannableString2.setSpan(new ForegroundColorSpan(activityFpsSession.w().getMainColor()), 0, spannableString2.length(), 33);
                textView2.append(spannableString2);
                final int i5 = 3;
                ((ImageView) activityFpsSession.Y.a(ex0VarArr[58])).setOnClickListener(new View.OnClickListener(activityFpsSession) { // from class: a.z8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = activityFpsSession;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TypefaceSpan typefaceSpan;
                        TypefaceSpan typefaceSpan2;
                        TypefaceSpan typefaceSpan3;
                        TypefaceSpan typefaceSpan4;
                        TypefaceSpan typefaceSpan5;
                        TypefaceSpan typefaceSpan6;
                        y00 y00Var;
                        String str2;
                        TypefaceSpan typefaceSpan7;
                        String str22;
                        TypefaceSpan typefaceSpan8;
                        int i22;
                        y00 y00Var2;
                        ArrayList[] arrayListArr;
                        ArrayList arrayList;
                        int i32;
                        Integer num;
                        Integer num2;
                        TypefaceSpan typefaceSpan9;
                        TypefaceSpan typefaceSpan10;
                        int i42 = i5;
                        String str3 = "text";
                        String str4 = "text.toString()";
                        long j2 = j;
                        ActivityFpsSession activityFpsSession2 = this.d;
                        switch (i42) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                xk1.z(view, "it");
                                xk1.y1(activityFpsSession2, view, R.menu.menu_fps_clip, new d9(activityFpsSession2, j2, 0));
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList v = activityFpsSession2.M0.v(j2);
                                int size = ((ArrayList) ww.w2(v)).size();
                                Float[] fArr = new Float[size];
                                for (int i52 = 0; i52 < size; i52++) {
                                    fArr[i52] = Float.valueOf(0.0f);
                                }
                                Iterator it2 = v.iterator();
                                while (it2.hasNext()) {
                                    ArrayList arrayList2 = (ArrayList) it2.next();
                                    xk1.z(arrayList2, "row");
                                    Iterator it22 = ww.T2(arrayList2).iterator();
                                    while (it22.hasNext()) {
                                        av0 av0Var = (av0) it22.next();
                                        Iterator it3 = it2;
                                        int i6 = av0Var.f31a;
                                        fArr[i6] = Float.valueOf(((Number) av0Var.b).floatValue() + fArr[i6].floatValue());
                                        it2 = it3;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                int size2 = v.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    sb.append("CPU" + i7 + "   " + ((int) (fArr[i7].floatValue() / size2)) + "\n");
                                }
                                WeakHashMap weakHashMap = jq1.f289a;
                                ImageView imageView = (ImageView) activityFpsSession2.N.a(ActivityFpsSession.R0[44]);
                                String sb2 = sb.toString();
                                xk1.z(sb2, "text.toString()");
                                String obj = am1.E2(sb2).toString();
                                xk1.A(obj, "text");
                                SpannableString spannableString3 = new SpannableString(obj);
                                int i8 = Build.VERSION.SDK_INT;
                                if (i8 >= 28) {
                                    File file = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan = new TypefaceSpan("monospace");
                                }
                                spannableString3.setSpan(typefaceSpan, 0, obj.length(), 18);
                                SpannableString spannableString22 = new SpannableString("CPU    AVG");
                                if (i8 >= 28) {
                                    File file2 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan2 = new TypefaceSpan("monospace");
                                }
                                spannableString22.setSpan(typefaceSpan2, 0, 10, 18);
                                nv1.S(imageView, spannableString3, spannableString22);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList t = activityFpsSession2.M0.t(j2);
                                int size3 = ((ArrayList) ww.w2(t)).size();
                                Integer[] numArr = new Integer[size3];
                                for (int i9 = 0; i9 < size3; i9++) {
                                    numArr[i9] = 0;
                                }
                                Iterator it4 = t.iterator();
                                while (it4.hasNext()) {
                                    ArrayList arrayList3 = (ArrayList) it4.next();
                                    xk1.z(arrayList3, "row");
                                    Iterator it5 = ww.T2(arrayList3).iterator();
                                    while (it5.hasNext()) {
                                        av0 av0Var2 = (av0) it5.next();
                                        Iterator it6 = it4;
                                        int i10 = av0Var2.f31a;
                                        numArr[i10] = Integer.valueOf(((Number) av0Var2.b).intValue() + numArr[i10].intValue());
                                        it4 = it6;
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder();
                                int size4 = t.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    sb3.append("CPU" + i11 + "   " + (numArr[i11].intValue() / size4) + "\n");
                                }
                                WeakHashMap weakHashMap2 = jq1.f289a;
                                ImageView imageView2 = (ImageView) activityFpsSession2.R.a(ActivityFpsSession.R0[50]);
                                String sb4 = sb3.toString();
                                xk1.z(sb4, "text.toString()");
                                String obj2 = am1.E2(sb4).toString();
                                xk1.A(obj2, "text");
                                SpannableString spannableString32 = new SpannableString(obj2);
                                int i12 = Build.VERSION.SDK_INT;
                                if (i12 >= 28) {
                                    File file3 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan3 = new TypefaceSpan("monospace");
                                }
                                spannableString32.setSpan(typefaceSpan3, 0, obj2.length(), 18);
                                SpannableString spannableString4 = new SpannableString("CPU    AVG");
                                if (i12 >= 28) {
                                    File file4 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan4 = b0.m(file4.exists() ? Typeface.createFromFile(file4) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan4 = new TypefaceSpan("monospace");
                                }
                                spannableString4.setSpan(typefaceSpan4, 0, 10, 18);
                                nv1.S(imageView2, spannableString32, spannableString4);
                                break;
                            case 3:
                                ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList s = activityFpsSession2.M0.s(j2);
                                int size5 = ((ArrayList) ww.w2(s)).size();
                                Integer[] numArr2 = new Integer[size5];
                                for (int i13 = 0; i13 < size5; i13++) {
                                    numArr2[i13] = 0;
                                }
                                Iterator it7 = s.iterator();
                                while (it7.hasNext()) {
                                    ArrayList arrayList4 = (ArrayList) it7.next();
                                    xk1.z(arrayList4, "row");
                                    Iterator it8 = ww.T2(arrayList4).iterator();
                                    while (it8.hasNext()) {
                                        av0 av0Var3 = (av0) it8.next();
                                        int i14 = av0Var3.f31a;
                                        numArr2[i14] = Integer.valueOf(((Number) av0Var3.b).intValue() + numArr2[i14].intValue());
                                    }
                                }
                                StringBuilder sb5 = new StringBuilder();
                                int size6 = s.size();
                                for (int i15 = 0; i15 < size5; i15++) {
                                    sb5.append("CPU" + i15 + "   " + (numArr2[i15].intValue() / size6) + "\n");
                                }
                                WeakHashMap weakHashMap3 = jq1.f289a;
                                ImageView imageView3 = (ImageView) activityFpsSession2.Y.a(ActivityFpsSession.R0[58]);
                                String sb6 = sb5.toString();
                                xk1.z(sb6, "text.toString()");
                                String obj3 = am1.E2(sb6).toString();
                                xk1.A(obj3, "text");
                                SpannableString spannableString5 = new SpannableString(obj3);
                                int i16 = Build.VERSION.SDK_INT;
                                if (i16 >= 28) {
                                    File file5 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan5 = b0.m(file5.exists() ? Typeface.createFromFile(file5) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan5 = new TypefaceSpan("monospace");
                                }
                                spannableString5.setSpan(typefaceSpan5, 0, obj3.length(), 18);
                                SpannableString spannableString6 = new SpannableString("CPU    AVG");
                                if (i16 >= 28) {
                                    File file6 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan6 = b0.m(file6.exists() ? Typeface.createFromFile(file6) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan6 = new TypefaceSpan("monospace");
                                }
                                spannableString6.setSpan(typefaceSpan6, 0, 10, 18);
                                nv1.S(imageView3, spannableString5, spannableString6);
                                break;
                            default:
                                ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                h81 h81Var = activityFpsSession2.M0;
                                ArrayList u = h81Var.u(j2);
                                ArrayList s2 = h81Var.s(j2);
                                y00 displayMode = activityFpsSession2.v().getDisplayMode();
                                boolean isEmpty = u.isEmpty();
                                y00 y00Var3 = y00.d;
                                gu1 gu1Var3 = activityFpsSession2.e0;
                                if (isEmpty) {
                                    WeakHashMap weakHashMap4 = jq1.f289a;
                                    ImageView imageView4 = (ImageView) gu1Var3.a(ActivityFpsSession.R0[65]);
                                    SpannableString spannableString7 = new SpannableString("No data");
                                    int i17 = Build.VERSION.SDK_INT;
                                    if (i17 >= 28) {
                                        File file7 = new File("/system/fonts/DroidSansMono.ttf");
                                        typefaceSpan9 = b0.m(file7.exists() ? Typeface.createFromFile(file7) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan9 = new TypefaceSpan("monospace");
                                    }
                                    spannableString7.setSpan(typefaceSpan9, 0, 7, 18);
                                    String str5 = displayMode == y00Var3 ? "IPC Distribution" : "CPU    AVG";
                                    SpannableString spannableString8 = new SpannableString(str5);
                                    if (i17 >= 28) {
                                        File file8 = new File("/system/fonts/DroidSansMono.ttf");
                                        typefaceSpan10 = b0.m(file8.exists() ? Typeface.createFromFile(file8) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan10 = new TypefaceSpan("monospace");
                                    }
                                    spannableString8.setSpan(typefaceSpan10, 0, str5.length(), 18);
                                    nv1.S(imageView4, spannableString7, spannableString8);
                                    break;
                                } else {
                                    int size7 = ((ArrayList) ww.w2(u)).size();
                                    Integer[] numArr3 = new Integer[size7];
                                    for (int i18 = 0; i18 < size7; i18++) {
                                        numArr3[i18] = 0;
                                    }
                                    int size8 = ((ArrayList) ww.w2(u)).size();
                                    Integer[] numArr4 = new Integer[size8];
                                    for (int i19 = 0; i19 < size8; i19++) {
                                        numArr4[i19] = 0;
                                    }
                                    Iterator it9 = u.iterator();
                                    int i20 = 0;
                                    while (it9.hasNext()) {
                                        int i21 = i20 + 1;
                                        ArrayList arrayList5 = (ArrayList) it9.next();
                                        ArrayList arrayList6 = (ArrayList) ww.z2(s2, i20);
                                        Iterator it10 = ww.T2(arrayList5).iterator();
                                        while (it10.hasNext()) {
                                            Iterator it11 = it9;
                                            av0 av0Var4 = (av0) it10.next();
                                            String str6 = str3;
                                            int i222 = av0Var4.f31a;
                                            String str7 = str4;
                                            numArr3[i222] = Integer.valueOf(((Number) av0Var4.b).intValue() + numArr3[i222].intValue());
                                            int i23 = av0Var4.f31a;
                                            numArr4[i23] = Integer.valueOf(numArr4[i23].intValue() + ((arrayList6 == null || (num2 = (Integer) ww.z2(arrayList6, i23)) == null) ? 0 : num2.intValue()));
                                            str3 = str6;
                                            it9 = it11;
                                            str4 = str7;
                                        }
                                        i20 = i21;
                                    }
                                    String str8 = str3;
                                    String str9 = str4;
                                    StringBuilder sb7 = new StringBuilder();
                                    int size9 = u.size();
                                    if (displayMode == y00Var3) {
                                        ArrayList<Integer> excludedCores = activityFpsSession2.v().getExcludedCores();
                                        int size10 = ((ArrayList) ww.w2(u)).size();
                                        ArrayList[] arrayListArr2 = new ArrayList[size10];
                                        for (int i24 = 0; i24 < size10; i24++) {
                                            arrayListArr2[i24] = new ArrayList();
                                        }
                                        Iterator it12 = u.iterator();
                                        int i25 = 0;
                                        while (it12.hasNext()) {
                                            int i26 = i25 + 1;
                                            ArrayList arrayList7 = (ArrayList) it12.next();
                                            ArrayList arrayList8 = (ArrayList) ww.z2(s2, i25);
                                            Iterator it13 = arrayList7.iterator();
                                            int i27 = 0;
                                            while (it13.hasNext()) {
                                                int i28 = i27 + 1;
                                                int intValue = ((Number) it13.next()).intValue();
                                                if (!excludedCores.contains(Integer.valueOf(i27))) {
                                                    int intValue2 = (arrayList8 == null || (num = (Integer) ww.z2(arrayList8, i27)) == null) ? 0 : num.intValue();
                                                    if (intValue2 > 0) {
                                                        arrayList = arrayList8;
                                                        i32 = i26;
                                                        arrayListArr2[i27].add(Double.valueOf(intValue / intValue2));
                                                        i27 = i28;
                                                        i26 = i32;
                                                        arrayList8 = arrayList;
                                                    }
                                                }
                                                arrayList = arrayList8;
                                                i32 = i26;
                                                i27 = i28;
                                                i26 = i32;
                                                arrayList8 = arrayList;
                                            }
                                            i25 = i26;
                                        }
                                        int i29 = 0;
                                        boolean z = false;
                                        while (i29 < size10) {
                                            if (!excludedCores.contains(Integer.valueOf(i29))) {
                                                ArrayList arrayList9 = arrayListArr2[i29];
                                                if (arrayList9.isEmpty()) {
                                                    String format = String.format("C%-2d  --    --    --    --\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29)}, 1));
                                                    xk1.z(format, "format(format, *args)");
                                                    sb7.append(format);
                                                } else {
                                                    i22 = size10;
                                                    y00Var2 = y00Var3;
                                                    arrayListArr = arrayListArr2;
                                                    String format2 = String.format(" %-2d  %4.2f  %4.2f  %4.2f  %4.2f\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29), Double.valueOf(ww.s2(arrayList9)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.1d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.5d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.95d))}, 5));
                                                    xk1.z(format2, "format(format, *args)");
                                                    sb7.append(format2);
                                                    z = true;
                                                    i29++;
                                                    size10 = i22;
                                                    arrayListArr2 = arrayListArr;
                                                    y00Var3 = y00Var2;
                                                }
                                            }
                                            i22 = size10;
                                            y00Var2 = y00Var3;
                                            arrayListArr = arrayListArr2;
                                            i29++;
                                            size10 = i22;
                                            arrayListArr2 = arrayListArr;
                                            y00Var3 = y00Var2;
                                        }
                                        y00Var = y00Var3;
                                        if (!z) {
                                            sb7.setLength(0);
                                            sb7.append("No valid IPC samples");
                                        }
                                    } else {
                                        y00Var = y00Var3;
                                        for (int i30 = 0; i30 < size7; i30++) {
                                            sb7.append("CPU" + i30 + "   " + (numArr3[i30].intValue() / size9) + "\n");
                                        }
                                    }
                                    WeakHashMap weakHashMap5 = jq1.f289a;
                                    ImageView imageView5 = (ImageView) gu1Var3.a(ActivityFpsSession.R0[65]);
                                    String sb8 = sb7.toString();
                                    xk1.z(sb8, str9);
                                    String obj4 = am1.E2(sb8).toString();
                                    xk1.A(obj4, str8);
                                    SpannableString spannableString9 = new SpannableString(obj4);
                                    int i31 = Build.VERSION.SDK_INT;
                                    if (i31 >= 28) {
                                        str2 = "/system/fonts/DroidSansMono.ttf";
                                        File file9 = new File(str2);
                                        typefaceSpan7 = b0.m(file9.exists() ? Typeface.createFromFile(file9) : Typeface.MONOSPACE);
                                        str22 = "monospace";
                                    } else {
                                        str2 = "/system/fonts/DroidSansMono.ttf";
                                        str22 = "monospace";
                                        typefaceSpan7 = new TypefaceSpan(str22);
                                    }
                                    spannableString9.setSpan(typefaceSpan7, 0, obj4.length(), 18);
                                    String str10 = displayMode == y00Var ? "CPU  AVG   P10   P50   P95" : "CPU    AVG";
                                    SpannableString spannableString10 = new SpannableString(str10);
                                    if (i31 >= 28) {
                                        File file10 = new File(str2);
                                        typefaceSpan8 = b0.m(file10.exists() ? Typeface.createFromFile(file10) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan8 = new TypefaceSpan(str22);
                                    }
                                    spannableString10.setSpan(typefaceSpan8, 0, str10.length(), 18);
                                    nv1.S(imageView5, spannableString9, spannableString10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                final int i6 = 4;
                ((ImageView) activityFpsSession.e0.a(ex0VarArr[65])).setOnClickListener(new View.OnClickListener(activityFpsSession) { // from class: a.z8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = activityFpsSession;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TypefaceSpan typefaceSpan;
                        TypefaceSpan typefaceSpan2;
                        TypefaceSpan typefaceSpan3;
                        TypefaceSpan typefaceSpan4;
                        TypefaceSpan typefaceSpan5;
                        TypefaceSpan typefaceSpan6;
                        y00 y00Var;
                        String str2;
                        TypefaceSpan typefaceSpan7;
                        String str22;
                        TypefaceSpan typefaceSpan8;
                        int i22;
                        y00 y00Var2;
                        ArrayList[] arrayListArr;
                        ArrayList arrayList;
                        int i32;
                        Integer num;
                        Integer num2;
                        TypefaceSpan typefaceSpan9;
                        TypefaceSpan typefaceSpan10;
                        int i42 = i6;
                        String str3 = "text";
                        String str4 = "text.toString()";
                        long j2 = j;
                        ActivityFpsSession activityFpsSession2 = this.d;
                        switch (i42) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                xk1.z(view, "it");
                                xk1.y1(activityFpsSession2, view, R.menu.menu_fps_clip, new d9(activityFpsSession2, j2, 0));
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList v = activityFpsSession2.M0.v(j2);
                                int size = ((ArrayList) ww.w2(v)).size();
                                Float[] fArr = new Float[size];
                                for (int i52 = 0; i52 < size; i52++) {
                                    fArr[i52] = Float.valueOf(0.0f);
                                }
                                Iterator it2 = v.iterator();
                                while (it2.hasNext()) {
                                    ArrayList arrayList2 = (ArrayList) it2.next();
                                    xk1.z(arrayList2, "row");
                                    Iterator it22 = ww.T2(arrayList2).iterator();
                                    while (it22.hasNext()) {
                                        av0 av0Var = (av0) it22.next();
                                        Iterator it3 = it2;
                                        int i62 = av0Var.f31a;
                                        fArr[i62] = Float.valueOf(((Number) av0Var.b).floatValue() + fArr[i62].floatValue());
                                        it2 = it3;
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                int size2 = v.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    sb.append("CPU" + i7 + "   " + ((int) (fArr[i7].floatValue() / size2)) + "\n");
                                }
                                WeakHashMap weakHashMap = jq1.f289a;
                                ImageView imageView = (ImageView) activityFpsSession2.N.a(ActivityFpsSession.R0[44]);
                                String sb2 = sb.toString();
                                xk1.z(sb2, "text.toString()");
                                String obj = am1.E2(sb2).toString();
                                xk1.A(obj, "text");
                                SpannableString spannableString3 = new SpannableString(obj);
                                int i8 = Build.VERSION.SDK_INT;
                                if (i8 >= 28) {
                                    File file = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan = new TypefaceSpan("monospace");
                                }
                                spannableString3.setSpan(typefaceSpan, 0, obj.length(), 18);
                                SpannableString spannableString22 = new SpannableString("CPU    AVG");
                                if (i8 >= 28) {
                                    File file2 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan2 = new TypefaceSpan("monospace");
                                }
                                spannableString22.setSpan(typefaceSpan2, 0, 10, 18);
                                nv1.S(imageView, spannableString3, spannableString22);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList t = activityFpsSession2.M0.t(j2);
                                int size3 = ((ArrayList) ww.w2(t)).size();
                                Integer[] numArr = new Integer[size3];
                                for (int i9 = 0; i9 < size3; i9++) {
                                    numArr[i9] = 0;
                                }
                                Iterator it4 = t.iterator();
                                while (it4.hasNext()) {
                                    ArrayList arrayList3 = (ArrayList) it4.next();
                                    xk1.z(arrayList3, "row");
                                    Iterator it5 = ww.T2(arrayList3).iterator();
                                    while (it5.hasNext()) {
                                        av0 av0Var2 = (av0) it5.next();
                                        Iterator it6 = it4;
                                        int i10 = av0Var2.f31a;
                                        numArr[i10] = Integer.valueOf(((Number) av0Var2.b).intValue() + numArr[i10].intValue());
                                        it4 = it6;
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder();
                                int size4 = t.size();
                                for (int i11 = 0; i11 < size3; i11++) {
                                    sb3.append("CPU" + i11 + "   " + (numArr[i11].intValue() / size4) + "\n");
                                }
                                WeakHashMap weakHashMap2 = jq1.f289a;
                                ImageView imageView2 = (ImageView) activityFpsSession2.R.a(ActivityFpsSession.R0[50]);
                                String sb4 = sb3.toString();
                                xk1.z(sb4, "text.toString()");
                                String obj2 = am1.E2(sb4).toString();
                                xk1.A(obj2, "text");
                                SpannableString spannableString32 = new SpannableString(obj2);
                                int i12 = Build.VERSION.SDK_INT;
                                if (i12 >= 28) {
                                    File file3 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan3 = new TypefaceSpan("monospace");
                                }
                                spannableString32.setSpan(typefaceSpan3, 0, obj2.length(), 18);
                                SpannableString spannableString4 = new SpannableString("CPU    AVG");
                                if (i12 >= 28) {
                                    File file4 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan4 = b0.m(file4.exists() ? Typeface.createFromFile(file4) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan4 = new TypefaceSpan("monospace");
                                }
                                spannableString4.setSpan(typefaceSpan4, 0, 10, 18);
                                nv1.S(imageView2, spannableString32, spannableString4);
                                break;
                            case 3:
                                ex0[] ex0VarArr5 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                ArrayList s = activityFpsSession2.M0.s(j2);
                                int size5 = ((ArrayList) ww.w2(s)).size();
                                Integer[] numArr2 = new Integer[size5];
                                for (int i13 = 0; i13 < size5; i13++) {
                                    numArr2[i13] = 0;
                                }
                                Iterator it7 = s.iterator();
                                while (it7.hasNext()) {
                                    ArrayList arrayList4 = (ArrayList) it7.next();
                                    xk1.z(arrayList4, "row");
                                    Iterator it8 = ww.T2(arrayList4).iterator();
                                    while (it8.hasNext()) {
                                        av0 av0Var3 = (av0) it8.next();
                                        int i14 = av0Var3.f31a;
                                        numArr2[i14] = Integer.valueOf(((Number) av0Var3.b).intValue() + numArr2[i14].intValue());
                                    }
                                }
                                StringBuilder sb5 = new StringBuilder();
                                int size6 = s.size();
                                for (int i15 = 0; i15 < size5; i15++) {
                                    sb5.append("CPU" + i15 + "   " + (numArr2[i15].intValue() / size6) + "\n");
                                }
                                WeakHashMap weakHashMap3 = jq1.f289a;
                                ImageView imageView3 = (ImageView) activityFpsSession2.Y.a(ActivityFpsSession.R0[58]);
                                String sb6 = sb5.toString();
                                xk1.z(sb6, "text.toString()");
                                String obj3 = am1.E2(sb6).toString();
                                xk1.A(obj3, "text");
                                SpannableString spannableString5 = new SpannableString(obj3);
                                int i16 = Build.VERSION.SDK_INT;
                                if (i16 >= 28) {
                                    File file5 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan5 = b0.m(file5.exists() ? Typeface.createFromFile(file5) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan5 = new TypefaceSpan("monospace");
                                }
                                spannableString5.setSpan(typefaceSpan5, 0, obj3.length(), 18);
                                SpannableString spannableString6 = new SpannableString("CPU    AVG");
                                if (i16 >= 28) {
                                    File file6 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan6 = b0.m(file6.exists() ? Typeface.createFromFile(file6) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan6 = new TypefaceSpan("monospace");
                                }
                                spannableString6.setSpan(typefaceSpan6, 0, 10, 18);
                                nv1.S(imageView3, spannableString5, spannableString6);
                                break;
                            default:
                                ex0[] ex0VarArr6 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession2, "this$0");
                                h81 h81Var = activityFpsSession2.M0;
                                ArrayList u = h81Var.u(j2);
                                ArrayList s2 = h81Var.s(j2);
                                y00 displayMode = activityFpsSession2.v().getDisplayMode();
                                boolean isEmpty = u.isEmpty();
                                y00 y00Var3 = y00.d;
                                gu1 gu1Var3 = activityFpsSession2.e0;
                                if (isEmpty) {
                                    WeakHashMap weakHashMap4 = jq1.f289a;
                                    ImageView imageView4 = (ImageView) gu1Var3.a(ActivityFpsSession.R0[65]);
                                    SpannableString spannableString7 = new SpannableString("No data");
                                    int i17 = Build.VERSION.SDK_INT;
                                    if (i17 >= 28) {
                                        File file7 = new File("/system/fonts/DroidSansMono.ttf");
                                        typefaceSpan9 = b0.m(file7.exists() ? Typeface.createFromFile(file7) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan9 = new TypefaceSpan("monospace");
                                    }
                                    spannableString7.setSpan(typefaceSpan9, 0, 7, 18);
                                    String str5 = displayMode == y00Var3 ? "IPC Distribution" : "CPU    AVG";
                                    SpannableString spannableString8 = new SpannableString(str5);
                                    if (i17 >= 28) {
                                        File file8 = new File("/system/fonts/DroidSansMono.ttf");
                                        typefaceSpan10 = b0.m(file8.exists() ? Typeface.createFromFile(file8) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan10 = new TypefaceSpan("monospace");
                                    }
                                    spannableString8.setSpan(typefaceSpan10, 0, str5.length(), 18);
                                    nv1.S(imageView4, spannableString7, spannableString8);
                                    break;
                                } else {
                                    int size7 = ((ArrayList) ww.w2(u)).size();
                                    Integer[] numArr3 = new Integer[size7];
                                    for (int i18 = 0; i18 < size7; i18++) {
                                        numArr3[i18] = 0;
                                    }
                                    int size8 = ((ArrayList) ww.w2(u)).size();
                                    Integer[] numArr4 = new Integer[size8];
                                    for (int i19 = 0; i19 < size8; i19++) {
                                        numArr4[i19] = 0;
                                    }
                                    Iterator it9 = u.iterator();
                                    int i20 = 0;
                                    while (it9.hasNext()) {
                                        int i21 = i20 + 1;
                                        ArrayList arrayList5 = (ArrayList) it9.next();
                                        ArrayList arrayList6 = (ArrayList) ww.z2(s2, i20);
                                        Iterator it10 = ww.T2(arrayList5).iterator();
                                        while (it10.hasNext()) {
                                            Iterator it11 = it9;
                                            av0 av0Var4 = (av0) it10.next();
                                            String str6 = str3;
                                            int i222 = av0Var4.f31a;
                                            String str7 = str4;
                                            numArr3[i222] = Integer.valueOf(((Number) av0Var4.b).intValue() + numArr3[i222].intValue());
                                            int i23 = av0Var4.f31a;
                                            numArr4[i23] = Integer.valueOf(numArr4[i23].intValue() + ((arrayList6 == null || (num2 = (Integer) ww.z2(arrayList6, i23)) == null) ? 0 : num2.intValue()));
                                            str3 = str6;
                                            it9 = it11;
                                            str4 = str7;
                                        }
                                        i20 = i21;
                                    }
                                    String str8 = str3;
                                    String str9 = str4;
                                    StringBuilder sb7 = new StringBuilder();
                                    int size9 = u.size();
                                    if (displayMode == y00Var3) {
                                        ArrayList<Integer> excludedCores = activityFpsSession2.v().getExcludedCores();
                                        int size10 = ((ArrayList) ww.w2(u)).size();
                                        ArrayList[] arrayListArr2 = new ArrayList[size10];
                                        for (int i24 = 0; i24 < size10; i24++) {
                                            arrayListArr2[i24] = new ArrayList();
                                        }
                                        Iterator it12 = u.iterator();
                                        int i25 = 0;
                                        while (it12.hasNext()) {
                                            int i26 = i25 + 1;
                                            ArrayList arrayList7 = (ArrayList) it12.next();
                                            ArrayList arrayList8 = (ArrayList) ww.z2(s2, i25);
                                            Iterator it13 = arrayList7.iterator();
                                            int i27 = 0;
                                            while (it13.hasNext()) {
                                                int i28 = i27 + 1;
                                                int intValue = ((Number) it13.next()).intValue();
                                                if (!excludedCores.contains(Integer.valueOf(i27))) {
                                                    int intValue2 = (arrayList8 == null || (num = (Integer) ww.z2(arrayList8, i27)) == null) ? 0 : num.intValue();
                                                    if (intValue2 > 0) {
                                                        arrayList = arrayList8;
                                                        i32 = i26;
                                                        arrayListArr2[i27].add(Double.valueOf(intValue / intValue2));
                                                        i27 = i28;
                                                        i26 = i32;
                                                        arrayList8 = arrayList;
                                                    }
                                                }
                                                arrayList = arrayList8;
                                                i32 = i26;
                                                i27 = i28;
                                                i26 = i32;
                                                arrayList8 = arrayList;
                                            }
                                            i25 = i26;
                                        }
                                        int i29 = 0;
                                        boolean z = false;
                                        while (i29 < size10) {
                                            if (!excludedCores.contains(Integer.valueOf(i29))) {
                                                ArrayList arrayList9 = arrayListArr2[i29];
                                                if (arrayList9.isEmpty()) {
                                                    String format = String.format("C%-2d  --    --    --    --\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29)}, 1));
                                                    xk1.z(format, "format(format, *args)");
                                                    sb7.append(format);
                                                } else {
                                                    i22 = size10;
                                                    y00Var2 = y00Var3;
                                                    arrayListArr = arrayListArr2;
                                                    String format2 = String.format(" %-2d  %4.2f  %4.2f  %4.2f  %4.2f\n", Arrays.copyOf(new Object[]{Integer.valueOf(i29), Double.valueOf(ww.s2(arrayList9)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.1d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.5d)), Double.valueOf(ActivityFpsSession.s(arrayList9, 0.95d))}, 5));
                                                    xk1.z(format2, "format(format, *args)");
                                                    sb7.append(format2);
                                                    z = true;
                                                    i29++;
                                                    size10 = i22;
                                                    arrayListArr2 = arrayListArr;
                                                    y00Var3 = y00Var2;
                                                }
                                            }
                                            i22 = size10;
                                            y00Var2 = y00Var3;
                                            arrayListArr = arrayListArr2;
                                            i29++;
                                            size10 = i22;
                                            arrayListArr2 = arrayListArr;
                                            y00Var3 = y00Var2;
                                        }
                                        y00Var = y00Var3;
                                        if (!z) {
                                            sb7.setLength(0);
                                            sb7.append("No valid IPC samples");
                                        }
                                    } else {
                                        y00Var = y00Var3;
                                        for (int i30 = 0; i30 < size7; i30++) {
                                            sb7.append("CPU" + i30 + "   " + (numArr3[i30].intValue() / size9) + "\n");
                                        }
                                    }
                                    WeakHashMap weakHashMap5 = jq1.f289a;
                                    ImageView imageView5 = (ImageView) gu1Var3.a(ActivityFpsSession.R0[65]);
                                    String sb8 = sb7.toString();
                                    xk1.z(sb8, str9);
                                    String obj4 = am1.E2(sb8).toString();
                                    xk1.A(obj4, str8);
                                    SpannableString spannableString9 = new SpannableString(obj4);
                                    int i31 = Build.VERSION.SDK_INT;
                                    if (i31 >= 28) {
                                        str2 = "/system/fonts/DroidSansMono.ttf";
                                        File file9 = new File(str2);
                                        typefaceSpan7 = b0.m(file9.exists() ? Typeface.createFromFile(file9) : Typeface.MONOSPACE);
                                        str22 = "monospace";
                                    } else {
                                        str2 = "/system/fonts/DroidSansMono.ttf";
                                        str22 = "monospace";
                                        typefaceSpan7 = new TypefaceSpan(str22);
                                    }
                                    spannableString9.setSpan(typefaceSpan7, 0, obj4.length(), 18);
                                    String str10 = displayMode == y00Var ? "CPU  AVG   P10   P50   P95" : "CPU    AVG";
                                    SpannableString spannableString10 = new SpannableString(str10);
                                    if (i31 >= 28) {
                                        File file10 = new File(str2);
                                        typefaceSpan8 = b0.m(file10.exists() ? Typeface.createFromFile(file10) : Typeface.MONOSPACE);
                                    } else {
                                        typefaceSpan8 = new TypefaceSpan(str22);
                                    }
                                    spannableString10.setSpan(typefaceSpan8, 0, str10.length(), 18);
                                    nv1.S(imageView5, spannableString9, spannableString10);
                                    break;
                                }
                                break;
                        }
                    }
                });
                ((ImageView) activityFpsSession.c0.a(ex0VarArr[63])).setOnClickListener(new zj(activityFpsSession, 16, wf1Var));
                CpuFrequencyView t = activityFpsSession.t();
                ArrayList<Integer> colors2 = t.getColors();
                xk1.z(t.getClusters(), str);
                int i7 = 0;
                for (Iterator it2 = r3.iterator(); it2.hasNext(); it2 = it2) {
                    Object next = it2.next();
                    int i8 = i7 + 1;
                    if (i7 < 0) {
                        xk1.A1();
                        throw null;
                    }
                    String[] strArr = (String[]) next;
                    String str2 = strArr.length > 1 ? "■ CPU " + sq.d2(strArr) + "~" + sq.h2(strArr) + "  " : "■ CPU " + sq.d2(strArr) + "  ";
                    TextView textView3 = (TextView) activityFpsSession.W.a(ex0VarArr[55]);
                    SpannableString spannableString3 = new SpannableString(str2);
                    Integer num = colors2.get(i7);
                    xk1.z(num, "colors.get(cIndex)");
                    spannableString3.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableString3.length(), 33);
                    textView3.append(spannableString3);
                    i7 = i8;
                }
                ((EditText) activityFpsSession.p.a(ex0VarArr[13])).addTextChangedListener(new yi1(3, new d9(activityFpsSession, j, 1)));
                return;
            }
            Object next2 = it.next();
            int i9 = i4 + 1;
            if (i4 < 0) {
                xk1.A1();
                throw null;
            }
            String[] strArr2 = (String[]) next2;
            Iterator it3 = it;
            String str3 = str;
            String str4 = strArr2.length > 1 ? "■ CPU " + sq.d2(strArr2) + "~" + sq.h2(strArr2) + "  " : "■ CPU " + sq.d2(strArr2) + "  ";
            TextView textView4 = (TextView) gu1Var.a(ex0VarArr[47]);
            SpannableString spannableString4 = new SpannableString(str4);
            Integer num2 = colors.get(i4);
            xk1.z(num2, "colors.get(cIndex)");
            spannableString4.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString4.length(), 33);
            textView4.append(spannableString4);
            TextView textView5 = (TextView) gu1Var2.a(ex0VarArr[60]);
            SpannableString spannableString5 = new SpannableString(str4);
            Integer num3 = colors.get(i4);
            xk1.z(num3, "colors.get(cIndex)");
            spannableString5.setSpan(new ForegroundColorSpan(num3.intValue()), 0, spannableString5.length(), 33);
            textView5.append(spannableString5);
            TextView textView6 = (TextView) activityFpsSession.g0.a(ex0VarArr[67]);
            SpannableString spannableString6 = new SpannableString(str4);
            Integer num4 = colors.get(i4);
            xk1.z(num4, "colors.get(cIndex)");
            spannableString6.setSpan(new ForegroundColorSpan(num4.intValue()), 0, spannableString6.length(), 33);
            textView6.append(spannableString6);
            i4 = i9;
            it = it3;
            str = str3;
            gu1Var = gu1Var;
        }
    }

    public static final void q(ActivityFpsSession activityFpsSession, lr0 lr0Var) {
        activityFpsSession.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            lr0Var.b();
            return;
        }
        if (gz.a(activityFpsSession, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            lr0Var.b();
            return;
        }
        activityFpsSession.P0 = lr0Var;
        activityFpsSession.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 17);
        fq fqVar = Scene.e;
        String string = activityFpsSession.getString(R.string.kr_write_external_storage);
        xk1.z(string, "getString(R.string.kr_write_external_storage)");
        nv1.Y(string, 0);
    }

    public static final double s(ArrayList arrayList, double d) {
        if (arrayList.isEmpty()) {
            return 0.0d;
        }
        return ((Number) ww.K2(arrayList).get(xk1.F((int) ((r2.size() - 1) * d), 0, r2.size() - 1))).doubleValue();
    }

    public final LinearLayout A() {
        return (LinearLayout) this.h.a(R0[5]);
    }

    public final String B(long j) {
        h81 h81Var = this.M0;
        FpsWatchSession o = h81Var.o(j);
        String str = o != null ? o.cloudId : null;
        if (str != null && str.length() != 0) {
            mh1 mh1Var = new mh1();
            try {
                String concat = ga1.j().concat("/pvp/user-report-url");
                lh1 lh1Var = new lh1(str, 1);
                xw0 xw0Var = new xw0();
                lh1Var.i(xw0Var);
                String jw0Var = xw0Var.toString();
                xk1.z(jw0Var, "id: String): String? {\n …\n            }.toString()");
                return mh1Var.k(concat, jw0Var);
            } catch (Exception e) {
                e.getMessage();
                return null;
            }
        }
        long K = h81Var.K(j);
        if (K > 0) {
            FpsWatchSession o2 = h81Var.o(K);
            String str2 = o2 != null ? o2.cloudId : null;
            if (str2 == null || str2.length() == 0) {
                y61 o3 = new mh1().o(h81Var.c(K));
                if (o3 != null) {
                    h81Var.U(K, (String) o3.c);
                }
            }
        }
        y61 o4 = new mh1().o(h81Var.c(j));
        if (o4 == null) {
            return null;
        }
        h81Var.U(j, (String) o4.c);
        return (String) o4.d;
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x05dc, code lost:
    
        if (a.xk1.g(r3, "") != false) goto L91;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0605  */
    /* JADX WARN: Type inference failed for: r0v132, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        final int i;
        Configuration configuration;
        Bundle extras;
        int i2;
        String str;
        int i3;
        char c;
        int parseInt;
        long parseLong;
        String str2;
        String str3;
        super.onCreate(bundle);
        setContentView(R.layout.activity_fps_session);
        setBackArrow();
        setTitle(R.string.menu_fps_chart);
        FpsDataView z = z();
        kv kvVar = this.Q0;
        z.setTooltipGroup(kvVar);
        ex0[] ex0VarArr = R0;
        ex0 ex0Var = ex0VarArr[35];
        gu1 gu1Var = this.H;
        ((FpsJankView) gu1Var.a(ex0Var)).setTooltipGroup(kvVar);
        ex0 ex0Var2 = ex0VarArr[40];
        gu1 gu1Var2 = this.L;
        ((FrameTimeView) gu1Var2.a(ex0Var2)).setTooltipGroup(kvVar);
        w().setTooltipGroup(kvVar);
        t().setTooltipGroup(kvVar);
        ex0 ex0Var3 = ex0VarArr[59];
        gu1 gu1Var3 = this.Z;
        ((CpuCyclesView) gu1Var3.a(ex0Var3)).setTooltipGroup(kvVar);
        v().setTooltipGroup(kvVar);
        ex0 ex0Var4 = ex0VarArr[72];
        gu1 gu1Var4 = this.k0;
        ((GpuLoadView) gu1Var4.a(ex0Var4)).setTooltipGroup(kvVar);
        ex0 ex0Var5 = ex0VarArr[82];
        gu1 gu1Var5 = this.s0;
        ((BatteryIOView) gu1Var5.a(ex0Var5)).setTooltipGroup(kvVar);
        ((PowerView) this.z0.a(ex0VarArr[91])).setTooltipGroup(kvVar);
        ((DDRView) this.n0.a(ex0VarArr[76])).setTooltipGroup(kvVar);
        ((CpuTemperatureView) this.E0.a(ex0VarArr[98])).setTooltipGroup(kvVar);
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            i = 1;
            configuration = null;
        } else {
            final long j = extras.getLong("sessionId");
            final String string = extras.getString("appName");
            final long j2 = extras.getLong("beginTime");
            String string2 = extras.containsKey("packageName") ? extras.getString("packageName") : null;
            String str4 = (string == null || string.length() == 0) ? string2 == null ? "" : string2 : string;
            this.N0 = str4;
            setTitle((CharSequence) ww.w2(am1.w2(str4, new String[]{":", "-", "：", "·"}, 0, 6)));
            z30 z30Var = za0.b;
            q30.K0(q30.b(z30Var), null, new f9(2, null), 3);
            final FpsWatchSession fpsWatchSession = new FpsWatchSession();
            fpsWatchSession.sessionId = Long.valueOf(j);
            fpsWatchSession.appName = string;
            fpsWatchSession.packageName = string2;
            Long valueOf = Long.valueOf(j2);
            fpsWatchSession.beginTime = valueOf;
            xk1.z(valueOf, "item.beginTime");
            String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(valueOf.longValue()));
            xk1.z(format, "SimpleDateFormat(\"yyyy-M…d HH:mm:ss\").format(time)");
            ((ImageView) this.g.a(ex0VarArr[4])).setOnClickListener(new vh(this, fpsWatchSession, format, 10));
            if (fpsWatchSession.duration > 3600) {
                ((ImageView) this.e.a(ex0VarArr[2])).setVisibility(8);
                i2 = 3;
                ((ImageView) this.f.a(ex0VarArr[3])).setVisibility(8);
            } else {
                i2 = 3;
                final int i4 = 0;
                ((ImageView) this.f.a(ex0VarArr[3])).setOnClickListener(new View.OnClickListener(this) { // from class: a.w8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        i11 a2;
                        int i5 = i4;
                        int i6 = 1;
                        FpsWatchSession fpsWatchSession2 = fpsWatchSession;
                        ActivityFpsSession activityFpsSession = this.d;
                        switch (i5) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.A(fpsWatchSession2, "$item");
                                Long l = fpsWatchSession2.sessionId;
                                xk1.z(l, "item.sessionId");
                                String B = activityFpsSession.B(l.longValue());
                                if (B == null) {
                                    fq fqVar = Scene.e;
                                    String string3 = activityFpsSession.getString(R.string.fps_share_fail);
                                    xk1.z(string3, "getString(R.string.fps_share_fail)");
                                    nv1.Y(string3, 0);
                                    break;
                                } else {
                                    Intent intent2 = new Intent();
                                    intent2.setAction("android.intent.action.SEND");
                                    String string4 = activityFpsSession.getString(R.string.share_pvp_link);
                                    xk1.z(string4, "getString(R.string.share_pvp_link)");
                                    intent2.putExtra("android.intent.extra.TEXT", dl1.m(new Object[]{B}, 1, string4, "format(format, *args)"));
                                    intent2.setType("text/plain");
                                    activityFpsSession.startActivity(intent2);
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.A(fpsWatchSession2, "$item");
                                sd1 sd1Var = new sd1("\\d{16}");
                                String str5 = null;
                                View inflate = LayoutInflater.from(activityFpsSession).inflate(R.layout.dialog_pk_target, (ViewGroup) null);
                                EditText editText = (EditText) inflate.findViewById(R.id.input);
                                Long l2 = fpsWatchSession2.sessionId;
                                xk1.z(l2, "item.sessionId");
                                String B2 = activityFpsSession.B(l2.longValue());
                                if (B2 != null && (a2 = sd1Var.a(0, B2)) != null) {
                                    str5 = a2.a();
                                }
                                String str6 = str5;
                                int i7 = w80.f674a;
                                u80 m = nv1.m(activityFpsSession, inflate, true);
                                ((TextView) inflate.findViewById(R.id.id)).setText(str6);
                                inflate.findViewById(R.id.copy).setOnClickListener(new zj(activityFpsSession, 17, str6));
                                inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, i6));
                                ef1 ef1Var = new ef1(str6, activityFpsSession, 6);
                                inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(editText, sd1Var, m, activityFpsSession, str6));
                                inflate.findViewById(R.id.local_record).setOnClickListener(new a9(m, activityFpsSession, fpsWatchSession2, ef1Var, sd1Var));
                                break;
                        }
                    }
                });
                final int i5 = 1;
                ((ImageView) this.e.a(ex0VarArr[2])).setOnClickListener(new View.OnClickListener(this) { // from class: a.w8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        i11 a2;
                        int i52 = i5;
                        int i6 = 1;
                        FpsWatchSession fpsWatchSession2 = fpsWatchSession;
                        ActivityFpsSession activityFpsSession = this.d;
                        switch (i52) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.A(fpsWatchSession2, "$item");
                                Long l = fpsWatchSession2.sessionId;
                                xk1.z(l, "item.sessionId");
                                String B = activityFpsSession.B(l.longValue());
                                if (B == null) {
                                    fq fqVar = Scene.e;
                                    String string3 = activityFpsSession.getString(R.string.fps_share_fail);
                                    xk1.z(string3, "getString(R.string.fps_share_fail)");
                                    nv1.Y(string3, 0);
                                    break;
                                } else {
                                    Intent intent2 = new Intent();
                                    intent2.setAction("android.intent.action.SEND");
                                    String string4 = activityFpsSession.getString(R.string.share_pvp_link);
                                    xk1.z(string4, "getString(R.string.share_pvp_link)");
                                    intent2.putExtra("android.intent.extra.TEXT", dl1.m(new Object[]{B}, 1, string4, "format(format, *args)"));
                                    intent2.setType("text/plain");
                                    activityFpsSession.startActivity(intent2);
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.A(fpsWatchSession2, "$item");
                                sd1 sd1Var = new sd1("\\d{16}");
                                String str5 = null;
                                View inflate = LayoutInflater.from(activityFpsSession).inflate(R.layout.dialog_pk_target, (ViewGroup) null);
                                EditText editText = (EditText) inflate.findViewById(R.id.input);
                                Long l2 = fpsWatchSession2.sessionId;
                                xk1.z(l2, "item.sessionId");
                                String B2 = activityFpsSession.B(l2.longValue());
                                if (B2 != null && (a2 = sd1Var.a(0, B2)) != null) {
                                    str5 = a2.a();
                                }
                                String str6 = str5;
                                int i7 = w80.f674a;
                                u80 m = nv1.m(activityFpsSession, inflate, true);
                                ((TextView) inflate.findViewById(R.id.id)).setText(str6);
                                inflate.findViewById(R.id.copy).setOnClickListener(new zj(activityFpsSession, 17, str6));
                                inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, i6));
                                ef1 ef1Var = new ef1(str6, activityFpsSession, 6);
                                inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(editText, sd1Var, m, activityFpsSession, str6));
                                inflate.findViewById(R.id.local_record).setOnClickListener(new a9(m, activityFpsSession, fpsWatchSession2, ef1Var, sd1Var));
                                break;
                        }
                    }
                });
            }
            mj1 mj1Var = new mj1("Info", "info");
            mj1Var.e = (BlurViewLinearLayout) this.k.a(ex0VarArr[8]);
            mj1 mj1Var2 = new mj1("Jank", "jank");
            mj1Var2.e = (BlurViewRelativeLayout) this.G.a(ex0VarArr[33]);
            mj1 mj1Var3 = new mj1("Frame Time", "ft");
            mj1Var3.e = (BlurViewRelativeLayout) this.K.a(ex0VarArr[38]);
            mj1 mj1Var4 = new mj1("Power", "power");
            mj1Var4.e = (FrameLayout) this.o0.a(ex0VarArr[77]);
            mj1 mj1Var5 = new mj1("Shell Logs", "shell");
            ex0 ex0Var6 = ex0VarArr[102];
            gu1 gu1Var6 = this.I0;
            mj1Var5.e = (ViewGroup) gu1Var6.a(ex0Var6);
            ArrayList h = xk1.h(mj1Var, mj1Var2, mj1Var3, mj1Var4, mj1Var5);
            f30 f30Var = f30.f142a;
            boolean g = xk1.g(f30.u(), "root");
            gu1 gu1Var7 = this.l0;
            if (g) {
                mj1 mj1Var6 = new mj1("DDR", "ddr");
                mj1Var6.e = (BlurViewRelativeLayout) gu1Var7.a(ex0VarArr[73]);
                h.add(mj1Var6);
                str = "DDR";
                mj1 mj1Var7 = new mj1("GPU", "gpu");
                mj1Var7.e = (BlurViewRelativeLayout) this.h0.a(ex0VarArr[68]);
                h.add(mj1Var7);
                mj1 mj1Var8 = new mj1("CPU temperature", "cpu_t");
                mj1Var8.e = (BlurViewRelativeLayout) this.D0.a(ex0VarArr[96]);
                h.add(mj1Var8);
                mj1 mj1Var9 = new mj1("CPU Instructions", "instructions");
                mj1Var9.e = (BlurViewRelativeLayout) this.b0.a(ex0VarArr[61]);
                h.add(mj1Var9);
                mj1 mj1Var10 = new mj1("CPU Cycles", "cycles");
                mj1Var10.e = (BlurViewRelativeLayout) this.X.a(ex0VarArr[56]);
                h.add(mj1Var10);
            } else {
                str = "DDR";
            }
            String str5 = "info,ft,power,ddr,cycles,gpu,cpu_t,shell";
            String str6 = "chart_optional";
            yc0 yc0Var = new yc0(str6, str5, h, 17);
            String str7 = str;
            final String str8 = string2;
            String str9 = ":";
            int i6 = i2;
            ((ImageView) this.d.a(ex0VarArr[1])).setOnClickListener(new a9(str6, str5, h, this, yc0Var, 0));
            final Long l = fpsWatchSession.sessionId;
            q30.K0(q30.b(z30Var), null, new u9(this, l, fpsWatchSession, null), i6);
            String str10 = fpsWatchSession.packageName;
            if (str10 != null && str10.length() != 0) {
                q30.K0(q30.b(za0.f763a), null, new w9(this, fpsWatchSession, null), i6);
            }
            ((TextView) this.r.a(ex0VarArr[15])).setText(ww.B2(am1.w2(format, new String[]{" "}, 0, 6), "\n", null, null, null, 62));
            ((TextView) this.s.a(ex0VarArr[16])).setText(this.N0);
            FpsDataView z2 = z();
            xk1.z(l, "sessionId");
            z2.setSessionId(l.longValue());
            ((BatteryIOView) gu1Var5.a(ex0VarArr[82])).setSessionId(l.longValue());
            ((PowerView) this.z0.a(ex0VarArr[91])).setSessionId(l.longValue());
            ((ImageView) this.r0.a(ex0VarArr[81])).setOnClickListener(new x8(this, 0));
            i = 1;
            ((TextView) this.q0.a(ex0VarArr[80])).setOnClickListener(new x8(this, i));
            ((ImageView) this.y0.a(ex0VarArr[90])).setOnClickListener(new x8(this, 2));
            ((TextView) this.x0.a(ex0VarArr[89])).setOnClickListener(new x8(this, i6));
            w().setSessionId(l.longValue());
            t().setSessionId(l.longValue());
            u().setSessionId(l.longValue());
            ((FpsJankView) gu1Var.a(ex0VarArr[35])).setSessionId(l.longValue());
            ((FrameTimeView) gu1Var2.a(ex0VarArr[40])).setSessionId(l.longValue());
            ((CpuTemperatureView) this.E0.a(ex0VarArr[98])).setSessionId(l.longValue());
            q30.K0(q30.b(z30Var), null, new o9(this, l, null), i6);
            if (xk1.g(f30.u(), "root")) {
                ((GpuLoadView) gu1Var4.a(ex0VarArr[72])).setSessionId(l.longValue());
                final int i7 = 0;
                ((ImageView) this.j0.a(ex0VarArr[71])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TypefaceSpan typefaceSpan;
                        TypefaceSpan typefaceSpan2;
                        TypefaceSpan typefaceSpan3;
                        int i8 = i7;
                        String str11 = "text.toString()";
                        Long l2 = l;
                        ActivityFpsSession activityFpsSession = this.d;
                        switch (i8) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList I = activityFpsSession.M0.I(l2.longValue());
                                Iterator it = I.iterator();
                                double d = 0.0d;
                                int i9 = 0;
                                while (it.hasNext()) {
                                    String str12 = str11;
                                    d += ((Number) it.next()).floatValue();
                                    i9++;
                                    if (i9 < 0) {
                                        throw new ArithmeticException("Count overflow has happened.");
                                    }
                                    str11 = str12;
                                }
                                String str13 = str11;
                                double d2 = i9 == 0 ? Double.NaN : d / i9;
                                Float H2 = ww.H2(I);
                                float floatValue = H2 != null ? H2.floatValue() : 0.0f;
                                Float J2 = ww.J2(I);
                                float floatValue2 = J2 != null ? J2.floatValue() : 0.0f;
                                StringBuilder sb = new StringBuilder();
                                xl1.Y1(sb, "AVG ", Integer.valueOf((int) d2), "%\n");
                                xl1.Y1(sb, "MAX ", Integer.valueOf((int) floatValue), "%\n");
                                xl1.Y1(sb, "MIN ", Integer.valueOf((int) floatValue2), "%");
                                WeakHashMap weakHashMap = jq1.f289a;
                                ImageView imageView = (ImageView) activityFpsSession.j0.a(ActivityFpsSession.R0[71]);
                                String sb2 = sb.toString();
                                xk1.z(sb2, str13);
                                SpannableString spannableString = new SpannableString(sb2);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan = new TypefaceSpan("monospace");
                                }
                                spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                                nv1.S(imageView, spannableString, null);
                                StringBuilder sb3 = new StringBuilder();
                                if (floatValue < 96.0f || sq.Z1(new String[]{"mt6895", "mt6983", "mt6985"}, mz.B())) {
                                    return;
                                }
                                if (floatValue >= 98.0f) {
                                    sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load) + floatValue + "%");
                                } else {
                                    sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load2) + floatValue + "%");
                                }
                                ArrayList arrayList = new ArrayList();
                                Iterator it2 = I.iterator();
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    if (((Number) next).floatValue() > 96.0f) {
                                        arrayList.add(next);
                                    }
                                }
                                sb3.append("    ≥96% " + arrayList.size() + activityFpsSession.getString(R.string.fps_warn_seconds));
                                activityFpsSession.r(sb3);
                                return;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList H = activityFpsSession.M0.H(l2.longValue());
                                double t2 = ww.t2(H);
                                Object obj = (Integer) ww.F2(H);
                                if (obj == null) {
                                    obj = Float.valueOf(0.0f);
                                }
                                Integer num = (Integer) ww.I2(H);
                                int intValue = num != null ? num.intValue() : 0;
                                StringBuilder sb4 = new StringBuilder();
                                xl1.Y1(sb4, "AVG ", Integer.valueOf((int) t2), "\n");
                                xl1.Y1(sb4, "MAX ", obj, "\n");
                                xl1.Y1(sb4, "MIN ", Integer.valueOf(intValue));
                                WeakHashMap weakHashMap2 = jq1.f289a;
                                ImageView imageView2 = (ImageView) activityFpsSession.i0.a(ActivityFpsSession.R0[70]);
                                String sb5 = sb4.toString();
                                xk1.z(sb5, "text.toString()");
                                SpannableString spannableString2 = new SpannableString(sb5);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file2 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan2 = new TypefaceSpan("monospace");
                                }
                                spannableString2.setSpan(typefaceSpan2, 0, sb5.length(), 18);
                                nv1.S(imageView2, spannableString2, null);
                                return;
                            default:
                                ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList A = activityFpsSession.M0.A(l2.longValue());
                                double t22 = ww.t2(A);
                                Integer num2 = (Integer) ww.F2(A);
                                int intValue2 = num2 != null ? num2.intValue() : 0;
                                Integer num3 = (Integer) ww.I2(A);
                                int intValue3 = num3 != null ? num3.intValue() : 0;
                                StringBuilder sb6 = new StringBuilder();
                                xl1.Y1(sb6, "AVG ", Integer.valueOf((int) t22), "\n");
                                xl1.Y1(sb6, "MAX ", Integer.valueOf(intValue2), "\n");
                                xl1.Y1(sb6, "MIN ", Integer.valueOf(intValue3));
                                WeakHashMap weakHashMap3 = jq1.f289a;
                                ImageView imageView3 = (ImageView) activityFpsSession.m0.a(ActivityFpsSession.R0[75]);
                                String sb7 = sb6.toString();
                                xk1.z(sb7, "text.toString()");
                                SpannableString spannableString3 = new SpannableString(sb7);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file3 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan3 = new TypefaceSpan("monospace");
                                }
                                spannableString3.setSpan(typefaceSpan3, 0, sb7.length(), 18);
                                nv1.S(imageView3, spannableString3, null);
                                return;
                        }
                    }
                });
                ((ImageView) this.i0.a(ex0VarArr[70])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y8
                    public final /* synthetic */ ActivityFpsSession d;

                    {
                        this.d = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        TypefaceSpan typefaceSpan;
                        TypefaceSpan typefaceSpan2;
                        TypefaceSpan typefaceSpan3;
                        int i8 = i;
                        String str11 = "text.toString()";
                        Long l2 = l;
                        ActivityFpsSession activityFpsSession = this.d;
                        switch (i8) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList I = activityFpsSession.M0.I(l2.longValue());
                                Iterator it = I.iterator();
                                double d = 0.0d;
                                int i9 = 0;
                                while (it.hasNext()) {
                                    String str12 = str11;
                                    d += ((Number) it.next()).floatValue();
                                    i9++;
                                    if (i9 < 0) {
                                        throw new ArithmeticException("Count overflow has happened.");
                                    }
                                    str11 = str12;
                                }
                                String str13 = str11;
                                double d2 = i9 == 0 ? Double.NaN : d / i9;
                                Float H2 = ww.H2(I);
                                float floatValue = H2 != null ? H2.floatValue() : 0.0f;
                                Float J2 = ww.J2(I);
                                float floatValue2 = J2 != null ? J2.floatValue() : 0.0f;
                                StringBuilder sb = new StringBuilder();
                                xl1.Y1(sb, "AVG ", Integer.valueOf((int) d2), "%\n");
                                xl1.Y1(sb, "MAX ", Integer.valueOf((int) floatValue), "%\n");
                                xl1.Y1(sb, "MIN ", Integer.valueOf((int) floatValue2), "%");
                                WeakHashMap weakHashMap = jq1.f289a;
                                ImageView imageView = (ImageView) activityFpsSession.j0.a(ActivityFpsSession.R0[71]);
                                String sb2 = sb.toString();
                                xk1.z(sb2, str13);
                                SpannableString spannableString = new SpannableString(sb2);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan = new TypefaceSpan("monospace");
                                }
                                spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                                nv1.S(imageView, spannableString, null);
                                StringBuilder sb3 = new StringBuilder();
                                if (floatValue < 96.0f || sq.Z1(new String[]{"mt6895", "mt6983", "mt6985"}, mz.B())) {
                                    return;
                                }
                                if (floatValue >= 98.0f) {
                                    sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load) + floatValue + "%");
                                } else {
                                    sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load2) + floatValue + "%");
                                }
                                ArrayList arrayList = new ArrayList();
                                Iterator it2 = I.iterator();
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    if (((Number) next).floatValue() > 96.0f) {
                                        arrayList.add(next);
                                    }
                                }
                                sb3.append("    ≥96% " + arrayList.size() + activityFpsSession.getString(R.string.fps_warn_seconds));
                                activityFpsSession.r(sb3);
                                return;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList H = activityFpsSession.M0.H(l2.longValue());
                                double t2 = ww.t2(H);
                                Object obj = (Integer) ww.F2(H);
                                if (obj == null) {
                                    obj = Float.valueOf(0.0f);
                                }
                                Integer num = (Integer) ww.I2(H);
                                int intValue = num != null ? num.intValue() : 0;
                                StringBuilder sb4 = new StringBuilder();
                                xl1.Y1(sb4, "AVG ", Integer.valueOf((int) t2), "\n");
                                xl1.Y1(sb4, "MAX ", obj, "\n");
                                xl1.Y1(sb4, "MIN ", Integer.valueOf(intValue));
                                WeakHashMap weakHashMap2 = jq1.f289a;
                                ImageView imageView2 = (ImageView) activityFpsSession.i0.a(ActivityFpsSession.R0[70]);
                                String sb5 = sb4.toString();
                                xk1.z(sb5, "text.toString()");
                                SpannableString spannableString2 = new SpannableString(sb5);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file2 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan2 = new TypefaceSpan("monospace");
                                }
                                spannableString2.setSpan(typefaceSpan2, 0, sb5.length(), 18);
                                nv1.S(imageView2, spannableString2, null);
                                return;
                            default:
                                ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                                xk1.A(activityFpsSession, "this$0");
                                xk1.z(l2, "sessionId");
                                ArrayList A = activityFpsSession.M0.A(l2.longValue());
                                double t22 = ww.t2(A);
                                Integer num2 = (Integer) ww.F2(A);
                                int intValue2 = num2 != null ? num2.intValue() : 0;
                                Integer num3 = (Integer) ww.I2(A);
                                int intValue3 = num3 != null ? num3.intValue() : 0;
                                StringBuilder sb6 = new StringBuilder();
                                xl1.Y1(sb6, "AVG ", Integer.valueOf((int) t22), "\n");
                                xl1.Y1(sb6, "MAX ", Integer.valueOf(intValue2), "\n");
                                xl1.Y1(sb6, "MIN ", Integer.valueOf(intValue3));
                                WeakHashMap weakHashMap3 = jq1.f289a;
                                ImageView imageView3 = (ImageView) activityFpsSession.m0.a(ActivityFpsSession.R0[75]);
                                String sb7 = sb6.toString();
                                xk1.z(sb7, "text.toString()");
                                SpannableString spannableString3 = new SpannableString(sb7);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    File file3 = new File("/system/fonts/DroidSansMono.ttf");
                                    typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                                } else {
                                    typefaceSpan3 = new TypefaceSpan("monospace");
                                }
                                spannableString3.setSpan(typefaceSpan3, 0, sb7.length(), 18);
                                nv1.S(imageView3, spannableString3, null);
                                return;
                        }
                    }
                });
                t10 t10Var = new t10();
                if (t10Var.f) {
                    try {
                        if (t10Var.d) {
                            if (t10Var.f570a == null) {
                                str2 = "";
                                t10Var.f570a = str2;
                                lx0 lx0Var = lx0.f363a;
                                y61 a2 = lx0.a(new String[]{"/sys/kernel/helio-dvfsrc/dvfsrc_dump", "/sys/devices/platform/10012000.dvfsrc/helio-dvfsrc/dvfsrc_dump", "/sys/devices/platform/1c00f000.dvfsrc/1c00f000.dvfsrc:dvfsrc-helper/dvfsrc_dump", "/sys/devices/platform/soc/1c00f000.dvfsrc/helio-dvfsrc/dvfsrc_dump", "/sys/class/devfreq/mtk-dvfsrc-devfreq/cur_freq"});
                                if (a2 != null) {
                                    t10Var.f570a = (String) a2.c;
                                }
                            } else {
                                str2 = "";
                            }
                            if (!xk1.g(t10Var.f570a, str2)) {
                                if (xk1.g(t10Var.f570a, "/sys/class/devfreq/mtk-dvfsrc-devfreq/cur_freq")) {
                                    lx0 lx0Var2 = lx0.f363a;
                                    long j3 = 1000;
                                    parseLong = ((Long.parseLong(lx0.d("/sys/class/devfreq/mtk-dvfsrc-devfreq/cur_freq")) / j3) / j3) / 2;
                                    parseInt = (int) parseLong;
                                    if (parseInt > 0) {
                                        ((DDRView) this.n0.a(ex0VarArr[76])).setSessionId(l.longValue());
                                        final int i8 = 2;
                                        ((ImageView) this.m0.a(ex0VarArr[75])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y8
                                            public final /* synthetic */ ActivityFpsSession d;

                                            {
                                                this.d = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                TypefaceSpan typefaceSpan;
                                                TypefaceSpan typefaceSpan2;
                                                TypefaceSpan typefaceSpan3;
                                                int i82 = i8;
                                                String str11 = "text.toString()";
                                                Long l2 = l;
                                                ActivityFpsSession activityFpsSession = this.d;
                                                switch (i82) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                                                        xk1.A(activityFpsSession, "this$0");
                                                        xk1.z(l2, "sessionId");
                                                        ArrayList I = activityFpsSession.M0.I(l2.longValue());
                                                        Iterator it = I.iterator();
                                                        double d = 0.0d;
                                                        int i9 = 0;
                                                        while (it.hasNext()) {
                                                            String str12 = str11;
                                                            d += ((Number) it.next()).floatValue();
                                                            i9++;
                                                            if (i9 < 0) {
                                                                throw new ArithmeticException("Count overflow has happened.");
                                                            }
                                                            str11 = str12;
                                                        }
                                                        String str13 = str11;
                                                        double d2 = i9 == 0 ? Double.NaN : d / i9;
                                                        Float H2 = ww.H2(I);
                                                        float floatValue = H2 != null ? H2.floatValue() : 0.0f;
                                                        Float J2 = ww.J2(I);
                                                        float floatValue2 = J2 != null ? J2.floatValue() : 0.0f;
                                                        StringBuilder sb = new StringBuilder();
                                                        xl1.Y1(sb, "AVG ", Integer.valueOf((int) d2), "%\n");
                                                        xl1.Y1(sb, "MAX ", Integer.valueOf((int) floatValue), "%\n");
                                                        xl1.Y1(sb, "MIN ", Integer.valueOf((int) floatValue2), "%");
                                                        WeakHashMap weakHashMap = jq1.f289a;
                                                        ImageView imageView = (ImageView) activityFpsSession.j0.a(ActivityFpsSession.R0[71]);
                                                        String sb2 = sb.toString();
                                                        xk1.z(sb2, str13);
                                                        SpannableString spannableString = new SpannableString(sb2);
                                                        if (Build.VERSION.SDK_INT >= 28) {
                                                            File file = new File("/system/fonts/DroidSansMono.ttf");
                                                            typefaceSpan = b0.m(file.exists() ? Typeface.createFromFile(file) : Typeface.MONOSPACE);
                                                        } else {
                                                            typefaceSpan = new TypefaceSpan("monospace");
                                                        }
                                                        spannableString.setSpan(typefaceSpan, 0, sb2.length(), 18);
                                                        nv1.S(imageView, spannableString, null);
                                                        StringBuilder sb3 = new StringBuilder();
                                                        if (floatValue < 96.0f || sq.Z1(new String[]{"mt6895", "mt6983", "mt6985"}, mz.B())) {
                                                            return;
                                                        }
                                                        if (floatValue >= 98.0f) {
                                                            sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load) + floatValue + "%");
                                                        } else {
                                                            sb3.append(activityFpsSession.getString(R.string.fps_warn_gpu_load2) + floatValue + "%");
                                                        }
                                                        ArrayList arrayList = new ArrayList();
                                                        Iterator it2 = I.iterator();
                                                        while (it2.hasNext()) {
                                                            Object next = it2.next();
                                                            if (((Number) next).floatValue() > 96.0f) {
                                                                arrayList.add(next);
                                                            }
                                                        }
                                                        sb3.append("    ≥96% " + arrayList.size() + activityFpsSession.getString(R.string.fps_warn_seconds));
                                                        activityFpsSession.r(sb3);
                                                        return;
                                                    case 1:
                                                        ex0[] ex0VarArr3 = ActivityFpsSession.R0;
                                                        xk1.A(activityFpsSession, "this$0");
                                                        xk1.z(l2, "sessionId");
                                                        ArrayList H = activityFpsSession.M0.H(l2.longValue());
                                                        double t2 = ww.t2(H);
                                                        Object obj = (Integer) ww.F2(H);
                                                        if (obj == null) {
                                                            obj = Float.valueOf(0.0f);
                                                        }
                                                        Integer num = (Integer) ww.I2(H);
                                                        int intValue = num != null ? num.intValue() : 0;
                                                        StringBuilder sb4 = new StringBuilder();
                                                        xl1.Y1(sb4, "AVG ", Integer.valueOf((int) t2), "\n");
                                                        xl1.Y1(sb4, "MAX ", obj, "\n");
                                                        xl1.Y1(sb4, "MIN ", Integer.valueOf(intValue));
                                                        WeakHashMap weakHashMap2 = jq1.f289a;
                                                        ImageView imageView2 = (ImageView) activityFpsSession.i0.a(ActivityFpsSession.R0[70]);
                                                        String sb5 = sb4.toString();
                                                        xk1.z(sb5, "text.toString()");
                                                        SpannableString spannableString2 = new SpannableString(sb5);
                                                        if (Build.VERSION.SDK_INT >= 28) {
                                                            File file2 = new File("/system/fonts/DroidSansMono.ttf");
                                                            typefaceSpan2 = b0.m(file2.exists() ? Typeface.createFromFile(file2) : Typeface.MONOSPACE);
                                                        } else {
                                                            typefaceSpan2 = new TypefaceSpan("monospace");
                                                        }
                                                        spannableString2.setSpan(typefaceSpan2, 0, sb5.length(), 18);
                                                        nv1.S(imageView2, spannableString2, null);
                                                        return;
                                                    default:
                                                        ex0[] ex0VarArr4 = ActivityFpsSession.R0;
                                                        xk1.A(activityFpsSession, "this$0");
                                                        xk1.z(l2, "sessionId");
                                                        ArrayList A = activityFpsSession.M0.A(l2.longValue());
                                                        double t22 = ww.t2(A);
                                                        Integer num2 = (Integer) ww.F2(A);
                                                        int intValue2 = num2 != null ? num2.intValue() : 0;
                                                        Integer num3 = (Integer) ww.I2(A);
                                                        int intValue3 = num3 != null ? num3.intValue() : 0;
                                                        StringBuilder sb6 = new StringBuilder();
                                                        xl1.Y1(sb6, "AVG ", Integer.valueOf((int) t22), "\n");
                                                        xl1.Y1(sb6, "MAX ", Integer.valueOf(intValue2), "\n");
                                                        xl1.Y1(sb6, "MIN ", Integer.valueOf(intValue3));
                                                        WeakHashMap weakHashMap3 = jq1.f289a;
                                                        ImageView imageView3 = (ImageView) activityFpsSession.m0.a(ActivityFpsSession.R0[75]);
                                                        String sb7 = sb6.toString();
                                                        xk1.z(sb7, "text.toString()");
                                                        SpannableString spannableString3 = new SpannableString(sb7);
                                                        if (Build.VERSION.SDK_INT >= 28) {
                                                            File file3 = new File("/system/fonts/DroidSansMono.ttf");
                                                            typefaceSpan3 = b0.m(file3.exists() ? Typeface.createFromFile(file3) : Typeface.MONOSPACE);
                                                        } else {
                                                            typefaceSpan3 = new TypefaceSpan("monospace");
                                                        }
                                                        spannableString3.setSpan(typefaceSpan3, 0, sb7.length(), 18);
                                                        nv1.S(imageView3, spannableString3, null);
                                                        return;
                                                }
                                            }
                                        });
                                        c = ';';
                                        i3 = 8;
                                    }
                                } else {
                                    lx0 lx0Var3 = lx0.f363a;
                                    String str11 = t10Var.f570a;
                                    xk1.x(str11);
                                    String d = lx0.d(str11);
                                    if (am1.d2(d, str7)) {
                                        List w2 = am1.w2(d, new String[]{"\n"}, 0, 6);
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : w2) {
                                            String str12 = (String) obj;
                                            if (am1.z2(str12, str7)) {
                                                str3 = str9;
                                                if (am1.d2(str12, str3)) {
                                                    arrayList.add(obj);
                                                }
                                            } else {
                                                str3 = str9;
                                            }
                                            str9 = str3;
                                        }
                                        String str13 = str9;
                                        String str14 = (String) ww.y2(arrayList);
                                        if (str14 != null) {
                                            String str15 = (String) ww.D2(am1.w2(str14, new String[]{str13}, 0, 6));
                                            Locale locale = Locale.ENGLISH;
                                            String l2 = dl1.l(locale, "ENGLISH", str15, locale, "this as java.lang.String).toLowerCase(locale)");
                                            parseInt = am1.d2(l2, "khz") ? Integer.parseInt(am1.D2(am1.t2(l2, "khz", str2)).toString()) / 1000 : Integer.parseInt(am1.D2(am1.t2(l2, "mbps", str2)).toString());
                                            if (parseInt > 0) {
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (t10Var.e) {
                                lx0 lx0Var4 = lx0.f363a;
                                parseLong = Long.parseLong(lx0.d("/sys/class/devfreq/ddr_devfreq/cur_freq")) / 1000000;
                            } else {
                                String str16 = t10Var.f570a;
                                String str17 = t10Var.b;
                                if (str16 == null) {
                                    lx0 lx0Var5 = lx0.f363a;
                                    y61 a3 = lx0.a(new String[]{str17, t10Var.c});
                                    if (a3 != null) {
                                        t10Var.f570a = (String) a3.c;
                                    } else {
                                        t10Var.f570a = "";
                                    }
                                }
                                lx0 lx0Var6 = lx0.f363a;
                                String str18 = t10Var.f570a;
                                xk1.x(str18);
                                String d2 = lx0.d(str18);
                                if (xk1.g(t10Var.f570a, str17)) {
                                    parseLong = Long.parseLong(d2) / 500000;
                                } else {
                                    parseInt = Integer.parseInt(d2) / 500;
                                    if (parseInt > 0) {
                                    }
                                }
                            }
                            parseInt = (int) parseLong;
                            if (parseInt > 0) {
                            }
                        }
                    } catch (Exception unused) {
                    }
                    ((CpuCyclesView) gu1Var3.a(ex0VarArr[c])).setSessionId(l.longValue());
                    v().setSessionId(l.longValue());
                }
                i3 = 8;
                ((BlurViewRelativeLayout) gu1Var7.a(ex0VarArr[73])).setVisibility(8);
                c = ';';
                ((CpuCyclesView) gu1Var3.a(ex0VarArr[c])).setSessionId(l.longValue());
                v().setSessionId(l.longValue());
            } else {
                i3 = 8;
                ((BlurViewRelativeLayout) this.h0.a(ex0VarArr[68])).setVisibility(8);
                ((BlurViewRelativeLayout) gu1Var7.a(ex0VarArr[73])).setVisibility(8);
                ((BlurViewRelativeLayout) this.X.a(ex0VarArr[56])).setVisibility(8);
                ((BlurViewRelativeLayout) this.b0.a(ex0VarArr[61])).setVisibility(8);
            }
            String str19 = sg0.f545a;
            if (new File(sg0.d(getContext(), "/perf_monitor/" + l)).exists()) {
                ((ViewGroup) gu1Var6.a(ex0VarArr[102])).setVisibility(0);
                q30.K0(q30.c0(this), a11.f10a, new p9(this, l, null), 2);
            } else {
                ((ViewGroup) gu1Var6.a(ex0VarArr[102])).setVisibility(i3);
            }
            yc0Var.run();
            q30.K0(q30.b(a11.f10a), null, new g9(this, j, null), i6);
            configuration = null;
            ((BlurViewLinearLayout) this.K0.a(ex0VarArr[104])).setOnClickListener(new View.OnClickListener() { // from class: a.v8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ex0[] ex0VarArr2 = ActivityFpsSession.R0;
                    ActivityFpsSession activityFpsSession = ActivityFpsSession.this;
                    xk1.A(activityFpsSession, "this$0");
                    Intent intent2 = new Intent(activityFpsSession.getContext(), (Class<?>) ActivityThreadsStat.class);
                    intent2.putExtra("sessionId", j);
                    intent2.putExtra("appName", string);
                    intent2.putExtra("sessionName", activityFpsSession.O0);
                    intent2.putExtra("packageName", str8);
                    intent2.putExtra("beginTime", j2);
                    activityFpsSession.startActivity(intent2);
                }
            });
        }
        p5.autoLayout$default(this, configuration, i, configuration);
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, a.j6
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        xk1.A(strArr, "permissions");
        xk1.A(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 17) {
            lr0 lr0Var = this.P0;
            this.P0 = null;
            Integer valueOf = iArr.length != 0 ? Integer.valueOf(iArr[0]) : null;
            if (valueOf == null || valueOf.intValue() != 0 || lr0Var == null) {
                return;
            }
            lr0Var.b();
        }
    }

    public final void r(StringBuilder sb) {
        TextView textView = (TextView) this.j.a(R0[7]);
        textView.post(new yc0(textView, sb, this, 18));
    }

    public final CpuFrequencyView t() {
        return (CpuFrequencyView) this.U.a(R0[53]);
    }

    public final CpuFrequencyStat u() {
        return (CpuFrequencyStat) this.V.a(R0[54]);
    }

    public final CpuInstructionsView v() {
        return (CpuInstructionsView) this.f0.a(R0[66]);
    }

    public final CpuLoadsView w() {
        return (CpuLoadsView) this.P.a(R0[46]);
    }

    public final BlurViewRelativeLayout x() {
        return (BlurViewRelativeLayout) this.p0.a(R0[78]);
    }

    public final BlurViewRelativeLayout y() {
        return (BlurViewRelativeLayout) this.w0.a(R0[87]);
    }

    public final FpsDataView z() {
        return (FpsDataView) this.F.a(R0[32]);
    }
}
