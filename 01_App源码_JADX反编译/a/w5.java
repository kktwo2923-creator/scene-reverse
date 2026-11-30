package a;

import com.omarea.ui.BatteryRealtimeStatus;
import com.omarea.vtools.activities.ActivityChargeControl;

/* loaded from: classes.dex */
public final class w5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityChargeControl h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(ActivityChargeControl activityChargeControl, kz kzVar) {
        super(2, kzVar);
        this.h = activityChargeControl;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w5(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ex0[] ex0VarArr = ActivityChargeControl.L;
            ActivityChargeControl activityChargeControl = this.h;
            activityChargeControl.getClass();
            BatteryRealtimeStatus batteryRealtimeStatus = (BatteryRealtimeStatus) activityChargeControl.E.a(ActivityChargeControl.L[27]);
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
        return ((w5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
