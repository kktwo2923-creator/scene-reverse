package com.omarea.ui.bench;

import a.h81;
import a.kx;
import a.lx;
import a.q30;
import a.rt;
import a.s10;
import a.w81;
import a.xk1;
import a.za0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class CyclesPowerView extends View {
    public final Paint c;
    public final DashPathEffect d;
    public final ArrayList e;
    public final ArrayList f;
    public boolean g;
    public ArrayList h;
    public Bitmap i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CyclesPowerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.c = new Paint();
        this.d = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        new rt();
        this.e = rt.d();
        this.f = new kx(2).d();
        this.h = new ArrayList();
        new h81(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setSamples$lambda$0(CyclesPowerView cyclesPowerView) {
        xk1.A(cyclesPowerView, "this$0");
        cyclesPowerView.b();
    }

    public final void b() {
        q30.K0(q30.b(za0.f763a), null, new s10(this, null), 3);
    }

    public final ArrayList<String[]> getClusters() {
        return this.e;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.f;
    }

    public final boolean getShowFreq() {
        return this.g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.i;
        if (bitmap != null) {
            xk1.x(bitmap);
            if (bitmap.getWidth() == getWidth()) {
                Bitmap bitmap2 = this.i;
                xk1.x(bitmap2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                return;
            }
        }
        b();
    }

    public final void setSamples(ArrayList<w81> arrayList) {
        xk1.A(arrayList, "samples");
        this.h = arrayList;
        post(new lx(20, this));
    }

    public final void setShowFreq(boolean z) {
        this.g = z;
        b();
    }
}
