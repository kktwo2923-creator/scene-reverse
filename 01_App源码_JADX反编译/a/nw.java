package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SearchInput;

/* loaded from: classes.dex */
public final /* synthetic */ class nw implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f423a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nw(int i, Object obj) {
        this.f423a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int i = this.f423a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                pw pwVar = (pw) obj;
                pwVar.t(pwVar.u());
                break;
            case 1:
                cc0 cc0Var = (cc0) obj;
                cc0Var.l = z;
                cc0Var.q();
                if (!z) {
                    cc0Var.t(false);
                    cc0Var.m = false;
                    break;
                }
                break;
            default:
                SearchInput searchInput = (SearchInput) obj;
                int i2 = SearchInput.m;
                xk1.A(searchInput, "this$0");
                if (!z && searchInput.i && !searchInput.j) {
                    searchInput.b();
                    break;
                }
                break;
        }
    }
}
