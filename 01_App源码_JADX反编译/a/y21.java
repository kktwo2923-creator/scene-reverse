package a;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public final class y21 extends x21 implements ActionProvider.VisibilityListener {
    public ux0 c;

    @Override // a.x21
    public final boolean a() {
        return this.f698a.isVisible();
    }

    @Override // a.x21
    public final View b(MenuItem menuItem) {
        return this.f698a.onCreateActionView(menuItem);
    }

    @Override // a.x21
    public final boolean c() {
        return this.f698a.overridesItemVisibility();
    }

    @Override // a.x21
    public final void d(ux0 ux0Var) {
        this.c = ux0Var;
        this.f698a.setVisibilityListener(this);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ux0 ux0Var = this.c;
        if (ux0Var != null) {
            o21 o21Var = ((w21) ux0Var.d).n;
            o21Var.h = true;
            o21Var.p(true);
        }
    }
}
