package com.omarea.vtools.activities;

import a.am1;
import a.ex0;
import a.f1;
import a.fb0;
import a.fd1;
import a.gu1;
import a.ho0;
import a.j71;
import a.nv1;
import a.p5;
import a.ql;
import a.qt1;
import a.rx1;
import a.ta1;
import a.u2;
import a.v2;
import a.va1;
import a.w80;
import a.x2;
import a.xk1;
import a.y1;
import android.app.DownloadManager;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import java.util.Timer;
import java.util.UUID;

/* loaded from: classes.dex */
public final class ActionPageOnline extends p5 {
    public static final /* synthetic */ ex0[] p;
    public j71 m;
    public Timer o;
    public final gu1 d = xk1.o(this, R.id.kr_download_name);
    public final gu1 e = xk1.o(this, R.id.kr_download_name_copy);
    public final gu1 f = xk1.o(this, R.id.kr_download_progress);
    public final gu1 g = xk1.o(this, R.id.kr_download_state);
    public final gu1 h = xk1.o(this, R.id.kr_download_url);
    public final gu1 i = xk1.o(this, R.id.kr_download_url_copy);
    public final gu1 j = xk1.o(this, R.id.kr_online_root);
    public final gu1 k = xk1.o(this, R.id.kr_online_webview);
    public final ta1 l = new ta1(this, null);
    public final int n = 65400;

