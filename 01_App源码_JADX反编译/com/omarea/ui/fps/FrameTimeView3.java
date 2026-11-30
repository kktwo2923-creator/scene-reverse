package com.omarea.ui.fps;

import a.h81;
import a.jr0;
import a.q30;
import a.xk1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.omarea.model.FastStatData;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class FrameTimeView3 extends View {
    public FastStatData c;
    public final Paint d;
    public Bitmap e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameTimeView3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = new FastStatData();
        this.d = new Paint();
        new h81(getContext());
    }

    public final void a() {
        if (getHeight() < 1 || getWidth() < 1) {
            return;
        }
        q30.K0(q30.b(za0.f763a), null, new jr0(this, null), 3);
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.e;
        if (bitmap != null) {
            xk1.x(bitmap);
            if (bitmap.getWidth() == getWidth()) {
                Bitmap bitmap2 = this.e;
                xk1.x(bitmap2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                return;
            }
        }
        a();
    }
}
