package a;

/* loaded from: classes.dex */
public final class rk extends om1 implements as0 {
    public int g;
    public final /* synthetic */ uk h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(uk ukVar, kz kzVar) {
        super(2, kzVar);
        this.h = ukVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rk(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r6 == r0) goto L14;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Object obj2;
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            uk ukVar = this.h;
            if (q30.E1(ukVar.c)) {
                j40 j40Var = za0.f763a;
                obj2 = q30.L1(a11.f10a, new tk(ukVar, null), this);
            }
            obj2 = ur1Var;
            if (obj2 == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((rk) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
