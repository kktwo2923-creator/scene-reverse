package a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class tl1 extends d31 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context d;
    public final o21 e;
    public final l21 f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final l31 k;
    public PopupWindow.OnDismissListener n;
    public View o;
    public View p;
    public m31 q;
    public ViewTreeObserver r;
    public boolean s;
    public boolean t;
    public int u;
    public boolean w;
    public final lu l = new lu(1, this);
    public final mu m = new mu(1, this);
    public int v = 0;

    public tl1(int i, int i2, Context context, View view, o21 o21Var, boolean z) {
        this.d = context;
        this.e = o21Var;
        this.g = z;
        this.f = new l21(o21Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.i = i;
        this.j = i2;
        Resources resources = context.getResources();
        this.h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.o = view;
        this.k = new l31(context, null, i, i2);
        o21Var.b(this, context);
    }

    @Override // a.n31
    public final void a(o21 o21Var, boolean z) {
        if (o21Var != this.e) {
            return;
        }
        dismiss();
        m31 m31Var = this.q;
        if (m31Var != null) {
            m31Var.a(o21Var, z);
        }
    }

    @Override // a.ok1
    public final boolean b() {
        return !this.s && this.k.B.isShowing();
    }

    @Override // a.n31
    public final boolean c(cm1 cm1Var) {
        if (cm1Var.hasVisibleItems()) {
            g31 g31Var = new g31(this.i, this.j, this.d, this.p, cm1Var, this.g);
            m31 m31Var = this.q;
            g31Var.i = m31Var;
            d31 d31Var = g31Var.j;
            if (d31Var != null) {
                d31Var.e(m31Var);
            }
            boolean u = d31.u(cm1Var);
            g31Var.h = u;
            d31 d31Var2 = g31Var.j;
            if (d31Var2 != null) {
                d31Var2.o(u);
            }
            g31Var.k = this.n;
            this.n = null;
            this.e.c(false);
            l31 l31Var = this.k;
            int i = l31Var.h;
            int g = l31Var.g();
            int i2 = this.v;
            View view = this.o;
            WeakHashMap weakHashMap = qt1.f501a;
            if ((Gravity.getAbsoluteGravity(i2, zs1.d(view)) & 7) == 5) {
                i += this.o.getWidth();
            }
            if (!g31Var.b()) {
                if (g31Var.f != null) {
                    g31Var.d(i, g, true, true);
                }
            }
            m31 m31Var2 = this.q;
            if (m31Var2 != null) {
                m31Var2.o(cm1Var);
            }
            return true;
        }
        return false;
    }

    @Override // a.n31
    public final boolean d() {
        return false;
    }

    @Override // a.ok1
    public final void dismiss() {
        if (b()) {
            this.k.dismiss();
        }
    }

    @Override // a.n31
    public final void e(m31 m31Var) {
        this.q = m31Var;
    }

    @Override // a.ok1
    public final void f() {
        View view;
        if (b()) {
            return;
        }
        if (this.s || (view = this.o) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.p = view;
        l31 l31Var = this.k;
        l31Var.B.setOnDismissListener(this);
        l31Var.r = this;
        l31Var.A = true;
        l31Var.B.setFocusable(true);
        View view2 = this.p;
        boolean z = this.r == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.r = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.l);
        }
        view2.addOnAttachStateChangeListener(this.m);
        l31Var.q = view2;
        l31Var.n = this.v;
        boolean z2 = this.t;
        Context context = this.d;
        l21 l21Var = this.f;
        if (!z2) {
            this.u = d31.m(l21Var, context, this.h);
            this.t = true;
        }
        l31Var.r(this.u);
        l31Var.B.setInputMethodMode(2);
        Rect rect = this.c;
        l31Var.z = rect != null ? new Rect(rect) : null;
        l31Var.f();
        yb0 yb0Var = l31Var.e;
        yb0Var.setOnKeyListener(this);
        if (this.w) {
            o21 o21Var = this.e;
            if (o21Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) yb0Var, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(o21Var.m);
                }
                frameLayout.setEnabled(false);
                yb0Var.addHeaderView(frameLayout, null, false);
            }
        }
        l31Var.o(l21Var);
        l31Var.f();
    }

    @Override // a.n31
    public final void g() {
        this.t = false;
        l21 l21Var = this.f;
        if (l21Var != null) {
            l21Var.notifyDataSetChanged();
        }
    }

    @Override // a.ok1
    public final yb0 k() {
        return this.k.e;
    }

    @Override // a.d31
    public final void l(o21 o21Var) {
    }

    @Override // a.d31
    public final void n(View view) {
        this.o = view;
    }

    @Override // a.d31
    public final void o(boolean z) {
        this.f.e = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.s = true;
        this.e.c(true);
        ViewTreeObserver viewTreeObserver = this.r;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.r = this.p.getViewTreeObserver();
            }
            this.r.removeGlobalOnLayoutListener(this.l);
            this.r = null;
        }
        this.p.removeOnAttachStateChangeListener(this.m);
        PopupWindow.OnDismissListener onDismissListener = this.n;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // a.d31
    public final void p(int i) {
        this.v = i;
    }

    @Override // a.d31
    public final void q(int i) {
        this.k.h = i;
    }

    @Override // a.d31
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.n = onDismissListener;
    }

    @Override // a.d31
    public final void s(boolean z) {
        this.w = z;
    }

    @Override // a.d31
    public final void t(int i) {
        this.k.n(i);
    }
}
