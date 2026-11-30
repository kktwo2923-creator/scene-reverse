package com.omarea.ui;

import a.bt;
import a.if1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;

/* loaded from: classes.dex */
public final class CornerScrollView extends ScrollView {
    public boolean c;

    public CornerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!this.c) {
            setOutlineProvider(new if1(bt.l));
            setClipToOutline(true);
            this.c = true;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.c) {
            setOutlineProvider(new if1(bt.l));
            setClipToOutline(true);
            this.c = true;
        }
        super.onViewAdded(view);
    }
}
