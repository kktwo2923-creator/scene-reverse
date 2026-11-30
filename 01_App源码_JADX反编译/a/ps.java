package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.io.File;

/* loaded from: classes.dex */
public final class ps extends tx0 implements lr0 {
    public static final ps e = new ps(0);
    public static final ps f = new ps(1);
    public static final ps g = new ps(2);
    public static final ps h = new ps(3);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps(int i) {
        super(0);
        this.d = i;
    }

    public final Boolean a() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                File file = new File("/proc/oplus-votable");
                if (!file.exists() || !file.isDirectory()) {
                    f30 f30Var = f30.f142a;
                    r1 = am1.z2(f30.M("path-basic-info", "/proc/oplus-votable", 10000L), "dir");
                }
                return Boolean.valueOf(r1);
            case 1:
                lx0 lx0Var = lx0.f363a;
                return Boolean.valueOf(lx0.a(new String[]{"/sys/class/power_supply/battery/constant_charge_current_max", "/sys/class/power_supply/battery/constant_charge_current", "/sys/class/power_supply/main/constant_charge_current_max", "/sys/class/xm_power/charger/charger_thermal/wired_chg_curr"}) != null);
            default:
                return Boolean.valueOf(sq.Z1(new String[]{"mt6989", "mt6991", "mt6993", "mt6995", "sun", "canoe", "pineapple", "o1_asic"}, mz.w()));
        }
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a();
            case 1:
                return a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new rt();
            default:
                return a();
        }
    }
}
