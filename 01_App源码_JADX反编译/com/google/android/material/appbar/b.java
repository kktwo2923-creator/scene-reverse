package com.google.android.material.appbar;

import a.i0;
import a.w;
import android.view.View;
import android.widget.ScrollView;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public final class b extends w {
    public final /* synthetic */ AppBarLayout.BaseBehavior d;

    public b(AppBarLayout.BaseBehavior baseBehavior) {
        this.d = baseBehavior;
    }

    @Override // a.w
    public final void d(View view, i0 i0Var) {
        this.f668a.onInitializeAccessibilityNodeInfo(view, i0Var.f230a);
        i0Var.h(this.d.o);
        i0Var.g(ScrollView.class.getName());
    }
}
