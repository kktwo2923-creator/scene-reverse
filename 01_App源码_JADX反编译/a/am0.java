package a;

import android.widget.EditText;

/* loaded from: classes.dex */
public final class am0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ vl0 h;
    public final /* synthetic */ ed1 i;
    public final /* synthetic */ EditText j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am0(vl0 vl0Var, ed1 ed1Var, EditText editText, kz kzVar) {
        super(2, kzVar);
        this.h = vl0Var;
        this.i = ed1Var;
        this.j = editText;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new am0(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                String str = (String) this.h.getValue();
                this.i.c = str;
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                zl0 zl0Var = new zl0(this.j, str, null);
                this.g = 1;
                if (q30.L1(y01Var, zl0Var, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((am0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
