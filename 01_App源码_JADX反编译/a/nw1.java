package a;

import android.view.View;
import android.view.WindowId;

/* loaded from: classes.dex */
public final class nw1 implements ow1 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowId f424a;

    public nw1(View view) {
        this.f424a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nw1) && ((nw1) obj).f424a.equals(this.f424a);
    }

    public final int hashCode() {
        return this.f424a.hashCode();
    }
}
