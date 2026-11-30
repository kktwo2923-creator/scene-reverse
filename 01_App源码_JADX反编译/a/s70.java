package a;

/* loaded from: classes.dex */
public final class s70 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ String i;
    public final /* synthetic */ xe1 j;
    public final /* synthetic */ a80 k;
    public final /* synthetic */ ta1 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s70(String str, String str2, xe1 xe1Var, a80 a80Var, ta1 ta1Var, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = str2;
        this.j = xe1Var;
        this.k = a80Var;
        this.l = ta1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new s70(this.h, this.i, this.j, this.k, this.l, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            obj = mz.g(this.h, this.i, this.j, this, 8);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        r70 r70Var = new r70(booleanValue, this.k, this.l, this.i, null);
        this.g = 2;
        if (q30.L1(y01Var, r70Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((s70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
