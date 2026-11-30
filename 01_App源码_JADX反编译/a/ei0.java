package a;

import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class ei0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ gi0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ei0(gi0 gi0Var, kz kzVar) {
        super(2, kzVar);
        this.h = gi0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ei0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            uh0 uh0Var = gi0.z;
            gi0 gi0Var = this.h;
            gi0Var.getClass();
            gi0Var.k = new ArrayList();
            fq fqVar = Scene.e;
            nv1.d(new yh0(false, null));
            ArrayList arrayList = ge0.f180a;
            ge0.a(ne0.w, null);
            ym1 ym1Var = gi0Var.m;
            if (!((Set) ym1Var.a()).isEmpty()) {
                f30 f30Var = f30.f142a;
                Set set = (Set) ym1Var.a();
                ArrayList arrayList2 = new ArrayList(sq.Y1(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList2.add("'" + ((String) it.next()));
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[0]);
                this.g = 1;
                if (f30.f142a.I(783374998, strArr, "", this) == m00Var) {
                    return m00Var;
                }
            } else {
                f30 f30Var2 = f30.f142a;
                this.g = 2;
                if (Boolean.valueOf(!xk1.g(f30.M("shell-bg-cancel", String.valueOf(783374998), null), "error")) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ei0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
