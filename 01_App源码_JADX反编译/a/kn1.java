package a;

import android.view.View;

/* loaded from: classes.dex */
public final class kn1 implements View.OnLayoutChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f323a;
    public final /* synthetic */ ln1 b;

    public kn1(ln1 ln1Var, View view) {
        this.b = ln1Var;
        this.f323a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.f323a;
        if (view2.getVisibility() == 0) {
            this.b.d(view2);
        }
    }
}
