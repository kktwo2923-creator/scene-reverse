package com.omarea.ui.fps;

import a.h81;
import a.kx;
import a.q30;
import a.rt;
import a.u00;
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
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CpuFrequencyStat extends View {
    public final h81 c;
    public final Paint d;
    public final DashPathEffect e;
    public long f;
    public final rt g;
    public final ArrayList h;
    public final ArrayList i;
    public final ArrayList j;
    public Bitmap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CpuFrequencyStat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.d = new Paint();
        this.e = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
        this.g = new rt();
        ArrayList d = rt.d();
        this.h = d;
        ArrayList arrayList = new ArrayList();
        xk1.z(d, "clusters");
        Iterator it = d.iterator();
        while (it.hasNext()) {
            String[] strArr = (String[]) it.next();
            if (strArr.length > 1) {
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    String str = strArr[i];
                    xk1.x(str);
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                }
            }
        }
        this.i = arrayList;
        this.j = new kx(2).d();
        this.c = new h81(getContext());
    }

    public final void a() {
        if (this.f >= 1 && getWidth() > 0) {
            q30.K0(q30.b(za0.f763a), null, new u00(this, null), 3);
        }
    }

    public final ArrayList<String[]> getClusters() {
        return this.h;
    }

    public final int getColorAccent() {
        return getResources().getColor(R.color.colorAccent);
    }

    public final ArrayList<Integer> getColors() {
        return this.j;
    }

    public final rt getCpuUtils() {
        return this.g;
    }

    public final ArrayList<Integer> getExcludedCores() {
        return this.i;
    }

    public final long getSessionId() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        Bitmap bitmap = this.k;
        if (bitmap != null) {
            xk1.x(bitmap);
            if (bitmap.getWidth() == getWidth()) {
                Bitmap bitmap2 = this.k;
                xk1.x(bitmap2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                return;
            }
        }
        a();
    }

    public final void setSessionId(long j) {
        if (this.f != j) {
            this.f = j;
            this.k = null;
            invalidate();
        }
    }
}
