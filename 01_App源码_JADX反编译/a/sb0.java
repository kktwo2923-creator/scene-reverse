package a;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sb0 extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f543a;
    public wt1 b;
    public final nx c = new nx(7, this);
    public final /* synthetic */ DrawerLayout d;

    public sb0(DrawerLayout drawerLayout, int i) {
        this.d = drawerLayout;
        this.f543a = i;
    }

    @Override // a.vt1
    public final int d(View view, int i) {
        DrawerLayout drawerLayout = this.d;
        if (drawerLayout.a(view, 3)) {
            return Math.max(-view.getWidth(), Math.min(i, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i, width));
    }

    @Override // a.vt1
    public final int e(View view, int i) {
        return view.getTop();
    }

    @Override // a.vt1
    public final int f(View view) {
        this.d.getClass();
        if (DrawerLayout.l(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // a.vt1
    public final void h(int i, int i2) {
        int i3 = i & 1;
        DrawerLayout drawerLayout = this.d;
        View d = i3 == 1 ? drawerLayout.d(3) : drawerLayout.d(5);
        if (d == null || drawerLayout.g(d) != 0) {
            return;
        }
        this.b.b(d, i2);
    }

    @Override // a.vt1
    public final void i() {
        this.d.postDelayed(this.c, 160L);
    }

    @Override // a.vt1
    public final void j(View view, int i) {
        ((qb0) view.getLayoutParams()).c = false;
        int i2 = this.f543a == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.d;
        View d = drawerLayout.d(i2);
        if (d != null) {
            drawerLayout.b(d);
        }
    }

    @Override // a.vt1
    public final void k(int i) {
        int i2;
        int size;
        int size2;
        View rootView;
        int size3;
        View view = this.b.t;
        DrawerLayout drawerLayout = this.d;
        int i3 = drawerLayout.i.f689a;
        int i4 = drawerLayout.j.f689a;
        if (i3 == 1 || i4 == 1) {
            i2 = 1;
        } else {
            i2 = 2;
            if (i3 != 2 && i4 != 2) {
                i2 = 0;
            }
        }
        if (view != null && i == 0) {
            float f = ((qb0) view.getLayoutParams()).b;
            if (f == 0.0f) {
                qb0 qb0Var = (qb0) view.getLayoutParams();
                if ((qb0Var.d & 1) == 1) {
                    qb0Var.d = 0;
                    ArrayList arrayList = drawerLayout.u;
                    if (arrayList != null && (size3 = arrayList.size() - 1) >= 0) {
                        dl1.t(drawerLayout.u.get(size3));
                        throw null;
                    }
                    drawerLayout.q(view, false);
                    drawerLayout.p(view);
                    if (drawerLayout.hasWindowFocus() && (rootView = drawerLayout.getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f == 1.0f) {
                qb0 qb0Var2 = (qb0) view.getLayoutParams();
                if ((qb0Var2.d & 1) == 0) {
                    qb0Var2.d = 1;
                    ArrayList arrayList2 = drawerLayout.u;
                    if (arrayList2 != null && (size2 = arrayList2.size() - 1) >= 0) {
                        dl1.t(drawerLayout.u.get(size2));
                        throw null;
                    }
                    drawerLayout.q(view, true);
                    drawerLayout.p(view);
                    if (drawerLayout.hasWindowFocus()) {
                        drawerLayout.sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i2 != drawerLayout.m) {
            drawerLayout.m = i2;
            ArrayList arrayList3 = drawerLayout.u;
            if (arrayList3 == null || (size = arrayList3.size() - 1) < 0) {
                return;
            }
            dl1.t(drawerLayout.u.get(size));
            throw null;
        }
    }

    @Override // a.vt1
    public final void l(View view, int i, int i2) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.d;
        float width2 = (drawerLayout.a(view, 3) ? i + width : drawerLayout.getWidth() - i) / width;
        drawerLayout.o(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // a.vt1
    public final void m(View view, float f, float f2) {
        int i;
        DrawerLayout drawerLayout = this.d;
        drawerLayout.getClass();
        float f3 = ((qb0) view.getLayoutParams()).b;
        int width = view.getWidth();
        if (drawerLayout.a(view, 3)) {
            i = (f > 0.0f || (f == 0.0f && f3 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                width2 -= width;
            }
            i = width2;
        }
        this.b.q(i, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // a.vt1
    public final boolean n(View view, int i) {
        DrawerLayout drawerLayout = this.d;
        drawerLayout.getClass();
        return DrawerLayout.l(view) && drawerLayout.a(view, this.f543a) && drawerLayout.g(view) == 0;
    }
}
