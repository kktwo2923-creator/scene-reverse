package a;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class n5 implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p5 f401a;
    public final /* synthetic */ View b;

    public n5(p5 p5Var, View view) {
        this.f401a = p5Var;
        this.b = view;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        p5.access$refreshScrollableInsets(this.f401a, this.b);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
    }
}
