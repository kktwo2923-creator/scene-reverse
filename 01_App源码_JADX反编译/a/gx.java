package a;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class gx {

    /* renamed from: a, reason: collision with root package name */
    public final Object f199a;
    public final cu b;
    public final wr0 c;
    public final Object d;
    public final Throwable e;

    public gx(Object obj, cu cuVar, wr0 wr0Var, Object obj2, Throwable th) {
        this.f199a = obj;
        this.b = cuVar;
        this.c = wr0Var;
        this.d = obj2;
        this.e = th;
    }

    public /* synthetic */ gx(Object obj, cu cuVar, wr0 wr0Var, CancellationException cancellationException, int i) {
        this(obj, (i & 2) != 0 ? null : cuVar, (i & 4) != 0 ? null : wr0Var, (Object) null, (i & 16) != 0 ? null : cancellationException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Throwable] */
    public static gx a(gx gxVar, cu cuVar, CancellationException cancellationException, int i) {
        Object obj = (i & 1) != 0 ? gxVar.f199a : null;
        if ((i & 2) != 0) {
            cuVar = gxVar.b;
        }
        cu cuVar2 = cuVar;
        wr0 wr0Var = (i & 4) != 0 ? gxVar.c : null;
        Object obj2 = (i & 8) != 0 ? gxVar.d : null;
        CancellationException cancellationException2 = cancellationException;
        if ((i & 16) != 0) {
            cancellationException2 = gxVar.e;
        }
        gxVar.getClass();
        return new gx(obj, cuVar2, wr0Var, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx)) {
            return false;
        }
        gx gxVar = (gx) obj;
        return xk1.g(this.f199a, gxVar.f199a) && xk1.g(this.b, gxVar.b) && xk1.g(this.c, gxVar.c) && xk1.g(this.d, gxVar.d) && xk1.g(this.e, gxVar.e);
    }

    public final int hashCode() {
        Object obj = this.f199a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        cu cuVar = this.b;
        int hashCode2 = (hashCode + (cuVar == null ? 0 : cuVar.hashCode())) * 31;
        wr0 wr0Var = this.c;
        int hashCode3 = (hashCode2 + (wr0Var == null ? 0 : wr0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f199a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }
}
