package a;

/* loaded from: classes.dex */
public final class tv0 extends qe1 {
    public int d;
    public final /* synthetic */ as0 e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv0(Object obj, kz kzVar, as0 as0Var) {
        super(kzVar);
        this.e = as0Var;
        this.f = obj;
        xk1.y(kzVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // a.nr
    public final Object e(Object obj) {
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.d = 2;
            xk1.B1(obj);
            return obj;
        }
        this.d = 1;
        xk1.B1(obj);
        as0 as0Var = this.e;
        xk1.y(as0Var, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        xk1.k(as0Var);
        return as0Var.g(this.f, this);
    }
}
