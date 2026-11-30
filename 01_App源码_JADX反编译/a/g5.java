package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class g5 extends om1 implements as0 {
    public final /* synthetic */ List g;
    public final /* synthetic */ v80 h;
    public final /* synthetic */ ActivityApplications i;
    public final /* synthetic */ ActivityApplications j;
    public final /* synthetic */ pp k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(List list, v80 v80Var, ActivityApplications activityApplications, ActivityApplications activityApplications2, pp ppVar, kz kzVar) {
        super(2, kzVar);
        this.g = list;
        this.h = v80Var;
        this.i = activityApplications;
        this.j = activityApplications2;
        this.k = ppVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new g5(this.g, this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        List list = this.g;
        boolean isEmpty = list.isEmpty();
        v80 v80Var = this.h;
        if (isEmpty) {
            v80Var.a();
            fq fqVar = Scene.e;
            nv1.X(R.string.apps_batch_uninstall_none, 0);
            return ur1.f627a;
        }
        v80Var.a();
        int i = w80.f674a;
        ActivityApplications activityApplications = this.i;
        ActivityApplications activityApplications2 = this.j;
        String string = activityApplications2.getString(R.string.apps_batch_uninstall_title);
        xk1.z(string, "getString(R.string.apps_batch_uninstall_title)");
        String string2 = activityApplications2.getString(R.string.apps_batch_uninstall_list);
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((lp) q30.r1(new d5(this.k, (String) it.next(), null))).f353a);
        }
        return nv1.a0(activityApplications, string, wk1.e(string2, ww.B2(arrayList, "\n", null, null, null, 62)), new yc0(this.i, list, v80Var, 14), null, 16);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((g5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
