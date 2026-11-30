package com.omarea.ui.fps;

import a.gr0;
import a.h81;
import a.q30;
import a.xk1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class FrameTimeView2 extends View {
    public ArrayList c;
    public Double d;
    public final Paint e;
    public Bitmap f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameTimeView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = new ArrayList();
        this.d = Double.valueOf(0.0d);
        this.e = new Paint();
        new h81(getContext());
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.getWidth() != getWidth()) {
            q30.K0(q30.b(za0.f763a), null, new gr0(this, null), 3);
            return;
        }
        Bitmap bitmap2 = this.f;
        xk1.x(bitmap2);
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
    }
}
