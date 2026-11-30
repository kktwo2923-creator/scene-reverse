package com.omarea.vtools.activities;

import a.dl1;
import a.ex0;
import a.f1;
import a.f30;
import a.fd1;
import a.gu1;
import a.mw;
import a.p5;
import a.va1;
import a.xk1;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppActivity;
import com.omarea.vtools.activities.ActivityQuickStart;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityAppActivity extends p5 {
    public static final /* synthetic */ ex0[] n;
    public final gu1 d = xk1.o(this, R.id.action_save);
    public final gu1 e = xk1.o(this, R.id.action_start);
    public final gu1 f = xk1.o(this, R.id.edit_activity);
    public final gu1 g = xk1.o(this, R.id.edit_icon);
    public final gu1 h = xk1.o(this, R.id.edit_pkg);
    public final gu1 i = xk1.o(this, R.id.edit_title);
    public final gu1 j = xk1.o(this, R.id.state_enable);
    public final gu1 k = xk1.o(this, R.id.state_exported);
    public String l = "";
    public String m = "";

    static {
        va1 va1Var = new va1(ActivityAppActivity.class, "action_save", "getAction_save()Landroid/widget/Button;");
        fd1.f150a.getClass();
        n = new ex0[]{va1Var, new va1(ActivityAppActivity.class, "action_start", "getAction_start()Landroid/widget/Button;"), new va1(ActivityAppActivity.class, "edit_activity", "getEdit_activity()Lcom/omarea/common/ui/InputView;"), new va1(ActivityAppActivity.class, "edit_icon", "getEdit_icon()Landroid/widget/ImageView;"), new va1(ActivityAppActivity.class, "edit_pkg", "getEdit_pkg()Lcom/omarea/common/ui/InputView;"), new va1(ActivityAppActivity.class, "edit_title", "getEdit_title()Lcom/omarea/common/ui/InputView;"), new va1(ActivityAppActivity.class, "state_enable", "getState_enable()Landroid/widget/TextView;"), new va1(ActivityAppActivity.class, "state_exported", "getState_exported()Landroid/widget/TextView;")};
    }

    public final void loadData() {
        String string;
        String string2;
        PackageManager packageManager = getPackageManager();
        final int i = 0;
        final ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.l, this.m), 0);
        xk1.z(activityInfo, "pm.getActivityInfo(Compo…me(pkgName, activity), 0)");
        String obj = activityInfo.loadLabel(packageManager).toString();
        ex0[] ex0VarArr = n;
        ((InputView) this.i.a(ex0VarArr[5])).setText(obj);
        setTitle(obj);
        InputView inputView = (InputView) this.f.a(ex0VarArr[2]);
        String str = activityInfo.name;
        xk1.z(str, "activityInfo.name");
        inputView.setText(str);
        InputView inputView2 = (InputView) this.h.a(ex0VarArr[4]);
        String str2 = activityInfo.packageName;
        xk1.z(str2, "activityInfo.packageName");
        inputView2.setText(str2);
        ((ImageView) this.g.a(ex0VarArr[3])).setImageDrawable(activityInfo.loadIcon(packageManager));
        TextView textView = (TextView) this.k.a(ex0VarArr[7]);
        if (activityInfo.exported) {
            textView.setTextColor(-16711936);
            string = getString(R.string.am_exported);
        } else {
            textView.setTextColor(-65536);
            string = getString(R.string.am_no_exported);
        }
        textView.setText(string);
        TextView textView2 = (TextView) this.j.a(ex0VarArr[6]);
        if (activityInfo.enabled) {
            textView2.setTextColor(-16711936);
            string2 = getString(R.string.enabled);
        } else {
            textView2.setTextColor(-65536);
            string2 = getString(R.string.not_enabled);
        }
        textView2.setText(string2);
        final int i2 = 1;
        ((Button) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener() { // from class: a.s3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                ActivityAppActivity activityAppActivity = this;
                ActivityInfo activityInfo2 = activityInfo;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppActivity.n;
                        xk1.A(activityInfo2, "$activityInfo");
                        xk1.A(activityAppActivity, "this$0");
                        if (!activityInfo2.enabled) {
                            Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_activity_disabled), 1).show();
                            break;
                        } else if (!activityInfo2.exported && !xk1.g(activityInfo2.packageName, activityAppActivity.getContext().getPackageName())) {
                            activityAppActivity.q();
                            break;
                        } else {
                            try {
                                activityAppActivity.startActivity(activityAppActivity.p());
                                break;
                            } catch (ActivityNotFoundException unused) {
                                activityInfo2.exported = false;
                                activityAppActivity.q();
                                return;
                            } catch (SecurityException unused2) {
                                activityInfo2.exported = false;
                                activityAppActivity.q();
                                return;
                            } catch (Exception e) {
                                Toast.makeText(activityAppActivity, "Exception " + e.getMessage(), 1).show();
                                return;
                            }
                        }
                    default:
                        ex0[] ex0VarArr3 = ActivityAppActivity.n;
                        xk1.A(activityInfo2, "$activityInfo");
                        xk1.A(activityAppActivity, "this$0");
                        if (!activityInfo2.enabled) {
                            Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_activity_disabled), 1).show();
                            break;
                        } else {
                            boolean z = !activityInfo2.exported;
                            Intent p = activityAppActivity.p();
                            ex0[] ex0VarArr4 = ActivityAppActivity.n;
                            String obj2 = ((InputView) activityAppActivity.i.a(ex0VarArr4[5])).getText().toString();
                            Drawable drawable = ((ImageView) activityAppActivity.g.a(ex0VarArr4[3])).getDrawable();
                            xk1.z(drawable, "edit_icon.drawable");
                            xk1.A(obj2, "title");
                            try {
                                Object systemService = activityAppActivity.getSystemService("shortcut");
                                xk1.y(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
                                ShortcutManager shortcutManager = (ShortcutManager) systemService;
                                if (shortcutManager.isRequestPinShortcutSupported()) {
                                    Intent intent = new Intent("android.intent.action.MAIN");
                                    intent.putExtras(p);
                                    if (z) {
                                        intent.setClassName(activityAppActivity, new ComponentName(activityAppActivity, (Class<?>) ActivityQuickStart.class).getClassName());
                                        intent.setFlags(1082130432);
                                        ComponentName component = p.getComponent();
                                        intent.putExtra("packageName", component != null ? component.getPackageName() : null);
                                        ComponentName component2 = p.getComponent();
                                        intent.putExtra("className", component2 != null ? component2.getClassName() : null);
                                    } else {
                                        intent.setComponent(p.getComponent());
                                    }
                                    ComponentName component3 = p.getComponent();
                                    xk1.x(component3);
                                    String packageName = component3.getPackageName();
                                    ComponentName component4 = p.getComponent();
                                    xk1.x(component4);
                                    String str3 = packageName + "/" + component4.getClassName();
                                    ShortcutInfo.Builder builder = new ShortcutInfo.Builder(activityAppActivity, str3);
                                    int intrinsicWidth = drawable.getIntrinsicWidth();
                                    int intrinsicHeight = drawable.getIntrinsicHeight();
                                    Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                                    Canvas canvas = new Canvas(createBitmap);
                                    drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                                    drawable.draw(canvas);
                                    ShortcutInfo.Builder intent2 = builder.setIcon(Icon.createWithBitmap(createBitmap)).setShortLabel(obj2).setIntent(intent);
                                    if (z) {
                                        intent2.setActivity(new ComponentName(activityAppActivity, (Class<?>) ActivityQuickStart.class));
                                    }
                                    ShortcutInfo build = intent2.build();
                                    xk1.z(build, "Builder(context, id)\n   …                 .build()");
                                    PendingIntent broadcast = PendingIntent.getBroadcast(activityAppActivity, 0, new Intent(), 201326592);
                                    List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                                    xk1.z(pinnedShortcuts, "shortcutManager.pinnedShortcuts");
                                    Iterator<ShortcutInfo> it = pinnedShortcuts.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            shortcutManager.requestPinShortcut(build, broadcast.getIntentSender());
                                        } else if (xk1.g(it.next().getId(), str3)) {
                                            shortcutManager.updateShortcuts(new z2(build, 1));
                                        }
                                    }
                                }
                                Toast.makeText(activityAppActivity, "OK", 0).show();
                                break;
                            } catch (Exception e2) {
                                Log.e("ShortcutManager", e2.getMessage());
                                Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_shortcut_fail), 0).show();
                            }
                        }
                }
            }
        });
        ((Button) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener() { // from class: a.s3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ActivityAppActivity activityAppActivity = this;
                ActivityInfo activityInfo2 = activityInfo;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAppActivity.n;
                        xk1.A(activityInfo2, "$activityInfo");
                        xk1.A(activityAppActivity, "this$0");
                        if (!activityInfo2.enabled) {
                            Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_activity_disabled), 1).show();
                            break;
                        } else if (!activityInfo2.exported && !xk1.g(activityInfo2.packageName, activityAppActivity.getContext().getPackageName())) {
                            activityAppActivity.q();
                            break;
                        } else {
                            try {
                                activityAppActivity.startActivity(activityAppActivity.p());
                                break;
                            } catch (ActivityNotFoundException unused) {
                                activityInfo2.exported = false;
                                activityAppActivity.q();
                                return;
                            } catch (SecurityException unused2) {
                                activityInfo2.exported = false;
                                activityAppActivity.q();
                                return;
                            } catch (Exception e) {
                                Toast.makeText(activityAppActivity, "Exception " + e.getMessage(), 1).show();
                                return;
                            }
                        }
                    default:
                        ex0[] ex0VarArr3 = ActivityAppActivity.n;
                        xk1.A(activityInfo2, "$activityInfo");
                        xk1.A(activityAppActivity, "this$0");
                        if (!activityInfo2.enabled) {
                            Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_activity_disabled), 1).show();
                            break;
                        } else {
                            boolean z = !activityInfo2.exported;
                            Intent p = activityAppActivity.p();
                            ex0[] ex0VarArr4 = ActivityAppActivity.n;
                            String obj2 = ((InputView) activityAppActivity.i.a(ex0VarArr4[5])).getText().toString();
                            Drawable drawable = ((ImageView) activityAppActivity.g.a(ex0VarArr4[3])).getDrawable();
                            xk1.z(drawable, "edit_icon.drawable");
                            xk1.A(obj2, "title");
                            try {
                                Object systemService = activityAppActivity.getSystemService("shortcut");
                                xk1.y(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
                                ShortcutManager shortcutManager = (ShortcutManager) systemService;
                                if (shortcutManager.isRequestPinShortcutSupported()) {
                                    Intent intent = new Intent("android.intent.action.MAIN");
                                    intent.putExtras(p);
                                    if (z) {
                                        intent.setClassName(activityAppActivity, new ComponentName(activityAppActivity, (Class<?>) ActivityQuickStart.class).getClassName());
                                        intent.setFlags(1082130432);
                                        ComponentName component = p.getComponent();
                                        intent.putExtra("packageName", component != null ? component.getPackageName() : null);
                                        ComponentName component2 = p.getComponent();
                                        intent.putExtra("className", component2 != null ? component2.getClassName() : null);
                                    } else {
                                        intent.setComponent(p.getComponent());
                                    }
                                    ComponentName component3 = p.getComponent();
                                    xk1.x(component3);
                                    String packageName = component3.getPackageName();
                                    ComponentName component4 = p.getComponent();
                                    xk1.x(component4);
                                    String str3 = packageName + "/" + component4.getClassName();
                                    ShortcutInfo.Builder builder = new ShortcutInfo.Builder(activityAppActivity, str3);
                                    int intrinsicWidth = drawable.getIntrinsicWidth();
                                    int intrinsicHeight = drawable.getIntrinsicHeight();
                                    Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                                    Canvas canvas = new Canvas(createBitmap);
                                    drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                                    drawable.draw(canvas);
                                    ShortcutInfo.Builder intent2 = builder.setIcon(Icon.createWithBitmap(createBitmap)).setShortLabel(obj2).setIntent(intent);
                                    if (z) {
                                        intent2.setActivity(new ComponentName(activityAppActivity, (Class<?>) ActivityQuickStart.class));
                                    }
                                    ShortcutInfo build = intent2.build();
                                    xk1.z(build, "Builder(context, id)\n   …                 .build()");
                                    PendingIntent broadcast = PendingIntent.getBroadcast(activityAppActivity, 0, new Intent(), 201326592);
                                    List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                                    xk1.z(pinnedShortcuts, "shortcutManager.pinnedShortcuts");
                                    Iterator<ShortcutInfo> it = pinnedShortcuts.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            shortcutManager.requestPinShortcut(build, broadcast.getIntentSender());
                                        } else if (xk1.g(it.next().getId(), str3)) {
                                            shortcutManager.updateShortcuts(new z2(build, 1));
                                        }
                                    }
                                }
                                Toast.makeText(activityAppActivity, "OK", 0).show();
                                break;
                            } catch (Exception e2) {
                                Log.e("ShortcutManager", e2.getMessage());
                                Toast.makeText(activityAppActivity, activityAppActivity.getString(R.string.am_shortcut_fail), 0).show();
                            }
                        }
                }
            }
        });
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        setContentView(R.layout.activity_app_activity);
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
        toolbar.setNavigationOnClickListener(new mw(17, this));
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey("activity") || !extras.containsKey("packageName")) {
            return;
        }
        this.l = String.valueOf(extras.getString("packageName"));
        this.m = String.valueOf(extras.getString("activity"));
        try {
            loadData();
        } catch (Throwable th) {
            xk1.R(th);
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
    }

    public final Intent p() {
        Intent intent = new Intent("android.intent.action.VIEW");
        ex0[] ex0VarArr = n;
        intent.setComponent(new ComponentName(((InputView) this.h.a(ex0VarArr[4])).getText().toString(), ((InputView) this.f.a(ex0VarArr[2])).getText().toString()));
        intent.addFlags(268435456);
        return intent;
    }

    public final void q() {
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            Toast.makeText(this, getString(R.string.am_activity_permission), 1).show();
            return;
        }
        ex0[] ex0VarArr = n;
        String j = dl1.j("am start -n '", ((InputView) this.h.a(ex0VarArr[4])).getText().toString(), "/", ((InputView) this.f.a(ex0VarArr[2])).getText().toString(), "'");
        xk1.A(j, "shell");
        f30.m(j);
    }
}
