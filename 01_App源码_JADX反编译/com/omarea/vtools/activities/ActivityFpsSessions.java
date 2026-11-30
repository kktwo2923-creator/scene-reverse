package com.omarea.vtools.activities;

import a.ea;
import a.el;
import a.ex0;
import a.fd1;
import a.fq;
import a.ga;
import a.gi0;
import a.gl;
import a.gu1;
import a.h81;
import a.mi;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.sl1;
import a.to1;
import a.va1;
import a.w80;
import a.wb1;
import a.xk1;
import a.z9;
import a.za0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FpsWatchSession;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityFpsSessions extends p5 implements el {
    public static final /* synthetic */ ex0[] t;
    public h81 p;
    public sl1 q;
    public boolean r;
    public final gu1 d = xk1.o(this, R.id.upload_settings);
    public final gu1 e = xk1.o(this, R.id.trace_settings);
    public final gu1 f = xk1.o(this, R.id.chart_add);
    public final gu1 g = xk1.o(this, R.id.chart_apps_list);
    public final gu1 h = xk1.o(this, R.id.chart_delete);
    public final gu1 i = xk1.o(this, R.id.chart_delete_confirm);
    public final gu1 j = xk1.o(this, R.id.chart_os);
    public final gu1 k = xk1.o(this, R.id.chart_phone);
    public final gu1 l = xk1.o(this, R.id.chart_platform);
    public final gu1 m = xk1.o(this, R.id.chart_sessions);
    public final gu1 n = xk1.o(this, R.id.chart_sessions_empty);
    public final gu1 o = xk1.o(this, R.id.fps_device_info);
    public int s = -1;

    static {
        va1 va1Var = new va1(ActivityFpsSessions.class, "upload_settings", "getUpload_settings()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        t = new ex0[]{va1Var, new va1(ActivityFpsSessions.class, "trace_settings", "getTrace_settings()Landroid/widget/ImageView;"), new va1(ActivityFpsSessions.class, "chart_add", "getChart_add()Landroid/widget/ImageView;"), new va1(ActivityFpsSessions.class, "chart_apps_list", "getChart_apps_list()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityFpsSessions.class, "chart_delete", "getChart_delete()Landroid/widget/ImageView;"), new va1(ActivityFpsSessions.class, "chart_delete_confirm", "getChart_delete_confirm()Landroid/widget/ImageView;"), new va1(ActivityFpsSessions.class, "chart_os", "getChart_os()Landroid/widget/TextView;"), new va1(ActivityFpsSessions.class, "chart_phone", "getChart_phone()Landroid/widget/TextView;"), new va1(ActivityFpsSessions.class, "chart_platform", "getChart_platform()Landroid/widget/TextView;"), new va1(ActivityFpsSessions.class, "chart_sessions", "getChart_sessions()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityFpsSessions.class, "chart_sessions_empty", "getChart_sessions_empty()Landroid/widget/TextView;"), new va1(ActivityFpsSessions.class, "fps_device_info", "getFps_device_info()Lcom/omarea/ui/BlurViewLinearLayout;")};
    }

    @Override // a.el
    public final void a(int i) {
        wb1 adapter = t().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.fps.AdapterSessions");
        Object obj = ((gl) adapter).j.get(i);
        xk1.z(obj, "filterResult[position]");
        FpsWatchSession fpsWatchSession = (FpsWatchSession) obj;
        fq fqVar = Scene.e;
        String string = nv1.E().getString("custom_fps_render", "");
        Intent intent = new Intent(getContext(), (Class<?>) ((string == null || string.length() == 0) ? ActivityFpsSession.class : ActivityFpsSessionCR.class));
        Long l = fpsWatchSession.sessionId;
        xk1.z(l, "item.sessionId");
        intent.putExtra("sessionId", l.longValue());
        intent.putExtra("appName", fpsWatchSession.appName);
        intent.putExtra("packageName", fpsWatchSession.packageName);
        Long l2 = fpsWatchSession.beginTime;
        xk1.z(l2, "item.beginTime");
        intent.putExtra("beginTime", l2.longValue());
        startActivity(intent);
    }

    @Override // a.p5
    public final void autoLayout(Configuration configuration) {
        super.autoLayout(configuration);
        ((BlurViewLinearLayout) this.o.a(t[11])).setVisibility(to1.f(this) < 1.7777778f ? 8 : 0);
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_fps_sessions);
        setBackArrow();
        this.p = new h81(this);
        ex0[] ex0VarArr = t;
        final int i = 0;
        ((ImageView) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y9
            public final /* synthetic */ ActivityFpsSessions d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                final int i3 = 0;
                final int i4 = 1;
                ActivityFpsSessions activityFpsSessions = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        View inflate = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_data_share, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.auto_upload);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.upload_history);
                        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.sync_delete_cloud);
                        int i5 = w80.f674a;
                        u80 m = nv1.m(activityFpsSessions, inflate, true);
                        fq fqVar = Scene.e;
                        switchOptionItemView.setChecked(nv1.E().getBoolean("auto_upload", true));
                        switchOptionItemView3.setChecked(nv1.E().getBoolean("sync_delete_cloud", false));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 2));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(switchOptionItemView, switchOptionItemView3, switchOptionItemView2, activityFpsSessions, m, 3));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        final d80 d80Var = new d80(activityFpsSessions);
                        View inflate2 = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_trace_config, (ViewGroup) null);
                        final TextView textView = (TextView) inflate2.findViewById(R.id.task_custom_actions_enter);
                        final TextView textView2 = (TextView) inflate2.findViewById(R.id.task_custom_actions_exit);
                        inflate2.findViewById(R.id.custom_actions_list).setOnClickListener(new mw(29, d80Var));
                        View findViewById = inflate2.findViewById(R.id.custom_actions_add_enter);
                        xk1.z(textView, "enterActions");
                        d80Var.c(textView, false);
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i3;
                                TextView textView3 = textView;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "enterActions");
                                        d80Var2.a(textView3, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "exitActions");
                                        d80Var2.a(textView3, true);
                                        break;
                                }
                            }
                        });
                        View findViewById2 = inflate2.findViewById(R.id.custom_actions_add_exit);
                        xk1.z(textView2, "exitActions");
                        d80Var.c(textView2, true);
                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i4;
                                TextView textView3 = textView2;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "enterActions");
                                        d80Var2.a(textView3, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "exitActions");
                                        d80Var2.a(textView3, true);
                                        break;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        u80 m2 = nv1.m(activityFpsSessions, inflate2, true);
                        InputView inputView = (InputView) inflate2.findViewById(R.id.custom_fps_renderer);
                        fq fqVar2 = Scene.e;
                        String string = nv1.E().getString("custom_fps_render", "");
                        inputView.setText(string != null ? string : "");
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 20));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zj(inputView, 27, m2));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        f30 f30Var = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                view.setRotation(45.0f);
                                new gi0(activityFpsSessions.getContext()).c();
                                int i7 = w80.f674a;
                                String string2 = activityFpsSessions.getContext().getString(R.string.fps_tip);
                                xk1.z(string2, "context.getString(R.string.fps_tip)");
                                nv1.H(activityFpsSessions, string2, null);
                                break;
                            } else {
                                view.setRotation(0.0f);
                                new gi0(activityFpsSessions.getContext()).b(true);
                                break;
                            }
                        } else {
                            int i8 = w80.f674a;
                            String string3 = activityFpsSessions.getString(R.string.fps_adb_root_require);
                            xk1.z(string3, "getString(R.string.fps_adb_root_require)");
                            nv1.H(activityFpsSessions, string3, null);
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        mi miVar = (mi) activityFpsSessions.s().getAdapter();
                        if (miVar != null) {
                            miVar.k = true;
                            miVar.f();
                            activityFpsSessions.r = true;
                            ex0[] ex0VarArr6 = ActivityFpsSessions.t;
                            ((ImageView) activityFpsSessions.i.a(ex0VarArr6[5])).setVisibility(0);
                            activityFpsSessions.r().setVisibility(8);
                            ((ImageView) activityFpsSessions.h.a(ex0VarArr6[4])).setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        activityFpsSessions.q();
                        break;
                }
            }
        });
        final int i2 = 1;
        ((ImageView) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y9
            public final /* synthetic */ ActivityFpsSessions d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                final int i3 = 0;
                final int i4 = 1;
                ActivityFpsSessions activityFpsSessions = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        View inflate = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_data_share, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.auto_upload);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.upload_history);
                        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.sync_delete_cloud);
                        int i5 = w80.f674a;
                        u80 m = nv1.m(activityFpsSessions, inflate, true);
                        fq fqVar = Scene.e;
                        switchOptionItemView.setChecked(nv1.E().getBoolean("auto_upload", true));
                        switchOptionItemView3.setChecked(nv1.E().getBoolean("sync_delete_cloud", false));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 2));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(switchOptionItemView, switchOptionItemView3, switchOptionItemView2, activityFpsSessions, m, 3));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        final d80 d80Var = new d80(activityFpsSessions);
                        View inflate2 = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_trace_config, (ViewGroup) null);
                        final TextView textView = (TextView) inflate2.findViewById(R.id.task_custom_actions_enter);
                        final TextView textView2 = (TextView) inflate2.findViewById(R.id.task_custom_actions_exit);
                        inflate2.findViewById(R.id.custom_actions_list).setOnClickListener(new mw(29, d80Var));
                        View findViewById = inflate2.findViewById(R.id.custom_actions_add_enter);
                        xk1.z(textView, "enterActions");
                        d80Var.c(textView, false);
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i3;
                                TextView textView3 = textView;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "enterActions");
                                        d80Var2.a(textView3, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "exitActions");
                                        d80Var2.a(textView3, true);
                                        break;
                                }
                            }
                        });
                        View findViewById2 = inflate2.findViewById(R.id.custom_actions_add_exit);
                        xk1.z(textView2, "exitActions");
                        d80Var.c(textView2, true);
                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i4;
                                TextView textView3 = textView2;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "enterActions");
                                        d80Var2.a(textView3, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView3, "exitActions");
                                        d80Var2.a(textView3, true);
                                        break;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        u80 m2 = nv1.m(activityFpsSessions, inflate2, true);
                        InputView inputView = (InputView) inflate2.findViewById(R.id.custom_fps_renderer);
                        fq fqVar2 = Scene.e;
                        String string = nv1.E().getString("custom_fps_render", "");
                        inputView.setText(string != null ? string : "");
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 20));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zj(inputView, 27, m2));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        f30 f30Var = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                view.setRotation(45.0f);
                                new gi0(activityFpsSessions.getContext()).c();
                                int i7 = w80.f674a;
                                String string2 = activityFpsSessions.getContext().getString(R.string.fps_tip);
                                xk1.z(string2, "context.getString(R.string.fps_tip)");
                                nv1.H(activityFpsSessions, string2, null);
                                break;
                            } else {
                                view.setRotation(0.0f);
                                new gi0(activityFpsSessions.getContext()).b(true);
                                break;
                            }
                        } else {
                            int i8 = w80.f674a;
                            String string3 = activityFpsSessions.getString(R.string.fps_adb_root_require);
                            xk1.z(string3, "getString(R.string.fps_adb_root_require)");
                            nv1.H(activityFpsSessions, string3, null);
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        mi miVar = (mi) activityFpsSessions.s().getAdapter();
                        if (miVar != null) {
                            miVar.k = true;
                            miVar.f();
                            activityFpsSessions.r = true;
                            ex0[] ex0VarArr6 = ActivityFpsSessions.t;
                            ((ImageView) activityFpsSessions.i.a(ex0VarArr6[5])).setVisibility(0);
                            activityFpsSessions.r().setVisibility(8);
                            ((ImageView) activityFpsSessions.h.a(ex0VarArr6[4])).setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        activityFpsSessions.q();
                        break;
                }
            }
        });
        TextView textView = (TextView) this.l.a(ex0VarArr[8]);
        String upperCase = mz.w().toUpperCase(Locale.ROOT);
        xk1.z(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        textView.setText(upperCase);
        TextView textView2 = (TextView) this.k.a(ex0VarArr[7]);
        String y = mz.y();
        if (y == null) {
            y = Build.MODEL;
        }
        textView2.setText(y);
        ((TextView) this.j.a(ex0VarArr[6])).setText(q30.s1(Build.VERSION.SDK_INT));
        getContext();
        t().setLayoutManager(new LinearLayoutManager(1));
        final int i3 = 2;
        r().setOnClickListener(new View.OnClickListener(this) { // from class: a.y9
            public final /* synthetic */ ActivityFpsSessions d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i3;
                final int i32 = 0;
                final int i4 = 1;
                ActivityFpsSessions activityFpsSessions = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        View inflate = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_data_share, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.auto_upload);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.upload_history);
                        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.sync_delete_cloud);
                        int i5 = w80.f674a;
                        u80 m = nv1.m(activityFpsSessions, inflate, true);
                        fq fqVar = Scene.e;
                        switchOptionItemView.setChecked(nv1.E().getBoolean("auto_upload", true));
                        switchOptionItemView3.setChecked(nv1.E().getBoolean("sync_delete_cloud", false));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 2));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(switchOptionItemView, switchOptionItemView3, switchOptionItemView2, activityFpsSessions, m, 3));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        final d80 d80Var = new d80(activityFpsSessions);
                        View inflate2 = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_trace_config, (ViewGroup) null);
                        final TextView textView3 = (TextView) inflate2.findViewById(R.id.task_custom_actions_enter);
                        final TextView textView22 = (TextView) inflate2.findViewById(R.id.task_custom_actions_exit);
                        inflate2.findViewById(R.id.custom_actions_list).setOnClickListener(new mw(29, d80Var));
                        View findViewById = inflate2.findViewById(R.id.custom_actions_add_enter);
                        xk1.z(textView3, "enterActions");
                        d80Var.c(textView3, false);
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i32;
                                TextView textView32 = textView3;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        View findViewById2 = inflate2.findViewById(R.id.custom_actions_add_exit);
                        xk1.z(textView22, "exitActions");
                        d80Var.c(textView22, true);
                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i4;
                                TextView textView32 = textView22;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        u80 m2 = nv1.m(activityFpsSessions, inflate2, true);
                        InputView inputView = (InputView) inflate2.findViewById(R.id.custom_fps_renderer);
                        fq fqVar2 = Scene.e;
                        String string = nv1.E().getString("custom_fps_render", "");
                        inputView.setText(string != null ? string : "");
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 20));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zj(inputView, 27, m2));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        f30 f30Var = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                view.setRotation(45.0f);
                                new gi0(activityFpsSessions.getContext()).c();
                                int i7 = w80.f674a;
                                String string2 = activityFpsSessions.getContext().getString(R.string.fps_tip);
                                xk1.z(string2, "context.getString(R.string.fps_tip)");
                                nv1.H(activityFpsSessions, string2, null);
                                break;
                            } else {
                                view.setRotation(0.0f);
                                new gi0(activityFpsSessions.getContext()).b(true);
                                break;
                            }
                        } else {
                            int i8 = w80.f674a;
                            String string3 = activityFpsSessions.getString(R.string.fps_adb_root_require);
                            xk1.z(string3, "getString(R.string.fps_adb_root_require)");
                            nv1.H(activityFpsSessions, string3, null);
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        mi miVar = (mi) activityFpsSessions.s().getAdapter();
                        if (miVar != null) {
                            miVar.k = true;
                            miVar.f();
                            activityFpsSessions.r = true;
                            ex0[] ex0VarArr6 = ActivityFpsSessions.t;
                            ((ImageView) activityFpsSessions.i.a(ex0VarArr6[5])).setVisibility(0);
                            activityFpsSessions.r().setVisibility(8);
                            ((ImageView) activityFpsSessions.h.a(ex0VarArr6[4])).setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        activityFpsSessions.q();
                        break;
                }
            }
        });
        final int i4 = 4;
        final int i5 = 3;
        ((ImageView) this.h.a(ex0VarArr[4])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y9
            public final /* synthetic */ ActivityFpsSessions d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i5;
                final int i32 = 0;
                final int i42 = 1;
                ActivityFpsSessions activityFpsSessions = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        View inflate = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_data_share, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.auto_upload);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.upload_history);
                        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.sync_delete_cloud);
                        int i52 = w80.f674a;
                        u80 m = nv1.m(activityFpsSessions, inflate, true);
                        fq fqVar = Scene.e;
                        switchOptionItemView.setChecked(nv1.E().getBoolean("auto_upload", true));
                        switchOptionItemView3.setChecked(nv1.E().getBoolean("sync_delete_cloud", false));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 2));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(switchOptionItemView, switchOptionItemView3, switchOptionItemView2, activityFpsSessions, m, 3));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        final d80 d80Var = new d80(activityFpsSessions);
                        View inflate2 = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_trace_config, (ViewGroup) null);
                        final TextView textView3 = (TextView) inflate2.findViewById(R.id.task_custom_actions_enter);
                        final TextView textView22 = (TextView) inflate2.findViewById(R.id.task_custom_actions_exit);
                        inflate2.findViewById(R.id.custom_actions_list).setOnClickListener(new mw(29, d80Var));
                        View findViewById = inflate2.findViewById(R.id.custom_actions_add_enter);
                        xk1.z(textView3, "enterActions");
                        d80Var.c(textView3, false);
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i32;
                                TextView textView32 = textView3;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        View findViewById2 = inflate2.findViewById(R.id.custom_actions_add_exit);
                        xk1.z(textView22, "exitActions");
                        d80Var.c(textView22, true);
                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i42;
                                TextView textView32 = textView22;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        u80 m2 = nv1.m(activityFpsSessions, inflate2, true);
                        InputView inputView = (InputView) inflate2.findViewById(R.id.custom_fps_renderer);
                        fq fqVar2 = Scene.e;
                        String string = nv1.E().getString("custom_fps_render", "");
                        inputView.setText(string != null ? string : "");
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 20));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zj(inputView, 27, m2));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        f30 f30Var = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                view.setRotation(45.0f);
                                new gi0(activityFpsSessions.getContext()).c();
                                int i7 = w80.f674a;
                                String string2 = activityFpsSessions.getContext().getString(R.string.fps_tip);
                                xk1.z(string2, "context.getString(R.string.fps_tip)");
                                nv1.H(activityFpsSessions, string2, null);
                                break;
                            } else {
                                view.setRotation(0.0f);
                                new gi0(activityFpsSessions.getContext()).b(true);
                                break;
                            }
                        } else {
                            int i8 = w80.f674a;
                            String string3 = activityFpsSessions.getString(R.string.fps_adb_root_require);
                            xk1.z(string3, "getString(R.string.fps_adb_root_require)");
                            nv1.H(activityFpsSessions, string3, null);
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        mi miVar = (mi) activityFpsSessions.s().getAdapter();
                        if (miVar != null) {
                            miVar.k = true;
                            miVar.f();
                            activityFpsSessions.r = true;
                            ex0[] ex0VarArr6 = ActivityFpsSessions.t;
                            ((ImageView) activityFpsSessions.i.a(ex0VarArr6[5])).setVisibility(0);
                            activityFpsSessions.r().setVisibility(8);
                            ((ImageView) activityFpsSessions.h.a(ex0VarArr6[4])).setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        activityFpsSessions.q();
                        break;
                }
            }
        });
        ((ImageView) this.i.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.y9
            public final /* synthetic */ ActivityFpsSessions d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i4;
                final int i32 = 0;
                final int i42 = 1;
                ActivityFpsSessions activityFpsSessions = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        View inflate = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_data_share, (ViewGroup) null);
                        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.auto_upload);
                        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.upload_history);
                        SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.sync_delete_cloud);
                        int i52 = w80.f674a;
                        u80 m = nv1.m(activityFpsSessions, inflate, true);
                        fq fqVar = Scene.e;
                        switchOptionItemView.setChecked(nv1.E().getBoolean("auto_upload", true));
                        switchOptionItemView3.setChecked(nv1.E().getBoolean("sync_delete_cloud", false));
                        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 2));
                        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new a9(switchOptionItemView, switchOptionItemView3, switchOptionItemView2, activityFpsSessions, m, 3));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        final d80 d80Var = new d80(activityFpsSessions);
                        View inflate2 = LayoutInflater.from(activityFpsSessions).inflate(R.layout.dialog_trace_config, (ViewGroup) null);
                        final TextView textView3 = (TextView) inflate2.findViewById(R.id.task_custom_actions_enter);
                        final TextView textView22 = (TextView) inflate2.findViewById(R.id.task_custom_actions_exit);
                        inflate2.findViewById(R.id.custom_actions_list).setOnClickListener(new mw(29, d80Var));
                        View findViewById = inflate2.findViewById(R.id.custom_actions_add_enter);
                        xk1.z(textView3, "enterActions");
                        d80Var.c(textView3, false);
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i32;
                                TextView textView32 = textView3;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        View findViewById2 = inflate2.findViewById(R.id.custom_actions_add_exit);
                        xk1.z(textView22, "exitActions");
                        d80Var.c(textView22, true);
                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.b80
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                int i6 = i42;
                                TextView textView32 = textView22;
                                d80 d80Var2 = d80Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "enterActions");
                                        d80Var2.a(textView32, false);
                                        break;
                                    default:
                                        xk1.A(d80Var2, "this$0");
                                        xk1.z(textView32, "exitActions");
                                        d80Var2.a(textView32, true);
                                        break;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        u80 m2 = nv1.m(activityFpsSessions, inflate2, true);
                        InputView inputView = (InputView) inflate2.findViewById(R.id.custom_fps_renderer);
                        fq fqVar2 = Scene.e;
                        String string = nv1.E().getString("custom_fps_render", "");
                        inputView.setText(string != null ? string : "");
                        inflate2.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m2, 20));
                        inflate2.findViewById(R.id.btn_confirm).setOnClickListener(new zj(inputView, 27, m2));
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        f30 f30Var = f30.f142a;
                        if (!xk1.g(f30.u(), "basic")) {
                            if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                                view.setRotation(45.0f);
                                new gi0(activityFpsSessions.getContext()).c();
                                int i7 = w80.f674a;
                                String string2 = activityFpsSessions.getContext().getString(R.string.fps_tip);
                                xk1.z(string2, "context.getString(R.string.fps_tip)");
                                nv1.H(activityFpsSessions, string2, null);
                                break;
                            } else {
                                view.setRotation(0.0f);
                                new gi0(activityFpsSessions.getContext()).b(true);
                                break;
                            }
                        } else {
                            int i8 = w80.f674a;
                            String string3 = activityFpsSessions.getString(R.string.fps_adb_root_require);
                            xk1.z(string3, "getString(R.string.fps_adb_root_require)");
                            nv1.H(activityFpsSessions, string3, null);
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        mi miVar = (mi) activityFpsSessions.s().getAdapter();
                        if (miVar != null) {
                            miVar.k = true;
                            miVar.f();
                            activityFpsSessions.r = true;
                            ex0[] ex0VarArr6 = ActivityFpsSessions.t;
                            ((ImageView) activityFpsSessions.i.a(ex0VarArr6[5])).setVisibility(0);
                            activityFpsSessions.r().setVisibility(8);
                            ((ImageView) activityFpsSessions.h.a(ex0VarArr6[4])).setVisibility(8);
                            break;
                        }
                        break;
                    default:
                        ex0[] ex0VarArr7 = ActivityFpsSessions.t;
                        xk1.A(activityFpsSessions, "this$0");
                        activityFpsSessions.q();
                        break;
                }
            }
        });
        p5.autoLayout$default(this, null, 1, null);
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
        setTitle(R.string.menu_fps_chart);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        r().setRotation(xk1.g(gi0.z.g(), Boolean.TRUE) ? 45.0f : 0.0f);
        if (isDestroyed()) {
            return;
        }
        q30.K0(q30.b(za0.b), null, new ga(this, false, null), 3);
    }

    public final void p(List list) {
        fq fqVar = Scene.e;
        int i = 0;
        if (nv1.E().getBoolean("sync_delete_cloud", false)) {
            q30.K0(q30.b(za0.b), null, new ea(list, null), 3);
            return;
        }
        int i2 = w80.f674a;
        String string = getString(R.string.fps_delete_cloud);
        xk1.z(string, "getString(R.string.fps_delete_cloud)");
        String string2 = getString(R.string.fps_delete_cloud_desc);
        xk1.z(string2, "getString(R.string.fps_delete_cloud_desc)");
        nv1.j(this, string, string2, new z9(i, list), null).b(false);
    }

    public final void q() {
        this.r = false;
        ex0[] ex0VarArr = t;
        ((ImageView) this.h.a(ex0VarArr[4])).setVisibility(0);
        r().setVisibility(0);
        ((ImageView) this.i.a(ex0VarArr[5])).setVisibility(8);
        wb1 adapter = s().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppIconList");
        mi miVar = (mi) adapter;
        miVar.k = false;
        miVar.f();
    }

    public final ImageView r() {
        return (ImageView) this.f.a(t[2]);
    }

    public final RecyclerView s() {
        return (RecyclerView) this.g.a(t[3]);
    }

    public final RecyclerView t() {
        return (RecyclerView) this.m.a(t[9]);
    }
}
