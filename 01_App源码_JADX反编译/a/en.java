package a;

import android.view.MenuItem;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class en implements p2 {
    public final p2 c;
    public final /* synthetic */ nn d;

    public en(nn nnVar, p2 p2Var) {
        this.d = nnVar;
        this.c = p2Var;
    }

    @Override // a.p2
    public final boolean a(q2 q2Var, o21 o21Var) {
        ViewGroup viewGroup = this.d.C;
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(viewGroup);
        return this.c.a(q2Var, o21Var);
    }

    @Override // a.p2
    public final void b(q2 q2Var) {
        this.c.b(q2Var);
        nn nnVar = this.d;
        if (nnVar.y != null) {
            nnVar.n.getDecorView().removeCallbacks(nnVar.z);
        }
        if (nnVar.x != null) {
            av1 av1Var = nnVar.A;
            if (av1Var != null) {
                av1Var.b();
            }
            av1 a2 = qt1.a(nnVar.x);
            a2.a(0.0f);
            nnVar.A = a2;
            a2.d(new dn(2, this));
        }
        tm tmVar = nnVar.p;
        if (tmVar != null) {
            tmVar.onSupportActionModeFinished(nnVar.w);
        }
        nnVar.w = null;
        ViewGroup viewGroup = nnVar.C;
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(viewGroup);
        nnVar.L();
    }

    @Override // a.p2
    public final boolean e(q2 q2Var, MenuItem menuItem) {
        return this.c.e(q2Var, menuItem);
    }

    @Override // a.p2
    public final boolean f(q2 q2Var, o21 o21Var) {
        return this.c.f(q2Var, o21Var);
    }
}
