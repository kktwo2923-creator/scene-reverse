package a;

import androidx.appcompat.view.menu.ActionMenuItemView;

/* loaded from: classes.dex */
public final class e2 extends km0 {
    public final /* synthetic */ ActionMenuItemView l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.l = actionMenuItemView;
    }

    @Override // a.km0
    public final ok1 b() {
        g2 g2Var;
        f2 f2Var = this.l.o;
        if (f2Var == null || (g2Var = ((h2) f2Var).f204a.v) == null) {
            return null;
        }
        return g2Var.a();
    }

    @Override // a.km0
    public final boolean c() {
        ok1 b;
        ActionMenuItemView actionMenuItemView = this.l;
        n21 n21Var = actionMenuItemView.m;
        return n21Var != null && n21Var.e(actionMenuItemView.j) && (b = b()) != null && b.b();
    }
}
