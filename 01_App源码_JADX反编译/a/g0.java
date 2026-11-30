package a;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;

/* loaded from: classes.dex */
public final class g0 {
    public static final g0 e = new g0(1);
    public static final g0 f = new g0(2);
    public static final g0 g;
    public static final g0 h;
    public static final g0 i;
    public static final g0 j;
    public static final g0 k;
    public static final g0 l;
    public static final g0 m;
    public static final g0 n;

    /* renamed from: a, reason: collision with root package name */
    public final Object f167a;
    public final int b;
    public final Class c;
    public final b1 d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
        new g0(4);
        new g0(8);
        g = new g0(16);
        new g0(32);
        new g0(64);
        new g0(128);
        new g0(256, u0.class);
        new g0(512, u0.class);
        new g0(1024, v0.class);
        new g0(2048, v0.class);
        h = new g0(4096);
        i = new g0(8192);
        new g0(16384);
        new g0(32768);
        new g0(65536);
        new g0(131072, z0.class);
        j = new g0(262144);
        k = new g0(524288);
        l = new g0(1048576);
        new g0(2097152, a1.class);
        int i2 = Build.VERSION.SDK_INT;
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, x0.class);
        m = new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        n = new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new g0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        if (i2 >= 29) {
            accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            accessibilityAction = accessibilityAction14;
        } else {
            accessibilityAction = null;
        }
        new g0(accessibilityAction, R.id.accessibilityActionPageDown, null, null, null);
        new g0(i2 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        if (i2 >= 29) {
            accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            accessibilityAction2 = accessibilityAction13;
        } else {
            accessibilityAction2 = null;
        }
        new g0(accessibilityAction2, R.id.accessibilityActionPageRight, null, null, null);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, y0.class);
        new g0(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, w0.class);
        if (i2 >= 28) {
            accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            accessibilityAction3 = accessibilityAction12;
        } else {
            accessibilityAction3 = null;
        }
        new g0(accessibilityAction3, R.id.accessibilityActionShowTooltip, null, null, null);
        if (i2 >= 28) {
            accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            accessibilityAction4 = accessibilityAction11;
        } else {
            accessibilityAction4 = null;
        }
        new g0(accessibilityAction4, R.id.accessibilityActionHideTooltip, null, null, null);
        new g0(i2 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        if (i2 >= 30) {
            accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            accessibilityAction5 = accessibilityAction10;
        } else {
            accessibilityAction5 = null;
        }
        new g0(accessibilityAction5, R.id.accessibilityActionImeEnter, null, null, null);
        new g0(i2 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        if (i2 >= 32) {
            accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            accessibilityAction6 = accessibilityAction9;
        } else {
            accessibilityAction6 = null;
        }
        new g0(accessibilityAction6, R.id.accessibilityActionDragDrop, null, null, null);
        if (i2 >= 32) {
            accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            accessibilityAction7 = accessibilityAction8;
        } else {
            accessibilityAction7 = null;
        }
        new g0(accessibilityAction7, R.id.accessibilityActionDragCancel, null, null, null);
        new g0(i2 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
    }

    public g0(int i2) {
        this(null, i2, null, null, null);
    }

    public g0(int i2, Class cls) {
        this(null, i2, null, null, cls);
    }

    public g0(Object obj, int i2, String str, b1 b1Var, Class cls) {
        this.b = i2;
        this.d = b1Var;
        if (obj == null) {
            this.f167a = new AccessibilityNodeInfo.AccessibilityAction(i2, str);
        } else {
            this.f167a = obj;
        }
        this.c = cls;
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f167a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        Object obj2 = ((g0) obj).f167a;
        Object obj3 = this.f167a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f167a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String d = i0.d(this.b);
        if (d.equals("ACTION_UNKNOWN")) {
            Object obj = this.f167a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                d = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb.append(d);
        return sb.toString();
    }
}
