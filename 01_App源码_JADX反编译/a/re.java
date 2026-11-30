package a;

import android.widget.TextView;
import com.omarea.vtools.activities.ActivityPowerStat;

/* loaded from: classes.dex */
public final class re extends om1 implements as0 {
    public final /* synthetic */ ActivityPowerStat g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re(ActivityPowerStat activityPowerStat, kz kzVar) {
        super(2, kzVar);
        this.g = activityPowerStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new re(this.g, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
    
        if (a.rs.a() != false) goto L10;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        xk1.B1(obj);
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root")) {
            ActivityPowerStat activityPowerStat = this.g;
            if (!activityPowerStat.B.g() && !activityPowerStat.B.f()) {
                activityPowerStat.B.getClass();
            }
            ex0[] ex0VarArr = ActivityPowerStat.D;
            ex0 ex0Var = ex0VarArr[7];
            gu1 gu1Var = activityPowerStat.k;
            ((TextView) gu1Var.a(ex0Var)).setVisibility(0);
            ((TextView) gu1Var.a(ex0VarArr[7])).setOnClickListener(new pe(activityPowerStat, 10));
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        re reVar = (re) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        reVar.e(ur1Var);
        return ur1Var;
    }
}
