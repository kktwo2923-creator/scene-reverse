package a;

import android.view.View;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class pj implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ File d;
    public final /* synthetic */ rj e;
    public final /* synthetic */ wj f;

    public /* synthetic */ pj(File file, rj rjVar, wj wjVar, int i) {
        this.c = i;
        this.d = file;
        this.e = rjVar;
        this.f = wjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        wj wjVar = this.f;
        rj rjVar = this.e;
        File file = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(file, "$file");
                xk1.A(rjVar, "$holder");
                xk1.A(wjVar, "this$0");
                if (!file.exists()) {
                    View view = rjVar.f642a;
                    Toast.makeText(view.getContext(), view.getContext().getString(R.string.file_not_found), 0).show();
                    break;
                } else {
                    wjVar.i = file;
                    Runnable runnable = wjVar.g;
                    xk1.x(runnable);
                    runnable.run();
                    break;
                }
            default:
                xk1.A(file, "$file");
                xk1.A(rjVar, "$holder");
                xk1.A(wjVar, "this$0");
                if (!file.exists()) {
                    View view2 = rjVar.f642a;
                    Toast.makeText(view2.getContext(), view2.getContext().getString(R.string.file_not_found), 0).show();
                    break;
                } else {
                    wjVar.i = file;
                    Runnable runnable2 = wjVar.g;
                    xk1.x(runnable2);
                    runnable2.run();
                    break;
                }
        }
    }
}
