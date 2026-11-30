package a;

/* loaded from: classes.dex */
public final class ha1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f207a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;

    public ha1(String str, String str2, String str3, String str4, boolean z) {
        xk1.A(str2, "displayName");
        xk1.A(str3, "label");
        this.f207a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ha1)) {
            return false;
        }
        ha1 ha1Var = (ha1) obj;
        return xk1.g(this.f207a, ha1Var.f207a) && xk1.g(this.b, ha1Var.b) && xk1.g(this.c, ha1Var.c) && xk1.g(this.d, ha1Var.d) && this.e == ha1Var.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.f207a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z = this.e;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode2 + i;
    }

    public final String toString() {
        return "ResolvedUser(user=" + this.f207a + ", displayName=" + this.b + ", label=" + this.c + ", packageName=" + this.d + ", final=" + this.e + ")";
    }
}
