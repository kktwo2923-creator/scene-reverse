package a;

import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class k70 extends om1 implements as0 {
    public final /* synthetic */ f70 g;
    public final /* synthetic */ ed1 h;
    public final /* synthetic */ a80 i;
    public final /* synthetic */ lr0 j;
    public final /* synthetic */ zc1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k70(f70 f70Var, ed1 ed1Var, a80 a80Var, lr0 lr0Var, zc1 zc1Var, kz kzVar) {
        super(2, kzVar);
        this.g = f70Var;
        this.h = ed1Var;
        this.i = a80Var;
        this.j = lr0Var;
        this.k = zc1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new k70(this.g, this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        f70 f70Var = this.g;
        if (!f70Var.f146a.isEmpty()) {
            ((v80) this.h.c).a();
            int i = w80.f674a;
            pm pmVar = this.i.f17a;
            String string = pmVar.getString(R.string.fs_batch_overwrite);
            xk1.z(string, "activity.getString(R.string.fs_batch_overwrite)");
            List list = f70Var.f146a;
            ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((String) ((y61) it.next()).d);
            }
            nv1.j(pmVar, string, ww.B2(arrayList, "\n", null, null, null, 62), new w1(this.h, this.i, this.k, this.j, 7), null);
        } else {
            this.j.b();
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        k70 k70Var = (k70) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        k70Var.e(ur1Var);
        return ur1Var;
    }
}
