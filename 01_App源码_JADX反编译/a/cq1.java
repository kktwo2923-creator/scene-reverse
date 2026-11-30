package a;

import android.view.MenuItem;
import android.view.Window;

/* loaded from: classes.dex */
public final class cq1 implements aq1, m21 {
    public final /* synthetic */ eq1 c;

    public /* synthetic */ cq1(eq1 eq1Var) {
        this.c = eq1Var;
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        return false;
    }

    @Override // a.m21
    public final void r(o21 o21Var) {
        eq1 eq1Var = this.c;
        boolean q = eq1Var.f136a.f160a.q();
        Window.Callback callback = eq1Var.b;
        if (q) {
            callback.onPanelClosed(108, o21Var);
        } else if (callback.onPreparePanel(0, null, o21Var)) {
            callback.onMenuOpened(108, o21Var);
        }
    }
}
