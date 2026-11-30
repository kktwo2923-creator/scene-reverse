package a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: classes.dex */
public final class cm1 extends o21 implements SubMenu {
    public final w21 A;
    public final o21 z;

    public cm1(Context context, o21 o21Var, w21 w21Var) {
        super(context);
        this.z = o21Var;
        this.A = w21Var;
    }

    @Override // a.o21
    public final boolean d(w21 w21Var) {
        return this.z.d(w21Var);
    }

    @Override // a.o21
    public final boolean e(o21 o21Var, MenuItem menuItem) {
        return super.e(o21Var, menuItem) || this.z.e(o21Var, menuItem);
    }

    @Override // a.o21
    public final boolean f(w21 w21Var) {
        return this.z.f(w21Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // a.o21
    public final String j() {
        w21 w21Var = this.A;
        int i = w21Var != null ? w21Var.f669a : 0;
        if (i == 0) {
            return null;
        }
        return wk1.d("android:menu:actionviewstates:", i);
    }

    @Override // a.o21
    public final o21 k() {
        return this.z.k();
    }

    @Override // a.o21
    public final boolean m() {
        return this.z.m();
    }

    @Override // a.o21
    public final boolean n() {
        return this.z.n();
    }

    @Override // a.o21
    public final boolean o() {
        return this.z.o();
    }

    @Override // a.o21, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        v(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        v(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        v(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        v(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        v(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // a.o21, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // a.o21
    public final void u(m21 m21Var) {
        throw null;
    }
}
