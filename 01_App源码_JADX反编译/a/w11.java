package a;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class w11 extends w {
    public final /* synthetic */ Object d;

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.f668a;
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(null);
    }
}
