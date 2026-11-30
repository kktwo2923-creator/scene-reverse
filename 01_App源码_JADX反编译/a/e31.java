package a;

import android.widget.PopupWindow;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class e31 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e31(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((g31) obj).c();
                break;
            default:
                ((t81) obj).getClass();
                break;
        }
    }
}
