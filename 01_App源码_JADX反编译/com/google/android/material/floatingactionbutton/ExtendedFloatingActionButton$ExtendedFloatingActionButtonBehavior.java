package com.google.android.material.floatingactionbutton;

import a.dl1;
import a.lb1;
import a.pz;
import a.sz;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* loaded from: classes.dex */
public class ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior<T> extends pz {
    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior() {
    }

    public ExtendedFloatingActionButton$ExtendedFloatingActionButtonBehavior(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.h);
        obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.getBoolean(1, true);
        obtainStyledAttributes.recycle();
    }

    @Override // a.pz
    public final /* bridge */ /* synthetic */ boolean a(View view, Rect rect) {
        dl1.y(view);
        throw null;
    }

    @Override // a.pz
    public final void c(sz szVar) {
        if (szVar.h == 0) {
            szVar.h = 80;
        }
    }

    @Override // a.pz
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        dl1.y(view);
        throw null;
    }

    @Override // a.pz
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i) {
        dl1.y(view);
        throw null;
    }
}
