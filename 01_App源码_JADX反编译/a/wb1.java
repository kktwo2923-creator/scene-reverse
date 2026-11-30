package a;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* loaded from: classes.dex */
public abstract class wb1 {
    public final xb1 c = new xb1();
    public boolean d = false;
    public final int e = 1;

    public abstract int c();

    public long d(int i) {
        return -1L;
    }

    public int e(int i) {
        return 0;
    }

    public final void f() {
        this.c.b();
    }

    public final void g(int i) {
        this.c.d(i, 1, null);
    }

    public void h(RecyclerView recyclerView) {
    }

    public abstract void i(vc1 vc1Var, int i);

    public void j(vc1 vc1Var, int i, List list) {
        i(vc1Var, i);
    }

    public abstract vc1 k(RecyclerView recyclerView, int i);

    public void l(RecyclerView recyclerView) {
    }

    public void m(vc1 vc1Var) {
    }

    public void n(vc1 vc1Var) {
    }

    public final void o() {
        if (this.c.a()) {
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.d = true;
    }
}
