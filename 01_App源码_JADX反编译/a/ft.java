package a;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ft extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f163a;

    public ft(BottomSheetBehavior bottomSheetBehavior) {
        this.f163a = bottomSheetBehavior;
    }

    @Override // a.vt1
    public final int d(View view, int i) {
        return view.getLeft();
    }

    @Override // a.vt1
    public final int e(View view, int i) {
        return q30.t(i, this.f163a.x(), g());
    }

    @Override // a.vt1
    public final int g() {
        BottomSheetBehavior bottomSheetBehavior = this.f163a;
        return bottomSheetBehavior.I ? bottomSheetBehavior.T : bottomSheetBehavior.G;
    }

    @Override // a.vt1
    public final void k(int i) {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f163a;
            if (bottomSheetBehavior.K) {
                bottomSheetBehavior.B(1);
            }
        }
    }

    @Override // a.vt1
    public final void l(View view, int i, int i2) {
        this.f163a.u(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r7 > r4.E) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (java.lang.Math.abs(r6.getTop() - r4.x()) < java.lang.Math.abs(r6.getTop() - r4.E)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0097, code lost:
    
        if (java.lang.Math.abs(r7 - r4.E) < java.lang.Math.abs(r7 - r4.G)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        if (java.lang.Math.abs(r7 - r4.D) < java.lang.Math.abs(r7 - r4.G)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
    
        if (r7 < java.lang.Math.abs(r7 - r4.G)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d2, code lost:
    
        if (java.lang.Math.abs(r7 - r8) < java.lang.Math.abs(r7 - r4.G)) goto L50;
     */
    @Override // a.vt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(View view, float f, float f2) {
        int i = 6;
        BottomSheetBehavior bottomSheetBehavior = this.f163a;
        if (f2 < 0.0f) {
            if (!bottomSheetBehavior.b) {
                int top = view.getTop();
                System.currentTimeMillis();
            }
            i = 3;
        } else if (bottomSheetBehavior.I && bottomSheetBehavior.C(view, f2)) {
            if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.d) {
                if (view.getTop() <= (bottomSheetBehavior.x() + bottomSheetBehavior.T) / 2) {
                    if (!bottomSheetBehavior.b) {
                    }
                    i = 3;
                }
            }
            i = 5;
        } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.b) {
                int i2 = bottomSheetBehavior.E;
                if (top2 < i2) {
                }
            }
        } else {
            if (!bottomSheetBehavior.b) {
                int top3 = view.getTop();
            }
            i = 4;
        }
        bottomSheetBehavior.getClass();
        bottomSheetBehavior.D(view, i, true);
    }

    @Override // a.vt1
    public final boolean n(View view, int i) {
        BottomSheetBehavior bottomSheetBehavior = this.f163a;
        int i2 = bottomSheetBehavior.L;
        if (i2 == 1 || bottomSheetBehavior.a0) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.Y == i) {
            WeakReference weakReference = bottomSheetBehavior.V;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.U;
        return weakReference2 != null && weakReference2.get() == view;
    }
}
