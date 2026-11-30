package a;

import android.content.Context;
import android.content.Intent;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerStat;

/* loaded from: classes.dex */
public final class se extends om1 implements as0 {
    public final /* synthetic */ mz g;
    public final /* synthetic */ ActivityPowerStat h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(mz mzVar, ActivityPowerStat activityPowerStat, kz kzVar) {
        super(2, kzVar);
        this.g = mzVar;
        this.h = activityPowerStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new se(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityPowerStat activityPowerStat = this.h;
        Context context = activityPowerStat.getContext();
        this.g.getClass();
        if (mz.Q(context)) {
            ex0[] ex0VarArr = ActivityPowerStat.D;
            activityPowerStat.s();
        } else {
            try {
                fq fqVar = Scene.e;
                String string = activityPowerStat.getString(R.string.accessibility_please_activate);
                xk1.z(string, "getString(R.string.accessibility_please_activate)");
                nv1.Y(string, 0);
                activityPowerStat.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
            } catch (Exception unused) {
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        se seVar = (se) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        seVar.e(ur1Var);
        return ur1Var;
    }
}
