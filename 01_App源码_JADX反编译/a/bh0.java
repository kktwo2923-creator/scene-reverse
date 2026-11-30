package a;

import com.google.android.flexbox.FlexboxLayoutManager;

/* loaded from: classes.dex */
public final class bh0 {

    /* renamed from: a, reason: collision with root package name */
    public int f46a;
    public int b;
    public int c;
    public int d = 0;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ FlexboxLayoutManager h;

    public bh0(FlexboxLayoutManager flexboxLayoutManager) {
        this.h = flexboxLayoutManager;
    }

    public static void a(bh0 bh0Var) {
        FlexboxLayoutManager flexboxLayoutManager = bh0Var.h;
        if (flexboxLayoutManager.j() || !flexboxLayoutManager.v) {
            bh0Var.c = bh0Var.e ? flexboxLayoutManager.D.h() : flexboxLayoutManager.D.i();
        } else {
            bh0Var.c = bh0Var.e ? flexboxLayoutManager.D.h() : flexboxLayoutManager.p - flexboxLayoutManager.D.i();
        }
    }

    public static void b(bh0 bh0Var) {
        bh0Var.f46a = -1;
        bh0Var.b = -1;
        bh0Var.c = Integer.MIN_VALUE;
        bh0Var.f = false;
        bh0Var.g = false;
        FlexboxLayoutManager flexboxLayoutManager = bh0Var.h;
        if (flexboxLayoutManager.j()) {
            int i = flexboxLayoutManager.s;
            if (i == 0) {
                bh0Var.e = flexboxLayoutManager.r == 1;
                return;
            } else {
                bh0Var.e = i == 2;
                return;
            }
        }
        int i2 = flexboxLayoutManager.s;
        if (i2 == 0) {
            bh0Var.e = flexboxLayoutManager.r == 3;
        } else {
            bh0Var.e = i2 == 2;
        }
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f46a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
    }
}
