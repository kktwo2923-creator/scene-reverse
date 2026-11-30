package a;

import androidx.appcompat.widget.SearchView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class zi1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ SearchView d;

    public /* synthetic */ zi1(SearchView searchView, int i) {
        this.c = i;
        this.d = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        SearchView searchView = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                searchView.u();
                break;
            default:
                i10 i10Var = searchView.Q;
                if (i10Var instanceof em1) {
                    i10Var.b(null);
                    break;
                }
                break;
        }
    }
}
