package a;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class yp1 implements n31 {
    public o21 c;
    public w21 d;
    public final /* synthetic */ Toolbar e;

    public yp1(Toolbar toolbar) {
        this.e = toolbar;
    }

    @Override // a.n31
    public final void a(o21 o21Var, boolean z) {
    }

    @Override // a.n31
    public final boolean c(cm1 cm1Var) {
        return false;
    }

    @Override // a.n31
    public final boolean d() {
        return false;
    }

    @Override // a.n31
    public final void g() {
        if (this.d != null) {
            o21 o21Var = this.c;
            if (o21Var != null) {
                int size = o21Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.c.getItem(i) == this.d) {
                        return;
                    }
                }
            }
            i(this.d);
        }
    }

    @Override // a.n31
    public final void h(Context context, o21 o21Var) {
        w21 w21Var;
        o21 o21Var2 = this.c;
        if (o21Var2 != null && (w21Var = this.d) != null) {
            o21Var2.d(w21Var);
        }
        this.c = o21Var;
    }

    @Override // a.n31
    public final boolean i(w21 w21Var) {
        Toolbar toolbar = this.e;
        KeyEvent.Callback callback = toolbar.k;
        if (callback instanceof sw) {
            ((sw) callback).c();
        }
        toolbar.removeView(toolbar.k);
        toolbar.removeView(toolbar.j);
        toolbar.k = null;
        ArrayList arrayList = toolbar.G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.d = null;
        toolbar.requestLayout();
        w21Var.C = false;
        w21Var.n.p(false);
        toolbar.x();
        return true;
    }

    @Override // a.n31
    public final boolean j(w21 w21Var) {
        Toolbar toolbar = this.e;
        toolbar.c();
        ViewParent parent = toolbar.j.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.j);
            }
            toolbar.addView(toolbar.j);
        }
        View actionView = w21Var.getActionView();
        toolbar.k = actionView;
        this.d = w21Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.k);
            }
            zp1 h = Toolbar.h();
            h.f123a = (toolbar.p & 112) | 8388611;
            h.b = 2;
            toolbar.k.setLayoutParams(h);
            toolbar.addView(toolbar.k);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((zp1) childAt.getLayoutParams()).b != 2 && childAt != toolbar.c) {
                toolbar.removeViewAt(childCount);
                toolbar.G.add(childAt);
            }
        }
        toolbar.requestLayout();
        w21Var.C = true;
        w21Var.n.p(false);
        KeyEvent.Callback callback = toolbar.k;
        if (callback instanceof sw) {
            ((sw) callback).b();
        }
        toolbar.x();
        return true;
    }
}
