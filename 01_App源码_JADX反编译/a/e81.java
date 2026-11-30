package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class e81 extends tx0 implements wr0 {
    public final /* synthetic */ List d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e81(List list, int i, ArrayList arrayList, List list2) {
        super(1);
        this.d = list;
        this.e = i;
        this.f = arrayList;
        this.g = list2;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        List list = this.d;
        int i = this.e;
        xw0Var.o(Double.valueOf(((fp1) list.get(i)).c), "loadAvg");
        xw0Var.o(Double.valueOf(((fp1) list.get(i)).e), "loadMax");
        xw0Var.o(Double.valueOf(((fp1) list.get(i)).d), "loadSum");
        xw0Var.o(Long.valueOf(((fp1) list.get(i)).b), "running");
        xw0Var.o(((fp1) list.get(i)).a(), "comm");
        ArrayList arrayList = this.f;
        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object obj2 = (Double) ((Map) this.g.get(i)).get(Long.valueOf(((Number) it.next()).longValue()));
            if (obj2 == null) {
                obj2 = 0;
            }
            arrayList2.add(obj2);
        }
        xw0Var.v("loads", arrayList2);
        return ur1.f627a;
    }
}
