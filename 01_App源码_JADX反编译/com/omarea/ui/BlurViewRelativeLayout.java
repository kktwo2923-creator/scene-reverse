package com.omarea.ui;

import a.bt;
import a.xk1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes.dex */
public final class BlurViewRelativeLayout extends RelativeLayout {
    public final bt c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurViewRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.c = new bt(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.c.b();
        super.computeScroll();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.dispatchDraw(canvas);
        if (bt.f != null) {
            Paint paint = bt.k;
            float strokeWidth = paint.getStrokeWidth() / 2;
            float f = bt.l;
            canvas.drawRoundRect(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, f, f, paint);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!this.d) {
            this.c.a();
            this.d = true;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.c.b();
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.d) {
            this.c.a();
            this.d = true;
        }
        super.onViewAdded(view);
    }
}
