package a;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class qt1 {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f501a;
    public static Field b;
    public static boolean c;
    public static final int[] d;
    public static final ts1 e;
    public static final vs1 f;

    static {
        new AtomicInteger(1);
        f501a = null;
        c = false;
        d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        e = new ts1();
        f = new vs1();
    }

    public static av1 a(View view) {
        if (f501a == null) {
            f501a = new WeakHashMap();
        }
        av1 av1Var = (av1) f501a.get(view);
        if (av1Var != null) {
            return av1Var;
        }
        av1 av1Var2 = new av1(view);
        f501a.put(view, av1Var2);
        return av1Var2;
    }

    public static lx1 b(View view, lx1 lx1Var) {
        WindowInsets g = lx1Var.g();
        if (g != null) {
            WindowInsets a2 = ct1.a(view, g);
            if (!a2.equals(g)) {
                return lx1.h(view, a2);
            }
        }
        return lx1Var;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = pt1.d;
        pt1 pt1Var = (pt1) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (pt1Var == null) {
            pt1Var = new pt1();
            pt1Var.f472a = null;
            pt1Var.b = null;
            pt1Var.c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, pt1Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = pt1Var.f472a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = pt1.d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (pt1Var.f472a == null) {
                            pt1Var.f472a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = pt1.d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                pt1Var.f472a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    pt1Var.f472a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
        View a2 = pt1Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (a2 != null && !KeyEvent.isModifierKey(keyCode)) {
                if (pt1Var.b == null) {
                    pt1Var.b = new SparseArray();
                }
                pt1Var.b.put(keyCode, new WeakReference(a2));
            }
        }
        return a2 != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return kt1.a(view);
        }
        if (c) {
            return null;
        }
        if (b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        try {
            Object obj = b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = jt1.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(View view) {
        return Build.VERSION.SDK_INT >= 31 ? mt1.a(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static rx1 h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return lt1.b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new rx1(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (bt1.a(view) != 0 || z) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z ? 32 : 2048);
                bt1.g(obtain, i);
                if (z) {
                    obtain.getText().add(e(view));
                    if (ys1.c(view) == 0) {
                        ys1.s(view, 1);
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            break;
                        }
                        if (ys1.c((View) parent) == 4) {
                            ys1.s(view, 2);
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        bt1.e(view.getParent(), view, view, i);
                        return;
                    } catch (AbstractMethodError e2) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e2);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(obtain2);
            obtain2.setEventType(32);
            bt1.g(obtain2, i);
            obtain2.setSource(view);
            view.onPopulateAccessibilityEvent(obtain2);
            obtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(obtain2);
        }
    }

    public static lx1 j(View view, lx1 lx1Var) {
        WindowInsets g = lx1Var.g();
        if (g != null) {
            WindowInsets b2 = ct1.b(view, g);
            if (!b2.equals(g)) {
                return lx1.h(view, b2);
            }
        }
        return lx1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zy k(View view, zy zyVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + zyVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return mt1.b(view, zyVar);
        }
        i61 i61Var = (i61) view.getTag(R.id.tag_on_receive_content_listener);
        j61 j61Var = e;
        if (i61Var == null) {
            if (view instanceof j61) {
                j61Var = (j61) view;
            }
            return j61Var.a(zyVar);
        }
        zy a2 = ((qo1) i61Var).a(view, zyVar);
        if (a2 == null) {
            return null;
        }
        if (view instanceof j61) {
            j61Var = (j61) view;
        }
        return j61Var.a(a2);
    }

    public static void l(View view, int i) {
        ArrayList f2 = f(view);
        for (int i2 = 0; i2 < f2.size(); i2++) {
            if (((g0) f2.get(i2)).a() == i) {
                f2.remove(i2);
                return;
            }
        }
    }

    public static void m(View view, g0 g0Var, b1 b1Var) {
        if (b1Var == null) {
            l(view, g0Var.a());
            i(view, 0);
            return;
        }
        g0 g0Var2 = new g0(null, g0Var.b, null, b1Var, g0Var.c);
        View.AccessibilityDelegate d2 = d(view);
        w wVar = d2 == null ? null : d2 instanceof u ? ((u) d2).f602a : new w(d2);
        if (wVar == null) {
            wVar = new w();
        }
        o(view, wVar);
        l(view, g0Var2.a());
        f(view).add(g0Var2);
        i(view, 0);
    }

    public static void n(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            kt1.c(view, context, iArr, attributeSet, typedArray, i, 0);
        }
    }

    public static void o(View view, w wVar) {
        if (wVar == null && (d(view) instanceof u)) {
            wVar = new w();
        }
        view.setAccessibilityDelegate(wVar == null ? null : wVar.b);
    }

    public static void p(View view, CharSequence charSequence) {
        new us1(R.id.tag_accessibility_pane_title, 8, 28, 1 == true ? 1 : 0).b(view, charSequence);
        vs1 vs1Var = f;
        if (charSequence == null) {
            vs1Var.c.remove(view);
            view.removeOnAttachStateChangeListener(vs1Var);
            ys1.o(view.getViewTreeObserver(), vs1Var);
        } else {
            vs1Var.c.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(vs1Var);
            if (bt1.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(vs1Var);
            }
        }
    }
}
