package a;

import android.view.accessibility.AccessibilityManager;

/* loaded from: classes.dex */
public abstract class y {
    public static boolean a(AccessibilityManager accessibilityManager, z zVar) {
        return accessibilityManager.addTouchExplorationStateChangeListener(new a0(zVar));
    }

    public static boolean b(AccessibilityManager accessibilityManager, z zVar) {
        return accessibilityManager.removeTouchExplorationStateChangeListener(new a0(zVar));
    }
}
