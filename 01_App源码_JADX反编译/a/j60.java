package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class j60 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Runnable d;

    public /* synthetic */ j60(Runnable runnable, int i) {
        this.c = i;
        this.d = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Runnable runnable = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(runnable, "$exitDelete");
                runnable.run();
                break;
            case 1:
                xk1.A(runnable, "$exitDelete");
                runnable.run();
                break;
            default:
                xk1.A(runnable, "$next");
                runnable.run();
                break;
        }
    }
}
