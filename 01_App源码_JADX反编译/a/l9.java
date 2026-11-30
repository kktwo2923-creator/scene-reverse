package a;

import android.widget.TextView;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class l9 extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSession g;
    public final /* synthetic */ float h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(ActivityFpsSession activityFpsSession, float f, float f2, float f3, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSession;
        this.h = f;
        this.i = f2;
        this.j = f3;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new l9(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ex0[] ex0VarArr = ActivityFpsSession.R0;
        ActivityFpsSession activityFpsSession = this.g;
        activityFpsSession.getClass();
        ex0[] ex0VarArr2 = ActivityFpsSession.R0;
        dl1.v(new Object[]{new Float(this.h)}, 1, "%.1f℃", "format(format, *args)", (TextView) activityFpsSession.F0.a(ex0VarArr2[99]));
        dl1.v(new Object[]{new Float(this.i)}, 1, "%.1f℃", "format(format, *args)", (TextView) activityFpsSession.G0.a(ex0VarArr2[100]));
        dl1.v(new Object[]{new Float(this.j)}, 1, "%.1f℃", "format(format, *args)", (TextView) activityFpsSession.H0.a(ex0VarArr2[101]));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        l9 l9Var = (l9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        l9Var.e(ur1Var);
        return ur1Var;
    }
}
