package a;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class oa0 extends e60 {
    public final AppInfo e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa0(xm0 xm0Var, AppInfo appInfo, a5 a5Var) {
        super(xm0Var, xk1.h(appInfo), a5Var);
        xk1.A(appInfo, "app");
        xk1.A(a5Var, "handler");
        this.e = appInfo;
    }

    public final void s() {
        Activity activity = this.f127a;
        Object systemService = activity.getSystemService("clipboard");
        xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        AppInfo appInfo = this.e;
        ((ClipboardManager) systemService).setText(appInfo.path);
        Toast.makeText(activity, activity.getString(R.string.apps_op_copied) + ((Object) appInfo.path), 1).show();
    }

    public final void t() {
        Activity activity = this.f127a;
        Object systemService = activity.getSystemService("clipboard");
        xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        AppInfo appInfo = this.e;
        ((ClipboardManager) systemService).setText(appInfo.getPackageName());
        Toast.makeText(activity, activity.getString(R.string.apps_op_copied) + appInfo.getPackageName(), 1).show();
    }

    public final Drawable u(AppInfo appInfo) {
        Activity activity = this.f127a;
        try {
            ApplicationInfo applicationInfo = activity.getPackageManager().getPackageInfo(appInfo.getPackageName().toString(), 0).applicationInfo;
            if (applicationInfo != null) {
                return applicationInfo.loadIcon(activity.getPackageManager());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void v() {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", this.e.getPackageName().toString(), null));
        this.f127a.startActivity(intent);
    }

    public final void w() {
        String h = dl1.h("market://details?id=", this.e.getPackageName());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(h));
        this.f127a.startActivity(intent);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        int i;
        boolean isExternalStorageManager;
        int i2;
        int i3;
        View findViewById;
        Boolean bool;
        int i4;
        View findViewById2;
        TextView textView;
        View findViewById3;
        AppInfo appInfo = this.e;
        AppInfo.AppType appType = appInfo.appType;
        int i5 = appType == null ? -1 : na0.f406a[appType.ordinal()];
        Activity activity = this.f127a;
        int i6 = R.layout.dialog_app_options_basic;
        int i7 = 0;
        if (i5 == 1) {
            f30 f30Var = f30.f142a;
            String u = f30.u();
            LayoutInflater layoutInflater = activity.getLayoutInflater();
            if (!xk1.g(u, "basic")) {
                i6 = R.layout.dialog_app_options_user;
            }
            View inflate = layoutInflater.inflate(i6, (ViewGroup) null);
            int i8 = w80.f674a;
            Activity activity2 = this.f127a;
            xk1.z(inflate, "dialogView");
            u80 m = nv1.m(activity2, inflate, true);
            ((TextView) inflate.findViewById(R.id.app_target_sdk)).setText("SDK" + appInfo.targetSdkVersion);
            ((TextView) inflate.findViewById(R.id.app_min_sdk)).setText("SDK" + appInfo.minSdkVersion);
            ((TextView) inflate.findViewById(R.id.app_version_name)).setText("Version Name: " + appInfo.versionName);
            ((TextView) inflate.findViewById(R.id.app_version_code)).setText("Version Code: " + appInfo.versionCode);
            ((ImageView) inflate.findViewById(R.id.app_logo)).setImageDrawable(u(appInfo));
            View findViewById4 = inflate.findViewById(R.id.app_options_single_only);
            if (findViewById4 != null) {
                findViewById4.setVisibility(0);
            }
            View findViewById5 = inflate.findViewById(R.id.app_options_copay_package);
            if (findViewById5 != null) {
                dl1.p(m, this, 14, findViewById5);
            }
            ((TextView) inflate.findViewById(R.id.app_package_name)).setText(appInfo.getPackageName());
            dl1.p(m, this, 17, inflate.findViewById(R.id.app_options_copay_path));
            ((TextView) inflate.findViewById(R.id.app_install_path)).setText(appInfo.path);
            View findViewById6 = inflate.findViewById(R.id.app_options_share);
            if (xk1.g(u, "root")) {
                findViewById6.setVisibility(0);
                findViewById6.setOnClickListener(new zj(findViewById6, 29, this));
            }
            dl1.p(m, this, 18, inflate.findViewById(R.id.app_options_open_detail));
            dl1.p(m, this, 19, inflate.findViewById(R.id.app_options_app_store));
            View findViewById7 = inflate.findViewById(R.id.app_options_clear);
            if (findViewById7 != null) {
                dl1.p(m, this, 20, findViewById7);
            }
            if (xk1.g(u, "basic")) {
                View findViewById8 = inflate.findViewById(R.id.app_options_backup_apk);
                i = 8;
                if (findViewById8 != null) {
                    findViewById8.setVisibility(8);
                }
            } else {
                i = 8;
                if (Build.VERSION.SDK_INT >= 30) {
                    isExternalStorageManager = Environment.isExternalStorageManager();
                    if (!isExternalStorageManager) {
                        View findViewById9 = inflate.findViewById(R.id.app_options_backup_apk);
                        if (findViewById9 != null) {
                            findViewById9.setVisibility(8);
                        }
                    }
                }
                View findViewById10 = inflate.findViewById(R.id.app_options_backup_apk);
                if (findViewById10 != null) {
                    dl1.p(m, this, 21, findViewById10);
                }
            }
            View findViewById11 = inflate.findViewById(R.id.app_options_uninstall);
            if (findViewById11 != null) {
                dl1.p(m, this, 22, findViewById11);
            }
            View findViewById12 = inflate.findViewById(R.id.app_options_as_system);
            if (findViewById12 != null) {
                if (xk1.g(f30.u(), "root")) {
                    dl1.p(m, this, 23, findViewById12);
                    i = 0;
                }
                findViewById12.setVisibility(i);
            }
            View findViewById13 = inflate.findViewById(R.id.app_options_dex2oat);
            if (findViewById13 != null) {
                dl1.p(m, this, 15, findViewById13);
            }
            ((TextView) inflate.findViewById(R.id.app_options_title)).setText(appInfo.getAppName());
            View findViewById14 = inflate.findViewById(R.id.app_options_app_freeze);
            if (findViewById14 != null) {
                dl1.p(m, this, 16, findViewById14);
                return;
            }
            return;
        }
        if (i5 != 2) {
            if (i5 != 3) {
                Toast.makeText(activity, "UNSupport！", 0).show();
                return;
            }
            View inflate2 = activity.getLayoutInflater().inflate(R.layout.dialog_app_restore, (ViewGroup) null);
            int i9 = w80.f674a;
            Activity activity3 = this.f127a;
            xk1.z(inflate2, "view");
            u80 m2 = nv1.m(activity3, inflate2, true);
            inflate2.findViewById(R.id.app_install).setOnClickListener(new ma0(i7, this));
            dl1.p(m2, this, 11, inflate2.findViewById(R.id.app_copy_name));
            dl1.p(m2, this, 12, inflate2.findViewById(R.id.app_go_store));
            dl1.p(m2, this, 13, inflate2.findViewById(R.id.app_delete_backup));
            return;
        }
        LayoutInflater layoutInflater2 = activity.getLayoutInflater();
        f30 f30Var2 = f30.f142a;
        if (!xk1.g(f30.u(), "basic")) {
            i6 = R.layout.dialog_app_options_system;
        }
        View inflate3 = layoutInflater2.inflate(i6, (ViewGroup) null);
        int i10 = w80.f674a;
        Activity activity4 = this.f127a;
        xk1.z(inflate3, "dialogView");
        u80 m3 = nv1.m(activity4, inflate3, true);
        ((TextView) inflate3.findViewById(R.id.app_target_sdk)).setText("SDK" + appInfo.targetSdkVersion);
        ((TextView) inflate3.findViewById(R.id.app_min_sdk)).setText("SDK" + appInfo.minSdkVersion);
        ((TextView) inflate3.findViewById(R.id.app_version_name)).setText("Version Name: " + appInfo.versionName);
        ((TextView) inflate3.findViewById(R.id.app_version_code)).setText("Version Code: " + appInfo.versionCode);
        ((ImageView) inflate3.findViewById(R.id.app_logo)).setImageDrawable(u(appInfo));
        View findViewById15 = inflate3.findViewById(R.id.app_options_single_only);
        if (findViewById15 != null) {
            findViewById15.setVisibility(0);
        }
        View findViewById16 = inflate3.findViewById(R.id.app_options_backup_apk);
        if (findViewById16 != null) {
            Boolean bool2 = appInfo.updated;
            xk1.z(bool2, "app.updated");
            findViewById16.setVisibility(bool2.booleanValue() ? 0 : 8);
            Boolean bool3 = appInfo.updated;
            xk1.z(bool3, "app.updated");
            if (bool3.booleanValue()) {
                dl1.p(m3, this, 0, findViewById16);
            }
        }
        dl1.p(m3, this, 2, inflate3.findViewById(R.id.app_options_copay_package));
        ((TextView) inflate3.findViewById(R.id.app_package_name)).setText(appInfo.getPackageName());
        dl1.p(m3, this, 3, inflate3.findViewById(R.id.app_options_copay_path));
        ((TextView) inflate3.findViewById(R.id.app_install_path)).setText(appInfo.path);
        dl1.p(m3, this, 4, inflate3.findViewById(R.id.app_options_open_detail));
        dl1.p(m3, this, 5, inflate3.findViewById(R.id.app_options_app_store));
        View findViewById17 = inflate3.findViewById(R.id.app_options_clear);
        if (findViewById17 != null) {
            dl1.p(m3, this, 6, findViewById17);
        }
        Boolean bool4 = appInfo.updated;
        xk1.z(bool4, "app.updated");
        if (bool4.booleanValue()) {
            View findViewById18 = inflate3.findViewById(R.id.app_options_uninstall_user);
            if (findViewById18 == null) {
                i3 = R.id.app_options_dex2oat;
                i2 = 8;
                findViewById = inflate3.findViewById(i3);
                if (findViewById != null) {
                    dl1.p(m3, this, i2, findViewById);
                }
                bool = appInfo.updated;
                xk1.z(bool, "app.updated");
                if (bool.booleanValue()) {
                    View findViewById19 = inflate3.findViewById(R.id.app_options_delete);
                    if (findViewById19 != null) {
                        if (xk1.g(f30.u(), "root")) {
                            dl1.p(m3, this, 10, findViewById19);
                        } else {
                            i4 = 8;
                            findViewById19.setVisibility(8);
                            findViewById2 = inflate3.findViewById(R.id.app_options_uninstall);
                            if (findViewById2 != null) {
                                findViewById2.setVisibility(i4);
                            }
                        }
                    }
                    i4 = 8;
                    findViewById2 = inflate3.findViewById(R.id.app_options_uninstall);
                    if (findViewById2 != null) {
                    }
                } else {
                    View findViewById20 = inflate3.findViewById(R.id.app_options_delete);
                    if (findViewById20 != null) {
                        findViewById20.setVisibility(i2);
                    }
                    View findViewById21 = inflate3.findViewById(R.id.app_options_uninstall);
                    if (findViewById21 != null) {
                        dl1.p(m3, this, 9, findViewById21);
                    }
                }
                textView = (TextView) inflate3.findViewById(R.id.app_options_title);
                if (textView != null) {
                    textView.setText(appInfo.getAppName());
                }
                findViewById3 = inflate3.findViewById(R.id.app_options_app_freeze);
                if (findViewById3 == null) {
                    dl1.p(m3, this, 1, findViewById3);
                    return;
                }
                return;
            }
            i2 = 8;
            findViewById18.setVisibility(8);
        } else {
            i2 = 8;
            View findViewById22 = inflate3.findViewById(R.id.app_options_uninstall_user);
            if (findViewById22 != null) {
                dl1.p(m3, this, 7, findViewById22);
            }
        }
        i3 = R.id.app_options_dex2oat;
        findViewById = inflate3.findViewById(i3);
        if (findViewById != null) {
        }
        bool = appInfo.updated;
        xk1.z(bool, "app.updated");
        if (bool.booleanValue()) {
        }
        textView = (TextView) inflate3.findViewById(R.id.app_options_title);
        if (textView != null) {
        }
        findViewById3 = inflate3.findViewById(R.id.app_options_app_freeze);
        if (findViewById3 == null) {
        }
    }
}
