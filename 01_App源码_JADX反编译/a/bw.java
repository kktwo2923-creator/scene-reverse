package a;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class bw extends xk1 {
    public final /* synthetic */ int E;
    public final /* synthetic */ Object F;

    public /* synthetic */ bw(int i, Object obj) {
        this.E = i;
        this.F = obj;
    }

    @Override // a.xk1
    public final void O0(int i) {
        switch (this.E) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                bo1 bo1Var = (bo1) this.F;
                bo1Var.d = true;
                ao1 ao1Var = (ao1) bo1Var.e.get();
                if (ao1Var != null) {
                    ao1Var.a();
                    break;
                }
                break;
        }
    }

    @Override // a.xk1
    public final void Q0(Typeface typeface, boolean z) {
        int i = this.E;
        Object obj = this.F;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Chip chip = (Chip) obj;
                fw fwVar = chip.g;
                chip.setText(fwVar.F0 ? fwVar.G : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    bo1 bo1Var = (bo1) obj;
                    bo1Var.d = true;
                    ao1 ao1Var = (ao1) bo1Var.e.get();
                    if (ao1Var != null) {
                        ao1Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
