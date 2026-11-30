package a;

import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class bc1 {

    /* renamed from: a, reason: collision with root package name */
    public vb1 f45a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(vc1 vc1Var) {
        int i = vc1Var.j;
        if (!vc1Var.j() && (i & 4) == 0) {
            vc1Var.c();
        }
    }

    public abstract boolean a(vc1 vc1Var, vc1 vc1Var2, ac1 ac1Var, ac1 ac1Var2);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(vc1 vc1Var) {
        vb1 vb1Var = this.f45a;
        if (vb1Var != null) {
            boolean z = true;
            vc1Var.r(true);
            if (vc1Var.h != null && vc1Var.i == null) {
                vc1Var.h = null;
            }
            vc1Var.i = null;
            if ((vc1Var.j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = vb1Var.f641a;
            recyclerView.m0();
            xv xvVar = recyclerView.h;
            wv wvVar = xvVar.b;
            vb1 vb1Var2 = xvVar.f727a;
            int i = xvVar.d;
            View view = vc1Var.f642a;
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
                }
                try {
                    xvVar.d = 2;
                    int indexOfChild = vb1Var2.f641a.indexOfChild(view);
                    if (indexOfChild == -1) {
                        xvVar.l(view);
                    } else if (wvVar.d(indexOfChild)) {
                        wvVar.f(indexOfChild);
                        xvVar.l(view);
                        vb1Var2.h(indexOfChild);
                    }
                    if (z) {
                        vc1 N = RecyclerView.N(view);
                        lc1 lc1Var = recyclerView.e;
                        lc1Var.l(N);
                        lc1Var.i(N);
                        if (RecyclerView.E0) {
                            Log.d("RecyclerView", "after removing animated view: " + view + ", " + recyclerView);
                        }
                    }
                    recyclerView.n0(!z);
                    if (z && vc1Var.n()) {
                        recyclerView.removeDetachedView(view, false);
                        return;
                    }
                } finally {
                    xvVar.d = 0;
                }
            }
            if (xvVar.e != view) {
                throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
            }
            z = false;
            if (z) {
            }
            recyclerView.n0(!z);
            if (z) {
            }
        }
    }

    public abstract void d(vc1 vc1Var);

    public abstract void e();

    public abstract boolean f();
}
