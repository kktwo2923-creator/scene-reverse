package a;

import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public abstract class k0 extends j0 {
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i) {
        i0 g = this.f268a.g(i);
        if (g == null) {
            return null;
        }
        return g.f230a;
    }
}
