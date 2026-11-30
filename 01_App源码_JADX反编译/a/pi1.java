package a;

/* loaded from: classes.dex */
public final class pi1 extends om1 implements as0 {
    public int g;
    public int h;
    public final /* synthetic */ long i;
    public final /* synthetic */ qi1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi1(long j, qi1 qi1Var, kz kzVar) {
        super(2, kzVar);
        this.i = j;
        this.j = qi1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pi1(this.i, this.j, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x003c -> B:5:0x003f). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        int i;
        pi1 pi1Var;
        m00 m00Var = m00.c;
        int i2 = this.h;
        if (i2 == 0) {
            xk1.B1(obj);
            i = 0;
            pi1Var = this;
            if (i < 5) {
            }
            return ur1.f627a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = this.g;
        xk1.B1(obj);
        pi1Var = this;
        i++;
        if (i < 5) {
            qi1 qi1Var = pi1Var.j;
            if (pi1Var.i == qi1Var.b && !qi1.a(qi1Var)) {
                pi1Var.g = i;
                pi1Var.h = 1;
                if (q30.I(1000L, pi1Var) == m00Var) {
                    return m00Var;
                }
                i++;
                if (i < 5) {
                }
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((pi1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
