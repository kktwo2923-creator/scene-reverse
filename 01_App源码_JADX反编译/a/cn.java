package a;

import android.view.View;
import android.view.Window;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class cn implements z51, ug0, ty, i1, m31 {
    public final /* synthetic */ int c;
    public final /* synthetic */ nn d;

    public /* synthetic */ cn(nn nnVar, int i) {
        this.c = i;
        this.d = nnVar;
    }

    @Override // a.m31
    public final void a(o21 o21Var, boolean z) {
        mn mnVar;
        int i = this.c;
        nn nnVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                nnVar.u(o21Var);
                break;
            default:
                o21 k = o21Var.k();
                int i2 = 0;
                boolean z2 = k != o21Var;
                if (z2) {
                    o21Var = k;
                }
                mn[] mnVarArr = nnVar.N;
                int length = mnVarArr != null ? mnVarArr.length : 0;
                while (true) {
                    if (i2 >= length) {
                        mnVar = null;
                    } else {
                        mnVar = mnVarArr[i2];
                        if (mnVar == null || mnVar.h != o21Var) {
                            i2++;
                        }
                    }
                }
                if (mnVar != null) {
                    if (!z2) {
                        nnVar.v(mnVar, z);
                        break;
                    } else {
                        nnVar.t(mnVar.f384a, mnVar, k);
                        nnVar.v(mnVar, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // a.m31
    public final boolean o(o21 o21Var) {
        Window.Callback callback;
        int i = this.c;
        nn nnVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                Window.Callback callback2 = nnVar.n.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, o21Var);
                    break;
                }
                break;
            default:
                if (o21Var == o21Var.k() && nnVar.H && (callback = nnVar.n.getCallback()) != null && !nnVar.S) {
                    callback.onMenuOpened(108, o21Var);
                    break;
                }
                break;
        }
        return true;
    }

    @Override // a.z51
    public final lx1 u(View view, lx1 lx1Var) {
        int d = lx1Var.d();
        int M = this.d.M(lx1Var, null);
        if (d != M) {
            lx1Var = lx1Var.f(lx1Var.b(), M, lx1Var.c(), lx1Var.a());
        }
        return qt1.j(view, lx1Var);
    }
}
