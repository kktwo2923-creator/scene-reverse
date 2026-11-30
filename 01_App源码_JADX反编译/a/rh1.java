package a;

import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class rh1 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ xg1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rh1(xg1 xg1Var, kz kzVar) {
        super(2, kzVar);
        this.i = xg1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        rh1 rh1Var = new rh1(this.i, kzVar);
        rh1Var.h = obj;
        return rh1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object o;
        List list;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            l00 l00Var = (l00) this.h;
            List<y61> E0 = xk1.E0(new y61("cn", "https://omarea.com"), new y61("cn2", "http://scene7.omarea.com:8080"), new y61("gb", "https://vtools.online"));
            fx fxVar = new fx(true);
            fxVar.F(null);
            AtomicInteger atomicInteger = new AtomicInteger(E0.size());
            xg1 xg1Var = this.i;
            ArrayList arrayList = new ArrayList(sq.Y1(E0, 10));
            for (y61 y61Var : E0) {
                ArrayList arrayList2 = arrayList;
                arrayList2.add(q30.K0(l00Var, null, new qh1(fxVar, (String) y61Var.c, atomicInteger, xg1Var, (String) y61Var.d, null), 3));
                arrayList = arrayList2;
            }
            ArrayList arrayList3 = arrayList;
            this.h = arrayList3;
            this.g = 1;
            o = fxVar.o(this);
            if (o == m00Var) {
                return m00Var;
            }
            list = arrayList3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.h;
            xk1.B1(obj);
            o = obj;
        }
        String str = (String) o;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            q30.k((lw0) it.next());
        }
        if (str != null && str.length() != 0) {
            fq fqVar = Scene.e;
            nv1.P("area", str);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((rh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
