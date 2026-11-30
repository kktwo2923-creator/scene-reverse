package a;

import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class e30 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ long h;
    public final /* synthetic */ FutureTask i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(long j, FutureTask futureTask, kz kzVar) {
        super(2, kzVar);
        this.h = j;
        this.i = futureTask;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new e30(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            long j = this.h;
            if (j > 0) {
                this.g = 1;
                if (q30.I(j, this) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        this.i.run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((e30) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
