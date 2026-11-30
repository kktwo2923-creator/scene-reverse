package a;

import android.widget.ListAdapter;
import com.omarea.common.ui.OverScrollListView;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s4 extends om1 implements as0 {
    public final /* synthetic */ ActivityAppRetrieve g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(ActivityAppRetrieve activityAppRetrieve, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = activityAppRetrieve;
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s4(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityAppRetrieve activityAppRetrieve = this.g;
        ta1 ta1Var = activityAppRetrieve.g;
        if (ta1Var == null) {
            xk1.C1("progressBarDialog");
            throw null;
        }
        ta1Var.a();
        activityAppRetrieve.r();
        qi qiVar = new qi(activityAppRetrieve.getContext(), this.h, "", false);
        activityAppRetrieve.r().setAdapter((ListAdapter) qiVar);
        activityAppRetrieve.h = new WeakReference(qiVar);
        ActivityAppRetrieve.p(activityAppRetrieve);
        activityAppRetrieve.r().setOnItemClickListener(new nj1(3, activityAppRetrieve));
        OverScrollListView r = activityAppRetrieve.r();
        int headerViewsCount = activityAppRetrieve.r().getHeaderViewsCount();
        d4 d4Var = d4.f;
        rj1 rj1Var = new rj1(2, activityAppRetrieve);
        zc1 zc1Var = new zc1();
        zc1 zc1Var2 = new zc1();
        cd1 cd1Var = new cd1();
        cd1Var.c = -1;
        r.setOnTouchListener(new xz0(d4Var, r, headerViewsCount, zc1Var, zc1Var2, cd1Var, rj1Var));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        s4 s4Var = (s4) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        s4Var.e(ur1Var);
        return ur1Var;
    }
}
