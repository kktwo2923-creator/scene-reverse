package a;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ra0 {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f505a;
    public final int[] b;
    public final v91 c;
    public final int d;
    public final int e;
    public final boolean f;

    public ra0(v91 v91Var, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int[] iArr3;
        int[] iArr4;
        v91 v91Var2;
        int i;
        qa0 qa0Var;
        int i2;
        this.f505a = iArr;
        this.b = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.c = v91Var;
        int size = v91Var.f639a.size();
        this.d = size;
        int size2 = v91Var.b.size();
        this.e = size2;
        this.f = false;
        qa0 qa0Var2 = arrayList.isEmpty() ? null : (qa0) arrayList.get(0);
        if (qa0Var2 == null || qa0Var2.f483a != 0 || qa0Var2.b != 0) {
            arrayList.add(0, new qa0(0, 0, 0));
        }
        arrayList.add(new qa0(size, size2, 0));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            iArr3 = this.b;
            iArr4 = this.f505a;
            v91Var2 = this.c;
            if (!hasNext) {
                break;
            }
            qa0 qa0Var3 = (qa0) it.next();
            for (int i3 = 0; i3 < qa0Var3.c; i3++) {
                int i4 = qa0Var3.f483a + i3;
                int i5 = qa0Var3.b + i3;
                int i6 = v91Var2.a(i4, i5) ? 1 : 2;
                iArr4[i4] = (i5 << 4) | i6;
                iArr3[i5] = (i4 << 4) | i6;
            }
        }
        if (this.f) {
            Iterator it2 = arrayList.iterator();
            int i7 = 0;
            while (it2.hasNext()) {
                qa0 qa0Var4 = (qa0) it2.next();
                while (true) {
                    i = qa0Var4.f483a;
                    if (i7 < i) {
                        if (iArr4[i7] == 0) {
                            int size3 = arrayList.size();
                            int i8 = 0;
                            int i9 = 0;
                            while (true) {
                                if (i8 < size3) {
                                    qa0Var = (qa0) arrayList.get(i8);
                                    while (true) {
                                        i2 = qa0Var.b;
                                        if (i9 < i2) {
                                            if (iArr3[i9] == 0 && v91Var2.b(i7, i9)) {
                                                int i10 = v91Var2.a(i7, i9) ? 8 : 4;
                                                iArr4[i7] = (i9 << 4) | i10;
                                                iArr3[i9] = i10 | (i7 << 4);
                                            } else {
                                                i9++;
                                            }
                                        }
                                    }
                                }
                                i9 = qa0Var.c + i2;
                                i8++;
                            }
                        }
                        i7++;
                    }
                }
                i7 = qa0Var4.c + i;
            }
        }
    }

    public static sa0 a(ArrayDeque arrayDeque, int i, boolean z) {
        sa0 sa0Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                sa0Var = null;
                break;
            }
            sa0Var = (sa0) it.next();
            if (sa0Var.f541a == i && sa0Var.c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            sa0 sa0Var2 = (sa0) it.next();
            if (z) {
                sa0Var2.b--;
            } else {
                sa0Var2.b++;
            }
        }
        return sa0Var;
    }
}
