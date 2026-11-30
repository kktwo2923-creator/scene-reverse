package com.google.android.material.appbar;

import a.b1;
import android.view.View;

/* loaded from: classes.dex */
public final class d implements b1 {
    public final /* synthetic */ AppBarLayout c;
    public final /* synthetic */ boolean d;

    public d(AppBarLayout appBarLayout, boolean z) {
        this.c = appBarLayout;
        this.d = z;
    }

    @Override // a.b1
    public final boolean d(View view) {
        this.c.setExpanded(this.d);
        return true;
    }
}
