package com.omarea.ui;

import a.nx;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public class UMExpandLayout extends RelativeLayout {
    public final UMExpandLayout c;
    public int d;
    public boolean e;

    public UMExpandLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = this;
        this.e = true;
        post(new nx(14, this));
    }

    public final void a() {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        if (this.e) {
            layoutParams.height = -2;
        } else {
            layoutParams.height = 0;
        }
        this.c.requestLayout();
    }
}
