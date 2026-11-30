package a;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class br1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f56a;
    public long b;
    public ArrayList c;
    public final boolean d;
    public final Object e;

    public br1(String str, long j, boolean z, ff1 ff1Var, int i) {
        j = (i & 2) != 0 ? 0L : j;
        z = (i & 8) != 0 ? false : z;
        ff1Var = (i & 16) != 0 ? null : ff1Var;
        xk1.A(str, "name");
        this.f56a = str;
        this.b = j;
        this.c = null;
        this.d = z;
        this.e = ff1Var;
    }

    public final long a() {
        long j = this.b;
        ArrayList arrayList = this.c;
        long j2 = 0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j2 += ((br1) it.next()).a();
            }
        }
        return j + j2;
    }
}
