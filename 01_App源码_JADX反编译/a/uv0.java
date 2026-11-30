package a;

/* loaded from: classes.dex */
public final class uv0 extends lz {
    public int f;
    public final /* synthetic */ as0 g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv0(kz kzVar, c00 c00Var, as0 as0Var, Object obj) {
        super(kzVar, c00Var);
        this.g = as0Var;
        this.h = obj;
        xk1.y(kzVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // a.nr
    public final Object e(Object obj) {
        int i = this.f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.f = 2;
            xk1.B1(obj);
            return obj;
        }
        this.f = 1;
        xk1.B1(obj);
        as0 as0Var = this.g;
        xk1.y(as0Var, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
        xk1.k(as0Var);
        return as0Var.g(this.h, this);
    }
}
