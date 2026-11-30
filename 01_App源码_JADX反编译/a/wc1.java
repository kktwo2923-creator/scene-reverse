package a;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class wc1 extends w {
    public final xc1 d;
    public final WeakHashMap e = new WeakHashMap();

    public wc1(xc1 xc1Var) {
        this.d = xc1Var;
    }

    @Override // a.w
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        w wVar = (w) this.e.get(view);
        return wVar != null ? wVar.a(view, accessibilityEvent) : this.f668a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // a.w
    public final of b(View view) {
        w wVar = (w) this.e.get(view);
        return wVar != null ? wVar.b(view) : super.b(view);
    }

    @Override // a.w
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        w wVar = (w) this.e.get(view);
        if (wVar != null) {
            wVar.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        xc1 xc1Var = this.d;
        boolean P = xc1Var.d.P();
        AccessibilityNodeInfo accessibilityNodeInfo = i0Var.f230a;
        View.AccessibilityDelegate accessibilityDelegate = this.f668a;
        if (!P) {
            RecyclerView recyclerView = xc1Var.d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().g0(view, i0Var);
                w wVar = (w) this.e.get(view);
                if (wVar != null) {
                    wVar.d(view, i0Var);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // a.w
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        w wVar = (w) this.e.get(view);
        if (wVar != null) {
            wVar.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // a.w
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        w wVar = (w) this.e.get(viewGroup);
        return wVar != null ? wVar.f(viewGroup, view, accessibilityEvent) : this.f668a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // a.w
    public final boolean g(View view, int i, Bundle bundle) {
        xc1 xc1Var = this.d;
        if (!xc1Var.d.P()) {
            RecyclerView recyclerView = xc1Var.d;
            if (recyclerView.getLayoutManager() != null) {
                w wVar = (w) this.e.get(view);
                if (wVar != null) {
                    if (wVar.g(view, i, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i, bundle)) {
                    return true;
                }
                lc1 lc1Var = recyclerView.getLayoutManager().d.e;
                return false;
            }
        }
        return super.g(view, i, bundle);
    }

    @Override // a.w
    public final void h(View view, int i) {
        w wVar = (w) this.e.get(view);
        if (wVar != null) {
            wVar.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // a.w
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        w wVar = (w) this.e.get(view);
        if (wVar != null) {
            wVar.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
