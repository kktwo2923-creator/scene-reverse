package a;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class se0 extends w {
    public static final Rect n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final fc0 o = new fc0(6, (Object) null);
    public static final fc0 p = new fc0(7, (Object) null);
    public final AccessibilityManager h;
    public final View i;
    public re0 j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final int[] g = new int[2];
    public int k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public se0(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view;
        this.h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = qt1.f501a;
        if (ys1.c(view) == 0) {
            ys1.s(view, 1);
        }
    }

    @Override // a.w
    public final of b(View view) {
        if (this.j == null) {
            this.j = new re0(this);
        }
        return this.j;
    }

    @Override // a.w
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
    }

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        View.AccessibilityDelegate accessibilityDelegate = this.f668a;
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = ((dw) this).q;
        accessibilityNodeInfo.setCheckable(chip.d());
        accessibilityNodeInfo.setClickable(chip.isClickable());
        i0Var.g(chip.getAccessibilityClassName());
        accessibilityNodeInfo.setText(chip.getText());
    }

    public final boolean j(int i) {
        if (this.l != i) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        dw dwVar = (dw) this;
        if (i == 1) {
            Chip chip = dwVar.q;
            chip.o = false;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final i0 k(int i) {
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
        i0 i0Var = new i0(obtain);
        obtain.setEnabled(true);
        obtain.setFocusable(true);
        i0Var.g("android.view.View");
        Rect rect = n;
        obtain.setBoundsInParent(rect);
        obtain.setBoundsInScreen(rect);
        i0Var.b = -1;
        View view = this.i;
        obtain.setParent(view);
        o(i, i0Var);
        if (i0Var.f() == null && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.e;
        i0Var.e(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = obtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        obtain.setPackageName(view.getContext().getPackageName());
        i0Var.c = i;
        obtain.setSource(view, i);
        if (this.k == i) {
            obtain.setAccessibilityFocused(true);
            i0Var.a(128);
        } else {
            obtain.setAccessibilityFocused(false);
            i0Var.a(64);
        }
        boolean z = this.l == i;
        if (z) {
            i0Var.a(2);
        } else if (obtain.isFocusable()) {
            i0Var.a(1);
        }
        obtain.setFocused(z);
        int[] iArr = this.g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.d;
        obtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            i0Var.e(rect3);
            if (i0Var.b != -1) {
                i0 i0Var2 = new i0(AccessibilityNodeInfo.obtain());
                for (int i2 = i0Var.b; i2 != -1; i2 = i0Var2.b) {
                    i0Var2.b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = i0Var2.f230a;
                    accessibilityNodeInfo.setParent(view, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i2, i0Var2);
                    i0Var2.e(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = i0Var.f230a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            View view2 = (View) parent;
                            if (view2.getAlpha() <= 0.0f || view2.getVisibility() != 0) {
                                break;
                            }
                            parent = view2.getParent();
                        } else if (parent != null) {
                            accessibilityNodeInfo2.setVisibleToUser(true);
                        }
                    }
                }
            }
        }
        return i0Var;
    }

    public abstract void l(ArrayList arrayList);

    /* JADX WARN: Removed duplicated region for block: B:26:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(int i, Rect rect) {
        int i2;
        int i3;
        Object obj;
        i0 i0Var;
        int i4;
        int i5;
        int i6;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        il1 il1Var = new il1();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            il1Var.d(((Integer) arrayList.get(i7)).intValue(), k(((Integer) arrayList.get(i7)).intValue()));
        }
        int i8 = this.l;
        int i9 = Integer.MIN_VALUE;
        i0 i0Var2 = i8 == Integer.MIN_VALUE ? null : (i0) il1Var.c(i8, null);
        fc0 fc0Var = o;
        fc0 fc0Var2 = p;
        View view = this.i;
        if (i == 1 || i == 2) {
            i2 = 0;
            i3 = -1;
            WeakHashMap weakHashMap = qt1.f501a;
            boolean z = zs1.d(view) == 1;
            fc0Var2.getClass();
            int i10 = il1Var.e;
            ArrayList arrayList2 = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList2.add((i0) il1Var.d[i11]);
            }
            Collections.sort(arrayList2, new vk0(z, fc0Var));
            if (i == 1) {
                int size = arrayList2.size();
                if (i0Var2 != null) {
                    size = arrayList2.indexOf(i0Var2);
                }
                int i12 = size - 1;
                if (i12 >= 0) {
                    obj = arrayList2.get(i12);
                    i0Var = (i0) obj;
                }
                obj = null;
                i0Var = (i0) obj;
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int lastIndexOf = (i0Var2 == null ? -1 : arrayList2.lastIndexOf(i0Var2)) + 1;
                if (lastIndexOf < size2) {
                    obj = arrayList2.get(lastIndexOf);
                    i0Var = (i0) obj;
                }
                obj = null;
                i0Var = (i0) obj;
            }
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i13 = this.l;
            if (i13 != Integer.MIN_VALUE) {
                n(i13).e(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = view.getWidth();
                int height = view.getHeight();
                if (i == 17) {
                    i3 = -1;
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    i3 = -1;
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                    i3 = -1;
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                    i3 = -1;
                }
                Rect rect3 = new Rect(rect2);
                if (i != 17) {
                    i2 = 0;
                    rect3.offset(rect2.width() + 1, 0);
                } else if (i == 33) {
                    i2 = 0;
                    rect3.offset(0, rect2.height() + 1);
                } else if (i == 66) {
                    i2 = 0;
                    rect3.offset(-(rect2.width() + 1), 0);
                } else {
                    if (i != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i2 = 0;
                    rect3.offset(0, -(rect2.height() + 1));
                }
                fc0Var2.getClass();
                i5 = il1Var.e;
                Rect rect4 = new Rect();
                i0Var = null;
                for (i6 = i2; i6 < i5; i6++) {
                    i0 i0Var3 = (i0) il1Var.d[i6];
                    if (i0Var3 != i0Var2) {
                        fc0Var.getClass();
                        i0Var3.e(rect4);
                        if (q30.B0(i, rect2, rect4)) {
                            if (q30.B0(i, rect2, rect3) && !q30.f(i, rect2, rect4, rect3)) {
                                if (!q30.f(i, rect2, rect3, rect4)) {
                                    int N0 = q30.N0(i, rect2, rect4);
                                    int O0 = q30.O0(i, rect2, rect4);
                                    int i14 = (O0 * O0) + (N0 * 13 * N0);
                                    int N02 = q30.N0(i, rect2, rect3);
                                    int O02 = q30.O0(i, rect2, rect3);
                                    if (i14 >= (O02 * O02) + (N02 * 13 * N02)) {
                                    }
                                }
                            }
                            rect3.set(rect4);
                            i0Var = i0Var3;
                        }
                    }
                }
            }
            i3 = -1;
            Rect rect32 = new Rect(rect2);
            if (i != 17) {
            }
            fc0Var2.getClass();
            i5 = il1Var.e;
            Rect rect42 = new Rect();
            i0Var = null;
            while (i6 < i5) {
            }
        }
        i0 i0Var4 = i0Var;
        if (i0Var4 != null) {
            int i15 = i2;
            while (true) {
                if (i15 >= il1Var.e) {
                    i4 = i3;
                    break;
                }
                if (il1Var.d[i15] == i0Var4) {
                    i4 = i15;
                    break;
                }
                i15++;
            }
            i9 = il1Var.c[i4];
        }
        return p(i9);
    }

    public final i0 n(int i) {
        if (i != -1) {
            return k(i);
        }
        View view = this.i;
        AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain(view);
        i0 i0Var = new i0(obtain);
        WeakHashMap weakHashMap = qt1.f501a;
        view.onInitializeAccessibilityNodeInfo(obtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (obtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            i0Var.f230a.addChild(view, ((Integer) arrayList.get(i2)).intValue());
        }
        return i0Var;
    }

    public abstract void o(int i, i0 i0Var);

    public final boolean p(int i) {
        int i2;
        View view = this.i;
        if ((!view.isFocused() && !view.requestFocus()) || (i2 = this.l) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.l = i;
        dw dwVar = (dw) this;
        if (i == 1) {
            Chip chip = dwVar.q;
            chip.o = true;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final void q(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent obtain;
        if (i == Integer.MIN_VALUE || !this.h.isEnabled() || (parent = (view = this.i).getParent()) == null) {
            return;
        }
        if (i != -1) {
            obtain = AccessibilityEvent.obtain(i2);
            i0 n2 = n(i);
            obtain.getText().add(n2.f());
            AccessibilityNodeInfo accessibilityNodeInfo = n2.f230a;
            obtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            obtain.setScrollable(accessibilityNodeInfo.isScrollable());
            obtain.setPassword(accessibilityNodeInfo.isPassword());
            obtain.setEnabled(accessibilityNodeInfo.isEnabled());
            obtain.setChecked(accessibilityNodeInfo.isChecked());
            if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            obtain.setClassName(accessibilityNodeInfo.getClassName());
            n0.a(obtain, view, i);
            obtain.setPackageName(view.getContext().getPackageName());
        } else {
            obtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(obtain);
        }
        parent.requestSendAccessibilityEvent(view, obtain);
    }
}
