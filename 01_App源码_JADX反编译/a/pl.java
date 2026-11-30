package a;

import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.Toolbar;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class pl implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pl(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                vl vlVar = (vl) obj;
                Button button = vlVar.f;
                vlVar.w.obtainMessage(1, vlVar.b).sendToTarget();
                break;
            case 1:
                yp1 yp1Var = ((Toolbar) obj).O;
                w21 w21Var = yp1Var == null ? null : yp1Var.d;
                if (w21Var != null) {
                    w21Var.collapseActionView();
                    break;
                }
                break;
            default:
                v11 v11Var = (v11) obj;
                int i2 = v11Var.a0;
                if (i2 != 2) {
                    if (i2 == 1) {
                        v11Var.U(2);
                        break;
                    }
                } else {
                    v11Var.U(1);
                    break;
                }
                break;
        }
    }
}
