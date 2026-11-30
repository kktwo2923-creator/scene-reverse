package a;

import java.util.Map;

/* loaded from: classes.dex */
public final class ek0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ Map.Entry h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek0(Map.Entry entry, kz kzVar) {
        super(2, kzVar);
        this.h = entry;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ek0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            String str = (String) this.h.getKey();
            this.g = 1;
            obj = f30.f142a.t(str, null, this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return Boolean.valueOf(((Number) obj).doubleValue() > -1.0d);
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ek0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
