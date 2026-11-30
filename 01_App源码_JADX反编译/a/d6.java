package a;

import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.vtools.activities.ActivityChargeStat;

/* loaded from: classes.dex */
public final class d6 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityChargeStat h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(ActivityChargeStat activityChargeStat, kz kzVar) {
        super(2, kzVar);
        this.h = activityChargeStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new d6(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ex0[] ex0VarArr = ActivityChargeStat.C;
            ActivityChargeStat activityChargeStat = this.h;
            activityChargeStat.getClass();
            BatteryRealtimeStatus batteryRealtimeStatus = (BatteryRealtimeStatus) activityChargeStat.r.a(ActivityChargeStat.C[14]);
            this.g = 1;
            if (batteryRealtimeStatus.k(this) == m00Var) {
                return m00Var;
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
        return ((d6) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
