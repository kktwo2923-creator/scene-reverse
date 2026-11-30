package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class zw extends tx0 implements as0 {
    public static final zw e = new zw(0);
    public static final zw f = new zw(1);
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zw(int i) {
        super(2);
        this.d = i;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ax axVar;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                String str = (String) obj;
                a00 a00Var = (a00) obj2;
                xk1.A(str, "acc");
                xk1.A(a00Var, "element");
                if (str.length() == 0) {
                    return a00Var.toString();
                }
                return str + ", " + a00Var;
            default:
                c00 c00Var = (c00) obj;
                a00 a00Var2 = (a00) obj2;
                xk1.A(c00Var, "acc");
                xk1.A(a00Var2, "element");
                c00 d = c00Var.d(a00Var2.getKey());
                sd0 sd0Var = sd0.c;
                if (d == sd0Var) {
                    return a00Var2;
                }
                mz mzVar = mz.c;
                nz nzVar = (nz) d.g(mzVar);
                if (nzVar == null) {
                    axVar = new ax(a00Var2, d);
                } else {
                    c00 d2 = d.d(mzVar);
                    if (d2 == sd0Var) {
                        return new ax(nzVar, a00Var2);
                    }
                    axVar = new ax(nzVar, new ax(a00Var2, d2));
                }
                return axVar;
        }
    }
}
