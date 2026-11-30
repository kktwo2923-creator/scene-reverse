package a;

import android.database.Observable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class xb1 extends Observable {
    public final boolean a() {
        return !((Observable) this).mObservers.isEmpty();
    }

    public final void b() {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            RecyclerView recyclerView = ((nc1) ((Observable) this).mObservers.get(size)).f408a;
            recyclerView.k(null);
            recyclerView.j0.f = true;
            recyclerView.Z(true);
            if (!recyclerView.g.g()) {
                recyclerView.requestLayout();
            }
        }
    }

    public final void c(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            nc1 nc1Var = (nc1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = nc1Var.f408a;
            recyclerView.k(null);
            yj yjVar = recyclerView.g;
            yjVar.getClass();
            if (i != i2) {
                ArrayList arrayList = yjVar.b;
                arrayList.add(yjVar.h(null, 8, i, i2));
                yjVar.f |= 8;
                if (arrayList.size() == 1) {
                    nc1Var.a();
                }
            }
        }
    }

    public final void d(int i, int i2, Object obj) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            nc1 nc1Var = (nc1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = nc1Var.f408a;
            recyclerView.k(null);
            yj yjVar = recyclerView.g;
            if (i2 < 1) {
                yjVar.getClass();
            } else {
                ArrayList arrayList = yjVar.b;
                arrayList.add(yjVar.h(obj, 4, i, i2));
                yjVar.f = 4 | yjVar.f;
                if (arrayList.size() == 1) {
                    nc1Var.a();
                }
            }
        }
    }

    public final void e(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            nc1 nc1Var = (nc1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = nc1Var.f408a;
            recyclerView.k(null);
            yj yjVar = recyclerView.g;
            if (i2 < 1) {
                yjVar.getClass();
            } else {
                ArrayList arrayList = yjVar.b;
                arrayList.add(yjVar.h(null, 1, i, i2));
                yjVar.f |= 1;
                if (arrayList.size() == 1) {
                    nc1Var.a();
                }
            }
        }
    }

    public final void f(int i, int i2) {
        for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
            nc1 nc1Var = (nc1) ((Observable) this).mObservers.get(size);
            RecyclerView recyclerView = nc1Var.f408a;
            recyclerView.k(null);
            yj yjVar = recyclerView.g;
            if (i2 < 1) {
                yjVar.getClass();
            } else {
                ArrayList arrayList = yjVar.b;
                arrayList.add(yjVar.h(null, 2, i, i2));
                yjVar.f |= 2;
                if (arrayList.size() == 1) {
                    nc1Var.a();
                }
            }
        }
    }
}
