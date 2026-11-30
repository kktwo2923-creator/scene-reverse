package a;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class qk1 extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f493a;

    public qk1(SideSheetBehavior sideSheetBehavior) {
        this.f493a = sideSheetBehavior;
    }

    @Override // a.vt1
    public final int d(View view, int i) {
        SideSheetBehavior sideSheetBehavior = this.f493a;
        return q30.t(i, sideSheetBehavior.f797a.h(), sideSheetBehavior.m);
    }

    @Override // a.vt1
    public final int e(View view, int i) {
        return view.getTop();
    }

    @Override // a.vt1
    public final int f(View view) {
        return this.f493a.m;
    }

    @Override // a.vt1
    public final void k(int i) {
        if (i == 1) {
            SideSheetBehavior sideSheetBehavior = this.f493a;
            if (sideSheetBehavior.g) {
                sideSheetBehavior.s(1);
            }
        }
    }

    @Override // a.vt1
    public final void l(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.f493a;
        WeakReference weakReference = sideSheetBehavior.p;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
            of ofVar = sideSheetBehavior.f797a;
            int left = view.getLeft();
            view.getRight();
            int i3 = ((SideSheetBehavior) ofVar.c).m;
            if (left <= i3) {
                marginLayoutParams.rightMargin = i3 - left;
            }
            view2.setLayoutParams(marginLayoutParams);
        }
        LinkedHashSet linkedHashSet = sideSheetBehavior.t;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        of ofVar2 = sideSheetBehavior.f797a;
        ofVar2.i();
        ofVar2.h();
        Iterator it = linkedHashSet.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        if (r7.getLeft() > ((r1.i() - r1.h()) / 2)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0084, code lost:
    
        if (java.lang.Math.abs(r8 - r1.h()) < java.lang.Math.abs(r8 - r1.i())) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0046, code lost:
    
        if (r9 > 500) goto L14;
     */
    @Override // a.vt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, float f, float f2) {
        SideSheetBehavior sideSheetBehavior = this.f493a;
        of ofVar = sideSheetBehavior.f797a;
        ofVar.getClass();
        int i = 3;
        if (f >= 0.0f) {
            float abs = Math.abs((((SideSheetBehavior) ofVar.c).k * f) + view.getRight());
            ((SideSheetBehavior) ofVar.c).getClass();
            if (abs <= 0.5f) {
                if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                    int left = view.getLeft();
                }
                i = 5;
            } else if (Math.abs(f) > Math.abs(f2)) {
                ((SideSheetBehavior) ofVar.c).getClass();
            }
        }
        sideSheetBehavior.u(view, i, true);
    }

    @Override // a.vt1
    public final boolean n(View view, int i) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.f493a;
        return (sideSheetBehavior.h == 1 || (weakReference = sideSheetBehavior.o) == null || weakReference.get() != view) ? false : true;
    }
}
