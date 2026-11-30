package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c90 implements b90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73a;
    public final /* synthetic */ wr0 b;

    public /* synthetic */ c90(wr0 wr0Var, int i) {
        this.f73a = i;
        this.b = wr0Var;
    }

    @Override // a.b90
    public final void a(ArrayList arrayList, boolean[] zArr) {
        String str;
        int i = 0;
        int i2 = this.f73a;
        wr0 wr0Var = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(arrayList, "selected");
                int length = zArr.length;
                while (true) {
                    if (i >= length) {
                        i = -1;
                    } else if (true != zArr[i]) {
                        i++;
                    }
                }
                wr0Var.i(Integer.valueOf(i));
                break;
            default:
                xk1.A(arrayList, "selected");
                mj1 mj1Var = (mj1) ww.y2(arrayList);
                if (mj1Var != null && (str = mj1Var.c) != null) {
                    if (str.length() != 0) {
                        wr0Var.i(Integer.valueOf(Integer.parseInt(str)));
                        break;
                    } else {
                        wr0Var.i(0);
                        break;
                    }
                }
                break;
        }
    }
}
