package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class em0 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ wm1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em0(wm1 wm1Var, int i) {
        super(1);
        this.d = i;
        this.e = wm1Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        int i = this.d;
        wm1 wm1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int intValue = ((Number) obj).intValue();
                double d = wm1Var.i;
                if (d != 0.0d) {
                    intValue = (int) (intValue * d);
                }
                return Integer.valueOf(intValue);
            default:
                int intValue2 = ((Number) obj).intValue();
                double d2 = wm1Var.i;
                return d2 == 0.0d ? String.valueOf(intValue2) : String.valueOf((int) (intValue2 * d2));
        }
    }
}
