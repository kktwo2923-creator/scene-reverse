package a;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class k extends AbstractList implements List, cx0 {
    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        kq kqVar = (kq) this;
        uh0.b(i, kqVar.e);
        if (i == xk1.m0(kqVar)) {
            return kqVar.removeLast();
        }
        if (i == 0) {
            return kqVar.removeFirst();
        }
        int d = kqVar.d(kqVar.c + i);
        Object[] objArr = kqVar.d;
        Object obj = objArr[d];
        if (i < (kqVar.e >> 1)) {
            int i2 = kqVar.c;
            if (d >= i2) {
                sq.a2(objArr, objArr, i2 + 1, i2, d);
            } else {
                sq.a2(objArr, objArr, 1, 0, d);
                Object[] objArr2 = kqVar.d;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i3 = kqVar.c;
                sq.a2(objArr2, objArr2, i3 + 1, i3, objArr2.length - 1);
            }
            Object[] objArr3 = kqVar.d;
            int i4 = kqVar.c;
            objArr3[i4] = null;
            kqVar.c = kqVar.c(i4);
        } else {
            int d2 = kqVar.d(xk1.m0(kqVar) + kqVar.c);
            if (d <= d2) {
                Object[] objArr4 = kqVar.d;
                sq.a2(objArr4, objArr4, d, d + 1, d2 + 1);
            } else {
                Object[] objArr5 = kqVar.d;
                sq.a2(objArr5, objArr5, d, d + 1, objArr5.length);
                Object[] objArr6 = kqVar.d;
                objArr6[objArr6.length - 1] = objArr6[0];
                sq.a2(objArr6, objArr6, 0, 1, d2 + 1);
            }
            kqVar.d[d2] = null;
        }
        kqVar.e--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return ((kq) this).e;
    }
}
