package a;

import com.omarea.ui.BatteryRealtimeStatus;

/* loaded from: classes.dex */
public final class is extends om1 implements as0 {
    public int g;
    public final /* synthetic */ BatteryRealtimeStatus h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public is(BatteryRealtimeStatus batteryRealtimeStatus, kz kzVar) {
        super(2, kzVar);
        this.h = batteryRealtimeStatus;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new is(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            BatteryRealtimeStatus batteryRealtimeStatus = this.h;
            batteryRealtimeStatus.o.getClass();
            lx0 lx0Var = lx0.f363a;
            y61 a2 = lx0.a(new String[]{"/sys/class/oplus_chg/battery/battery_cc", "/sys/class/power_supply/battery/cycle_count", "/sys/class/qcom-battery/fg1_cycle", "/sys/class/qcom-battery/fake_cycle", "/sys/class/power_supply/mtk-battery/cycle_count"});
            String str = a2 != null ? (String) a2.d : null;
            int parseInt = str != null ? Integer.parseInt(str) : -1;
            if (parseInt > -1) {
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                hs hsVar = new hs(batteryRealtimeStatus, parseInt, null);
                this.g = 1;
                if (q30.L1(y01Var, hsVar, this) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((is) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
