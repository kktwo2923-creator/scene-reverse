package a;

import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class dq extends om1 implements as0 {
    public final /* synthetic */ fq g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(fq fqVar, kz kzVar) {
        super(2, kzVar);
        this.g = fqVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new dq(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        kh1 kh1Var = this.g.A;
        kh1Var.getClass();
        fq fqVar = Scene.e;
        int i = nv1.E().getInt("freeze_suspend_time_limit", 2) * 60000;
        if (i > 0) {
            ArrayList arrayList = kh1Var.e;
            if (!arrayList.isEmpty()) {
                long currentTimeMillis = System.currentTimeMillis();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    ah1 ah1Var = (ah1) next;
                    long j = ah1Var.f23a;
                    if (j > -1 && currentTimeMillis - j > i && !xk1.g(ah1Var.b, kh1Var.c)) {
                        arrayList2.add(next);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    q30.K0(q30.b(za0.b), null, new ch1(arrayList2, kh1Var, currentTimeMillis, null), 3);
                }
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        dq dqVar = (dq) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        dqVar.e(ur1Var);
        return ur1Var;
    }
}
