package com.omarea.ui;

import a.bt;
import a.cb1;
import a.if1;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class CornerView extends FrameLayout {
    public float c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CornerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        Bitmap bitmap = bt.f;
        float f = bt.l;
        this.c = f;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, cb1.f74a);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…, R.styleable.CornerView)");
        setCornerRadius(obtainStyledAttributes.getDimension(0, f));
        obtainStyledAttributes.recycle();
    }

    public final float getCornerRadius() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!this.d) {
            setOutlineProvider(new if1(this.c));
            setClipToOutline(true);
            this.d = true;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.d) {
            setOutlineProvider(new if1(this.c));
            setClipToOutline(true);
            this.d = true;
        }
        super.onViewAdded(view);
    }

    public final void setCornerRadius(float f) {
        this.c = f;
        if (this.d) {
            setOutlineProvider(new if1(f));
            invalidateOutline();
        }
    }
}
