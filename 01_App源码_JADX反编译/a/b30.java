package a;

/* loaded from: classes.dex */
public final class b30 extends om1 implements as0 {
    public int g;
    public int h;

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new b30(2, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0036 -> B:5:0x0039). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        b30 b30Var;
        int i;
        m00 m00Var = m00.c;
        int i2 = this.h;
        if (i2 == 0) {
            xk1.B1(obj);
            b30Var = this;
            i = 0;
            if (i < 10) {
            }
            f30.x = 1;
            f30.w = false;
            if (xk1.g(f30.k, "root")) {
            }
            return ur1.f627a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = this.g;
        xk1.B1(obj);
        b30Var = this;
        i++;
        if (i < 10) {
            f30 f30Var = f30.f142a;
            if (!f30.U(0L)) {
                b30Var.g = i;
                b30Var.h = 1;
                if (q30.I(300L, b30Var) == m00Var) {
                    return m00Var;
                }
                i++;
                if (i < 10) {
                }
            }
        }
        f30.x = 1;
        f30.w = false;
        if (xk1.g(f30.k, "root")) {
            f30.f142a.O(false);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((b30) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
