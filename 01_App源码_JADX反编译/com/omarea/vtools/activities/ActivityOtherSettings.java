package com.omarea.vtools.activities;

import a.a90;
import a.am1;
import a.b71;
import a.bt;
import a.d80;
import a.ed1;
import a.ex0;
import a.f30;
import a.fd1;
import a.fe1;
import a.fq;
import a.gu1;
import a.i11;
import a.i9;
import a.ld;
import a.md;
import a.mj1;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.q4;
import a.qs1;
import a.sd1;
import a.sg0;
import a.to1;
import a.uj1;
import a.va1;
import a.vh1;
import a.w80;
import a.wk1;
import a.ww;
import a.xk1;
import a.yl1;
import a.ym1;
import a.zj;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.services.KeepAliveService;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class ActivityOtherSettings extends p5 {
    public static final /* synthetic */ ex0[] t;
    public final gu1 d = xk1.o(this, R.id.privacy_policy);
    public final gu1 e = xk1.o(this, R.id.settings_daemon_alive);
    public final gu1 f = xk1.o(this, R.id.settings_daemon_auto);
    public final gu1 g = xk1.o(this, R.id.settings_debug_layer);
    public final gu1 h = xk1.o(this, R.id.settings_ft_monitor);
    public final gu1 i = xk1.o(this, R.id.settings_float_accessibility);
    public final gu1 j = xk1.o(this, R.id.settings_kernel_mem);
    public final gu1 k = xk1.o(this, R.id.settings_language_package);
    public final gu1 l = xk1.o(this, R.id.settings_language_package_export);
    public final gu1 m = xk1.o(this, R.id.settings_layer_keep);
    public final gu1 n = xk1.o(this, R.id.settings_next_release);
    public final gu1 o = xk1.o(this, R.id.sync_download);
    public final gu1 p = xk1.o(this, R.id.sync_menu);
    public final gu1 q = xk1.o(this, R.id.shortcut_slots);
    public final gu1 r = xk1.o(this, R.id.sync_upload);
    public final ym1 s = new ym1(new md(1, this));

    static {
        va1 va1Var = new va1(ActivityOtherSettings.class, "privacy_policy", "getPrivacy_policy()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        t = new ex0[]{va1Var, new va1(ActivityOtherSettings.class, "settings_daemon_alive", "getSettings_daemon_alive()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_daemon_auto", "getSettings_daemon_auto()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_debug_layer", "getSettings_debug_layer()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_ft_monitor", "getSettings_ft_monitor()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_float_accessibility", "getSettings_float_accessibility()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_kernel_mem", "getSettings_kernel_mem()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_language_package", "getSettings_language_package()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_language_package_export", "getSettings_language_package_export()Landroid/widget/TextView;"), new va1(ActivityOtherSettings.class, "settings_layer_keep", "getSettings_layer_keep()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "settings_next_release", "getSettings_next_release()Landroid/widget/Switch;"), new va1(ActivityOtherSettings.class, "sync_download", "getSync_download()Landroid/widget/Button;"), new va1(ActivityOtherSettings.class, "sync_menu", "getSync_menu()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityOtherSettings.class, "shortcut_slots", "getShortcut_slots()Landroid/widget/LinearLayout;"), new va1(ActivityOtherSettings.class, "sync_upload", "getSync_upload()Landroid/widget/Button;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        ym1 ym1Var;
        String str;
        Resources resources;
        String str2;
        Resources resources2;
        String str3;
        String str4;
        sd1 sd1Var;
        Iterator it;
        List Y1;
        String string;
        List Y12;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 222) {
                ed1 ed1Var = new ed1();
                Context context = getContext();
                Bitmap bitmap = null;
                Uri data = intent != null ? intent.getData() : null;
                xk1.A(context, "context");
                ContentResolver contentResolver = context.getContentResolver();
                xk1.z(contentResolver, "context.contentResolver");
                try {
                    xk1.x(data);
                    InputStream openInputStream = contentResolver.openInputStream(data);
                    if (openInputStream != null) {
                        Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream);
                        openInputStream.close();
                        bitmap = decodeStream;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
                if (bitmap == null) {
                    return;
                }
                ed1Var.c = bitmap;
                int height = getWindow().getDecorView().getHeight();
                if (((Bitmap) ed1Var.c).getHeight() > height) {
                    Bitmap bitmap2 = (Bitmap) ed1Var.c;
                    float height2 = height / bitmap2.getHeight();
                    int width = bitmap2.getWidth();
                    int height3 = bitmap2.getHeight();
                    Matrix matrix = new Matrix();
                    matrix.postScale(height2, height2);
                    Bitmap createBitmap = Bitmap.createBitmap(bitmap2, 0, 0, width, height3, matrix, true);
                    if (createBitmap != null) {
                        bitmap2 = createBitmap;
                    }
                    ed1Var.c = bitmap2;
                }
                new d80(this, 1).b(true, new i9(this, 2, ed1Var));
                return;
            }
            if (i == 9999) {
                xk1.x(intent);
                String stringExtra = intent.getStringExtra("file");
                xk1.x(stringExtra);
                ym1 ym1Var2 = fe1.d;
                fe1 z = mz.z();
                File file = new File(stringExtra);
                z.getClass();
                String str5 = "<item> * ";
                String str6 = sg0.f545a;
                ym1 ym1Var3 = z.f152a;
                sg0.f(new File((String) ym1Var3.a()), xk1.X0(file));
                z.d();
                fq fqVar = Scene.e;
                Context applicationContext = nv1.u().getApplicationContext();
                xk1.z(applicationContext, "Scene.context.applicationContext");
                Locale locale = Locale.SIMPLIFIED_CHINESE;
                xk1.z(locale, "SIMPLIFIED_CHINESE");
                Resources c = fe1.c(applicationContext, locale);
                String packageName = nv1.u().getPackageName();
                StringBuilder sb = new StringBuilder();
                sd1 sd1Var2 = new sd1("(%d|%s|%.[0-9]f)");
                ArrayList arrayList = new ArrayList();
                Iterator it2 = z.b.entrySet().iterator();
                while (true) {
                    ym1Var = ym1Var3;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it2.next();
                    try {
                        it = it2;
                        try {
                            str3 = str5;
                            try {
                                int identifier = c.getIdentifier((String) entry.getKey(), "string", packageName);
                                Y1 = uj1.Y1(sd1.b(sd1Var2, (CharSequence) entry.getValue()));
                                string = c.getString(identifier);
                                resources2 = c;
                            } catch (Throwable th) {
                                th = th;
                                resources2 = c;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            resources2 = c;
                            str3 = str5;
                        }
                        try {
                            xk1.z(string, "res.getString(id)");
                            Y12 = uj1.Y1(sd1.b(sd1Var2, string));
                            sd1Var = sd1Var2;
                            try {
                                str4 = packageName;
                            } catch (Throwable th3) {
                                th = th3;
                                str4 = packageName;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            str4 = packageName;
                            sd1Var = sd1Var2;
                            xk1.R(th);
                            ym1Var3 = ym1Var;
                            str5 = str3;
                            it2 = it;
                            c = resources2;
                            sd1Var2 = sd1Var;
                            packageName = str4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        resources2 = c;
                        str3 = str5;
                        str4 = packageName;
                        sd1Var = sd1Var2;
                        it = it2;
                    }
                    try {
                    } catch (Throwable th6) {
                        th = th6;
                        xk1.R(th);
                        ym1Var3 = ym1Var;
                        str5 = str3;
                        it2 = it;
                        c = resources2;
                        sd1Var2 = sd1Var;
                        packageName = str4;
                    }
                    if (Y1.size() == Y12.size()) {
                        Iterator it3 = Y1.iterator();
                        int i3 = 0;
                        while (it3.hasNext()) {
                            int i4 = i3 + 1;
                            it3.next();
                            Iterator it4 = it3;
                            if (xk1.g(((i11) Y1.get(i3)).a(), ((i11) Y12.get(i3)).a())) {
                                i3 = i4;
                                it3 = it4;
                            }
                        }
                        ym1Var3 = ym1Var;
                        str5 = str3;
                        it2 = it;
                        c = resources2;
                        sd1Var2 = sd1Var;
                        packageName = str4;
                    }
                    arrayList.add(entry.getKey());
                    sb.append("🌍 ");
                    sb.append((String) entry.getKey());
                    sb.append("");
                    sb.append("\n");
                    sb.append("✅ ");
                    sb.append(am1.t2(string, "\n", " "));
                    sb.append("\n");
                    sb.append("❌ ");
                    sb.append(am1.t2((String) entry.getValue(), "\n", " "));
                    sb.append("\n\n\n");
                    ym1Var3 = ym1Var;
                    str5 = str3;
                    it2 = it;
                    c = resources2;
                    sd1Var2 = sd1Var;
                    packageName = str4;
                }
                Resources resources3 = c;
                String str7 = str5;
                String str8 = packageName;
                for (Map.Entry entry2 : z.c.entrySet()) {
                    try {
                        resources = resources3;
                        str2 = str8;
                        try {
                            int length = resources.getStringArray(resources.getIdentifier((String) entry2.getKey(), "array", str2)).length;
                            int length2 = ((Object[]) entry2.getValue()).length;
                            if (length != length2) {
                                arrayList.add(entry2.getKey());
                                sb.append("🌍 ");
                                sb.append((String) entry2.getKey());
                                sb.append("");
                                sb.append("\n");
                                sb.append("✅ ");
                                str = str7;
                                try {
                                    sb.append(str);
                                    sb.append(length);
                                    sb.append("\n");
                                    sb.append("❌ ");
                                    sb.append(str);
                                    sb.append(length2);
                                    sb.append("\n\n\n");
                                } catch (Throwable th7) {
                                    th = th7;
                                    xk1.R(th);
                                    resources3 = resources;
                                    str8 = str2;
                                    str7 = str;
                                }
                            } else {
                                str = str7;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str = str7;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str = str7;
                        resources = resources3;
                        str2 = str8;
                    }
                    resources3 = resources;
                    str8 = str2;
                    str7 = str;
                }
                if (sb.length() <= 0) {
                    Activity activity = Scene.i;
                    if (activity != null) {
                        activity.finishAffinity();
                    }
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                }
                HashMap hashMap = z.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry3 : hashMap.entrySet()) {
                    if (!arrayList.contains(entry3.getKey())) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                z.b = new LinkedHashMap(linkedHashMap);
                HashMap hashMap2 = z.c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry4 : hashMap2.entrySet()) {
                    if (!arrayList.contains(entry4.getKey())) {
                        linkedHashMap2.put(entry4.getKey(), entry4.getValue());
                    }
                }
                z.c = new LinkedHashMap(linkedHashMap2);
                Activity activity2 = Scene.i;
                xk1.x(activity2);
                Resources resources4 = activity2.getResources();
                xk1.z(resources4, "Scene.currentActivity!!.resources");
                fe1.a(resources4, (String) ym1Var.a());
                String sb2 = sb.toString();
                if (sb2 != null) {
                    int i5 = w80.f674a;
                    String string2 = getString(R.string.settings_lang_pack_error);
                    xk1.z(string2, "getString(R.string.settings_lang_pack_error)");
                    nv1.G(this, string2, wk1.f(getString(R.string.settings_lang_pack_error_desc), "\n\n", sb2), new ld(0, this));
                }
            }
        }
    }

    public final void onAddShortcutClick(View view) {
        String obj;
        Integer Z1;
        String str;
        mj1 mj1Var;
        xk1.A(view, "view");
        ym1 ym1Var = this.s;
        ArrayList<mj1> arrayList = ((vh1) ym1Var.a()).f;
        Object tag = view.getTag();
        if (tag == null || (obj = tag.toString()) == null || (Z1 = yl1.Z1(obj)) == null) {
            return;
        }
        int intValue = Z1.intValue();
        ArrayList a2 = ((vh1) ym1Var.a()).a();
        while (true) {
            str = null;
            if (a2.size() >= 4) {
                break;
            } else {
                a2.add(null);
            }
        }
        if (intValue <= a2.size() && (mj1Var = (mj1) a2.get(intValue)) != null) {
            str = mj1Var.c;
        }
        for (mj1 mj1Var2 : arrayList) {
            mj1Var2.d = xk1.g(mj1Var2.c, str);
        }
        a90 a90Var = new a90(getThemeMode().f553a, arrayList, false, new q4(this, view, 2), 7);
        String string = getString(R.string.settings_shortcut_choose);
        xk1.z(string, "getString(R.string.settings_shortcut_choose)");
        a90Var.t0 = string;
        a90Var.Z();
        a90Var.W(getSupportFragmentManager(), "ShortcutManager");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x012d  */
    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Switch r2;
        int childCount;
        super.onCreate(bundle);
        setContentView(R.layout.activity_other_settings);
        setBackArrow();
        ex0[] ex0VarArr = t;
        final int i = 3;
        Switch r1 = (Switch) this.g.a(ex0VarArr[3]);
        fq fqVar = Scene.e;
        final int i2 = 0;
        r1.setChecked(nv1.t("scene_logview", false));
        final int i3 = 2;
        r1.setOnClickListener(new b71(i3));
        int i4 = 4;
        Switch r22 = (Switch) this.h.a(ex0VarArr[4]);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 30) {
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "root")) {
                r22.setChecked(nv1.t("frame_time_monitor", false));
                r22.setOnClickListener(new b71(i));
                Switch r23 = (Switch) this.n.a(ex0VarArr[10]);
                r23.setChecked(nv1.t("get_next_release", false));
                r23.setOnClickListener(new b71(i4));
                Switch r24 = (Switch) this.i.a(ex0VarArr[5]);
                r24.setChecked(xk1.e0("float_accessibility_overlay", false));
                r24.setOnClickListener(new b71(5));
                Switch r12 = (Switch) this.m.a(ex0VarArr[9]);
                r12.setChecked(nv1.t("layer_always_on", false));
                r12.setOnClickListener(new b71(6));
                Switch r13 = (Switch) this.j.a(ex0VarArr[6]);
                final int i6 = 1;
                r13.setChecked(xk1.e0("kernel_mem", true));
                r13.setOnClickListener(new b71(7));
                Switch r14 = (Switch) this.k.a(ex0VarArr[7]);
                ym1 ym1Var = fe1.d;
                r14.setChecked(mz.z().b());
                r14.setOnClickListener(new zj(r14, 21, this));
                TextView textView = (TextView) this.l.a(ex0VarArr[8]);
                String string = getString(R.string.settings_language_package_export);
                xk1.z(string, "getString(R.string.setti…_language_package_export)");
                xk1.a(textView, string, new md(i2, this));
                Switch r25 = (Switch) this.e.a(ex0VarArr[1]);
                f30 f30Var2 = f30.f142a;
                if (xk1.g(f30.u(), "root")) {
                    r25.setChecked(false);
                    r25.setEnabled(false);
                } else {
                    r25.setChecked(nv1.t("daemon_alive", false));
                }
                r25.setOnClickListener(new b71(r1));
                r2 = (Switch) this.f.a(ex0VarArr[2]);
                if (i5 >= 29 || xk1.g(f30.u(), "basic")) {
                    r2.setChecked(false);
                    r2.setEnabled(false);
                    if (i5 < 29 && xk1.e0("daemon_auto", false)) {
                        nv1.E().edit().putBoolean("daemon_auto", false).apply();
                    }
                } else {
                    r2.setChecked(xk1.e0("daemon_auto", false));
                }
                r2.setOnClickListener(new View.OnClickListener() { // from class: a.kd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i3;
                        ActivityOtherSettings activityOtherSettings = this;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i8 = w80.f674a;
                                String string2 = activityOtherSettings.getString(R.string.settings_upload);
                                xk1.z(string2, "getString(R.string.settings_upload)");
                                String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                                xk1.z(string3, "getString(R.string.settings_upload_desc)");
                                nv1.j(activityOtherSettings, string2, string3, new ld(1, activityOtherSettings), null);
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i9 = w80.f674a;
                                String string4 = activityOtherSettings.getString(R.string.settings_download);
                                xk1.z(string4, "getString(R.string.settings_download)");
                                String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                                xk1.z(string5, "getString(R.string.settings_download_desc)");
                                nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked = ((Switch) view).isChecked();
                                fq fqVar2 = Scene.e;
                                nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                                f30.A("custom-cache");
                                if (!isChecked) {
                                    activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    Scene.g.postDelayed(new nt(13), 500L);
                                    break;
                                } else {
                                    activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                try {
                                    activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                                    break;
                                } catch (Exception unused) {
                                    Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                                }
                        }
                    }
                });
                ((TextView) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i;
                        ActivityOtherSettings activityOtherSettings = this;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i8 = w80.f674a;
                                String string2 = activityOtherSettings.getString(R.string.settings_upload);
                                xk1.z(string2, "getString(R.string.settings_upload)");
                                String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                                xk1.z(string3, "getString(R.string.settings_upload_desc)");
                                nv1.j(activityOtherSettings, string2, string3, new ld(1, activityOtherSettings), null);
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i9 = w80.f674a;
                                String string4 = activityOtherSettings.getString(R.string.settings_download);
                                xk1.z(string4, "getString(R.string.settings_download)");
                                String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                                xk1.z(string5, "getString(R.string.settings_download_desc)");
                                nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked = ((Switch) view).isChecked();
                                fq fqVar2 = Scene.e;
                                nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                                f30.A("custom-cache");
                                if (!isChecked) {
                                    activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    Scene.g.postDelayed(new nt(13), 500L);
                                    break;
                                } else {
                                    activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                try {
                                    activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                                    break;
                                } catch (Exception unused) {
                                    Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                                }
                        }
                    }
                });
                ((BlurViewLinearLayout) this.p.a(ex0VarArr[12])).setVisibility(xk1.g(f30.u(), "root") ? 0 : 8);
                ((Button) this.r.a(ex0VarArr[14])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i2;
                        ActivityOtherSettings activityOtherSettings = this;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i8 = w80.f674a;
                                String string2 = activityOtherSettings.getString(R.string.settings_upload);
                                xk1.z(string2, "getString(R.string.settings_upload)");
                                String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                                xk1.z(string3, "getString(R.string.settings_upload_desc)");
                                nv1.j(activityOtherSettings, string2, string3, new ld(1, activityOtherSettings), null);
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i9 = w80.f674a;
                                String string4 = activityOtherSettings.getString(R.string.settings_download);
                                xk1.z(string4, "getString(R.string.settings_download)");
                                String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                                xk1.z(string5, "getString(R.string.settings_download_desc)");
                                nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked = ((Switch) view).isChecked();
                                fq fqVar2 = Scene.e;
                                nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                                f30.A("custom-cache");
                                if (!isChecked) {
                                    activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    Scene.g.postDelayed(new nt(13), 500L);
                                    break;
                                } else {
                                    activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                try {
                                    activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                                    break;
                                } catch (Exception unused) {
                                    Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                                }
                        }
                    }
                });
                ((Button) this.o.a(ex0VarArr[11])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i7 = i6;
                        ActivityOtherSettings activityOtherSettings = this;
                        switch (i7) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i8 = w80.f674a;
                                String string2 = activityOtherSettings.getString(R.string.settings_upload);
                                xk1.z(string2, "getString(R.string.settings_upload)");
                                String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                                xk1.z(string3, "getString(R.string.settings_upload_desc)");
                                nv1.j(activityOtherSettings, string2, string3, new ld(1, activityOtherSettings), null);
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                int i9 = w80.f674a;
                                String string4 = activityOtherSettings.getString(R.string.settings_download);
                                xk1.z(string4, "getString(R.string.settings_download)");
                                String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                                xk1.z(string5, "getString(R.string.settings_download_desc)");
                                nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                                break;
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                                boolean isChecked = ((Switch) view).isChecked();
                                fq fqVar2 = Scene.e;
                                nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                                f30.A("custom-cache");
                                if (!isChecked) {
                                    activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    Scene.g.postDelayed(new nt(13), 500L);
                                    break;
                                } else {
                                    activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                                xk1.A(activityOtherSettings, "this$0");
                                try {
                                    activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                                    break;
                                } catch (Exception unused) {
                                    Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                                }
                        }
                    }
                });
                ex0 ex0Var = ex0VarArr[13];
                gu1 gu1Var = this.q;
                childCount = ((LinearLayout) gu1Var.a(ex0Var)).getChildCount();
                while (i2 < childCount) {
                    View childAt = ((LinearLayout) gu1Var.a(ex0VarArr[13])).getChildAt(i2);
                    if (childAt instanceof ImageView) {
                        p((ImageView) childAt);
                    }
                    i2++;
                }
            }
        }
        r22.setEnabled(false);
        Switch r232 = (Switch) this.n.a(ex0VarArr[10]);
        r232.setChecked(nv1.t("get_next_release", false));
        r232.setOnClickListener(new b71(i4));
        Switch r242 = (Switch) this.i.a(ex0VarArr[5]);
        r242.setChecked(xk1.e0("float_accessibility_overlay", false));
        r242.setOnClickListener(new b71(5));
        Switch r122 = (Switch) this.m.a(ex0VarArr[9]);
        r122.setChecked(nv1.t("layer_always_on", false));
        r122.setOnClickListener(new b71(6));
        Switch r132 = (Switch) this.j.a(ex0VarArr[6]);
        final int i62 = 1;
        r132.setChecked(xk1.e0("kernel_mem", true));
        r132.setOnClickListener(new b71(7));
        Switch r142 = (Switch) this.k.a(ex0VarArr[7]);
        ym1 ym1Var2 = fe1.d;
        r142.setChecked(mz.z().b());
        r142.setOnClickListener(new zj(r142, 21, this));
        TextView textView2 = (TextView) this.l.a(ex0VarArr[8]);
        String string2 = getString(R.string.settings_language_package_export);
        xk1.z(string2, "getString(R.string.setti…_language_package_export)");
        xk1.a(textView2, string2, new md(i2, this));
        Switch r252 = (Switch) this.e.a(ex0VarArr[1]);
        f30 f30Var22 = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
        }
        r252.setOnClickListener(new b71(r1));
        r2 = (Switch) this.f.a(ex0VarArr[2]);
        if (i5 >= 29) {
        }
        r2.setChecked(false);
        r2.setEnabled(false);
        if (i5 < 29) {
            nv1.E().edit().putBoolean("daemon_auto", false).apply();
        }
        r2.setOnClickListener(new View.OnClickListener() { // from class: a.kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i3;
                ActivityOtherSettings activityOtherSettings = this;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i8 = w80.f674a;
                        String string22 = activityOtherSettings.getString(R.string.settings_upload);
                        xk1.z(string22, "getString(R.string.settings_upload)");
                        String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                        xk1.z(string3, "getString(R.string.settings_upload_desc)");
                        nv1.j(activityOtherSettings, string22, string3, new ld(1, activityOtherSettings), null);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i9 = w80.f674a;
                        String string4 = activityOtherSettings.getString(R.string.settings_download);
                        xk1.z(string4, "getString(R.string.settings_download)");
                        String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                        xk1.z(string5, "getString(R.string.settings_download_desc)");
                        nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        boolean isChecked = ((Switch) view).isChecked();
                        fq fqVar2 = Scene.e;
                        nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                        f30.A("custom-cache");
                        if (!isChecked) {
                            activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            Scene.g.postDelayed(new nt(13), 500L);
                            break;
                        } else {
                            activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            break;
                        }
                    default:
                        ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        try {
                            activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                        }
                }
            }
        });
        ((TextView) this.d.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i;
                ActivityOtherSettings activityOtherSettings = this;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i8 = w80.f674a;
                        String string22 = activityOtherSettings.getString(R.string.settings_upload);
                        xk1.z(string22, "getString(R.string.settings_upload)");
                        String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                        xk1.z(string3, "getString(R.string.settings_upload_desc)");
                        nv1.j(activityOtherSettings, string22, string3, new ld(1, activityOtherSettings), null);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i9 = w80.f674a;
                        String string4 = activityOtherSettings.getString(R.string.settings_download);
                        xk1.z(string4, "getString(R.string.settings_download)");
                        String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                        xk1.z(string5, "getString(R.string.settings_download_desc)");
                        nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        boolean isChecked = ((Switch) view).isChecked();
                        fq fqVar2 = Scene.e;
                        nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                        f30.A("custom-cache");
                        if (!isChecked) {
                            activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            Scene.g.postDelayed(new nt(13), 500L);
                            break;
                        } else {
                            activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            break;
                        }
                    default:
                        ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        try {
                            activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                        }
                }
            }
        });
        ((BlurViewLinearLayout) this.p.a(ex0VarArr[12])).setVisibility(xk1.g(f30.u(), "root") ? 0 : 8);
        ((Button) this.r.a(ex0VarArr[14])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i2;
                ActivityOtherSettings activityOtherSettings = this;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i8 = w80.f674a;
                        String string22 = activityOtherSettings.getString(R.string.settings_upload);
                        xk1.z(string22, "getString(R.string.settings_upload)");
                        String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                        xk1.z(string3, "getString(R.string.settings_upload_desc)");
                        nv1.j(activityOtherSettings, string22, string3, new ld(1, activityOtherSettings), null);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i9 = w80.f674a;
                        String string4 = activityOtherSettings.getString(R.string.settings_download);
                        xk1.z(string4, "getString(R.string.settings_download)");
                        String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                        xk1.z(string5, "getString(R.string.settings_download_desc)");
                        nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        boolean isChecked = ((Switch) view).isChecked();
                        fq fqVar2 = Scene.e;
                        nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                        f30.A("custom-cache");
                        if (!isChecked) {
                            activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            Scene.g.postDelayed(new nt(13), 500L);
                            break;
                        } else {
                            activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            break;
                        }
                    default:
                        ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        try {
                            activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                        }
                }
            }
        });
        ((Button) this.o.a(ex0VarArr[11])).setOnClickListener(new View.OnClickListener() { // from class: a.kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i62;
                ActivityOtherSettings activityOtherSettings = this;
                switch (i7) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i8 = w80.f674a;
                        String string22 = activityOtherSettings.getString(R.string.settings_upload);
                        xk1.z(string22, "getString(R.string.settings_upload)");
                        String string3 = activityOtherSettings.getString(R.string.settings_upload_desc);
                        xk1.z(string3, "getString(R.string.settings_upload_desc)");
                        nv1.j(activityOtherSettings, string22, string3, new ld(1, activityOtherSettings), null);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        int i9 = w80.f674a;
                        String string4 = activityOtherSettings.getString(R.string.settings_download);
                        xk1.z(string4, "getString(R.string.settings_download)");
                        String string5 = activityOtherSettings.getString(R.string.settings_download_desc);
                        xk1.z(string5, "getString(R.string.settings_download_desc)");
                        nv1.j(activityOtherSettings, string4, string5, new ld(2, activityOtherSettings), null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        xk1.y(view, "null cannot be cast to non-null type android.widget.Switch");
                        boolean isChecked = ((Switch) view).isChecked();
                        fq fqVar2 = Scene.e;
                        nv1.E().edit().putBoolean("daemon_auto", isChecked).apply();
                        f30.A("custom-cache");
                        if (!isChecked) {
                            activityOtherSettings.stopService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            Scene.g.postDelayed(new nt(13), 500L);
                            break;
                        } else {
                            activityOtherSettings.startForegroundService(new Intent(activityOtherSettings.getApplicationContext(), (Class<?>) KeepAliveService.class));
                            break;
                        }
                    default:
                        ex0[] ex0VarArr5 = ActivityOtherSettings.t;
                        xk1.A(activityOtherSettings, "this$0");
                        try {
                            activityOtherSettings.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://vtools.omarea.com/scene-policy.html")));
                            break;
                        } catch (Exception unused) {
                            Toast.makeText(activityOtherSettings.getContext(), R.string.home_browser_error, 0).show();
                        }
                }
            }
        });
        ex0 ex0Var2 = ex0VarArr[13];
        gu1 gu1Var2 = this.q;
        childCount = ((LinearLayout) gu1Var2.a(ex0Var2)).getChildCount();
        while (i2 < childCount) {
        }
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        getDelegate().f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        if (r3 == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x006e, code lost:
    
        if (a.q30.q(r3, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onThemeClick(View view) {
        boolean isExternalStorageManager;
        xk1.A(view, "view");
        int parseInt = Integer.parseInt(view.getTag().toString());
        String str = sg0.f545a;
        new File(sg0.d(getContext(), "windowBg.jpg")).delete();
        if (parseInt == 999) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            startActivityForResult(intent, 222);
            return;
        }
        bt.f = null;
        if (parseInt == 10) {
            if (Build.VERSION.SDK_INT < 30) {
                Context applicationContext = getApplicationContext();
                xk1.z(applicationContext, "this.applicationContext");
                if (q30.q(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
                    Context applicationContext2 = getApplicationContext();
                    xk1.z(applicationContext2, "this.applicationContext");
                }
                int i = w80.f674a;
                Context context = view.getContext();
                xk1.z(context, "view.context");
                String string = getString(R.string.wallpaper_rw_permission);
                xk1.z(string, "getString(R.string.wallpaper_rw_permission)");
                nv1.H(context, string, null);
                return;
            }
            isExternalStorageManager = Environment.isExternalStorageManager();
        }
        if (parseInt == 10) {
            new d80(this, 1).b(false, new qs1(parseInt, this));
            return;
        }
        fq fqVar = Scene.e;
        nv1.E().edit().putInt("app_theme5", parseInt).apply();
        q();
    }

    public final void p(ImageView imageView) {
        String obj;
        Integer Z1;
        Object tag = imageView.getTag();
        if (tag == null || (obj = tag.toString()) == null || (Z1 = yl1.Z1(obj)) == null) {
            return;
        }
        int intValue = Z1.intValue();
        vh1 vh1Var = (vh1) this.s.a();
        mj1 mj1Var = (mj1) ww.z2(vh1Var.a(), intValue);
        imageView.setImageResource(vh1Var.b(mj1Var != null ? mj1Var.c : null));
    }

    public final void q() {
        ym1 ym1Var = to1.f592a;
        to1.b = null;
        Bitmap bitmap = bt.f;
        bt.f = null;
        bt.h.clear();
        bt.f = null;
        Intent intent = new Intent(this, (Class<?>) ActivityOtherSettings.class);
        intent.setFlags(268468224);
        startActivity(intent);
        finish();
    }
}
