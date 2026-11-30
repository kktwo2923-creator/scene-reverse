package a;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class mw1 extends f1 implements l1 {
    public static final AccelerateInterpolator y = new AccelerateInterpolator();
    public static final DecelerateInterpolator z = new DecelerateInterpolator();

    /* renamed from: a, reason: collision with root package name */
    public Context f391a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public s30 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public lw1 i;
    public lw1 j;
    public p2 k;
    public boolean l;
    public final ArrayList m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public cv1 s;
    public boolean t;
    public boolean u;
    public final kw1 v;
    public final kw1 w;
    public final ux0 x;

    public mw1(Activity activity, boolean z2) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new kw1(this, 0);
        this.w = new kw1(this, 1);
        this.x = new ux0(1, this);
        View decorView = activity.getWindow().getDecorView();
        s(decorView);
        if (z2) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public mw1(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.n = 0;
        this.o = true;
        this.r = true;
        this.v = new kw1(this, 0);
        this.w = new kw1(this, 1);
        this.x = new ux0(1, this);
        s(dialog.getWindow().getDecorView());
    }

    @Override // a.f1
    public final boolean b() {
        yp1 yp1Var;
        s30 s30Var = this.e;
        if (s30Var == null || (yp1Var = ((fq1) s30Var).f160a.O) == null || yp1Var.d == null) {
            return false;
        }
        yp1 yp1Var2 = ((fq1) s30Var).f160a.O;
        w21 w21Var = yp1Var2 == null ? null : yp1Var2.d;
        if (w21Var == null) {
            return true;
        }
        w21Var.collapseActionView();
        return true;
    }

    @Override // a.f1
    public final void c(boolean z2) {
        if (z2 == this.l) {
            return;
        }
        this.l = z2;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        dl1.t(arrayList.get(0));
        throw null;
    }

    @Override // a.f1
    public final int d() {
        return ((fq1) this.e).b;
    }

    @Override // a.f1
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.f391a.getTheme().resolveAttribute(com.omarea.vtools.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.b = new ContextThemeWrapper(this.f391a, i);
            } else {
                this.b = this.f391a;
            }
        }
        return this.b;
    }

    @Override // a.f1
    public final void g() {
        t(this.f391a.getResources().getBoolean(com.omarea.vtools.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // a.f1
    public final boolean i(int i, KeyEvent keyEvent) {
        o21 o21Var;
        lw1 lw1Var = this.i;
        if (lw1Var == null || (o21Var = lw1Var.f) == null) {
            return false;
        }
        o21Var.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return o21Var.performShortcut(i, keyEvent, 0);
    }

    @Override // a.f1
    public final void l(boolean z2) {
        if (this.h) {
            return;
        }
        m(z2);
    }

    @Override // a.f1
    public final void m(boolean z2) {
        int i = z2 ? 4 : 0;
        fq1 fq1Var = (fq1) this.e;
        int i2 = fq1Var.b;
        this.h = true;
        fq1Var.a((i & 4) | (i2 & (-5)));
    }

    @Override // a.f1
    public final void n() {
        this.e.getClass();
    }

    @Override // a.f1
    public final void o(boolean z2) {
        cv1 cv1Var;
        this.t = z2;
        if (z2 || (cv1Var = this.s) == null) {
            return;
        }
        cv1Var.a();
    }

    @Override // a.f1
    public final void p(CharSequence charSequence) {
        fq1 fq1Var = (fq1) this.e;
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

    @Override // a.f1
    public final q2 q(en enVar) {
        lw1 lw1Var = this.i;
        if (lw1Var != null) {
            lw1Var.a();
        }
        this.c.setHideOnContentScrollEnabled(false);
        this.f.e();
        lw1 lw1Var2 = new lw1(this, this.f.getContext(), enVar);
        o21 o21Var = lw1Var2.f;
        o21Var.x();
        try {
            if (!lw1Var2.g.f(lw1Var2, o21Var)) {
                return null;
            }
            this.i = lw1Var2;
            lw1Var2.h();
            this.f.c(lw1Var2);
            r(true);
            return lw1Var2;
        } finally {
            o21Var.w();
        }
    }

    public final void r(boolean z2) {
        av1 l;
        av1 av1Var;
        if (z2) {
            if (!this.q) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                u(false);
            }
        } else if (this.q) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            u(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = qt1.f501a;
        if (!bt1.c(actionBarContainer)) {
            if (z2) {
                ((fq1) this.e).f160a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((fq1) this.e).f160a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z2) {
            fq1 fq1Var = (fq1) this.e;
            l = qt1.a(fq1Var.f160a);
            l.a(0.0f);
            l.c(100L);
            l.d(new bv1(fq1Var, 4));
            av1Var = this.f.l(0, 200L);
        } else {
            fq1 fq1Var2 = (fq1) this.e;
            av1 a2 = qt1.a(fq1Var2.f160a);
            a2.a(1.0f);
            a2.c(200L);
            a2.d(new bv1(fq1Var2, 0));
            l = this.f.l(8, 100L);
            av1Var = a2;
        }
        cv1 cv1Var = new cv1();
        ArrayList arrayList = cv1Var.f89a;
        arrayList.add(l);
        View view = (View) l.f32a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) av1Var.f32a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(av1Var);
        cv1Var.b();
    }

    public final void s(View view) {
        s30 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.omarea.vtools.R.id.decor_content_parent);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(com.omarea.vtools.R.id.action_bar);
        if (findViewById instanceof s30) {
            wrapper = (s30) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.omarea.vtools.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.omarea.vtools.R.id.action_bar_container);
        this.d = actionBarContainer;
        s30 s30Var = this.e;
        if (s30Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(mw1.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((fq1) s30Var).f160a.getContext();
        this.f391a = context;
        if ((((fq1) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        n();
        t(context.getResources().getBoolean(com.omarea.vtools.R.bool.abc_action_bar_embed_tabs));
        TypedArray obtainStyledAttributes = this.f391a.obtainStyledAttributes(null, mb1.f372a, com.omarea.vtools.R.attr.actionBarStyle, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.j) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = qt1.f501a;
            et1.s(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void t(boolean z2) {
        if (z2) {
            this.d.setTabContainer(null);
            ((fq1) this.e).getClass();
        } else {
            ((fq1) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((fq1) this.e).f160a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
    }

    public final void u(boolean z2) {
        int i = 0;
        boolean z3 = this.q || !this.p;
        ux0 ux0Var = this.x;
        View view = this.g;
        if (!z3) {
            if (this.r) {
                this.r = false;
                cv1 cv1Var = this.s;
                if (cv1Var != null) {
                    cv1Var.a();
                }
                int i2 = this.n;
                kw1 kw1Var = this.v;
                if (i2 != 0 || (!this.t && !z2)) {
                    kw1Var.a();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                cv1 cv1Var2 = new cv1();
                float f = -this.d.getHeight();
                if (z2) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                av1 a2 = qt1.a(this.d);
                a2.e(f);
                View view2 = (View) a2.f32a.get();
                if (view2 != null) {
                    zu1.a(view2.animate(), ux0Var != null ? new xu1(ux0Var, i, view2) : null);
                }
                boolean z4 = cv1Var2.e;
                ArrayList arrayList = cv1Var2.f89a;
                if (!z4) {
                    arrayList.add(a2);
                }
                if (this.o && view != null) {
                    av1 a3 = qt1.a(view);
                    a3.e(f);
                    if (!cv1Var2.e) {
                        arrayList.add(a3);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = y;
                boolean z5 = cv1Var2.e;
                if (!z5) {
                    cv1Var2.c = accelerateInterpolator;
                }
                if (!z5) {
                    cv1Var2.b = 250L;
                }
                if (!z5) {
                    cv1Var2.d = kw1Var;
                }
                this.s = cv1Var2;
                cv1Var2.b();
                return;
            }
            return;
        }
        if (this.r) {
            return;
        }
        this.r = true;
        cv1 cv1Var3 = this.s;
        if (cv1Var3 != null) {
            cv1Var3.a();
        }
        this.d.setVisibility(0);
        int i3 = this.n;
        kw1 kw1Var2 = this.w;
        if (i3 == 0 && (this.t || z2)) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z2) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r12[1];
            }
            this.d.setTranslationY(f2);
            cv1 cv1Var4 = new cv1();
            av1 a4 = qt1.a(this.d);
            a4.e(0.0f);
            View view3 = (View) a4.f32a.get();
            if (view3 != null) {
                zu1.a(view3.animate(), ux0Var != null ? new xu1(ux0Var, i, view3) : null);
            }
            boolean z6 = cv1Var4.e;
            ArrayList arrayList2 = cv1Var4.f89a;
            if (!z6) {
                arrayList2.add(a4);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                av1 a5 = qt1.a(view);
                a5.e(0.0f);
                if (!cv1Var4.e) {
                    arrayList2.add(a5);
                }
            }
            DecelerateInterpolator decelerateInterpolator = z;
            boolean z7 = cv1Var4.e;
            if (!z7) {
                cv1Var4.c = decelerateInterpolator;
            }
            if (!z7) {
                cv1Var4.b = 250L;
            }
            if (!z7) {
                cv1Var4.d = kw1Var2;
            }
            this.s = cv1Var4;
            cv1Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            kw1Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            ct1.c(actionBarOverlayLayout);
        }
    }
}
