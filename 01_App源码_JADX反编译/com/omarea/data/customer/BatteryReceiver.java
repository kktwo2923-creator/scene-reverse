package com.omarea.data.customer;

import a.am1;
import a.dl1;
import a.f30;
import a.fq;
import a.fx0;
import a.jt0;
import a.ls;
import a.lx;
import a.lx0;
import a.ms;
import a.mz;
import a.ne0;
import a.rs;
import a.t30;
import a.tu0;
import a.xk1;
import a.xx0;
import a.yl1;
import a.ym1;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.omarea.Scene;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class BatteryReceiver implements tu0 {
    private final double batteryCapacity;
    private rs batteryUtils;
    private boolean cdpDisableDelay;
    private SharedPreferences config;
    private final Context context;
    private Timer governorTimer;
    private final boolean isAsync;
    private fx0 keepShellAsync;
    private int lastLimitValue;
    private long lastSetChargeLimit;
    private final double limitExit;
    private boolean limited;
    private int lowSpeedExtreme;
    private final xx0 lowSpeedHigh$delegate;
    private final xx0 lowSpeedMedium$delegate;
    private final double tempL1;
    private final double tempL2;
    private final double tempL3;

    public BatteryReceiver(Context context, boolean z) {
        xk1.A(context, "context");
        this.context = context;
        this.isAsync = z;
        SharedPreferences sharedPreferences = context.getSharedPreferences("charge", 0);
        xk1.z(sharedPreferences, "context.getSharedPrefere…PF, Context.MODE_PRIVATE)");
        this.config = sharedPreferences;
        this.batteryCapacity = mz.r(context);
        this.batteryUtils = new rs();
        this.lowSpeedMedium$delegate = new ym1(ls.f);
        this.lowSpeedHigh$delegate = new ym1(ls.e);
        this.lowSpeedExtreme = 100;
        this.lastLimitValue = -1;
        if (this.keepShellAsync == null) {
            fx0 fx0Var = new fx0();
            new Handler(Looper.getMainLooper());
            new ReentrantLock();
            this.keepShellAsync = fx0Var;
        }
        String str = Build.MANUFACTURER;
        xk1.z(str, "MANUFACTURER");
        Locale locale = Locale.ENGLISH;
        double d = xk1.g(dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)"), "xiaomi") ? 48.0d : 44.5d;
        this.tempL3 = d;
        double d2 = d - 0.7d;
        this.tempL2 = d2;
        double d3 = d2 - 2.2d;
        this.tempL1 = d3;
        this.limitExit = d3 - 1;
    }

    public /* synthetic */ BatteryReceiver(Context context, boolean z, int i, t30 t30Var) {
        this(context, (i & 2) != 0 ? true : z);
    }

    private final void autoChangeLimitValue(ne0 ne0Var) {
        if (this.config.getBoolean("sleep_time", false)) {
            ym1 ym1Var = jt0.c;
            int i = jt0.f;
            if (i > 79) {
                setChargerLimitToValue(i > 94 ? this.lowSpeedExtreme : i > 89 ? getLowSpeedHigh() : getLowSpeedMedium(), ne0Var, true);
                return;
            }
        }
        if (this.config.getBoolean("qc_booster", false)) {
            setChargerLimitToValue(getQcLimit(), ne0Var, false);
        }
    }

    private final boolean getBpAllowed() {
        return this.config.getBoolean("bp", false);
    }

    private final int getBpLevel() {
        return this.config.getInt("bp_level", 90);
    }

    private final boolean getCdpDisable() {
        return !this.cdpDisableDelay && this.config.getBoolean("cdp_disable", false);
    }

    private final int getCurrentTime() {
        Calendar calendar = Calendar.getInstance();
        return calendar.get(12) + (calendar.get(11) * 60);
    }

    private final int getGetUpTime() {
        return this.config.getInt("time_get_up", 420);
    }

    private final int getGoToBedTime() {
        return this.config.getInt("time_slepp", 1350);
    }

    private final int getLowSpeedHigh() {
        return ((Number) ((ym1) this.lowSpeedHigh$delegate).a()).intValue();
    }

    private final int getLowSpeedMedium() {
        return ((Number) ((ym1) this.lowSpeedMedium$delegate).a()).intValue();
    }

    private final boolean getOnCharge() {
        ym1 ym1Var = jt0.c;
        return jt0.i == 2;
    }

    private final int getQcLimit() {
        return this.config.getInt("charge_limit_ma", 3000);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        if (a.jt0.f > (getBpLevel() - 20)) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean getShouldBP() {
        String str;
        if (getBpAllowed()) {
            if (jt0.f < getBpLevel()) {
                if (rs.i == null) {
                    f30 f30Var = f30.f142a;
                    String M = f30.M("charge-control", "status", null);
                    rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
                }
                if (xk1.g(rs.i, Boolean.TRUE)) {
                }
            }
            return true;
        }
        if (!getCdpDisable() || jt0.f <= 9) {
            return false;
        }
        this.batteryUtils.getClass();
        lx0 lx0Var = lx0.f363a;
        String[] g = lx0.g(new String[]{"/sys/class/oplus_chg/usb/fast_chg_type", "/sys/class/power_supply/usb/online", "/sys/class/power_supply/usb/voltage_max"});
        String str2 = g[0];
        Integer Z1 = str2 != null ? yl1.Z1(str2) : null;
        if (Z1 != null) {
            if (Z1.intValue() == 0 && xk1.g(g[1], "1")) {
                return true;
            }
        } else if (xk1.g(g[1], "1") && (str = g[2]) != null && am1.z2(str, "5")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void governorRun() {
        if (this.config.getInt("current_control_mode", 1) != 2) {
            stopGovernorTimer();
            return;
        }
        if (!inSleepTime()) {
            if (rs.i == null) {
                f30 f30Var = f30.f142a;
                String M = f30.M("charge-control", "status", null);
                rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
            }
            if (!xk1.g(rs.i, Boolean.TRUE)) {
                autoChangeLimitValue(ne0.n);
                return;
            }
        }
        stopGovernorTimer();
    }

    private final boolean inSleepTime() {
        if (!this.config.getBoolean("sleep_time", false)) {
            return false;
        }
        int currentTime = getCurrentTime();
        int getUpTime = getGetUpTime();
        int goToBedTime = getGoToBedTime();
        if (getUpTime <= goToBedTime || goToBedTime > currentTime || currentTime > getUpTime) {
            if (getUpTime >= goToBedTime) {
                return false;
            }
            if (currentTime < goToBedTime && currentTime > getUpTime) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(BatteryReceiver batteryReceiver) {
        xk1.A(batteryReceiver, "this$0");
        batteryReceiver.cdpDisableDelay = false;
        batteryReceiver.onReceive(ne0.g, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b7 A[Catch: Exception -> 0x00c7, TRY_LEAVE, TryCatch #0 {Exception -> 0x00c7, blocks: (B:10:0x006b, B:14:0x00b7, B:20:0x0075, B:22:0x0079, B:24:0x007d, B:30:0x008a, B:32:0x008e, B:33:0x0092, B:35:0x0097, B:41:0x00a9), top: B:9:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void setChargerLimitToValue(int i, ne0 ne0Var, boolean z) {
        int pow;
        ym1 ym1Var = jt0.c;
        jt0.g(1000L);
        double d = jt0.f292a;
        double d2 = this.tempL1;
        boolean z2 = false;
        boolean z3 = true;
        if (d > d2 || (this.limited && d > this.limitExit)) {
            this.limited = true;
            int i2 = i <= 15000 ? i : 15000;
            double d3 = this.tempL3;
            if (d > d3) {
                d = d3;
            }
            double d4 = 10;
            int pow2 = (int) (Math.pow(0.94d, (d - d2) * d4) * i2);
            double d5 = this.tempL2;
            pow = d > d5 ? (int) (Math.pow(0.85d, (d - d5) * d4) * pow2) : pow2;
            if (pow < 2000) {
                pow = 2000;
            }
        } else {
            this.limited = false;
            pow = i;
        }
        int i3 = this.config.getInt("current_control_mode", 1);
        try {
            if (ne0Var != ne0.i) {
                if (i3 == 1) {
                    if (ne0Var == ne0.f || ne0Var == ne0.c || ne0Var == ne0.d) {
                        z2 = true;
                    }
                } else if (i3 != 2) {
                    if (i3 == 0) {
                        if (z) {
                            if (System.currentTimeMillis() - this.lastSetChargeLimit >= 5000) {
                            }
                        }
                    }
                    z3 = false;
                } else if (z) {
                    stopGovernorTimer();
                    if (z) {
                        if (System.currentTimeMillis() - this.lastSetChargeLimit >= 5000) {
                        }
                        z3 = false;
                    }
                } else if (ne0Var != ne0.n) {
                    startGovernorTimer();
                }
                if (z2) {
                    return;
                }
                this.lastSetChargeLimit = System.currentTimeMillis();
                this.lastLimitValue = pow;
                this.batteryUtils.getClass();
                rs.j(pow, z3);
                return;
            }
            z3 = false;
            z2 = true;
            if (z2) {
            }
        } catch (Exception unused) {
        }
    }

    private final boolean sleepChargeMode(int i, int i2, int i3, ne0 ne0Var) {
        boolean z;
        if (i < 20 || !inSleepTime()) {
            return false;
        }
        int getUpTime = getGetUpTime();
        ne0 ne0Var2 = ne0.f;
        if (i >= i2) {
            int i4 = this.lastLimitValue;
            int i5 = this.lowSpeedExtreme;
            if (i4 != i5) {
                this.lastLimitValue = i5;
                rs rsVar = this.batteryUtils;
                z = ne0Var == ne0Var2;
                rsVar.getClass();
                rs.j(i5, z);
            }
        } else {
            double d = ((i2 - i) / 100.0f) * this.batteryCapacity;
            Calendar calendar = Calendar.getInstance();
            int i6 = (int) (d / ((calendar.get(12) + (calendar.get(11) * 60) > getUpTime ? (1440 - r4) + getUpTime : getUpTime - r4) / 60.0f));
            int i7 = this.lowSpeedExtreme;
            if (i6 < i7) {
                i3 = i7;
            } else if (i6 <= i3) {
                i3 = i6;
            }
            if (this.lastLimitValue != i3) {
                this.lastLimitValue = i3;
                rs rsVar2 = this.batteryUtils;
                z = ne0Var == ne0Var2;
                rsVar2.getClass();
                rs.j(i3, z);
            }
        }
        return true;
    }

    private final void startGovernorTimer() {
        if (this.governorTimer == null) {
            Timer timer = new Timer("ChargeControl");
            timer.schedule(new ms(0, this), 0L, 1000L);
            this.governorTimer = timer;
        }
    }

    private final void stopGovernorTimer() {
        Timer timer = this.governorTimer;
        if (timer != null) {
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = this.governorTimer;
            if (timer2 != null) {
                timer2.purge();
            }
            this.governorTimer = null;
        }
    }

    @Override // a.tu0
    public boolean eventFilter(ne0 ne0Var) {
        xk1.A(ne0Var, "eventType");
        int ordinal = ne0Var.ordinal();
        return ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3 || ordinal == 4 || ordinal == 6;
    }

    @Override // a.tu0
    public boolean isAsync() {
        return this.isAsync;
    }

    public final void onDestroy$app_release_mini() {
        this.batteryUtils.getClass();
        rs.i();
        if (this.keepShellAsync != null) {
            try {
                xk1.x(null);
                throw null;
            } catch (Exception unused) {
            }
        }
        this.keepShellAsync = null;
    }

    @Override // a.tu0
    public void onReceive(ne0 ne0Var, HashMap<String, Object> hashMap) {
        xk1.A(ne0Var, "eventType");
        if (jt0.f < 0) {
            return;
        }
        if (ne0Var == ne0.c) {
            this.cdpDisableDelay = true;
            fq fqVar = Scene.e;
            Scene.g.postDelayed(new lx(14, this), 5000L);
        }
        try {
            boolean shouldBP = getShouldBP();
            if (rs.i == null) {
                f30 f30Var = f30.f142a;
                Boolean bool = null;
                String M = f30.M("charge-control", "status", null);
                if (!xk1.g(M, "error")) {
                    bool = Boolean.valueOf(xk1.g(M, "true"));
                }
                rs.i = bool;
            }
            if (shouldBP != xk1.g(rs.i, Boolean.TRUE)) {
                if (!shouldBP) {
                    this.batteryUtils.getClass();
                    rs.i();
                    return;
                } else {
                    this.batteryUtils.getClass();
                    rs.h();
                }
            }
            if (getOnCharge()) {
                if (sleepChargeMode(jt0.f, getBpAllowed() ? getBpLevel() : 100, getQcLimit(), ne0Var) || !this.config.getBoolean("qc_booster", false)) {
                    return;
                }
                autoChangeLimitValue(ne0Var);
            }
        } catch (Exception unused) {
        }
    }

    @Override // a.tu0
    public void onSubscribe() {
    }

    @Override // a.tu0
    public void onUnsubscribe() {
    }
}
