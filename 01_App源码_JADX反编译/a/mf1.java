package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class mf1 {

    /* renamed from: a, reason: collision with root package name */
    public ew1 f375a;
    public ArrayList b;

    public static long a(z40 z40Var, long j) {
        ew1 ew1Var = z40Var.d;
        if (ew1Var instanceof gu0) {
            return j;
        }
        ArrayList arrayList = z40Var.k;
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            x40 x40Var = (x40) arrayList.get(i);
            if (x40Var instanceof z40) {
                z40 z40Var2 = (z40) x40Var;
                if (z40Var2.d != ew1Var) {
                    j2 = Math.min(j2, a(z40Var2, z40Var2.f + j));
                }
            }
        }
        if (z40Var != ew1Var.i) {
            return j2;
        }
        long j3 = ew1Var.j();
        long j4 = j - j3;
        return Math.min(Math.min(j2, a(ew1Var.h, j4)), j4 - r9.f);
    }

    public static long b(z40 z40Var, long j) {
        ew1 ew1Var = z40Var.d;
        if (ew1Var instanceof gu0) {
            return j;
        }
        ArrayList arrayList = z40Var.k;
        int size = arrayList.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            x40 x40Var = (x40) arrayList.get(i);
            if (x40Var instanceof z40) {
                z40 z40Var2 = (z40) x40Var;
                if (z40Var2.d != ew1Var) {
                    j2 = Math.max(j2, b(z40Var2, z40Var2.f + j));
                }
            }
        }
        if (z40Var != ew1Var.h) {
            return j2;
        }
        long j3 = ew1Var.j();
        long j4 = j + j3;
        return Math.max(Math.max(j2, b(ew1Var.i, j4)), j4 - r9.f);
    }
}
