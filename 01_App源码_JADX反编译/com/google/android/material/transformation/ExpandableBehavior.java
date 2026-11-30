package com.google.android.material.transformation;

import a.bt1;
import a.pe0;
import a.pz;
import a.qe0;
import a.qt1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends pz {

    /* renamed from: a, reason: collision with root package name */
    public int f800a = 0;

    public ExpandableBehavior() {
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }

    @Override // a.pz
    public abstract boolean b(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.pz
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (qe0) view2;
        boolean z = ((FloatingActionButton) obj).q.f660a;
        if (z) {
            int i = this.f800a;
            if (i != 0 && i != 2) {
                return false;
            }
        } else if (this.f800a != 1) {
            return false;
        }
        this.f800a = z ? 1 : 2;
        s((View) obj, view, z, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.pz
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        qe0 qe0Var;
        int i2;
        WeakHashMap weakHashMap = qt1.f501a;
        if (!bt1.c(view)) {
            ArrayList k = coordinatorLayout.k(view);
            int size = k.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    qe0Var = null;
                    break;
                }
                View view2 = (View) k.get(i3);
                if (b(view, view2)) {
                    qe0Var = (qe0) view2;
                    break;
                }
                i3++;
            }
            if (qe0Var != null) {
                boolean z = ((FloatingActionButton) qe0Var).q.f660a;
                if (!z ? this.f800a == 1 : !((i2 = this.f800a) != 0 && i2 != 2)) {
                    int i4 = z ? 1 : 2;
                    this.f800a = i4;
                    view.getViewTreeObserver().addOnPreDrawListener(new pe0(this, view, i4, qe0Var));
                }
            }
        }
        return false;
    }

    public abstract void s(View view, View view2, boolean z, boolean z2);
}
