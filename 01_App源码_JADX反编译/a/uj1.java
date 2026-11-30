package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class uj1 extends tg0 {
    public static List Y1(sj1 sj1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = sj1Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return xk1.S0(arrayList);
    }
}
