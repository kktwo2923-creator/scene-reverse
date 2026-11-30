package a;

import java.util.List;

/* loaded from: classes.dex */
public final class y51 {

    /* renamed from: a, reason: collision with root package name */
    public String f738a;
    public int b;
    public long c;
    public String d;
    public boolean e;
    public List f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y51)) {
            return false;
        }
        y51 y51Var = (y51) obj;
        return xk1.g(this.f738a, y51Var.f738a) && this.b == y51Var.b && this.c == y51Var.c && xk1.g(this.d, y51Var.d) && this.e == y51Var.e && xk1.g(this.f, y51Var.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = (this.d.hashCode() + ((Long.hashCode(this.c) + ((Integer.hashCode(this.b) + (this.f738a.hashCode() * 31)) * 31)) * 31)) * 31;
        boolean z = this.e;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.f.hashCode() + ((hashCode + i) * 31);
    }

    public final String toString() {
        return "Offer(projectId=" + this.f738a + ", files=" + this.b + ", totalSize=" + this.c + ", dest=" + this.d + ", isApp=" + this.e + ", apps=" + this.f + ")";
    }
}
