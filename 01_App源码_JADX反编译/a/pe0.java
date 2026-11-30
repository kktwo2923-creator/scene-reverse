package a;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;

/* loaded from: classes.dex */
public final class pe0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ qe0 e;
    public final /* synthetic */ ExpandableBehavior f;

    public pe0(ExpandableBehavior expandableBehavior, View view, int i, qe0 qe0Var) {
        this.f = expandableBehavior;
        this.c = view;
        this.d = i;
        this.e = qe0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View view = this.c;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.f;
        if (expandableBehavior.f800a == this.d) {
            Object obj = this.e;
            expandableBehavior.s((View) obj, view, ((FloatingActionButton) obj).q.f660a, false);
        }
        return false;
    }
}
