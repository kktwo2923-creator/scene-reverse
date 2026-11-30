package a;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class v31 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f632a;
    public id0 b;

    public v31(int i) {
        this.f632a = new SparseArray(i);
    }

    public final void a(id0 id0Var, int i, int i2) {
        int a2 = id0Var.a(i);
        SparseArray sparseArray = this.f632a;
        v31 v31Var = sparseArray == null ? null : (v31) sparseArray.get(a2);
        if (v31Var == null) {
            v31Var = new v31(1);
            sparseArray.put(id0Var.a(i), v31Var);
        }
        if (i2 > i) {
            v31Var.a(id0Var, i + 1, i2);
        } else {
            v31Var.b = id0Var;
        }
    }
}
