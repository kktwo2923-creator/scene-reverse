package a;

/* loaded from: classes.dex */
public final class wi extends yi {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f677a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public wi(boolean z, String str, String str2, String str3, boolean z2, boolean z3, boolean z4, int i) {
        z3 = (i & 32) != 0 ? false : z3;
        z4 = (i & 64) != 0 ? true : z4;
        xk1.A(str3, "durationText");
        this.f677a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z2;
        this.f = z3;
        this.g = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi)) {
            return false;
        }
        wi wiVar = (wi) obj;
        return this.f677a == wiVar.f677a && xk1.g(this.b, wiVar.b) && xk1.g(this.c, wiVar.c) && xk1.g(this.d, wiVar.d) && this.e == wiVar.e && this.f == wiVar.f && this.g == wiVar.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z = this.f677a;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (i * 31)) * 31)) * 31)) * 31;
        boolean z2 = this.e;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (hashCode + i2) * 31;
        boolean z3 = this.f;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z4 = this.g;
        return i5 + (z4 ? 1 : z4 ? 1 : 0);
    }

    public final String toString() {
        return "Header(isGame=" + this.f677a + ", title=" + this.b + ", avgText=" + this.c + ", durationText=" + this.d + ", collapsed=" + this.e + ", standby=" + this.f + ", hasItems=" + this.g + ")";
    }
}
