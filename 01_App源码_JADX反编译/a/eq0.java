package a;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class eq0 extends bq0 {
    @Override // a.bq0
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((rq1) obj).b(view);
        }
    }

    @Override // a.bq0
    public final void b(Object obj, ArrayList arrayList) {
        rq1 rq1Var = (rq1) obj;
        if (rq1Var == null) {
            return;
        }
        int i = 0;
        if (rq1Var instanceof wq1) {
            wq1 wq1Var = (wq1) rq1Var;
            int size = wq1Var.z.size();
            while (i < size) {
                b((i < 0 || i >= wq1Var.z.size()) ? null : (rq1) wq1Var.z.get(i), arrayList);
                i++;
            }
            return;
        }
        if (bq0.h(rq1Var.g) && bq0.h(null) && bq0.h(null) && bq0.h(rq1Var.h)) {
            int size2 = arrayList.size();
            while (i < size2) {
                rq1Var.b((View) arrayList.get(i));
                i++;
            }
        }
    }

    @Override // a.bq0
    public final void c(ViewGroup viewGroup, Object obj) {
        uq1.a(viewGroup, (rq1) obj);
    }

    @Override // a.bq0
    public final boolean e(Object obj) {
        return obj instanceof rq1;
    }

    @Override // a.bq0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((rq1) obj).clone();
        }
        return null;
    }

    @Override // a.bq0
    public final Object i(Object obj, Object obj2, Object obj3) {
        rq1 rq1Var = (rq1) obj;
        rq1 rq1Var2 = (rq1) obj2;
        rq1 rq1Var3 = (rq1) obj3;
        if (rq1Var != null && rq1Var2 != null) {
            wq1 wq1Var = new wq1();
            wq1Var.H(rq1Var);
            wq1Var.H(rq1Var2);
            wq1Var.A = false;
            rq1Var = wq1Var;
        } else if (rq1Var == null) {
            rq1Var = rq1Var2 != null ? rq1Var2 : null;
        }
        if (rq1Var3 == null) {
            return rq1Var;
        }
        wq1 wq1Var2 = new wq1();
        if (rq1Var != null) {
            wq1Var2.H(rq1Var);
        }
        wq1Var2.H(rq1Var3);
        return wq1Var2;
    }

    @Override // a.bq0
    public final Object j(Object obj, Object obj2, Object obj3) {
        wq1 wq1Var = new wq1();
        if (obj != null) {
            wq1Var.H((rq1) obj);
        }
        if (obj2 != null) {
            wq1Var.H((rq1) obj2);
        }
        if (obj3 != null) {
            wq1Var.H((rq1) obj3);
        }
        return wq1Var;
    }

    @Override // a.bq0
    public final void l(Object obj, View view, ArrayList arrayList) {
        ((rq1) obj).a(new cq0(view, arrayList));
    }

    @Override // a.bq0
    public final void m(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((rq1) obj).a(new dq0(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // a.bq0
    public final void n(View view, Object obj) {
        if (view != null) {
            bq0.g(view, new Rect());
            ((rq1) obj).A(new q());
        }
    }

    @Override // a.bq0
    public final void o(Object obj, Rect rect) {
        if (obj != null) {
            ((rq1) obj).A(new q());
        }
    }

    @Override // a.bq0
    public final void r(Object obj, View view, ArrayList arrayList) {
        wq1 wq1Var = (wq1) obj;
        ArrayList arrayList2 = wq1Var.h;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            bq0.d((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(wq1Var, arrayList);
    }

    @Override // a.bq0
    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        wq1 wq1Var = (wq1) obj;
        if (wq1Var != null) {
            ArrayList arrayList3 = wq1Var.h;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            u(wq1Var, arrayList, arrayList2);
        }
    }

    @Override // a.bq0
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        wq1 wq1Var = new wq1();
        wq1Var.H((rq1) obj);
        return wq1Var;
    }

    public final void u(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        rq1 rq1Var = (rq1) obj;
        int i = 0;
        if (rq1Var instanceof wq1) {
            wq1 wq1Var = (wq1) rq1Var;
            int size = wq1Var.z.size();
            while (i < size) {
                u((i < 0 || i >= wq1Var.z.size()) ? null : (rq1) wq1Var.z.get(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (bq0.h(rq1Var.g) && bq0.h(null) && bq0.h(null)) {
            ArrayList arrayList3 = rq1Var.h;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    rq1Var.b((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    rq1Var.w((View) arrayList.get(size3));
                }
            }
        }
    }
}
