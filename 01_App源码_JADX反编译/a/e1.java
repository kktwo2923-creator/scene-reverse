package a;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class e1 extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public int f123a;

    public e1(e1 e1Var) {
        super((ViewGroup.MarginLayoutParams) e1Var);
        this.f123a = 0;
        this.f123a = e1Var.f123a;
    }

    public e1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f123a = 0;
    }
}
