package a;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class w {
    public static final View.AccessibilityDelegate c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f668a;
    public final u b;

    public w() {
        this(c);
    }

    public w(View.AccessibilityDelegate accessibilityDelegate) {
        this.f668a = accessibilityDelegate;
        this.b = new u(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f668a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public of b(View view) {
        AccessibilityNodeProvider a2 = v.a(this.f668a, view);
        if (a2 != null) {
            return new of(a2);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f668a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, i0 i0Var) {
        this.f668a.onInitializeAccessibilityNodeInfo(view, i0Var.f230a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f668a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f668a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean g(View view, int i, Bundle bundle) {
        boolean z;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.emptyList();
        }
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                break;
            }
            g0 g0Var = (g0) list.get(i2);
            if (g0Var.a() == i) {
                b1 b1Var = g0Var.d;
                if (b1Var != null) {
                    Class cls = g0Var.c;
                    if (cls != null) {
                        try {
                            dl1.t(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                            throw null;
                        } catch (Exception e) {
                            Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls.getName()), e);
                        }
                    }
                    z = b1Var.d(view);
                }
            } else {
                i2++;
            }
        }
        z = false;
        if (!z) {
            z = v.b(this.f668a, view, i, bundle);
        }
        if (z || i != R.id.accessibility_action_clickable_span || bundle == null) {
            return z;
        }
        int i3 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i3)) != null && (clickableSpan = (ClickableSpan) weakReference.get()) != null) {
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            ClickableSpan[] clickableSpanArr = text instanceof Spanned ? (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class) : null;
            int i4 = 0;
            while (true) {
                if (clickableSpanArr == null || i4 >= clickableSpanArr.length) {
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i4])) {
                    clickableSpan.onClick(view);
                    z2 = true;
                    break;
                }
                i4++;
            }
        }
        return z2;
    }

    public void h(View view, int i) {
        this.f668a.sendAccessibilityEvent(view, i);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f668a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
