package a;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class v61 extends gc1 {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f636a;
    public final cl1 b = new cl1(this);
    public m61 c;
    public m61 d;

    public static int b(View view, n61 n61Var) {
        return ((n61Var.e(view) / 2) + n61Var.f(view)) - ((n61Var.j() / 2) + n61Var.i());
    }

    public static View c(androidx.recyclerview.widget.a aVar, n61 n61Var) {
        int G = aVar.G();
        View view = null;
        if (G == 0) {
            return null;
        }
        int j = (n61Var.j() / 2) + n61Var.i();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < G; i2++) {
            View F = aVar.F(i2);
            int abs = Math.abs(((n61Var.e(F) / 2) + n61Var.f(F)) - j);
            if (abs < i) {
                view = F;
                i = abs;
            }
        }
        return view;
    }

    public final int[] a(androidx.recyclerview.widget.a aVar, View view) {
        int[] iArr = new int[2];
        if (aVar.o()) {
            iArr[0] = b(view, d(aVar));
        } else {
            iArr[0] = 0;
        }
        if (aVar.p()) {
            iArr[1] = b(view, e(aVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final n61 d(androidx.recyclerview.widget.a aVar) {
        m61 m61Var = this.d;
        if (m61Var == null || m61Var.f404a != aVar) {
            this.d = n61.a(aVar);
        }
        return this.d;
    }

    public final n61 e(androidx.recyclerview.widget.a aVar) {
        m61 m61Var = this.c;
        if (m61Var == null || m61Var.f404a != aVar) {
            this.c = n61.c(aVar);
        }
        return this.c;
    }

    public final void f() {
        androidx.recyclerview.widget.a layoutManager;
        RecyclerView recyclerView = this.f636a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View c = layoutManager.p() ? c(layoutManager, e(layoutManager)) : layoutManager.o() ? c(layoutManager, d(layoutManager)) : null;
        if (c == null) {
            return;
        }
        int[] a2 = a(layoutManager, c);
        int i = a2[0];
        if (i == 0 && a2[1] == 0) {
            return;
        }
        this.f636a.k0(i, a2[1], false);
    }
}
