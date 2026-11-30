package com.omarea.vtools.activities;

import a.al0;
import a.br1;
import a.ex0;
import a.fc0;
import a.fd1;
import a.ff1;
import a.gu1;
import a.ho0;
import a.k8;
import a.nv1;
import a.p20;
import a.p4;
import a.p5;
import a.u8;
import a.va1;
import a.w51;
import a.wr0;
import a.xk1;
import a.zf0;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Environment;
import com.omarea.ui.TreemapView;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityFilesTreemap extends p5 implements al0 {
    public static final /* synthetic */ ex0[] h;
    public final gu1 d = xk1.o(this, R.id.breadcrumb_bar);
    public final gu1 e = xk1.o(this, R.id.treemap_view);
    public final int f = 65401;
    public wr0 g;

    static {
        va1 va1Var = new va1(ActivityFilesTreemap.class, "breadcrumb_bar", "getBreadcrumb_bar()Lcom/omarea/ui/files/BreadcrumbView;");
        fd1.f150a.getClass();
        h = new ex0[]{va1Var, new va1(ActivityFilesTreemap.class, "treemap_view", "getTreemap_view()Lcom/omarea/ui/TreemapView;")};
    }

    @Override // a.al0
    public final void b(String str, wr0 wr0Var) {
        this.g = wr0Var;
        ActivityFileSelector.m.getClass();
        startActivityForResult(fc0.f(this, str), this.f);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == this.f) {
            String stringExtra = (i2 != -1 || intent == null) ? null : intent.getStringExtra("file");
            wr0 wr0Var = this.g;
            if (wr0Var != null) {
                this.g = null;
                if (stringExtra != null) {
                    wr0Var.i(stringExtra);
                }
            }
        }
        super.onActivityResult(i, i2, intent);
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
        setContentView(R.layout.activity_files_treemap);
        setBackArrow();
        String stringExtra = getIntent().getStringExtra("dir");
        if (stringExtra == null) {
            stringExtra = Environment.getExternalStorageDirectory().getAbsolutePath();
        }
        p().setOnPathChange(new u8(this, 0));
        int i = 1;
        ((BreadcrumbView) this.d.a(h[0])).setOnNavigate(new u8(this, i));
        p().setOnNodeClick(new k8(new w51(this, 2), i));
        p().setOnNodeLongClick(new u8(this, 2));
        int i2 = 7;
        p().setIconLoader(new p20(i2, new zf0(this)));
        p().setDataLoader(p4.h);
        xk1.z(stringExtra, "targetDir");
        ff1 s = nv1.s(stringExtra);
        TreemapView p = p();
        String str = s.b;
        p.setData(new br1(str.length() == 0 ? stringExtra : str, 0L, true, s, 6));
        p5.autoLayout$default(this, null, 1, null);
        getOnBackPressedDispatcher().a(this, new ho0(this, i2));
    }

    public final TreemapView p() {
        return (TreemapView) this.e.a(h[1]);
    }
}
