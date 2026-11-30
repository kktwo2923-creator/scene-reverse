package a;

import android.view.View;

/* loaded from: classes.dex */
public final class bp0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ String h;
    public final /* synthetic */ rt i;
    public final /* synthetic */ View j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp0(String str, rt rtVar, View view, kz kzVar) {
        super(2, kzVar);
        this.h = str;
        this.i = rtVar;
        this.j = view;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new bp0(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            String str = this.h;
            if (str.length() < 3 || xk1.g(str, "611")) {
                this.i.getClass();
                if (rt.h(0) < 2800000) {
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    ap0 ap0Var = new ap0(this.j, null);
                    this.g = 1;
                    if (q30.L1(y01Var, ap0Var, this) == m00Var) {
                        return m00Var;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((bp0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
