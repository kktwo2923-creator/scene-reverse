package a;

/* loaded from: classes.dex */
public final class i30 {

    /* renamed from: a, reason: collision with root package name */
    public int f236a = 14754;
    public final String b = "4.1.0";
    public final String c = "2026.11.08 23:16";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i30)) {
            return false;
        }
        i30 i30Var = (i30) obj;
        return this.f236a == i30Var.f236a && xk1.g(this.b, i30Var.b) && xk1.g(this.c, i30Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.f236a) * 31)) * 31);
    }

    public final String toString() {
        int i = this.f236a;
        StringBuilder sb = new StringBuilder("DaemonConfig(port=");
        sb.append(i);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", buildTime=");
        return dl1.k(sb, this.c, ")");
    }
}
