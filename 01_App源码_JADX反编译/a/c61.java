package a;

import android.window.OnBackInvokedCallback;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class c61 implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c61(int i, Object obj) {
        this.f69a = i;
        this.b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        switch (this.f69a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((Runnable) this.b).run();
                break;
            case 1:
                ((Runnable) this.b).run();
                break;
            default:
                ((nn) this.b).G();
                break;
        }
    }
}
