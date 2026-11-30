package a;

/* loaded from: classes.dex */
public final class o61 implements gw {

    /* renamed from: a, reason: collision with root package name */
    public final Class f433a;

    public o61(Class cls) {
        xk1.A(cls, "jClass");
        this.f433a = cls;
    }

    @Override // a.gw
    public final Class a() {
        return this.f433a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o61) {
            if (xk1.g(this.f433a, ((o61) obj).f433a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f433a.hashCode();
    }

    public final String toString() {
        return this.f433a.toString() + " (Kotlin reflection is not available)";
    }
}
