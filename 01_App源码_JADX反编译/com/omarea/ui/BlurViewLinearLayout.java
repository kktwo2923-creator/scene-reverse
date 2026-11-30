package com.omarea.ui;

import a.bt;
import a.xk1;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class BlurViewLinearLayout extends LinearLayout {
    public float c;
    public final bt d;
    public boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurViewLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        Bitmap bitmap = bt.f;
        this.c = bt.l;
        this.d = new bt(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.d.b();
        super.computeScroll();
    }

    public final float getBorderRadius() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        if (!this.e) {
            this.d.a();
            this.e = true;
        }
        super.onAttachedToWindow();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        if (bt.f != null) {
            Paint paint = bt.k;
            float strokeWidth = paint.getStrokeWidth() / 2;
            float f = this.c;
            canvas.drawRoundRect(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, f, f, paint);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        this.d.b();
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.e) {
            this.d.a();
            this.e = true;
        }
        super.onViewAdded(view);
    }

    public final void setBorderRadius(float f) {
        this.c = f;
    }
}
