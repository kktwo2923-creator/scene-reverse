package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ja1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f275a;
    public final ArrayList b;
    public float c;
    public long d;
    public String e;
    public String f;

    public ja1(String str) {
        ArrayList arrayList = new ArrayList();
        this.f275a = str;
        this.b = arrayList;
        this.c = 0.0f;
        this.d = 0L;
        this.e = str;
        this.f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ja1)) {
            return false;
        }
        ja1 ja1Var = (ja1) obj;
        return xk1.g(this.f275a, ja1Var.f275a) && xk1.g(this.b, ja1Var.b) && Float.compare(this.c, ja1Var.c) == 0 && this.d == ja1Var.d && xk1.g(this.e, ja1Var.e) && xk1.g(this.f, ja1Var.f);
    }

    public final int hashCode() {
        int hashCode = (this.e.hashCode() + ((Long.hashCode(this.d) + ((Float.hashCode(this.c) + ((this.b.hashCode() + (this.f275a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ProcessUserGroup(user=" + this.f275a + ", processes=" + this.b + ", cpu=" + this.c + ", res=" + this.d + ", displayName=" + this.e + ", packageName=" + this.f + ")";
    }
}
