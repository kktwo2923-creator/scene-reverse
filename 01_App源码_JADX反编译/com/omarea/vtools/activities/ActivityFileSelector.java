package com.omarea.vtools.activities;

import a.al;
import a.am1;
import a.b8;
import a.d4;
import a.dl1;
import a.ex0;
import a.f1;
import a.fc0;
import a.fd1;
import a.gu1;
import a.ho0;
import a.lx;
import a.nv1;
import a.p5;
import a.sg0;
import a.ta1;
import a.va1;
import a.wj;
import a.xk1;
import a.ym1;
import a.z7;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final class ActivityFileSelector extends p5 {
    public static final fc0 m;
    public static final /* synthetic */ ex0[] n;
    public static final int o;
    public wj g;
    public al h;
    public final gu1 d = xk1.o(this, R.id.btn_ok);
    public final gu1 e = xk1.o(this, R.id.file_selector_list);
    public final gu1 f = xk1.o(this, R.id.btn_favorite);
    public String i = "";
    public int j = 0;
    public String k = "";
    public final ym1 l = new ym1(d4.g);

    static {
        va1 va1Var = new va1(ActivityFileSelector.class, "btn_ok", "getBtn_ok()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        n = new ex0[]{va1Var, new va1(ActivityFileSelector.class, "file_selector_list", "getFile_selector_list()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityFileSelector.class, "btn_favorite", "getBtn_favorite()Landroid/widget/ImageView;")};
        m = new fc0(16, 0);
        o = 1;
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_file_selector);
        View findViewById = findViewById(R.id.toolbar);
        xk1.y(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) findViewById;
        setSupportActionBar(toolbar);
        f1 supportActionBar = getSupportActionBar();
        xk1.x(supportActionBar);
        supportActionBar.n();
        f1 supportActionBar2 = getSupportActionBar();
        xk1.x(supportActionBar2);
        supportActionBar2.m(true);
        toolbar.setNavigationOnClickListener(new z7(this, 3));
        getOnBackPressedDispatcher().a(this, new ho0(this, 5));
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            if (extras.containsKey("extension")) {
                Bundle extras2 = getIntent().getExtras();
                xk1.x(extras2);
                String str = extras2.getString("extension");
                this.i = str;
                if (!am1.z2(str, ".")) {
                    this.i = dl1.h(".", this.i);
                }
                if (this.i.length() > 0) {
                    CharSequence title = getTitle();
                    setTitle(((Object) title) + "(" + this.i + ")");
                }
            }
            if (extras.containsKey("mode")) {
                int i = extras.getInt("mode");
                this.j = i;
                if (i != o) {
                    ((ImageView) this.d.a(n[0])).setVisibility(8);
                } else if (extras.containsKey("title")) {
                    Bundle extras3 = getIntent().getExtras();
                    xk1.x(extras3);
                    setTitle(extras3.getString("title"));
                } else {
                    setTitle(getString(R.string.title_activity_folder_selector));
                }
            }
            if (extras.containsKey("start")) {
                String string = extras.getString("start");
                xk1.x(string);
                this.k = string;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0025, code lost:
    
        if (r0.canRead() != false) goto L11;
     */
    @Override // a.p5, a.xm0, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResume() {
        File file;
        wj wjVar;
        super.onResume();
        if (this.k.length() > 0) {
            file = new File(this.k);
        } else {
            try {
                file = new File(sg0.f545a);
                if (file.exists()) {
                }
            } catch (Exception unused) {
            }
            file = null;
            if (file == null) {
                file = new File(sg0.f545a);
            }
        }
        boolean booleanValue = ((Boolean) this.l.a()).booleanValue();
        gu1 gu1Var = this.d;
        ex0[] ex0VarArr = n;
        int i = 1;
        int i2 = 0;
        int i3 = o;
        if (booleanValue) {
            String absolutePath = file.getAbsolutePath();
            xk1.z(absolutePath, "startDir.absolutePath");
            this.h = new al(nv1.s(absolutePath), new b8(this, i), new ta1(this, null), this.j != i3 ? this.i : null, false);
            p().setLayoutManager(new LinearLayoutManager(1));
            p().setAdapter(this.h);
            ((ImageView) gu1Var.a(ex0VarArr[0])).setOnClickListener(new z7(this, i2));
        } else {
            if (file.exists() && file.isDirectory() && file.listFiles() == null) {
                Toast.makeText(getApplicationContext(), getString(R.string.file_access_fail), 1).show();
                return;
            }
            lx lxVar = new lx(28, this);
            if (this.j == i3) {
                wjVar = new wj(file, lxVar, new ta1(this, null), null);
                wjVar.o = true;
            } else {
                wjVar = new wj(file, lxVar, new ta1(this, null), this.i);
                wjVar.o = false;
            }
            this.g = wjVar;
            p().setLayoutManager(new LinearLayoutManager(1));
            p().setAdapter(this.g);
            ((ImageView) gu1Var.a(ex0VarArr[0])).setOnClickListener(new z7(this, i));
        }
        ((ImageView) this.f.a(ex0VarArr[2])).setOnClickListener(new z7(this, 2));
    }

    public final RecyclerView p() {
        return (RecyclerView) this.e.a(n[1]);
    }
}
