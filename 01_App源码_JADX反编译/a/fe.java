package a;

import android.database.Cursor;
import com.omarea.vtools.activities.ActivityPowerBench;

/* loaded from: classes.dex */
public final class fe extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityPowerBench h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(ActivityPowerBench activityPowerBench, kz kzVar) {
        super(2, kzVar);
        this.h = activityPowerBench;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fe(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        x81 x81Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ex0[] ex0VarArr = ActivityPowerBench.U;
            ActivityPowerBench activityPowerBench = this.h;
            y81 G = activityPowerBench.G();
            Cursor rawQuery = G.a().rawQuery("select * from session order by time desc limit 1", new String[0]);
            try {
                if (rawQuery.moveToNext()) {
                    x81Var = y81.c(rawQuery);
                    xk1.D(rawQuery, null);
                } else {
                    xk1.D(rawQuery, null);
                    x81Var = null;
                }
                y61 y61Var = x81Var != null ? new y61(x81Var, G.b(x81Var.f703a)) : null;
                if (y61Var != null) {
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    ee eeVar = new ee(activityPowerBench, y61Var, null);
                    this.g = 1;
                    if (q30.L1(y01Var, eeVar, this) == m00Var) {
                        return m00Var;
                    }
                }
            } finally {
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
        return ((fe) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
