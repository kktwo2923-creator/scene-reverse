package a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* loaded from: classes.dex */
public final class mz0 implements n31, AdapterView.OnItemClickListener {
    public Context c;
    public LayoutInflater d;
    public o21 e;
    public ExpandedMenuView f;
    public m31 g;
    public lz0 h;

    public mz0(Context context) {
        this.c = context;
        this.d = LayoutInflater.from(context);
    }

    @Override // a.n31
    public final void a(o21 o21Var, boolean z) {
        m31 m31Var = this.g;
        if (m31Var != null) {
            m31Var.a(o21Var, z);
        }
    }

    @Override // a.n31
    public final boolean c(cm1 cm1Var) {
        if (!cm1Var.hasVisibleItems()) {
            return false;
        }
        p21 p21Var = new p21();
        p21Var.c = cm1Var;
        Context context = cm1Var.f430a;
        wl wlVar = new wl(context);
        mz0 mz0Var = new mz0(((sl) wlVar.e).f549a);
        p21Var.e = mz0Var;
        mz0Var.g = p21Var;
        cm1Var.b(mz0Var, context);
        mz0 mz0Var2 = p21Var.e;
        if (mz0Var2.h == null) {
            mz0Var2.h = new lz0(mz0Var2);
        }
        lz0 lz0Var = mz0Var2.h;
        Object obj = wlVar.e;
        sl slVar = (sl) obj;
        slVar.g = lz0Var;
        slVar.h = p21Var;
        View view = cm1Var.o;
        if (view != null) {
            slVar.e = view;
        } else {
            slVar.c = cm1Var.n;
            ((sl) obj).d = cm1Var.m;
        }
        ((sl) obj).f = p21Var;
        xl a2 = wlVar.a();
        p21Var.d = a2;
        a2.setOnDismissListener(p21Var);
        WindowManager.LayoutParams attributes = p21Var.d.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        p21Var.d.show();
        m31 m31Var = this.g;
        if (m31Var == null) {
            return true;
        }
        m31Var.o(cm1Var);
        return true;
    }

    @Override // a.n31
    public final boolean d() {
        return false;
    }

    @Override // a.n31
    public final void e(m31 m31Var) {
        this.g = m31Var;
    }

    @Override // a.n31
    public final void g() {
        lz0 lz0Var = this.h;
        if (lz0Var != null) {
            lz0Var.notifyDataSetChanged();
        }
    }

    @Override // a.n31
    public final void h(Context context, o21 o21Var) {
        if (this.c != null) {
            this.c = context;
            if (this.d == null) {
                this.d = LayoutInflater.from(context);
            }
        }
        this.e = o21Var;
        lz0 lz0Var = this.h;
        if (lz0Var != null) {
            lz0Var.notifyDataSetChanged();
        }
    }

    @Override // a.n31
    public final boolean i(w21 w21Var) {
        return false;
    }

    @Override // a.n31
    public final boolean j(w21 w21Var) {
        return false;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.e.q(this.h.getItem(i), this, 0);
    }
}
