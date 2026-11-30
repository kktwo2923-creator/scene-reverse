package a;

import android.view.View;

/* loaded from: classes.dex */
public final class gu1 {

    /* renamed from: a, reason: collision with root package name */
    public final lr0 f196a;
    public View b;

    public gu1(qs1 qs1Var) {
        this.f196a = qs1Var;
    }

    public final View a(ex0 ex0Var) {
        xk1.A(ex0Var, "property");
        if (this.b == null) {
            this.b = (View) this.f196a.b();
        }
        View view = this.b;
        xk1.x(view);
        return view;
    }
}
