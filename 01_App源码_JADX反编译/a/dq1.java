package a;

import androidx.appcompat.widget.ActionMenuView;

/* loaded from: classes.dex */
public final class dq1 implements m31 {
    public boolean c;
    public Object d;

    @Override // a.m31
    public final void a(o21 o21Var, boolean z) {
        l2 l2Var;
        if (this.c) {
            return;
        }
        this.c = true;
        eq1 eq1Var = (eq1) this.d;
        ActionMenuView actionMenuView = eq1Var.f136a.f160a.c;
        if (actionMenuView != null && (l2Var = actionMenuView.v) != null) {
            l2Var.f();
            g2 g2Var = l2Var.v;
            if (g2Var != null && g2Var.b()) {
                g2Var.j.dismiss();
            }
        }
        eq1Var.b.onPanelClosed(108, o21Var);
        this.c = false;
    }

    @Override // a.m31
    public final boolean o(o21 o21Var) {
        ((eq1) this.d).b.onMenuOpened(108, o21Var);
        return true;
    }
}
