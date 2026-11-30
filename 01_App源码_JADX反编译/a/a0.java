package a;

import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class a0 implements AccessibilityManager.TouchExplorationStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final z f9a;

    public a0(z zVar) {
        this.f9a = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return this.f9a.equals(((a0) obj).f9a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9a.hashCode();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        cc0 cc0Var = (cc0) ((l6) this.f9a).c;
        AutoCompleteTextView autoCompleteTextView = cc0Var.h;
        if (autoCompleteTextView == null || autoCompleteTextView.getInputType() != 0) {
            return;
        }
        int i = z ? 2 : 1;
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.s(cc0Var.d, i);
    }
}
