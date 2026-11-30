package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityActionPage;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j3 extends om1 implements as0 {
    public final /* synthetic */ ActivityActionPage g;
    public final /* synthetic */ ed1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(ActivityActionPage activityActionPage, ed1 ed1Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityActionPage;
        this.h = ed1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new j3(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityActionPage activityActionPage = this.g;
        i3 i3Var = activityActionPage.f ? null : new i3(activityActionPage);
        int i = c2.d0;
        ArrayList arrayList = (ArrayList) this.h.c;
        h3 h3Var = activityActionPage.j;
        so1 themeMode = activityActionPage.getThemeMode();
        c2 c2Var = new c2();
        if (arrayList != null) {
            c2Var.W = arrayList;
            c2Var.Y = h3Var;
            c2Var.Z = i3Var;
            c2Var.a0 = themeMode;
        }
        oo0 supportFragmentManager = activityActionPage.getSupportFragmentManager();
        supportFragmentManager.getClass();
        gr grVar = new gr(supportFragmentManager);
        grVar.e(R.id.main_list, c2Var, null, 2);
        grVar.d(true);
        activityActionPage.g.post(new lx(25, activityActionPage));
        activityActionPage.f = true;
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        j3 j3Var = (j3) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        j3Var.e(ur1Var);
        return ur1Var;
    }
}
