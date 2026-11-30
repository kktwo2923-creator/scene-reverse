package com.omarea.vtools.services;

import a.am1;
import a.cx;
import a.dl1;
import a.dx;
import a.f30;
import a.fq;
import a.j51;
import a.lx0;
import a.mz;
import a.nv1;
import a.p20;
import a.q30;
import a.rt;
import a.sq;
import a.ww;
import a.xk1;
import android.app.IntentService;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PowerManager;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class CompileService extends IntentService {
    public static boolean i;
    public boolean c;
    public NotificationManager d;
    public String e;
    public boolean f;
    public final String[] g;
    public PowerManager.WakeLock h;

    public CompileService() {
        super("vtools-compile");
        this.e = "speed";
        this.g = new String[]{"com.ss.android.ugc.aweme"};
    }

    public final void a() {
        if (this.c) {
            NotificationManager notificationManager = this.d;
            if (notificationManager != null) {
                notificationManager.cancel(990);
                return;
            } else {
                xk1.C1("nm");
                throw null;
            }
        }
        String string = getString(R.string.dex2oat_completed);
        xk1.z(string, "getString(R.string.dex2oat_completed)");
        b("complete!", string, 100, 100, true);
        lx0 lx0Var = lx0.f363a;
        lx0.l("/dev/cpuctl/dex2oat/cpu.uclamp.min", "0");
    }

    public final void b(String str, String str2, int i2, int i3, boolean z) {
        if (!this.f) {
            NotificationManager notificationManager = this.d;
            if (notificationManager == null) {
                xk1.C1("nm");
                throw null;
            }
            notificationManager.createNotificationChannel(new NotificationChannel("vtool-compile", "后台编译", 2));
            this.f = true;
        }
        j51 j51Var = new j51(this, "vtool-compile");
        NotificationManager notificationManager2 = this.d;
        if (notificationManager2 == null) {
            xk1.C1("nm");
            throw null;
        }
        j51Var.r.icon = R.drawable.process;
        j51Var.e = j51.c(str);
        j51Var.f = j51.c(str2);
        j51Var.d(16, z);
        j51Var.j = i2;
        j51Var.k = i3;
        j51Var.l = false;
        notificationManager2.notify(990, j51Var.a());
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        a();
        PowerManager.WakeLock wakeLock = this.h;
        if (wakeLock == null) {
            xk1.C1("mWakeLock");
            throw null;
        }
        wakeLock.release();
        super.onDestroy();
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        int i2;
        Object systemService = getSystemService("power");
        xk1.y(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        boolean z = true;
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, "scene:CompileService");
        xk1.z(newWakeLock, "mPowerManager.newWakeLoc…, \"scene:CompileService\")");
        this.h = newWakeLock;
        newWakeLock.acquire(3600000L);
        Object systemService2 = getSystemService("notification");
        xk1.y(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        this.d = (NotificationManager) systemService2;
        if (i) {
            this.c = true;
            a();
            return;
        }
        if (intent != null) {
            String action = intent.getAction();
            if (xk1.g(action, getString(R.string.scene_speed_compile))) {
                this.e = "speed";
            } else if (xk1.g(action, getString(R.string.scene_speed_profile_compile))) {
                this.e = "speed-profile";
            } else if (xk1.g(action, getString(R.string.scene_everything_compile))) {
                this.e = "everything";
            } else if (xk1.g(action, getString(R.string.scene_reset_compile))) {
                this.e = "reset";
            } else if (xk1.g(action, getString(R.string.scene_dex2at_compact))) {
                i = false;
                this.c = true;
                fq fqVar = Scene.e;
                nv1.d(new cx(1, null));
                return;
            }
        }
        i = true;
        ArrayList arrayList = new ArrayList();
        new rt();
        try {
            ArrayList d = rt.d();
            if (!sq.Z1(new String[]{"mt6989", "mt6991", "mt6993", "mt6899", "sun", "canoe", "tuna"}, mz.w()) && rt.h(0) <= 2400000) {
                z = false;
            }
            i2 = 0;
            int i3 = 0;
            for (String[] strArr : d.subList(0, d.size())) {
                try {
                    int i4 = i3 + 1;
                    if (i3 <= 0 && !z) {
                        i3 = i4;
                    }
                    xk1.z(strArr, "cluster");
                    for (String str : strArr) {
                        i2++;
                        arrayList.add(str);
                    }
                    i3 = i4;
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            i2 = 0;
        }
        if (i2 == 0 || i2 == 2) {
            arrayList.clear();
            int f = rt.f();
            i2 = 0;
            for (int i5 = (i2 == 2 && rt.f() == 8) ? 2 : 0; i5 < f; i5++) {
                arrayList.add(String.valueOf(i5));
                i2++;
            }
        }
        if (((Boolean) q30.r1(new dx(2, null))).booleanValue()) {
            f30 f30Var = f30.f142a;
            f30.m("resetprop dalvik.vm.dex2oat-swap false");
            f30.m("setprop dalvik.vm.dex2oat-swap false");
        }
        lx0 lx0Var = lx0.f363a;
        lx0.l("/dev/cpuctl/dex2oat/cpu.uclamp.min", "100");
        if (i2 > 2 && (am1.j2(q30.i0("dalvik.vm.dex2oat-cpu-set"), "7", 0, false, 6) < 0 || am1.j2(q30.i0("dalvik.vm.background-dex2oat-cpu-set"), "7", 0, false, 6) < 0)) {
            StringBuilder sb = new StringBuilder();
            String[] strArr2 = {"dalvik.vm.bg-dex2oat-threads", "dalvik.vm.dex2oat-threads", "persist.dalvik.vm.dex2oat-threads", "dalvik.vm.image-dex2oat-threads", "ro.sys.fw.dex2oat_thread_count", "dalvik.vm.background-dex2oat-threads", "dalvik.vm.boot-dex2oat-threads"};
            int i6 = 0;
            while (i6 < 7) {
                String str2 = strArr2[i6];
                sb.append("resetprop " + str2 + " " + i2 + "\n");
                sb.append("setprop " + str2 + " " + i2 + "\n");
                i6++;
                strArr2 = strArr2;
            }
            String B2 = ww.B2(arrayList, ",", null, null, null, 62);
            String[] strArr3 = {"dalvik.vm.default-dex2oat-cpu-set", "dalvik.vm.background-dex2oat-cpu-set", "dalvik.vm.boot-dex2oat-cpu-set", "dalvik.vm.image-dex2oat-cpu-set", "dalvik.vm.dex2oat-cpu-set"};
            for (int i7 = 0; i7 < 5; i7++) {
                String str3 = strArr3[i7];
                sb.append(dl1.j("resetprop ", str3, " ", B2, "\n"));
                sb.append("setprop " + str3 + " " + B2 + "\n");
            }
            sb.append("");
            String sb2 = sb.toString();
            xk1.z(sb2, "cmdBuilder.toString()");
            f30 f30Var2 = f30.f142a;
            f30.m(sb2);
        }
        PackageManager packageManager = getPackageManager();
        xk1.z(packageManager, "packageManager");
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(0);
        xk1.z(installedApplications, "packageManager.getInstalledApplications(0)");
        ArrayList arrayList2 = new ArrayList();
        int size = installedApplications.size();
        for (int i8 = 0; i8 < size; i8++) {
            arrayList2.add(installedApplications.get(i8).packageName);
        }
        arrayList2.remove(getPackageName());
        arrayList2.remove("com.google.android.gms");
        int size2 = arrayList2.size();
        String str4 = Build.VERSION.SDK_INT > 34 ? "-p PRIORITY_INTERACTIVE_FAST" : "";
        p20 p20Var = new p20(14, getPackageManager());
        boolean g = xk1.g(this.e, "reset");
        String str5 = "/";
        int i9 = R.string.dex2oat_compiling;
        String str6 = "[";
        String str7 = "shell";
        if (g) {
            String packageName = getPackageName();
            Iterator it = arrayList2.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                String str8 = (String) it.next();
                if (!xk1.g(str8, packageName)) {
                    xk1.z(str8, "packageName");
                    int i11 = i10;
                    String str9 = packageName;
                    String str10 = str7;
                    b(getString(i9) + str6 + this.e + "]", str6 + i10 + "/" + size2 + "]" + ((Object) ((CharSequence) p20Var.i(str8))), size2, i11, true);
                    String str11 = "cmd package compile -f -m verify " + str4 + " " + str8 + " ||cmd package compile -f -m extra " + str4 + " " + str8 + " ||cmd package compile -f -m speed-profile " + str4 + " " + str8;
                    xk1.A(str11, str10);
                    f30 f30Var3 = f30.f142a;
                    f30.m(str11);
                    i10 = i11 + 1;
                    str6 = str6;
                    str7 = str10;
                    packageName = str9;
                    size2 = size2;
                    i9 = R.string.dex2oat_compiling;
                }
            }
        } else {
            int i12 = size2;
            String str12 = "[";
            Iterator it2 = arrayList2.iterator();
            int i13 = 0;
            while (it2.hasNext()) {
                String str13 = (String) it2.next();
                xk1.z(str13, "packageName");
                String str14 = sq.Z1(this.g, str13) ? "speed-profile" : this.e;
                CharSequence charSequence = (CharSequence) p20Var.i(str13);
                String str15 = getString(R.string.dex2oat_compiling) + str12 + str14 + "]";
                StringBuilder sb3 = new StringBuilder(str12);
                sb3.append(i13);
                sb3.append(str5);
                String str16 = str12;
                int i14 = i12;
                sb3.append(i14);
                sb3.append("]");
                sb3.append((Object) charSequence);
                b(str15, sb3.toString(), i14, i13, true);
                String str17 = "cmd package compile -m " + str14 + " " + str4 + " " + str13;
                xk1.A(str17, "shell");
                f30 f30Var4 = f30.f142a;
                f30.m(str17);
                i13++;
                str12 = str16;
                p20Var = p20Var;
                str5 = str5;
                i12 = i14;
            }
            String str18 = "cmd package compile -m " + this.e + " " + str4 + " " + getPackageName();
            xk1.A(str18, "shell");
            f30 f30Var5 = f30.f142a;
            f30.m(str18);
        }
        a();
        i = false;
    }
}
