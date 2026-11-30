package a;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class lw1 extends q2 implements m21 {
    public final Context e;
    public final o21 f;
    public p2 g;
    public WeakReference h;
    public final /* synthetic */ mw1 i;

    public lw1(mw1 mw1Var, Context context, en enVar) {
        this.i = mw1Var;
        this.e = context;
        this.g = enVar;
        o21 o21Var = new o21(context);
        o21Var.l = 1;
        this.f = o21Var;
        o21Var.e = this;
    }

    @Override // a.q2
    public final void a() {
        mw1 mw1Var = this.i;
        if (mw1Var.i != this) {
            return;
        }
        if (mw1Var.p) {
            mw1Var.j = this;
            mw1Var.k = this.g;
        } else {
            this.g.b(this);
        }
        this.g = null;
        mw1Var.r(false);
        ActionBarContextView actionBarContextView = mw1Var.f;
        if (actionBarContextView.m == null) {
            actionBarContextView.e();
        }
        mw1Var.c.setHideOnContentScrollEnabled(mw1Var.u);
        mw1Var.i = null;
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
        return this.f;
    }

    @Override // a.q2
    public final MenuInflater d() {
        return new mm1(this.e);
    }

    @Override // a.q2
    public final CharSequence e() {
        return this.i.f.getSubtitle();
    }

    @Override // a.q2
    public final CharSequence f() {
        return this.i.f.getTitle();
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        p2 p2Var = this.g;
        if (p2Var != null) {
            return p2Var.e(this, menuItem);
        }
        return false;
    }

    @Override // a.q2
    public final void h() {
        if (this.i.i != this) {
            return;
        }
        o21 o21Var = this.f;
        o21Var.x();
        try {
            this.g.a(this, o21Var);
        } finally {
            o21Var.w();
        }
    }

    @Override // a.q2
    public final boolean i() {
        return this.i.f.u;
    }

    @Override // a.q2
    public final void j(View view) {
        this.i.f.setCustomView(view);
        this.h = new WeakReference(view);
    }

    @Override // a.q2
    public final void k(int i) {
        l(this.i.f391a.getResources().getString(i));
    }

    @Override // a.q2
    public final void l(CharSequence charSequence) {
        this.i.f.setSubtitle(charSequence);
    }

    @Override // a.q2
    public final void m(int i) {
        n(this.i.f391a.getResources().getString(i));
    }

    @Override // a.q2
    public final void n(CharSequence charSequence) {
        this.i.f.setTitle(charSequence);
    }

    @Override // a.q2
    public final void o(boolean z) {
        this.d = z;
        this.i.f.setTitleOptional(z);
    }

    @Override // a.m21
    public final void r(o21 o21Var) {
        if (this.g == null) {
            return;
        }
        h();
        l2 l2Var = this.i.f.f;
        if (l2Var != null) {
            l2Var.l();
        }
    }
}
