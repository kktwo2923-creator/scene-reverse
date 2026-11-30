package a;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class eq1 extends f1 {

    /* renamed from: a, reason: collision with root package name */
    public final fq1 f136a;
    public final Window.Callback b;
    public final cq1 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final nx h = new nx(1, this);

    public eq1(Toolbar toolbar, CharSequence charSequence, hn hnVar) {
        cq1 cq1Var = new cq1(this);
        toolbar.getClass();
        fq1 fq1Var = new fq1(toolbar, false);
        this.f136a = fq1Var;
        hnVar.getClass();
        this.b = hnVar;
        fq1Var.k = hnVar;
        toolbar.setOnMenuItemClickListener(cq1Var);
        if (!fq1Var.g) {
            fq1Var.h = charSequence;
            if ((fq1Var.b & 8) != 0) {
                Toolbar toolbar2 = fq1Var.f160a;
                toolbar2.setTitle(charSequence);
                if (fq1Var.g) {
                    qt1.p(toolbar2.getRootView(), charSequence);
                }
            }
        }
        this.c = new cq1(this);
    }

    @Override // a.f1
    public final boolean a() {
        l2 l2Var;
        ActionMenuView actionMenuView = this.f136a.f160a.c;
        return (actionMenuView == null || (l2Var = actionMenuView.v) == null || !l2Var.f()) ? false : true;
    }

    @Override // a.f1
    public final boolean b() {
        w21 w21Var;
        yp1 yp1Var = this.f136a.f160a.O;
        if (yp1Var == null || (w21Var = yp1Var.d) == null) {
            return false;
        }
        if (yp1Var == null) {
            w21Var = null;
        }
        if (w21Var == null) {
            return true;
        }
        w21Var.collapseActionView();
        return true;
    }

    @Override // a.f1
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList = this.g;
        if (arrayList.size() <= 0) {
            return;
        }
        dl1.t(arrayList.get(0));
        throw null;
    }

    @Override // a.f1
    public final int d() {
        return this.f136a.b;
    }

    @Override // a.f1
    public final Context e() {
        return this.f136a.f160a.getContext();
    }

    @Override // a.f1
    public final boolean f() {
        fq1 fq1Var = this.f136a;
        Toolbar toolbar = fq1Var.f160a;
        nx nxVar = this.h;
        toolbar.removeCallbacks(nxVar);
        Toolbar toolbar2 = fq1Var.f160a;
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.m(toolbar2, nxVar);
        return true;
    }

    @Override // a.f1
    public final void g() {
    }

    @Override // a.f1
    public final void h() {
        this.f136a.f160a.removeCallbacks(this.h);
    }

    @Override // a.f1
    public final boolean i(int i, KeyEvent keyEvent) {
        Menu r = r();
        if (r == null) {
            return false;
        }
        r.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return r.performShortcut(i, keyEvent, 0);
    }

    @Override // a.f1
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // a.f1
    public final boolean k() {
        return this.f136a.f160a.w();
    }

    @Override // a.f1
    public final void l(boolean z) {
    }

    @Override // a.f1
    public final void m(boolean z) {
        fq1 fq1Var = this.f136a;
        fq1Var.a((fq1Var.b & (-5)) | 4);
    }

    @Override // a.f1
    public final void n() {
    }

    @Override // a.f1
    public final void o(boolean z) {
    }

    @Override // a.f1
    public final void p(CharSequence charSequence) {
        fq1 fq1Var = this.f136a;
        if (fq1Var.g) {
            return;
        }
        fq1Var.h = charSequence;
        if ((fq1Var.b & 8) != 0) {
            Toolbar toolbar = fq1Var.f160a;
            toolbar.setTitle(charSequence);
            if (fq1Var.g) {
                qt1.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu r() {
        boolean z = this.e;
        fq1 fq1Var = this.f136a;
        if (!z) {
            dq1 dq1Var = new dq1();
            dq1Var.d = this;
            cq1 cq1Var = new cq1(this);
            Toolbar toolbar = fq1Var.f160a;
            toolbar.P = dq1Var;
            toolbar.Q = cq1Var;
            ActionMenuView actionMenuView = toolbar.c;
            if (actionMenuView != null) {
                actionMenuView.w = dq1Var;
                actionMenuView.x = cq1Var;
            }
            this.e = true;
        }
        return fq1Var.f160a.getMenu();
    }
}
