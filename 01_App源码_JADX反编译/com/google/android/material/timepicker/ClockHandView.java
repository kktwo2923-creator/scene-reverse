package com.google.android.material.timepicker;

import a.hm;
import a.lb1;
import a.q30;
import a.qt1;
import a.qw;
import a.ys1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
class ClockHandView extends View {
    public final ValueAnimator c;
    public boolean d;
    public final ArrayList e;
    public final int f;
    public final float g;
    public final Paint h;
    public final RectF i;
    public final int j;
    public float k;
    public boolean l;
    public double m;
    public int n;
    public int o;

    public ClockHandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.materialClockStyle);
        this.c = new ValueAnimator();
        this.e = new ArrayList();
        Paint paint = new Paint();
        this.h = paint;
        this.i = new RectF();
        this.o = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.g, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        q30.n1(context, R.attr.motionDurationLong2, 200);
        q30.o1(context, R.attr.motionEasingEmphasizedInterpolator, hm.b);
        this.n = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.j = getResources().getDimensionPixelSize(R.dimen.material_clock_hand_stroke_width);
        this.g = r4.getDimensionPixelSize(R.dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        b(0.0f);
        ViewConfiguration.get(context).getScaledTouchSlop();
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.s(this, 2);
        obtainStyledAttributes.recycle();
    }

    public final int a(int i) {
        return i == 2 ? Math.round(this.n * 0.66f) : this.n;
    }

    public final void b(float f) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c(f);
    }

    public final void c(float f) {
        float f2 = f % 360.0f;
        this.k = f2;
        this.m = Math.toRadians(f2 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float a2 = a(this.o);
        float cos = (((float) Math.cos(this.m)) * a2) + width;
        float sin = (a2 * ((float) Math.sin(this.m))) + height;
        float f3 = this.f;
        this.i.set(cos - f3, sin - f3, cos + f3, sin + f3);
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ClockFaceView clockFaceView = (ClockFaceView) ((qw) it.next());
            if (Math.abs(clockFaceView.H - f2) > 0.001f) {
                clockFaceView.H = f2;
                clockFaceView.h();
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float a2 = a(this.o);
        float cos = (((float) Math.cos(this.m)) * a2) + f;
        float f2 = height;
        float sin = (a2 * ((float) Math.sin(this.m))) + f2;
        Paint paint = this.h;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(cos, sin, this.f, paint);
        double sin2 = Math.sin(this.m);
        paint.setStrokeWidth(this.j);
        canvas.drawLine(f, f2, width + ((int) (Math.cos(this.m) * r12)), height + ((int) (r12 * sin2)), paint);
        canvas.drawCircle(f, f2, this.g, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.c.isRunning()) {
            return;
        }
        b(this.k);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean z3 = false;
        if (actionMasked == 0) {
            this.l = false;
            z = true;
            z2 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            z2 = this.l;
            if (this.d) {
                this.o = ((float) Math.hypot((double) (x - ((float) (getWidth() / 2))), (double) (y - ((float) (getHeight() / 2))))) <= ((float) a(2)) + q30.M(getContext(), 12) ? 2 : 1;
            }
            z = false;
        } else {
            z2 = false;
            z = false;
        }
        boolean z4 = this.l;
        int degrees = (int) Math.toDegrees(Math.atan2(y - (getHeight() / 2), x - (getWidth() / 2)));
        int i = degrees + 90;
        if (i < 0) {
            i = degrees + 450;
        }
        float f = i;
        boolean z5 = this.k != f;
        if (!z || !z5) {
            if (z5 || z2) {
                b(f);
            }
            this.l = z4 | z3;
            return true;
        }
        z3 = true;
        this.l = z4 | z3;
        return true;
    }
}
