package a;

import com.omarea.model.ProcessInfo;

/* loaded from: classes.dex */
public final class q91 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f482a;
    public final String b;
    public final String c;
    public final String d;
    public final ProcessInfo e;
    public final int f;
    public final float g;
    public final long h;
    public final boolean i;

    public q91(boolean z, String str, String str2, String str3, ProcessInfo processInfo, int i, float f, long j, boolean z2) {
        this.f482a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = processInfo;
        this.f = i;
        this.g = f;
        this.h = j;
        this.i = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q91)) {
            return false;
        }
        q91 q91Var = (q91) obj;
        return this.f482a == q91Var.f482a && xk1.g(this.b, q91Var.b) && xk1.g(this.c, q91Var.c) && xk1.g(this.d, q91Var.d) && xk1.g(this.e, q91Var.e) && this.f == q91Var.f && Float.compare(this.g, q91Var.g) == 0 && this.h == q91Var.h && this.i == q91Var.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z = this.f482a;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (i * 31)) * 31)) * 31;
        String str = this.d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        ProcessInfo processInfo = this.e;
        int hashCode3 = (Long.hashCode(this.h) + ((Float.hashCode(this.g) + ((Integer.hashCode(this.f) + ((hashCode2 + (processInfo != null ? processInfo.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        boolean z2 = this.i;
        return hashCode3 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "ProcessGroupRow(isGroup=" + this.f482a + ", user=" + this.b + ", displayName=" + this.c + ", packageName=" + this.d + ", process=" + this.e + ", count=" + this.f + ", cpu=" + this.g + ", res=" + this.h + ", expanded=" + this.i + ")";
    }
}
