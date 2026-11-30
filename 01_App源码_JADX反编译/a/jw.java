package a;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class jw {

    /* renamed from: a, reason: collision with root package name */
    public final int f294a;
    public final Method b;

    public jw(int i, Method method) {
        this.f294a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw)) {
            return false;
        }
        jw jwVar = (jw) obj;
        return this.f294a == jwVar.f294a && this.b.getName().equals(jwVar.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.f294a * 31);
    }
}
