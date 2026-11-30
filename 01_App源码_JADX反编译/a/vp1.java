package a;

import androidx.appcompat.widget.Toolbar;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class vp1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Toolbar d;

    public /* synthetic */ vp1(Toolbar toolbar, int i) {
        this.c = i;
        this.d = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Toolbar toolbar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                toolbar.o();
                break;
            default:
                yp1 yp1Var = toolbar.O;
                w21 w21Var = yp1Var == null ? null : yp1Var.d;
                if (w21Var != null) {
                    w21Var.collapseActionView();
                    break;
                }
                break;
        }
    }
}
