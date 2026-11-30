package a;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class rl1 extends q2 implements m21 {
    public Context e;
    public ActionBarContextView f;
    public p2 g;
    public WeakReference h;
    public boolean i;
    public o21 j;

    @Override // a.q2
    public final void a() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.g.b(this);
    }

    @Override // a.q2
    public final View b() {
        WeakReference weakReference = this.h;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // a.q2
    public final o21 c() {
        return this.j;
    }

    @Override // a.q2
    public final MenuInflater d() {
        return new mm1(this.f.getContext());
    }

    @Override // a.q2
    public final CharSequence e() {
        return this.f.getSubtitle();
    }

    @Override // a.q2
    public final CharSequence f() {
        return this.f.getTitle();
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        return this.g.e(this, menuItem);
    }

    @Override // a.q2
    public final void h() {
        this.g.a(this, this.j);
    }

    @Override // a.q2
    public final boolean i() {
        return this.f.u;
    }

    @Override // a.q2
    public final void j(View view) {
        this.f.setCustomView(view);
        this.h = view != null ? new WeakReference(view) : null;
    }

    @Override // a.q2
    public final void k(int i) {
        l(this.e.getString(i));
    }

    @Override // a.q2
    public final void l(CharSequence charSequence) {
        this.f.setSubtitle(charSequence);
    }

    @Override // a.q2
    public final void m(int i) {
        n(this.e.getString(i));
    }

    @Override // a.q2
    public final void n(CharSequence charSequence) {
        this.f.setTitle(charSequence);
    }

    @Override // a.q2
    public final void o(boolean z) {
        this.d = z;
        this.f.setTitleOptional(z);
    }

    @Override // a.m21
    public final void r(o21 o21Var) {
        h();
        l2 l2Var = this.f.f;
        if (l2Var != null) {
            l2Var.l();
        }
    }
}
