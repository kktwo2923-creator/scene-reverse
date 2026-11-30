package a;

import android.view.Window;

/* loaded from: classes.dex */
public final class px1 extends ox1 {
    @Override // a.fc0
    public final void u(boolean z) {
        if (!z) {
            A(16);
            return;
        }
        Window window = this.e;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        z(16);
    }
}
