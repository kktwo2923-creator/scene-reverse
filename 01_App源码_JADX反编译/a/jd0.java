package a;

import android.util.SparseArray;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class jd0 {

    /* renamed from: a, reason: collision with root package name */
    public int f278a = 1;
    public final v31 b;
    public v31 c;
    public v31 d;
    public int e;
    public int f;
    public final boolean g;
    public final int[] h;

    public jd0(v31 v31Var, boolean z, int[] iArr) {
        this.b = v31Var;
        this.c = v31Var;
        this.g = z;
        this.h = iArr;
    }

    public final int a(int i) {
        SparseArray sparseArray = this.c.f632a;
        v31 v31Var = sparseArray == null ? null : (v31) sparseArray.get(i);
        int i2 = 1;
        int i3 = 2;
        if (this.f278a == 2) {
            if (v31Var != null) {
                this.c = v31Var;
                this.f++;
            } else if (i == 65038) {
                b();
            } else if (i != 65039) {
                v31 v31Var2 = this.c;
                if (v31Var2.b != null) {
                    i3 = 3;
                    if (this.f != 1) {
                        this.d = v31Var2;
                        b();
                    } else if (c()) {
                        this.d = this.c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i2 = i3;
        } else if (v31Var == null) {
            b();
        } else {
            this.f278a = 2;
            this.c = v31Var;
            this.f = 1;
            i2 = i3;
        }
        this.e = i;
        return i2;
    }

    public final void b() {
        this.f278a = 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean c() {
        int[] iArr;
        s31 c = this.c.b.c();
        int a2 = c.a(6);
        if ((a2 == 0 || c.b.get(a2 + c.f416a) == 0) && this.e != 65039) {
            return this.g && ((iArr = this.h) == null || Arrays.binarySearch(iArr, this.c.b.a(0)) < 0);
        }
        return true;
    }
}
