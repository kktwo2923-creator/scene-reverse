package a;

import android.view.View;

/* loaded from: classes.dex */
public final class wr implements z51 {
    public final /* synthetic */ as c;

    public /* synthetic */ wr(as asVar) {
        this.c = asVar;
    }

    public final void a(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        this.c.a(0);
    }

    @Override // a.z51
    public final lx1 u(View view, lx1 lx1Var) {
        int a2 = lx1Var.a();
        as asVar = this.c;
        asVar.m = a2;
        asVar.n = lx1Var.b();
        asVar.o = lx1Var.c();
        asVar.e();
        return lx1Var;
    }
}
