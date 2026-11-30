package a;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class b31 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f38a;
    public final /* synthetic */ c31 b;

    public b31(c31 c31Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.b = c31Var;
        this.f38a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f38a.onMenuItemClick(this.b.m(menuItem));
    }
}
