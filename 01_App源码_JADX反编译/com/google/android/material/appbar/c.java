package com.google.android.material.appbar;

import a.b1;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes.dex */
public final class c implements b1 {
    public final /* synthetic */ CoordinatorLayout c;
    public final /* synthetic */ AppBarLayout d;
    public final /* synthetic */ View e;
    public final /* synthetic */ int f;
    public final /* synthetic */ AppBarLayout.BaseBehavior g;

    public c(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        this.g = baseBehavior;
        this.c = coordinatorLayout;
        this.d = appBarLayout;
        this.e = view;
        this.f = i;
    }

    @Override // a.b1
    public final boolean d(View view) {
        this.g.A(this.c, this.d, this.e, this.f, new int[]{0, 0});
        return true;
    }
}
