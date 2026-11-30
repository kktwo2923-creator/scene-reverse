package com.omarea.vtools.services;

import a.am1;
import a.ct;
import a.dl1;
import a.f30;
import a.fq;
import a.fv;
import a.ge0;
import a.j51;
import a.kd0;
import a.lx0;
import a.mz;
import a.ne0;
import a.nv1;
import a.p00;
import a.q30;
import a.qm1;
import a.qs;
import a.rm1;
import a.rs;
import a.sm1;
import a.up1;
import a.xk1;
import a.za0;
import android.app.ActivityManager;
import android.app.IntentService;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;
import com.omarea.Scene;
import com.omarea.model.CpuStatus;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class BootService extends IntentService {
    public SharedPreferences c;
    public NotificationManager d;
    public PowerManager.WakeLock e;
    public boolean f;
    public boolean g;

    public BootService() {
        super("vtools-boot");
    }

    public final Notification a(String str) {
        if (!this.g) {
            NotificationManager notificationManager = this.d;
            if (notificationManager == null) {
                xk1.C1("nm");
                throw null;
            }
            notificationManager.createNotificationChannel(new NotificationChannel("vtool-boot", getString(R.string.notice_channel_boot), 2));
            this.g = true;
        }
        j51 j51Var = new j51(this, "vtool-boot");
        j51Var.r.icon = R.drawable.ic_menu_digital;
        j51Var.e = j51.c(getString(R.string.notice_channel_boot));
        j51Var.f = j51.c(str);
        Notification a2 = j51Var.a();
        xk1.z(a2, "builder.setSmallIcon(R.d…ext)\n            .build()");
        return a2;
    }

    public final void b() {
        if (this.f) {
            String string = getString(R.string.boot_success);
            xk1.z(string, "getString(R.string.boot_success)");
            c(string);
        } else {
            NotificationManager notificationManager = this.d;
            if (notificationManager != null) {
                notificationManager.cancel(900);
            } else {
                xk1.C1("nm");
                throw null;
            }
        }
    }

    public final void c(String str) {
        NotificationManager notificationManager = this.d;
        if (notificationManager != null) {
            notificationManager.notify(900, a(str));
        } else {
            xk1.C1("nm");
            throw null;
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i = Build.VERSION.SDK_INT;
        Object systemService = getSystemService("notification");
        xk1.y(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        this.d = (NotificationManager) systemService;
        String string = getString(R.string.boot_script_running);
        xk1.z(string, "getString(R.string.boot_script_running)");
        Notification a2 = a(string);
        if (i >= 34) {
            startForeground(900, a2, 1073741824);
        } else {
            startForeground(900, a2);
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        b();
        PowerManager.WakeLock wakeLock = this.e;
        if (wakeLock == null) {
            xk1.C1("mWakeLock");
            throw null;
        }
        wakeLock.release();
        super.onDestroy();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x032e, code lost:
    
        if (r5.getBoolean("swap", false) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02b4, code lost:
    
        if (a.xk1.g(r12, r11 != null ? a.am1.D2(a.am1.t2(a.am1.t2(r11, "[", ""), "]", "")).toString() : "") == false) goto L82;
     */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [a.g00, a.kz] */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onHandleIntent(Intent intent) {
        ?? r9;
        int i;
        Object obj;
        CpuStatus cpuStatus;
        Object systemService = getSystemService("power");
        xk1.y(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, "scene:BootService");
        xk1.z(newWakeLock, "mPowerManager.newWakeLoc…OCK, \"scene:BootService\")");
        this.e = newWakeLock;
        newWakeLock.acquire(600000L);
        Object systemService2 = getSystemService("notification");
        xk1.y(systemService2, "null cannot be cast to non-null type android.app.NotificationManager");
        this.d = (NotificationManager) systemService2;
        SharedPreferences sharedPreferences = getSharedPreferences("swap", 0);
        xk1.z(sharedPreferences, "this.getSharedPreference…PF, Context.MODE_PRIVATE)");
        this.c = sharedPreferences;
        for (int i2 = 0; i2 < 10; i2++) {
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "root")) {
                break;
            }
            Thread.sleep(3000L);
        }
        f30 f30Var2 = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            if (!f30.r()) {
                String string = getString(R.string.boot_fail);
                xk1.z(string, "getString(R.string.boot_fail)");
                c(string);
                return;
            }
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.m, null);
            String string2 = getString(R.string.boot_script_running);
            xk1.z(string2, "getString(R.string.boot_script_running)");
            c(string2);
            Context applicationContext = getApplicationContext();
            xk1.x(applicationContext);
            p00 p00Var = new p00(applicationContext);
            String str = p00Var.c;
            if (((CpuStatus) p00Var.d(str)) != null) {
                this.f = true;
                String string3 = applicationContext.getString(R.string.boot_cpuset);
                xk1.z(string3, "context.getString(R.string.boot_cpuset)");
                c(string3);
                xk1.A(str, "configFile");
                if (new File(p00Var.c(str)).exists() && (cpuStatus = (CpuStatus) p00Var.d(str)) != null) {
                    String hw0Var = new kd0(false).b(cpuStatus).toString();
                    xk1.z(hw0Var, "calls.toString()");
                    f30.M("scheduler-func", hw0Var, 2000L);
                }
            }
            fq fqVar = Scene.e;
            int i3 = nv1.E().getInt("wifi_mac_autochange_mode", 0);
            String F = nv1.F("wifi_mac", "");
            if (F != null && F.length() != 0) {
                this.f = true;
                if (i3 == 1) {
                    String string4 = getString(R.string.boot_modify_mac);
                    xk1.z(string4, "getString(R.string.boot_modify_mac)");
                    c(string4);
                    String str2 = "mac=\"" + F + "\"\n" + xk1.s0(applicationContext, R.raw.change_mac_1);
                    xk1.A(str2, "shell");
                    f30.m(str2);
                } else if (i3 == 2) {
                    String string5 = getString(R.string.boot_modify_mac);
                    xk1.z(string5, "getString(R.string.boot_modify_mac)");
                    c(string5);
                    String str3 = "mac=\"" + F + "\"\n" + xk1.s0(applicationContext, R.raw.change_mac_2);
                    xk1.A(str3, "shell");
                    f30.m(str3);
                }
            }
            SharedPreferences sharedPreferences2 = getSharedPreferences("charge", 0);
            if (sharedPreferences2.getBoolean("qc_booster", false) || sharedPreferences2.getBoolean("bp", false)) {
                this.f = true;
                String string6 = getString(R.string.boot_charge_booster);
                xk1.z(string6, "getString(R.string.boot_charge_booster)");
                c(string6);
                int i4 = sharedPreferences2.getInt("charge_limit_ma", 3000);
                if (!rs.f) {
                    rs.f = true;
                    q30.K0(q30.b(za0.b), null, new qs(i4, null), 3);
                }
            }
            String l = f30.l(2000L, "getprop vtools.swap.controller");
            if (!l.equals("magisk") && !l.equals("module")) {
                this.f = true;
                SharedPreferences sharedPreferences3 = this.c;
                if (sharedPreferences3 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences3.getBoolean("swap", false)) {
                    String string7 = getString(R.string.boot_swapon);
                    xk1.z(string7, "getString(R.string.boot_swapon)");
                    c(string7);
                    SharedPreferences sharedPreferences4 = this.c;
                    if (sharedPreferences4 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    int i5 = sharedPreferences4.getInt("swap_priority", -2);
                    SharedPreferences sharedPreferences5 = this.c;
                    if (sharedPreferences5 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    new sm1(applicationContext).l(i5, sharedPreferences5.getBoolean("swap_use_loop", false));
                }
                SharedPreferences sharedPreferences6 = this.c;
                if (sharedPreferences6 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences6.getBoolean("zram", false)) {
                    SharedPreferences sharedPreferences7 = this.c;
                    if (sharedPreferences7 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    int i6 = sharedPreferences7.getInt("zram_size", 0);
                    SharedPreferences sharedPreferences8 = this.c;
                    if (sharedPreferences8 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    String string8 = sharedPreferences8.getString("comp_algorithm", "");
                    String string9 = getString(R.string.boot_resize_zram);
                    xk1.z(string9, "getString(R.string.boot_resize_zram)");
                    c(string9);
                    xk1.x(string8);
                    f30.m("if [[ ! -e /dev/block/zram0 ]] && [[ -e /sys/class/zram-control ]]; then\n  cat /sys/class/zram-control/hot_add\nfi");
                    lx0 lx0Var = lx0.f363a;
                    String d = lx0.d("/sys/block/zram0/disksize");
                    long j = i6 * 1024 * 1024;
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    if (xk1.g(d, sb.toString())) {
                        if (string8.length() > 0) {
                            Iterator it = am1.w2(lx0.d("/sys/block/zram0/comp_algorithm"), new String[]{" "}, 0, 6).iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it.next();
                                String str4 = (String) obj;
                                if (am1.z2(str4, "[") && am1.e2(str4, "]", false)) {
                                    break;
                                }
                            }
                            String str5 = (String) obj;
                        }
                    }
                    StringBuilder sb2 = new StringBuilder("swappiness_bak=`cat /proc/sys/vm/swappiness`\necho 4 > /sys/block/zram0/max_comp_streams\nsync\nif [[ -f /sys/block/zram0/backing_dev ]]; then\n  backing_dev=$(cat /sys/block/zram0/backing_dev)\nfi\necho 3 > /proc/sys/vm/drop_caches\numount /dev/block/zram0 2>/dev/null\nswapoff /dev/block/zram0 >/dev/null 2>&1\necho 1 > /sys/block/zram0/reset\nif [[ -f /sys/block/zram0/backing_dev ]]; then\n  echo \"$backing_dev\" > /sys/block/zram0/backing_dev\nfi\n");
                    if (string8.length() > 0) {
                        dl1.u("echo \"", string8, "\" > /sys/block/zram0/comp_algorithm\n", sb2);
                    }
                    if (i6 > 2047) {
                        sb2.append("echo " + i6 + "M > /sys/block/zram0/disksize\n");
                    } else {
                        sb2.append("echo " + j + " > /sys/block/zram0/disksize\n");
                    }
                    sb2.append("echo 4 > /sys/block/zram0/max_comp_streams\nmkswap /dev/block/zram0 >/dev/null 2>&1\nswapon -p 0 /dev/block/zram0 >/dev/null 2>&1\necho $swappiness_bak > /proc/sys/vm/swappiness");
                    String sb3 = sb2.toString();
                    xk1.z(sb3, "sb.toString()");
                    f30 f30Var3 = f30.f142a;
                    f30.m(sb3);
                }
                sm1 sm1Var = new sm1(applicationContext);
                SharedPreferences sharedPreferences9 = this.c;
                if (sharedPreferences9 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (!sharedPreferences9.getBoolean("zram", false)) {
                    SharedPreferences sharedPreferences10 = this.c;
                    if (sharedPreferences10 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                }
                SharedPreferences sharedPreferences11 = this.c;
                if (sharedPreferences11 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences11.contains("swappiness")) {
                    SharedPreferences sharedPreferences12 = this.c;
                    if (sharedPreferences12 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    String valueOf = String.valueOf(sharedPreferences12.getInt("swappiness", 100));
                    if (mz.J("/sys/module/oplus_bsp_zram_opt/parameters")) {
                        r9 = 0;
                        i = 3;
                        q30.K0(q30.b(za0.b), null, new qm1(sm1Var, valueOf, null), 3);
                    } else {
                        r9 = 0;
                        i = 3;
                    }
                    if (mz.J("/proc/oplus_mem/swappiness_para")) {
                        q30.K0(q30.b(za0.b), r9, new rm1(sm1Var, valueOf, r9), i);
                    }
                    lx0 lx0Var2 = lx0.f363a;
                    lx0.l("/proc/sys/vm/swappiness", "100");
                    lx0.l("/proc/sys/vm/swappiness", valueOf);
                }
                SharedPreferences sharedPreferences13 = this.c;
                if (sharedPreferences13 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences13.contains("extra_free_kbytes")) {
                    lx0 lx0Var3 = lx0.f363a;
                    SharedPreferences sharedPreferences14 = this.c;
                    if (sharedPreferences14 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    lx0.l("/proc/sys/vm/extra_free_kbytes", String.valueOf(sharedPreferences14.getInt("extra_free_kbytes", 29615)));
                }
                SharedPreferences sharedPreferences15 = this.c;
                if (sharedPreferences15 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences15.contains("watermark_scale")) {
                    lx0 lx0Var4 = lx0.f363a;
                    SharedPreferences sharedPreferences16 = this.c;
                    if (sharedPreferences16 == null) {
                        xk1.C1("swapConfig");
                        throw null;
                    }
                    lx0.l("/proc/sys/vm/watermark_scale_factor", String.valueOf(sharedPreferences16.getInt("watermark_scale", 100)));
                }
                SharedPreferences sharedPreferences17 = this.c;
                if (sharedPreferences17 == null) {
                    xk1.C1("swapConfig");
                    throw null;
                }
                if (sharedPreferences17.getBoolean("auto_lmk", false)) {
                    String string10 = getString(R.string.boot_lmk);
                    xk1.z(string10, "getString(R.string.boot_lmk)");
                    c(string10);
                    Object systemService3 = applicationContext.getSystemService("activity");
                    xk1.y(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService3).getMemoryInfo(memoryInfo);
                    new up1(1).a(memoryInfo.totalMem);
                }
            }
            ArrayList e = new fv(applicationContext, 2).e();
            if (!e.isEmpty()) {
                String string11 = getString(R.string.boot_freeze);
                xk1.z(string11, "getString(R.string.boot_freeze)");
                c(string11);
                q30.K0(q30.b(za0.b), null, new ct(e, null), 3);
            }
            b();
        }
    }
}
