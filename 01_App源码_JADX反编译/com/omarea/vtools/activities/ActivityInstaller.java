package com.omarea.vtools.activities;

import a.am1;
import a.fq;
import a.hm1;
import a.im;
import a.jb;
import a.n1;
import a.nv1;
import a.q30;
import a.rb;
import a.w80;
import a.wl;
import a.ww;
import a.xk1;
import a.za0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.format.Formatter;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public final class ActivityInstaller extends Activity {
    public static final /* synthetic */ int k = 0;
    public File c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public String j;

    public static final void a(ActivityInstaller activityInstaller) {
        String str = activityInstaller.j;
        boolean z = false;
        if (str == null || str.length() == 0 || activityInstaller.isFinishing()) {
            fq fqVar = Scene.e;
            String string = activityInstaller.getString(R.string.file_open_ok);
            xk1.z(string, "getString(R.string.file_open_ok)");
            nv1.Y(string, 0);
            activityInstaller.finish();
            return;
        }
        activityInstaller.h = true;
        try {
            if (activityInstaller.getPackageManager().getLaunchIntentForPackage(str) != null) {
                z = true;
            }
        } catch (Exception unused) {
        }
        activityInstaller.i = z;
        Button button = (Button) activityInstaller.findViewById(R.id.btn_confirm);
        button.setAlpha(activityInstaller.i ? 1.0f : 0.5f);
        button.setText(activityInstaller.getString(R.string.installer_open));
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final hm1 b(ActivityInstaller activityInstaller, File file, String str) {
        Drawable drawable;
        Object obj;
        String str2;
        String str3;
        String str4;
        Drawable drawable2;
        Object obj2;
        hm1 e;
        activityInstaller.getClass();
        try {
            n1 n1Var = new n1(activityInstaller, 5);
            String absolutePath = file.getAbsolutePath();
            xk1.z(absolutePath, "file.absolutePath");
            wl e2 = n1Var.e(absolutePath);
            if (((ArrayList) e2.e).isEmpty()) {
                String string = activityInstaller.getString(R.string.file_open_apks_empty);
                xk1.z(string, "getString(R.string.file_open_apks_empty)");
                throw new jb(string);
            }
            Iterator it = ((ArrayList) e2.e).iterator();
            while (true) {
                drawable = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (xk1.g(((im) obj).b, "master")) {
                    break;
                }
            }
            im imVar = (im) obj;
            if (imVar == null || (str2 = imVar.f248a) == null) {
                im imVar2 = (im) ww.y2((ArrayList) e2.e);
                str2 = imVar2 != null ? imVar2.f248a : null;
            }
            if (str2 != null) {
                File file2 = new File(activityInstaller.getCacheDir(), "installer_base.apk");
                try {
                    try {
                        ZipFile zipFile = new ZipFile(file);
                        try {
                            Enumeration<? extends ZipEntry> entries = zipFile.entries();
                            xk1.z(entries, "zip.entries()");
                            ArrayList list = Collections.list(entries);
                            xk1.z(list, "list(this)");
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = it2.next();
                                if (xk1.g(((ZipEntry) obj2).getName(), str2)) {
                                    break;
                                }
                            }
                            ZipEntry zipEntry = (ZipEntry) obj2;
                            if (zipEntry != null) {
                                InputStream inputStream = zipFile.getInputStream(zipEntry);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                    try {
                                        xk1.z(inputStream, "input");
                                        xk1.M(inputStream, fileOutputStream);
                                        xk1.D(fileOutputStream, null);
                                        xk1.D(inputStream, null);
                                    } finally {
                                    }
                                } finally {
                                }
                            }
                            xk1.D(zipFile, null);
                            if (!file2.exists() || (e = activityInstaller.e(file2)) == null) {
                                str3 = null;
                                str4 = null;
                            } else {
                                drawable2 = (Drawable) e.c;
                                try {
                                    str4 = (String) e.d;
                                    try {
                                        str3 = (String) e.e;
                                        drawable = drawable2;
                                    } catch (Exception unused) {
                                        try {
                                            file2.delete();
                                        } catch (Exception unused2) {
                                        }
                                        str3 = null;
                                        drawable = drawable2;
                                        if (str4 != null) {
                                        }
                                        String string2 = activityInstaller.getString(R.string.installer_splits_count, Integer.valueOf(((ArrayList) e2.e).size()));
                                        xk1.z(string2, "getString(R.string.insta…s_count, toc.splits.size)");
                                        return new hm1(drawable, str, str3, string2);
                                    }
                                } catch (Exception unused3) {
                                    str4 = null;
                                }
                            }
                        } finally {
                        }
                    } finally {
                        try {
                            file2.delete();
                        } catch (Exception unused4) {
                        }
                    }
                } catch (Exception unused5) {
                    drawable2 = null;
                    str4 = null;
                }
            } else {
                str3 = null;
                str4 = null;
            }
            if (str4 != null) {
                str = str4;
            }
            String string22 = activityInstaller.getString(R.string.installer_splits_count, Integer.valueOf(((ArrayList) e2.e).size()));
            xk1.z(string22, "getString(R.string.insta…s_count, toc.splits.size)");
            return new hm1(drawable, str, str3, string22);
        } catch (Exception unused6) {
            String string3 = activityInstaller.getString(R.string.file_open_apks_read_failed);
            xk1.z(string3, "getString(R.string.file_open_apks_read_failed)");
            throw new jb(string3);
        }
    }

    public static final String c(ActivityInstaller activityInstaller, Uri uri) {
        String str;
        activityInstaller.getClass();
        if (xk1.g(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            String name = new File(path).getName();
            xk1.z(name, "File(uri.path ?: \"\").name");
            return name;
        }
        try {
            str = q30.d1(activityInstaller, uri, "_display_name");
        } catch (Exception unused) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String lastPathSegment = uri.getLastPathSegment();
        String B2 = lastPathSegment != null ? am1.B2(lastPathSegment, '/', lastPathSegment) : null;
        return B2 == null ? "unknown.apk" : B2;
    }

    public static final File d(ActivityInstaller activityInstaller, Uri uri, boolean z) {
        String path;
        activityInstaller.getClass();
        if (xk1.g(uri.getScheme(), "file") && (path = uri.getPath()) != null) {
            File file = new File(path);
            if (file.canRead()) {
                activityInstaller.d = false;
                return file;
            }
        }
        File externalFilesDir = activityInstaller.getExternalFilesDir("installer");
        if (externalFilesDir == null) {
            externalFilesDir = new File(activityInstaller.getCacheDir(), "installer");
        }
        externalFilesDir.mkdirs();
        File file2 = new File(externalFilesDir, z ? "scene_installer.apks" : "scene_installer.apk");
        InputStream openInputStream = activityInstaller.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            String string = activityInstaller.getString(R.string.installer_copy_failed);
            xk1.z(string, "getString(R.string.installer_copy_failed)");
            throw new jb(string);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                xk1.M(openInputStream, fileOutputStream);
                xk1.D(fileOutputStream, null);
                xk1.D(openInputStream, null);
                activityInstaller.d = true;
                return file2;
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                xk1.D(openInputStream, th);
                throw th2;
            }
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        xk1.A(context, "newBase");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
            context = context.createConfigurationContext(configuration);
            xk1.z(context, "context.createConfigurationContext(config)");
        }
        super.attachBaseContext(context);
    }

    public final hm1 e(File file) {
        String str;
        Drawable drawable;
        try {
            PackageInfo packageArchiveInfo = getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0);
            if (packageArchiveInfo == null) {
                return null;
            }
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            if (applicationInfo != null) {
                applicationInfo.sourceDir = file.getAbsolutePath();
                applicationInfo.publicSourceDir = file.getAbsolutePath();
                drawable = applicationInfo.loadIcon(getPackageManager());
                CharSequence loadLabel = applicationInfo.loadLabel(getPackageManager());
                str = loadLabel != null ? loadLabel.toString() : null;
            } else {
                str = null;
                drawable = null;
            }
            String str2 = packageArchiveInfo.versionName;
            String formatFileSize = Formatter.formatFileSize(this, file.length());
            if (str == null) {
                str = file.getName();
            }
            xk1.z(str, "label ?: file.name");
            String str3 = packageArchiveInfo.packageName;
            if (str2 != null && str2.length() != 0) {
                formatFileSize = str2 + " · " + formatFileSize;
            }
            xk1.z(formatFileSize, "if (version.isNullOrEmpt…e else \"$version · $size\"");
            return new hm1(drawable, str, str3, formatFileSize);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_installer);
        int i = w80.f674a;
        View findViewById = findViewById(R.id.installer_body);
        xk1.z(findViewById, "findViewById(R.id.installer_body)");
        final int i2 = 0;
        if (Build.VERSION.SDK_INT >= 35) {
            Context context = findViewById.getContext();
            xk1.z(context, "view.context");
            int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
            findViewById.setPadding(findViewById.getPaddingLeft(), findViewById.getPaddingTop(), findViewById.getPaddingRight(), findViewById.getPaddingBottom() + (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0));
        }
        ((TextView) findViewById(R.id.installer_name)).setText(R.string.installer_loading);
        ((Button) findViewById(R.id.btn_confirm)).setAlpha(0.5f);
        ((Button) findViewById(R.id.btn_cancel)).setOnClickListener(new View.OnClickListener(this) { // from class: a.ib
            public final /* synthetic */ ActivityInstaller d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ActivityInstaller activityInstaller = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        int i4 = ActivityInstaller.k;
                        xk1.A(activityInstaller, "this$0");
                        activityInstaller.finish();
                        break;
                    default:
                        int i5 = ActivityInstaller.k;
                        xk1.A(activityInstaller, "this$0");
                        if (activityInstaller.h) {
                            if (activityInstaller.i) {
                                String str = activityInstaller.j;
                                if (str != null) {
                                    try {
                                        Intent launchIntentForPackage = activityInstaller.getPackageManager().getLaunchIntentForPackage(str);
                                        if (launchIntentForPackage != null) {
                                            activityInstaller.startActivity(launchIntentForPackage);
                                        } else {
                                            fq fqVar = Scene.e;
                                            String string = activityInstaller.getString(R.string.file_open_no_action);
                                            xk1.z(string, "getString(R.string.file_open_no_action)");
                                            nv1.Y(string, 0);
                                        }
                                    } catch (Exception unused) {
                                        fq fqVar2 = Scene.e;
                                        String string2 = activityInstaller.getString(R.string.file_open_no_action);
                                        xk1.z(string2, "getString(R.string.file_open_no_action)");
                                        nv1.Y(string2, 0);
                                    }
                                }
                                activityInstaller.finish();
                                break;
                            }
                        } else if (activityInstaller.g && !activityInstaller.f) {
                            activityInstaller.f = true;
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Button");
                            Button button = (Button) view;
                            button.setAlpha(0.7f);
                            button.setText(activityInstaller.getString(R.string.installer_installing));
                            File file = activityInstaller.c;
                            if (file == null) {
                                activityInstaller.finish();
                                break;
                            } else {
                                f30 f30Var = f30.f142a;
                                if (xk1.g(f30.u(), "basic")) {
                                    if (activityInstaller.e) {
                                        fq fqVar3 = Scene.e;
                                        String string3 = activityInstaller.getString(R.string.installer_apks_need_root);
                                        xk1.z(string3, "getString(R.string.installer_apks_need_root)");
                                        nv1.Y(string3, 0);
                                        activityInstaller.finish();
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(activityInstaller, activityInstaller.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.VIEW");
                                            intent.setDataAndType(b, "application/vnd.android.package-archive");
                                            intent.addFlags(1);
                                            activityInstaller.startActivity(intent);
                                        } catch (Exception unused2) {
                                            fq fqVar4 = Scene.e;
                                            String string4 = activityInstaller.getString(R.string.file_open_no_app);
                                            xk1.z(string4, "getString(R.string.file_open_no_app)");
                                            nv1.Y(string4, 0);
                                        }
                                        activityInstaller.d = false;
                                        activityInstaller.finish();
                                        break;
                                    }
                                } else if (!activityInstaller.e) {
                                    q30.K0(q30.b(za0.b), null, new lb(activityInstaller, file, null), 3);
                                    break;
                                } else {
                                    try {
                                        n1 n1Var = new n1(activityInstaller, 5);
                                        String absolutePath = file.getAbsolutePath();
                                        xk1.z(absolutePath, "file.absolutePath");
                                        ArrayList<im> arrayList = (ArrayList) n1Var.e(absolutePath).e;
                                        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                                        for (im imVar : arrayList) {
                                            mj1 mj1Var = new mj1();
                                            String str2 = imVar.b;
                                            if (str2 == null) {
                                                str2 = imVar.f248a;
                                            }
                                            mj1Var.f378a = str2;
                                            mj1Var.b = imVar.c;
                                            mj1Var.c = imVar.f248a;
                                            arrayList2.add(mj1Var);
                                        }
                                        ArrayList arrayList3 = new ArrayList(arrayList2);
                                        d90 d90Var = new d90(activityInstaller, arrayList3, arrayList3, true);
                                        String string5 = activityInstaller.getString(R.string.file_open_install_apks);
                                        xk1.z(string5, "getString(R.string.file_open_install_apks)");
                                        d90Var.j = string5;
                                        d90Var.e();
                                        String string6 = activityInstaller.getString(R.string.file_open_install_apks_msg);
                                        xk1.z(string6, "getString(R.string.file_open_install_apks_msg)");
                                        d90Var.k = string6;
                                        d90Var.d();
                                        d90Var.l = new kx(activityInstaller, 2, file);
                                        d90Var.c();
                                        break;
                                    } catch (Exception unused3) {
                                        fq fqVar5 = Scene.e;
                                        String string7 = activityInstaller.getString(R.string.file_open_apks_read_failed);
                                        xk1.z(string7, "getString(R.string.file_open_apks_read_failed)");
                                        nv1.Y(string7, 0);
                                        activityInstaller.finish();
                                        return;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        ((Button) findViewById(R.id.btn_confirm)).setOnClickListener(new View.OnClickListener(this) { // from class: a.ib
            public final /* synthetic */ ActivityInstaller d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                ActivityInstaller activityInstaller = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        int i4 = ActivityInstaller.k;
                        xk1.A(activityInstaller, "this$0");
                        activityInstaller.finish();
                        break;
                    default:
                        int i5 = ActivityInstaller.k;
                        xk1.A(activityInstaller, "this$0");
                        if (activityInstaller.h) {
                            if (activityInstaller.i) {
                                String str = activityInstaller.j;
                                if (str != null) {
                                    try {
                                        Intent launchIntentForPackage = activityInstaller.getPackageManager().getLaunchIntentForPackage(str);
                                        if (launchIntentForPackage != null) {
                                            activityInstaller.startActivity(launchIntentForPackage);
                                        } else {
                                            fq fqVar = Scene.e;
                                            String string = activityInstaller.getString(R.string.file_open_no_action);
                                            xk1.z(string, "getString(R.string.file_open_no_action)");
                                            nv1.Y(string, 0);
                                        }
                                    } catch (Exception unused) {
                                        fq fqVar2 = Scene.e;
                                        String string2 = activityInstaller.getString(R.string.file_open_no_action);
                                        xk1.z(string2, "getString(R.string.file_open_no_action)");
                                        nv1.Y(string2, 0);
                                    }
                                }
                                activityInstaller.finish();
                                break;
                            }
                        } else if (activityInstaller.g && !activityInstaller.f) {
                            activityInstaller.f = true;
                            xk1.y(view, "null cannot be cast to non-null type android.widget.Button");
                            Button button = (Button) view;
                            button.setAlpha(0.7f);
                            button.setText(activityInstaller.getString(R.string.installer_installing));
                            File file = activityInstaller.c;
                            if (file == null) {
                                activityInstaller.finish();
                                break;
                            } else {
                                f30 f30Var = f30.f142a;
                                if (xk1.g(f30.u(), "basic")) {
                                    if (activityInstaller.e) {
                                        fq fqVar3 = Scene.e;
                                        String string3 = activityInstaller.getString(R.string.installer_apks_need_root);
                                        xk1.z(string3, "getString(R.string.installer_apks_need_root)");
                                        nv1.Y(string3, 0);
                                        activityInstaller.finish();
                                        break;
                                    } else {
                                        try {
                                            Uri b = FileProvider.b(activityInstaller, activityInstaller.getPackageName() + ".fileprovider", file);
                                            Intent intent = new Intent("android.intent.action.VIEW");
                                            intent.setDataAndType(b, "application/vnd.android.package-archive");
                                            intent.addFlags(1);
                                            activityInstaller.startActivity(intent);
                                        } catch (Exception unused2) {
                                            fq fqVar4 = Scene.e;
                                            String string4 = activityInstaller.getString(R.string.file_open_no_app);
                                            xk1.z(string4, "getString(R.string.file_open_no_app)");
                                            nv1.Y(string4, 0);
                                        }
                                        activityInstaller.d = false;
                                        activityInstaller.finish();
                                        break;
                                    }
                                } else if (!activityInstaller.e) {
                                    q30.K0(q30.b(za0.b), null, new lb(activityInstaller, file, null), 3);
                                    break;
                                } else {
                                    try {
                                        n1 n1Var = new n1(activityInstaller, 5);
                                        String absolutePath = file.getAbsolutePath();
                                        xk1.z(absolutePath, "file.absolutePath");
                                        ArrayList<im> arrayList = (ArrayList) n1Var.e(absolutePath).e;
                                        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
                                        for (im imVar : arrayList) {
                                            mj1 mj1Var = new mj1();
                                            String str2 = imVar.b;
                                            if (str2 == null) {
                                                str2 = imVar.f248a;
                                            }
                                            mj1Var.f378a = str2;
                                            mj1Var.b = imVar.c;
                                            mj1Var.c = imVar.f248a;
                                            arrayList2.add(mj1Var);
                                        }
                                        ArrayList arrayList3 = new ArrayList(arrayList2);
                                        d90 d90Var = new d90(activityInstaller, arrayList3, arrayList3, true);
                                        String string5 = activityInstaller.getString(R.string.file_open_install_apks);
                                        xk1.z(string5, "getString(R.string.file_open_install_apks)");
                                        d90Var.j = string5;
                                        d90Var.e();
                                        String string6 = activityInstaller.getString(R.string.file_open_install_apks_msg);
                                        xk1.z(string6, "getString(R.string.file_open_install_apks_msg)");
                                        d90Var.k = string6;
                                        d90Var.d();
                                        d90Var.l = new kx(activityInstaller, 2, file);
                                        d90Var.c();
                                        break;
                                    } catch (Exception unused3) {
                                        fq fqVar5 = Scene.e;
                                        String string7 = activityInstaller.getString(R.string.file_open_apks_read_failed);
                                        xk1.z(string7, "getString(R.string.file_open_apks_read_failed)");
                                        nv1.Y(string7, 0);
                                        activityInstaller.finish();
                                        return;
                                    }
                                }
                            }
                        }
                        break;
                }
            }
        });
        Intent intent = getIntent();
        Uri data = intent != null ? intent.getData() : null;
        if (data != null) {
            q30.K0(q30.b(za0.b), null, new rb(this, data, null), 3);
            return;
        }
        fq fqVar = Scene.e;
        String string = getString(R.string.file_open_no_action);
        xk1.z(string, "getString(R.string.file_open_no_action)");
        nv1.Y(string, 0);
        finish();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if (this.d) {
            try {
                File file = this.c;
                if (file != null) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
    }
}
