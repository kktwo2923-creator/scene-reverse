package com.omarea.vtools.activities;

import a.aw;
import a.ex0;
import a.fd1;
import a.fp1;
import a.fq;
import a.gu1;
import a.gz;
import a.h81;
import a.lr0;
import a.ml;
import a.nv1;
import a.oh;
import a.p5;
import a.q30;
import a.u31;
import a.ud0;
import a.va1;
import a.vd0;
import a.vz;
import a.ww;
import a.xb1;
import a.xk1;
import a.z9;
import a.za0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.fps.ThreadCPUView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ActivityThreadsStat extends p5 {
    public static final /* synthetic */ ex0[] v;
    public final gu1 d;
    public final gu1 e;
    public final gu1 f;
    public final gu1 g;
    public final gu1 h;
    public final gu1 i;
    public final gu1 j;
    public final gu1 k;
    public final gu1 l;
    public final h81 m;
    public long n;
    public List o;
    public u31 p;
    public List q;
    public Map r;
    public ml s;
    public boolean t;
    public lr0 u;

    static {
        va1 va1Var = new va1(ActivityThreadsStat.class, "layout_app_bar", "getLayout_app_bar()Landroid/view/View;");
        fd1.f150a.getClass();
        v = new ex0[]{va1Var, new va1(ActivityThreadsStat.class, "threads_show_all", "getThreads_show_all()Landroid/widget/CheckBox;"), new va1(ActivityThreadsStat.class, "threads_rotate", "getThreads_rotate()Landroid/widget/ImageView;"), new va1(ActivityThreadsStat.class, "export_screenshot", "getExport_screenshot()Landroid/widget/ImageView;"), new va1(ActivityThreadsStat.class, "thread_stats_container", "getThread_stats_container()Landroid/view/View;"), new va1(ActivityThreadsStat.class, "thread_stats", "getThread_stats()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityThreadsStat.class, "chart_session_name", "getChart_session_name()Landroid/widget/TextView;"), new va1(ActivityThreadsStat.class, "chart_session_time", "getChart_session_time()Landroid/widget/TextView;"), new va1(ActivityThreadsStat.class, "chart_session_logo", "getChart_session_logo()Landroid/widget/ImageView;"), new va1(ActivityThreadsStat.class, "chart_view_size", "getChart_view_size()Landroid/widget/TextView;")};
    }

    public ActivityThreadsStat() {
        xk1.o(this, R.id.layout_app_bar);
        this.d = xk1.o(this, R.id.threads_show_all);
        this.e = xk1.o(this, R.id.threads_rotate);
        this.f = xk1.o(this, R.id.export_screenshot);
        this.g = xk1.o(this, R.id.thread_stats_container);
        this.h = xk1.o(this, R.id.thread_stats);
        this.i = xk1.o(this, R.id.chart_session_name);
        this.j = xk1.o(this, R.id.chart_session_time);
        this.k = xk1.o(this, R.id.chart_session_logo);
        this.l = xk1.o(this, R.id.chart_view_size);
        fq fqVar = Scene.e;
        this.m = new h81(nv1.u());
        this.n = -1L;
        ud0 ud0Var = ud0.c;
        this.o = ud0Var;
        this.q = ud0Var;
        this.r = vd0.c;
    }

    public static final void p(ActivityThreadsStat activityThreadsStat, lr0 lr0Var) {
        activityThreadsStat.getClass();
        if (Build.VERSION.SDK_INT >= 29) {
            lr0Var.b();
            return;
        }
        if (gz.a(activityThreadsStat, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            lr0Var.b();
            return;
        }
        activityThreadsStat.u = lr0Var;
        activityThreadsStat.requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 17);
        fq fqVar = Scene.e;
        String string = activityThreadsStat.getString(R.string.kr_write_external_storage);
        xk1.z(string, "getString(R.string.kr_write_external_storage)");
        nv1.Y(string, 0);
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
        fq fqVar = Scene.e;
        Scene.g.postDelayed(new z9(7, this), 300L);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.activity_threads_stat);
        setBackArrow();
        ex0[] ex0VarArr = v;
        final int i = 0;
        ((ImageView) this.f.a(ex0VarArr[3])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fh
            public final /* synthetic */ ActivityThreadsStat d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                ActivityThreadsStat activityThreadsStat = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityThreadsStat.v;
                        xk1.A(activityThreadsStat, "this$0");
                        xk1.z(view, "view");
                        xk1.y1(activityThreadsStat, view, R.menu.menu_fps_export, new p20(11, activityThreadsStat));
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityThreadsStat.v;
                        xk1.A(activityThreadsStat, "this$0");
                        int i3 = 6;
                        if (activityThreadsStat.getRequestedOrientation() < 0 ? activityThreadsStat.getResources().getConfiguration().orientation == 2 : activityThreadsStat.getRequestedOrientation() == 6) {
                            i3 = 7;
                        }
                        activityThreadsStat.setRequestedOrientation(i3);
                        break;
                }
            }
        });
        final int i2 = 1;
        ((CheckBox) this.d.a(ex0VarArr[1])).setOnCheckedChangeListener(new aw(6, this));
        ((ImageView) this.e.a(ex0VarArr[2])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fh
            public final /* synthetic */ ActivityThreadsStat d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                ActivityThreadsStat activityThreadsStat = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityThreadsStat.v;
                        xk1.A(activityThreadsStat, "this$0");
                        xk1.z(view, "view");
                        xk1.y1(activityThreadsStat, view, R.menu.menu_fps_export, new p20(11, activityThreadsStat));
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActivityThreadsStat.v;
                        xk1.A(activityThreadsStat, "this$0");
                        int i3 = 6;
                        if (activityThreadsStat.getRequestedOrientation() < 0 ? activityThreadsStat.getResources().getConfiguration().orientation == 2 : activityThreadsStat.getRequestedOrientation() == 6) {
                            i3 = 7;
                        }
                        activityThreadsStat.setRequestedOrientation(i3);
                        break;
                }
            }
        });
        RecyclerView s = s();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.n1(1);
        linearLayoutManager.y = false;
        s.setLayoutManager(linearLayoutManager);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            long j = extras.getLong("sessionId");
            Intent intent2 = getIntent();
            q30.K0(q30.b(za0.b), null, new oh(this, j, intent2 != null ? intent2.getExtras() : null, null), 3);
        }
        p5.autoLayout$default(this, null, 1, null);
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        LruCache lruCache = ThreadCPUView.t;
        ThreadCPUView.t.evictAll();
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity, a.j6
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        xk1.A(strArr, "permissions");
        xk1.A(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 17) {
            lr0 lr0Var = this.u;
            this.u = null;
            Integer valueOf = iArr.length != 0 ? Integer.valueOf(iArr[0]) : null;
            if (valueOf == null || valueOf.intValue() != 0 || lr0Var == null) {
                return;
            }
            lr0Var.b();
        }
    }

    public final void q() {
        u31 u31Var = this.p;
        if (u31Var == null) {
            return;
        }
        List r = r();
        int i = 0;
        ((CheckBox) this.d.a(v[1])).setVisibility(this.o.size() > 20 ? 0 : 8);
        ml mlVar = this.s;
        if (mlVar == null) {
            this.s = new ml(getContext(), this.n, r, u31Var, this.q, this.r);
            s().setAdapter(this.s);
            return;
        }
        List L2 = ww.L2(r, new vz(17));
        List list = mlVar.k;
        mlVar.k = L2;
        int min = Math.min(list.size(), L2.size());
        while (i < min && ((fp1) list.get(i)).f159a == ((fp1) L2.get(i)).f159a && xk1.g(((fp1) list.get(i)).a(), ((fp1) L2.get(i)).a())) {
            i++;
        }
        xb1 xb1Var = mlVar.c;
        if (i < min) {
            xb1Var.d(i, min - i, null);
        }
        if (list.size() < L2.size()) {
            xb1Var.e(list.size(), L2.size() - list.size());
        } else if (list.size() > L2.size()) {
            xb1Var.f(L2.size(), list.size() - L2.size());
        }
    }

    public final List r() {
        List L2 = ww.L2(this.o, new vz(27));
        return (this.t || L2.size() <= 20) ? L2 : ww.M2(L2, 15);
    }

    public final RecyclerView s() {
        return (RecyclerView) this.h.a(v[5]);
    }

    public final View t() {
        return this.g.a(v[4]);
    }
}
