package a;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l2 implements n31 {
    public final Context c;
    public Context d;
    public o21 e;
    public final LayoutInflater f;
    public m31 g;
    public q31 j;
    public k2 k;
    public Drawable l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public g2 u;
    public g2 v;
    public i2 w;
    public h2 x;
    public final int h = R.layout.abc_action_menu_layout;
    public final int i = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray t = new SparseBooleanArray();
    public final ux0 y = new ux0(4, this);

    public l2(Context context) {
        this.c = context;
        this.f = LayoutInflater.from(context);
    }

    @Override // a.n31
    public final void a(o21 o21Var, boolean z) {
        f();
        g2 g2Var = this.v;
        if (g2Var != null && g2Var.b()) {
            g2Var.j.dismiss();
        }
        m31 m31Var = this.g;
        if (m31Var != null) {
            m31Var.a(o21Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [a.p31] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View b(w21 w21Var, View view, ViewGroup viewGroup) {
        View actionView = w21Var.getActionView();
        if (actionView == null || w21Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof p31 ? (p31) view : (p31) this.f.inflate(this.i, viewGroup, false);
            actionMenuItemView.a(w21Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.j);
            if (this.x == null) {
                this.x = new h2(this);
            }
            actionMenuItemView2.setPopupCallback(this.x);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(w21Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!((ActionMenuView) viewGroup).checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(ActionMenuView.m(layoutParams));
        }
        return actionView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.n31
    public final boolean c(cm1 cm1Var) {
        boolean z;
        if (!cm1Var.hasVisibleItems()) {
            return false;
        }
        cm1 cm1Var2 = cm1Var;
        while (true) {
            o21 o21Var = cm1Var2.z;
            if (o21Var == this.e) {
                break;
            }
            cm1Var2 = (cm1) o21Var;
        }
        ViewGroup viewGroup = (ViewGroup) this.j;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof p31) && ((p31) childAt).getItemData() == cm1Var2.A) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        cm1Var.A.getClass();
        int size = cm1Var.f.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = cm1Var.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        g2 g2Var = new g2(this, this.d, cm1Var, view);
        this.v = g2Var;
        g2Var.h = z;
        d31 d31Var = g2Var.j;
        if (d31Var != null) {
            d31Var.o(z);
        }
        g2 g2Var2 = this.v;
        if (!g2Var2.b()) {
            if (g2Var2.f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            g2Var2.d(0, 0, false, false);
        }
        m31 m31Var = this.g;
        if (m31Var != null) {
            m31Var.o(cm1Var);
        }
        return true;
    }

    @Override // a.n31
    public final boolean d() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        o21 o21Var = this.e;
        if (o21Var != null) {
            arrayList = o21Var.l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = this.r;
        int i4 = this.q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.j;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            w21 w21Var = (w21) arrayList.get(i5);
            int i8 = w21Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (this.s && w21Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (this.n && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.t;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            w21 w21Var2 = (w21) arrayList.get(i10);
            int i12 = w21Var2.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = w21Var2.b;
            if (z3) {
                View b = b(w21Var2, null, viewGroup);
                b.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = b.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                w21Var2.g(z);
            } else if ((i12 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i13);
                boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                if (z5) {
                    View b2 = b(w21Var2, null, viewGroup);
                    b2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = b2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z4) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        w21 w21Var3 = (w21) arrayList.get(i14);
                        if (w21Var3.b == i13) {
                            if (w21Var3.f()) {
                                i9++;
                            }
                            w21Var3.g(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                w21Var2.g(z5);
            } else {
                w21Var2.g(false);
                i10++;
                i2 = 2;
                z = true;
            }
            i10++;
            i2 = 2;
            z = true;
        }
        return z;
    }

    @Override // a.n31
    public final void e(m31 m31Var) {
        this.g = m31Var;
    }

    public final boolean f() {
        Object obj;
        i2 i2Var = this.w;
        if (i2Var != null && (obj = this.j) != null) {
            ((View) obj).removeCallbacks(i2Var);
            this.w = null;
            return true;
        }
        g2 g2Var = this.u;
        if (g2Var == null) {
            return false;
        }
        if (g2Var.b()) {
            g2Var.j.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.n31
    public final void g() {
        int size;
        int i;
        ViewGroup viewGroup = (ViewGroup) this.j;
        ArrayList arrayList = null;
        if (viewGroup != null) {
            o21 o21Var = this.e;
            if (o21Var != null) {
                o21Var.i();
                ArrayList l = this.e.l();
                int size2 = l.size();
                i = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    w21 w21Var = (w21) l.get(i2);
                    if (w21Var.f()) {
                        View childAt = viewGroup.getChildAt(i);
                        w21 itemData = childAt instanceof p31 ? ((p31) childAt).getItemData() : null;
                        View b = b(w21Var, childAt, viewGroup);
                        if (w21Var != itemData) {
                            b.setPressed(false);
                            b.jumpDrawablesToCurrentState();
                        }
                        if (b != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) b.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(b);
                            }
                            ((ViewGroup) this.j).addView(b, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.k) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.j).requestLayout();
        o21 o21Var2 = this.e;
        if (o21Var2 != null) {
            o21Var2.i();
            ArrayList arrayList2 = o21Var2.i;
            int size3 = arrayList2.size();
            for (int i3 = 0; i3 < size3; i3++) {
                x21 x21Var = ((w21) arrayList2.get(i3)).A;
            }
        }
        o21 o21Var3 = this.e;
        if (o21Var3 != null) {
            o21Var3.i();
            arrayList = o21Var3.j;
        }
        if (!this.n || arrayList == null || ((size = arrayList.size()) != 1 ? size <= 0 : !(!((w21) arrayList.get(0)).C))) {
            k2 k2Var = this.k;
            if (k2Var != null) {
                Object parent = k2Var.getParent();
                Object obj = this.j;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.k);
                }
            }
        } else {
            if (this.k == null) {
                this.k = new k2(this, this.c);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.k.getParent();
            if (viewGroup3 != this.j) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.j;
                k2 k2Var2 = this.k;
                actionMenuView.getClass();
                n2 l2 = ActionMenuView.l();
                l2.f398a = true;
                actionMenuView.addView(k2Var2, l2);
            }
        }
        ((ActionMenuView) this.j).setOverflowReserved(this.n);
    }

    @Override // a.n31
    public final void h(Context context, o21 o21Var) {
        this.d = context;
        LayoutInflater.from(context);
        this.e = o21Var;
        Resources resources = context.getResources();
        if (!this.o) {
            this.n = true;
        }
        int i = 2;
        this.p = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.r = i;
        int i4 = this.p;
        if (this.n) {
            if (this.k == null) {
                k2 k2Var = new k2(this, this.c);
                this.k = k2Var;
                if (this.m) {
                    k2Var.setImageDrawable(this.l);
                    this.l = null;
                    this.m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.k.getMeasuredWidth();
        } else {
            this.k = null;
        }
        this.q = i4;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // a.n31
    public final /* bridge */ /* synthetic */ boolean i(w21 w21Var) {
        return false;
    }

    @Override // a.n31
    public final /* bridge */ /* synthetic */ boolean j(w21 w21Var) {
        return false;
    }

    public final boolean k() {
        g2 g2Var = this.u;
        return g2Var != null && g2Var.b();
    }

    public final boolean l() {
        o21 o21Var;
        int i = 0;
        if (this.n && !k() && (o21Var = this.e) != null && this.j != null && this.w == null) {
            o21Var.i();
            if (!o21Var.j.isEmpty()) {
                i2 i2Var = new i2(this, i, new g2(this, this.d, this.e, this.k));
                this.w = i2Var;
                ((View) this.j).post(i2Var);
                return true;
            }
        }
        return false;
    }
}
