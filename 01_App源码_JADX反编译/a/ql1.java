package a;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ql1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f494a = new ArrayList();
    public int b = Integer.MIN_VALUE;
    public int c = Integer.MIN_VALUE;
    public int d = 0;
    public final int e;
    public final /* synthetic */ StaggeredGridLayoutManager f;

    public ql1(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.f = staggeredGridLayoutManager;
        this.e = i;
    }

    public final void a() {
        View view = (View) this.f494a.get(r0.size() - 1);
        nl1 nl1Var = (nl1) view.getLayoutParams();
        this.c = this.f.t.d(view);
        nl1Var.getClass();
    }

    public final void b() {
        this.f494a.clear();
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = 0;
    }

    public final int c() {
        return this.f.y ? e(r1.size() - 1, -1) : e(0, this.f494a.size());
    }

    public final int d() {
        return this.f.y ? e(0, this.f494a.size()) : e(r1.size() - 1, -1);
    }

    public final int e(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        int i3 = staggeredGridLayoutManager.t.i();
        int h = staggeredGridLayoutManager.t.h();
        int i4 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.f494a.get(i);
            int f = staggeredGridLayoutManager.t.f(view);
            int d = staggeredGridLayoutManager.t.d(view);
            boolean z = f <= h;
            boolean z2 = d >= i3;
            if (z && z2 && (f < i3 || d > h)) {
                return androidx.recyclerview.widget.a.Q(view);
            }
            i += i4;
        }
        return -1;
    }

    public final int f(int i) {
        int i2 = this.c;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f494a.size() == 0) {
            return i;
        }
        a();
        return this.c;
    }

    public final View g(int i, int i2) {
        ArrayList arrayList = this.f494a;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.y && androidx.recyclerview.widget.a.Q(view2) >= i) || ((!staggeredGridLayoutManager.y && androidx.recyclerview.widget.a.Q(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) arrayList.get(i3);
                if ((staggeredGridLayoutManager.y && androidx.recyclerview.widget.a.Q(view3) <= i) || ((!staggeredGridLayoutManager.y && androidx.recyclerview.widget.a.Q(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i3++;
                view = view3;
            }
        }
        return view;
    }

    public final int h(int i) {
        int i2 = this.b;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.f494a.size() == 0) {
            return i;
        }
        View view = (View) this.f494a.get(0);
        nl1 nl1Var = (nl1) view.getLayoutParams();
        this.b = this.f.t.f(view);
        nl1Var.getClass();
        return this.b;
    }
}
