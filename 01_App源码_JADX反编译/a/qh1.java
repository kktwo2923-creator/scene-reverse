package a;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class qh1 extends om1 implements as0 {
    public int g;
    public /* synthetic */ Object h;
    public final /* synthetic */ ex i;
    public final /* synthetic */ String j;
    public final /* synthetic */ AtomicInteger k;
    public final /* synthetic */ xg1 l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh1(ex exVar, String str, AtomicInteger atomicInteger, xg1 xg1Var, String str2, kz kzVar) {
        super(2, kzVar);
        this.i = exVar;
        this.j = str;
        this.k = atomicInteger;
        this.l = xg1Var;
        this.m = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        qh1 qh1Var = new qh1(this.i, this.j, this.k, this.l, this.m, kzVar);
        qh1Var.h = obj;
        return qh1Var;
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object R;
        m00 m00Var = m00.c;
        int i = this.g;
        AtomicInteger atomicInteger = this.k;
        ex exVar = this.i;
        try {
            try {
                if (i == 0) {
                    xk1.B1(obj);
                    xg1 xg1Var = this.l;
                    String str = this.m;
                    this.g = 1;
                    obj = xg1Var.r(str, this);
                    if (obj == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                R = Boolean.valueOf(((Boolean) obj).booleanValue());
            } catch (Throwable th) {
                R = xk1.R(th);
            }
            Object obj2 = Boolean.FALSE;
            if (R instanceof se1) {
                R = obj2;
            }
            if (((Boolean) R).booleanValue()) {
                ((fx) exVar).S(this.j);
            }
            return ur1.f627a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                ((fx) exVar).S(null);
            }
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((qh1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
