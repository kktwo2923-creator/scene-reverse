package a;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class a31 implements MenuItem.OnActionExpandListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f12a;
    public final /* synthetic */ c31 b;

    public a31(c31 c31Var, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.b = c31Var;
        this.f12a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f12a.onMenuItemActionCollapse(this.b.m(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f12a.onMenuItemActionExpand(this.b.m(menuItem));
    }
}
