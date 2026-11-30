package com.omarea.vtools.activities;

import a.b71;
import a.ed1;
import a.ex0;
import a.f30;
import a.fd1;
import a.fq;
import a.gu1;
import a.mj1;
import a.nv1;
import a.od;
import a.p4;
import a.p5;
import a.q30;
import a.rt;
import a.sl1;
import a.va1;
import a.vh;
import a.wk1;
import a.xk1;
import a.xw0;
import a.zj;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.Tags;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivitySwap;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityPerfBench extends p5 {
    public static final /* synthetic */ ex0[] z;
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
    public final rt v;
    public final int w;
    public sl1 x;
    public final String y;

    static {
        va1 va1Var = new va1(ActivityPerfBench.class, "layout_app_bar", "getLayout_app_bar()Landroid/view/View;");
        fd1.f150a.getClass();
        z = new ex0[]{va1Var, new va1(ActivityPerfBench.class, "cpu_test_options", "getCpu_test_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPerfBench.class, "cpu_load_type", "getCpu_load_type()Lcom/omarea/common/ui/Tags;"), new va1(ActivityPerfBench.class, "cpu_bench_threads", "getCpu_bench_threads()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "cpu_bench_duration", "getCpu_bench_duration()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "cpu_bench_period", "getCpu_bench_period()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "cpu_bench_load", "getCpu_bench_load()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "nav_core_control", "getNav_core_control()Landroid/widget/TextView;"), new va1(ActivityPerfBench.class, "cpu_cpuset", "getCpu_cpuset()Landroid/widget/TextView;"), new va1(ActivityPerfBench.class, "cpu_stop", "getCpu_stop()Landroid/widget/Button;"), new va1(ActivityPerfBench.class, "cpu_start", "getCpu_start()Landroid/widget/Button;"), new va1(ActivityPerfBench.class, "gpu_test_options", "getGpu_test_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPerfBench.class, "gpu_load_type", "getGpu_load_type()Lcom/omarea/common/ui/Tags;"), new va1(ActivityPerfBench.class, "gpu_start", "getGpu_start()Landroid/widget/Button;"), new va1(ActivityPerfBench.class, "bat_test_options", "getBat_test_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPerfBench.class, "bat_state_type", "getBat_state_type()Lcom/omarea/common/ui/Tags;"), new va1(ActivityPerfBench.class, "bat_capacity", "getBat_capacity()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "bat_stop", "getBat_stop()Landroid/widget/Button;"), new va1(ActivityPerfBench.class, "bat_start", "getBat_start()Landroid/widget/Button;"), new va1(ActivityPerfBench.class, "lmk_test_options", "getLmk_test_options()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityPerfBench.class, "lmk_app_count", "getLmk_app_count()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "lmk_app_interval", "getLmk_app_interval()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityPerfBench.class, "nav_swap_control", "getNav_swap_control()Landroid/widget/TextView;"), new va1(ActivityPerfBench.class, "lmk_start", "getLmk_start()Landroid/widget/Button;")};
    }

    public ActivityPerfBench() {
        xk1.o(this, R.id.layout_app_bar);
        xk1.o(this, R.id.cpu_test_options);
        this.d = xk1.o(this, R.id.cpu_load_type);
        this.e = xk1.o(this, R.id.cpu_bench_threads);
        this.f = xk1.o(this, R.id.cpu_bench_duration);
        this.g = xk1.o(this, R.id.cpu_bench_period);
        this.h = xk1.o(this, R.id.cpu_bench_load);
        this.i = xk1.o(this, R.id.nav_core_control);
        this.j = xk1.o(this, R.id.cpu_cpuset);
        this.k = xk1.o(this, R.id.cpu_stop);
        this.l = xk1.o(this, R.id.cpu_start);
        xk1.o(this, R.id.gpu_test_options);
        this.m = xk1.o(this, R.id.gpu_load_type);
        xk1.o(this, R.id.gpu_start);
        xk1.o(this, R.id.bat_test_options);
        this.n = xk1.o(this, R.id.bat_state_type);
        this.o = xk1.o(this, R.id.bat_capacity);
        this.p = xk1.o(this, R.id.bat_stop);
        this.q = xk1.o(this, R.id.bat_start);
        xk1.o(this, R.id.lmk_test_options);
        this.r = xk1.o(this, R.id.lmk_app_count);
        this.s = xk1.o(this, R.id.lmk_app_interval);
        this.t = xk1.o(this, R.id.nav_swap_control);
        this.u = xk1.o(this, R.id.lmk_start);
        this.v = new rt();
        fq fqVar = Scene.e;
        String n = new od(this, nv1.u()).n();
        this.w = (n == null || n.length() == 0) ? 0 : Integer.parseInt(n);
        this.y = "addin/alive_benchmark.sh";
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(R.layout.activity_perf_bench);
        setBackArrow();
        setTitle("模拟测试");
        ex0[] ex0VarArr = z;
        final int i2 = 0;
        ((TextView) this.i.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.nd
            public final /* synthetic */ ActivityPerfBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = 15;
                int i4 = i2;
                ActivityPerfBench activityPerfBench = this.d;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivityCpuControl.class));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivitySwap.class));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.p();
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr6 = ActivityPerfBench.z;
                        if (((Tags) activityPerfBench.n.a(ex0VarArr6[15])).getCheckedIndex() == 0) {
                            f30 f30Var = f30.f142a;
                            f30.m("dumpsys battery unplug");
                        } else {
                            f30 f30Var2 = f30.f142a;
                            f30.m("dumpsys battery set ac 2");
                        }
                        f30 f30Var3 = f30.f142a;
                        f30.m("dumpsys battery set level " + ((SeekBar) activityPerfBench.o.a(ex0VarArr6[16])).getProgress());
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr8 = ActivityPerfBench.z;
                        int progress = ((SeekBar) activityPerfBench.r.a(ex0VarArr8[20])).getProgress();
                        int progress2 = ((SeekBar) activityPerfBench.s.a(ex0VarArr8[21])).getProgress();
                        String str = sg0.f545a;
                        String str2 = activityPerfBench.y;
                        String j = sg0.j(activityPerfBench, str2, str2);
                        if (j == null) {
                            j = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String str3 = "sh " + j + " " + progress + " " + progress2;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(str3);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(14);
                        nt ntVar2 = new nt(i3);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str3, null, false);
                        h.V(false);
                        h.W(activityPerfBench.getSupportFragmentManager(), "");
                        break;
                }
            }
        });
        int i3 = 22;
        final int i4 = 1;
        ((TextView) this.t.a(ex0VarArr[22])).setOnClickListener(new View.OnClickListener(this) { // from class: a.nd
            public final /* synthetic */ ActivityPerfBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = 15;
                int i42 = i4;
                ActivityPerfBench activityPerfBench = this.d;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivityCpuControl.class));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivitySwap.class));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.p();
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr6 = ActivityPerfBench.z;
                        if (((Tags) activityPerfBench.n.a(ex0VarArr6[15])).getCheckedIndex() == 0) {
                            f30 f30Var = f30.f142a;
                            f30.m("dumpsys battery unplug");
                        } else {
                            f30 f30Var2 = f30.f142a;
                            f30.m("dumpsys battery set ac 2");
                        }
                        f30 f30Var3 = f30.f142a;
                        f30.m("dumpsys battery set level " + ((SeekBar) activityPerfBench.o.a(ex0VarArr6[16])).getProgress());
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr8 = ActivityPerfBench.z;
                        int progress = ((SeekBar) activityPerfBench.r.a(ex0VarArr8[20])).getProgress();
                        int progress2 = ((SeekBar) activityPerfBench.s.a(ex0VarArr8[21])).getProgress();
                        String str = sg0.f545a;
                        String str2 = activityPerfBench.y;
                        String j = sg0.j(activityPerfBench, str2, str2);
                        if (j == null) {
                            j = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String str3 = "sh " + j + " " + progress + " " + progress2;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(str3);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(14);
                        nt ntVar2 = new nt(i32);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str3, null, false);
                        h.V(false);
                        h.W(activityPerfBench.getSupportFragmentManager(), "");
                        break;
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (true) {
            i = this.w;
            if (i5 >= i) {
                break;
            }
            mj1 mj1Var = new mj1();
            mj1Var.f378a = wk1.d("CPU ", i5);
            StringBuilder sb = new StringBuilder();
            sb.append(i5);
            mj1Var.c = sb.toString();
            mj1Var.d = true;
            arrayList.add(mj1Var);
            i5++;
        }
        ed1 ed1Var = new ed1();
        boolean[] zArr = new boolean[i];
        for (int i6 = 0; i6 < i; i6++) {
            zArr[i6] = true;
        }
        ed1Var.c = zArr;
        ((TextView) this.j.a(ex0VarArr[8])).setOnClickListener(new vh(this, arrayList, ed1Var, 13));
        final int i7 = 2;
        ((Tags) this.d.a(ex0VarArr[2])).a(new String[]{"整数", "浮点"}, 0).b = p4.i;
        ((Tags) this.m.a(ex0VarArr[12])).a(new String[]{"RenderScript", "Float", "Render"}, 0);
        ((Tags) this.n.a(ex0VarArr[15])).a(new String[]{"放电", "充电"}, 0);
        ((Button) this.l.a(ex0VarArr[10])).setOnClickListener(new zj(this, i3, ed1Var));
        ((Button) this.k.a(ex0VarArr[9])).setOnClickListener(new View.OnClickListener(this) { // from class: a.nd
            public final /* synthetic */ ActivityPerfBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = 15;
                int i42 = i7;
                ActivityPerfBench activityPerfBench = this.d;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivityCpuControl.class));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivitySwap.class));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.p();
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr6 = ActivityPerfBench.z;
                        if (((Tags) activityPerfBench.n.a(ex0VarArr6[15])).getCheckedIndex() == 0) {
                            f30 f30Var = f30.f142a;
                            f30.m("dumpsys battery unplug");
                        } else {
                            f30 f30Var2 = f30.f142a;
                            f30.m("dumpsys battery set ac 2");
                        }
                        f30 f30Var3 = f30.f142a;
                        f30.m("dumpsys battery set level " + ((SeekBar) activityPerfBench.o.a(ex0VarArr6[16])).getProgress());
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr8 = ActivityPerfBench.z;
                        int progress = ((SeekBar) activityPerfBench.r.a(ex0VarArr8[20])).getProgress();
                        int progress2 = ((SeekBar) activityPerfBench.s.a(ex0VarArr8[21])).getProgress();
                        String str = sg0.f545a;
                        String str2 = activityPerfBench.y;
                        String j = sg0.j(activityPerfBench, str2, str2);
                        if (j == null) {
                            j = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String str3 = "sh " + j + " " + progress + " " + progress2;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(str3);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(14);
                        nt ntVar2 = new nt(i32);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str3, null, false);
                        h.V(false);
                        h.W(activityPerfBench.getSupportFragmentManager(), "");
                        break;
                }
            }
        });
        final int i8 = 3;
        ((Button) this.q.a(ex0VarArr[18])).setOnClickListener(new View.OnClickListener(this) { // from class: a.nd
            public final /* synthetic */ ActivityPerfBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = 15;
                int i42 = i8;
                ActivityPerfBench activityPerfBench = this.d;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivityCpuControl.class));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivitySwap.class));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.p();
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr6 = ActivityPerfBench.z;
                        if (((Tags) activityPerfBench.n.a(ex0VarArr6[15])).getCheckedIndex() == 0) {
                            f30 f30Var = f30.f142a;
                            f30.m("dumpsys battery unplug");
                        } else {
                            f30 f30Var2 = f30.f142a;
                            f30.m("dumpsys battery set ac 2");
                        }
                        f30 f30Var3 = f30.f142a;
                        f30.m("dumpsys battery set level " + ((SeekBar) activityPerfBench.o.a(ex0VarArr6[16])).getProgress());
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr8 = ActivityPerfBench.z;
                        int progress = ((SeekBar) activityPerfBench.r.a(ex0VarArr8[20])).getProgress();
                        int progress2 = ((SeekBar) activityPerfBench.s.a(ex0VarArr8[21])).getProgress();
                        String str = sg0.f545a;
                        String str2 = activityPerfBench.y;
                        String j = sg0.j(activityPerfBench, str2, str2);
                        if (j == null) {
                            j = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String str3 = "sh " + j + " " + progress + " " + progress2;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(str3);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(14);
                        nt ntVar2 = new nt(i32);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str3, null, false);
                        h.V(false);
                        h.W(activityPerfBench.getSupportFragmentManager(), "");
                        break;
                }
            }
        });
        ((Button) this.p.a(ex0VarArr[17])).setOnClickListener(new b71(9));
        final int i9 = 4;
        ((Button) this.u.a(ex0VarArr[23])).setOnClickListener(new View.OnClickListener(this) { // from class: a.nd
            public final /* synthetic */ ActivityPerfBench d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = 15;
                int i42 = i9;
                ActivityPerfBench activityPerfBench = this.d;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivityCpuControl.class));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.startActivity(new Intent(activityPerfBench.getContext(), (Class<?>) ActivitySwap.class));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        activityPerfBench.p();
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr6 = ActivityPerfBench.z;
                        if (((Tags) activityPerfBench.n.a(ex0VarArr6[15])).getCheckedIndex() == 0) {
                            f30 f30Var = f30.f142a;
                            f30.m("dumpsys battery unplug");
                        } else {
                            f30 f30Var2 = f30.f142a;
                            f30.m("dumpsys battery set ac 2");
                        }
                        f30 f30Var3 = f30.f142a;
                        f30.m("dumpsys battery set level " + ((SeekBar) activityPerfBench.o.a(ex0VarArr6[16])).getProgress());
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityPerfBench.z;
                        xk1.A(activityPerfBench, "this$0");
                        ex0[] ex0VarArr8 = ActivityPerfBench.z;
                        int progress = ((SeekBar) activityPerfBench.r.a(ex0VarArr8[20])).getProgress();
                        int progress2 = ((SeekBar) activityPerfBench.s.a(ex0VarArr8[21])).getProgress();
                        String str = sg0.f545a;
                        String str2 = activityPerfBench.y;
                        String j = sg0.j(activityPerfBench, str2, str2);
                        if (j == null) {
                            j = "/data/adb/modules/scene_swap_controller/scripts/alive_benchmark.sh";
                        }
                        String str3 = "sh " + j + " " + progress + " " + progress2;
                        RunnableNode runnableNode = new RunnableNode("");
                        runnableNode.setTitle("KeepAlive Benchmark");
                        runnableNode.setDesc(str3);
                        mz mzVar = l90.A0;
                        nt ntVar = new nt(14);
                        nt ntVar2 = new nt(i32);
                        mzVar.getClass();
                        l90 h = mz.h(runnableNode, ntVar, ntVar2, str3, null, false);
                        h.V(false);
                        h.W(activityPerfBench.getSupportFragmentManager(), "");
                        break;
                }
            }
        });
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
        p();
    }

    public final void p() {
        sl1 sl1Var = this.x;
        if (sl1Var != null) {
            q30.k(sl1Var);
        }
        this.x = null;
        f30 f30Var = f30.f142a;
        p4 p4Var = p4.j;
        xw0 xw0Var = new xw0();
        p4Var.i(xw0Var);
        String jw0Var = xw0Var.toString();
        xk1.z(jw0Var, "json {\n            \"dura…to 1\n        }.toString()");
        f30.M("cpu-bench", jw0Var, null);
        ex0[] ex0VarArr = z;
        ((Button) this.l.a(ex0VarArr[10])).setVisibility(0);
        ((Button) this.k.a(ex0VarArr[9])).setVisibility(8);
    }
}
