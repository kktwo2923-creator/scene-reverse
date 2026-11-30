package a;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* loaded from: classes.dex */
public abstract class j0 extends AccessibilityNodeProvider {

    /* renamed from: a, reason: collision with root package name */
    public final of f268a;

    public j0(of ofVar) {
        this.f268a = ofVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
        i0 f = this.f268a.f(i);
        if (f == null) {
            return null;
        }
        return f.f230a;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final List findAccessibilityNodeInfosByText(String str, int i) {
        this.f268a.getClass();
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int i, int i2, Bundle bundle) {
        return this.f268a.j(i, i2, bundle);
    }
}
