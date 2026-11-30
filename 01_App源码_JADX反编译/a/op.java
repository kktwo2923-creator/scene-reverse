package a;

/* loaded from: classes.dex */
public final class op extends om1 implements as0 {
    public final /* synthetic */ pp g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op(pp ppVar, String str, kz kzVar) {
        super(2, kzVar);
        this.g = ppVar;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new op(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        return this.g.b2(this.h);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((op) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
