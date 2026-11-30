package a;

import android.widget.TextView;
import com.omarea.vtools.activities.ActivityChargeStat;

/* loaded from: classes.dex */
public final class b6 extends om1 implements as0 {
    public final /* synthetic */ ActivityChargeStat g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(ActivityChargeStat activityChargeStat, kz kzVar) {
        super(2, kzVar);
        this.g = activityChargeStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b6(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityChargeStat.C;
        ActivityChargeStat activityChargeStat = this.g;
        activityChargeStat.getClass();
        ex0[] ex0VarArr2 = ActivityChargeStat.C;
        ex0 ex0Var = ex0VarArr2[0];
        gu1 gu1Var = activityChargeStat.d;
        ((TextView) gu1Var.a(ex0Var)).setVisibility(0);
        ((TextView) gu1Var.a(ex0VarArr2[0])).setOnClickListener(new z5(activityChargeStat, 13));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        b6 b6Var = (b6) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        b6Var.e(ur1Var);
        return ur1Var;
    }
}
