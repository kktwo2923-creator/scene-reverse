package a;

/* loaded from: classes.dex */
public final class w20 extends om1 implements as0 {
    public final /* synthetic */ vr1 g;
    public final /* synthetic */ byte[] h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(vr1 vr1Var, byte[] bArr, kz kzVar) {
        super(2, kzVar);
        this.g = vr1Var;
        this.h = bArr;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w20(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Object obj2 = f30.i;
        vr1 vr1Var = this.g;
        byte[] bArr = this.h;
        synchronized (obj2) {
            vr1Var.getClass();
            xk1.A(bArr, "content");
            xk1.C1("out");
            throw null;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        w20 w20Var = (w20) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        w20Var.e(ur1Var);
        return ur1Var;
    }
}
