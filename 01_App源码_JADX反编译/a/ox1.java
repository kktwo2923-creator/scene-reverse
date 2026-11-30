package a;

import android.view.Window;

/* loaded from: classes.dex */
public abstract class ox1 extends nx1 {
    @Override // a.fc0
    public final void v(boolean z) {
        if (!z) {
            A(8192);
            return;
        }
        Window window = this.e;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        z(8192);
    }
}
