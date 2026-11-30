package com.omarea.ui;

import a.bt;
import a.xk1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class BlurViewRecyclerView extends RecyclerView {
    public final bt N0;
    public boolean O0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurViewRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.N0 = new bt(this);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.N0.b();
        super.computeScroll();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.O0) {
            return;
        }
        this.N0.a();
        this.O0 = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        if (bt.f != null) {
            Paint paint = bt.k;
            float strokeWidth = paint.getStrokeWidth() / 2;
            float f = bt.l;
            canvas.drawRoundRect(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth, f, f, paint);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.N0.b();
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (!this.O0) {
            this.N0.a();
            this.O0 = true;
        }
        super.onViewAdded(view);
    }
}