    static {
        va1 va1Var = new va1(ActionPageOnline.class, "kr_download_name", "getKr_download_name()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        p = new ex0[]{va1Var, new va1(ActionPageOnline.class, "kr_download_name_copy", "getKr_download_name_copy()Landroid/widget/ImageButton;"), new va1(ActionPageOnline.class, "kr_download_progress", "getKr_download_progress()Landroid/widget/ProgressBar;"), new va1(ActionPageOnline.class, "kr_download_state", "getKr_download_state()Landroid/widget/LinearLayout;"), new va1(ActionPageOnline.class, "kr_download_url", "getKr_download_url()Landroid/widget/TextView;"), new va1(ActionPageOnline.class, "kr_download_url_copy", "getKr_download_url_copy()Landroid/widget/ImageButton;"), new va1(ActionPageOnline.class, "kr_online_root", "getKr_online_root()Landroid/widget/RelativeLayout;"), new va1(ActionPageOnline.class, "kr_online_webview", "getKr_online_webview()Landroid/webkit/WebView;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String str;
        if (i == this.n) {
            Uri data = (intent == null || i2 != -1) ? null : intent.getData();
            j71 j71Var = this.m;
            if (j71Var != null) {
                if (data != null) {
                    try {
                        str = nv1.C(this, data);
                    } catch (Exception unused) {
                        str = null;
                    }
                    j71 j71Var2 = this.m;
                    if (j71Var2 != null) {
                        j71Var2.a(str);
                    }
                } else {
                    j71Var.a(null);
                }
            }
            this.m = null;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        String uuid;
        super.onCreate(bundle);
        setContentView(R.layout.activity_action_page_online);
        View findViewById = findViewById(R.id.toolbar);
        xk1.y(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) findViewById;
        setSupportActionBar(toolbar);
        setTitle(R.string.app_name);
        f1 supportActionBar = getSupportActionBar();
        xk1.x(supportActionBar);
        supportActionBar.n();
        f1 supportActionBar2 = getSupportActionBar();
        xk1.x(supportActionBar2);
        final int i = 1;
        supportActionBar2.m(true);
        final int i2 = 0;
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: a.r2
            public final /* synthetic */ ActionPageOnline d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ActionPageOnline actionPageOnline = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr = ActionPageOnline.p;
                        xk1.A(actionPageOnline, "this$0");
                        actionPageOnline.finish();
                        break;
                    case 1:
                        ex0[] ex0VarArr2 = ActionPageOnline.p;
                        xk1.A(actionPageOnline, "this$0");
                        Object systemService = actionPageOnline.getSystemService("clipboard");
                        xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.d.a(ActionPageOnline.p[0])).getText().toString()));
                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                        break;
                    default:
                        ex0[] ex0VarArr3 = ActionPageOnline.p;
                        xk1.A(actionPageOnline, "this$0");
                        Object systemService2 = actionPageOnline.getSystemService("clipboard");
                        xk1.y(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                        ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.h.a(ActionPageOnline.p[4])).getText().toString()));
                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                        break;
                }
            }
        });
        Intent intent = getIntent();
        if (intent.getExtras() != null && (extras = intent.getExtras()) != null) {
            if (extras.containsKey("title")) {
                String string = extras.getString("title");
                xk1.x(string);
                setTitle(string);
            }
            Window window = getWindow();
            window.clearFlags(67108864);
            window.getDecorView().setSystemUiVisibility(1280);
            window.addFlags(Integer.MIN_VALUE);
            if (!getThemeMode().f553a) {
                window.setStatusBarColor(-1);
                window.setNavigationBarColor(0);
                if (Build.VERSION.SDK_INT >= 29) {
                    window.setNavigationBarContrastEnforced(false);
                }
                rx1 h = qt1.h(window.getDecorView());
                if (h != null) {
                    h.b(true);
                    h.a(true);
                }
            }
            getWindow().getDecorView().setSystemUiVisibility(1024);
            ex0[] ex0VarArr = p;
            ((RelativeLayout) this.j.a(ex0VarArr[6])).setFitsSystemWindows(true);
            if (extras.containsKey("config")) {
                String string2 = extras.getString("config");
                xk1.x(string2);
                q(string2);
            } else if (extras.containsKey("url")) {
                String string3 = extras.getString("url");
                xk1.x(string3);
                q(string3);
            }
            if (extras.containsKey("downloadUrl")) {
                fb0 fb0Var = new fb0(this);
                String string4 = extras.getString("downloadUrl");
                xk1.x(string4);
                if (extras.containsKey("taskId")) {
                    uuid = extras.getString("taskId");
                    xk1.x(uuid);
                } else {
                    uuid = UUID.randomUUID().toString();
                }
                String str = uuid;
                xk1.z(str, "if (extras.containsKey(\"…D.randomUUID().toString()");
                final int i3 = 2;
                if (checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    fb0Var.c(str, 0);
                    requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, 2);
                    int i4 = w80.f674a;
                    String string5 = getString(R.string.kr_write_external_storage);
                    xk1.z(string5, "getString(R.string.kr_write_external_storage)");
                    nv1.G(this, "", string5, null);
                } else {
                    Long a2 = fb0Var.a(string4, null, null, str, null);
                    if (a2 != null) {
                        ((TextView) this.h.a(ex0VarArr[4])).setText(string4);
                        boolean z = extras.containsKey("autoClose") && extras.getBoolean("autoClose");
                        fb0Var.c(str, 0);
                        long longValue = a2.longValue();
                        ((LinearLayout) this.g.a(ex0VarArr[3])).setVisibility(0);
                        Object systemService = getSystemService("download");
                        xk1.y(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                        DownloadManager.Query filterById = new DownloadManager.Query().setFilterById(longValue);
                        ((ImageButton) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.r2
                            public final /* synthetic */ ActionPageOnline d;

                            {
                                this.d = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i32 = i;
                                ActionPageOnline actionPageOnline = this.d;
                                switch (i32) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr2 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        actionPageOnline.finish();
                                        break;
                                    case 1:
                                        ex0[] ex0VarArr22 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        Object systemService2 = actionPageOnline.getSystemService("clipboard");
                                        xk1.y(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.d.a(ActionPageOnline.p[0])).getText().toString()));
                                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                                        break;
                                    default:
                                        ex0[] ex0VarArr3 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        Object systemService22 = actionPageOnline.getSystemService("clipboard");
                                        xk1.y(systemService22, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService22).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.h.a(ActionPageOnline.p[4])).getText().toString()));
                                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                                        break;
                                }
                            }
                        });
                        ((ImageButton) this.i.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.r2
                            public final /* synthetic */ ActionPageOnline d;

                            {
                                this.d = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i32 = i3;
                                ActionPageOnline actionPageOnline = this.d;
                                switch (i32) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        ex0[] ex0VarArr2 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        actionPageOnline.finish();
                                        break;
                                    case 1:
                                        ex0[] ex0VarArr22 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        Object systemService2 = actionPageOnline.getSystemService("clipboard");
                                        xk1.y(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService2).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.d.a(ActionPageOnline.p[0])).getText().toString()));
                                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                                        break;
                                    default:
                                        ex0[] ex0VarArr3 = ActionPageOnline.p;
                                        xk1.A(actionPageOnline, "this$0");
                                        Object systemService22 = actionPageOnline.getSystemService("clipboard");
                                        xk1.y(systemService22, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService22).setPrimaryClip(ClipData.newPlainText("text", ((TextView) actionPageOnline.h.a(ActionPageOnline.p[4])).getText().toString()));
                                        Toast.makeText(actionPageOnline, actionPageOnline.getString(R.string.copy_success), 0).show();
                                        break;
                                }
                            }
                        });
                        Handler handler = new Handler(Looper.getMainLooper());
                        fb0 fb0Var2 = new fb0(this);
                        Timer timer = new Timer("ProgressPolling");
                        this.o = timer;
                        timer.schedule(new x2((DownloadManager) systemService, filterById, this, handler, fb0Var2, longValue, str, z), 200L, 500L);
                    } else {
                        fb0Var.c(str, -1);
                    }
                }
            }
        }
        getOnBackPressedDispatcher().a(this, new ho0(this, i));
    }

    @Override // a.p5, a.pm, a.xm0, android.app.Activity
    public final void onDestroy() {
        Timer timer = this.o;
        if (timer != null) {
            timer.cancel();
            this.o = null;
        }
        super.onDestroy();
    }

    public final WebView p() {
        return (WebView) this.k.a(p[7]);
    }

    public final void q(String str) {
        p().setVisibility(0);
        p().setWebChromeClient(new u2(this, 0));
        p().setWebViewClient(new v2(0, this));
        p().loadUrl(str);
        new ql(p(), new y1(1, this)).D(this, am1.z2(str, "file:///android_asset"));
    }
}
