package com.omarea.common.ui;

import a.ud0;
import a.wr0;
import a.xk1;
import a.zb0;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import java.util.List;

/* loaded from: classes.dex */
public final class TickSlider extends View {
    public static final /* synthetic */ int B = 0;
    public ValueAnimator A;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final int l;
    public final int m;
    public final int n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public List w;
    public int x;
    public wr0 y;
    public float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        float f = getResources().getDisplayMetrics().density;
        float f2 = 5 * f;
        this.c = f2;
        this.d = 5.5f * f;
        this.e = 3.5f * f;
        float f3 = 12 * f;
        this.f = f3;
        this.g = 7.5f * f;
        this.h = f2;
        this.i = f2;
        this.j = 0.65f;
        this.k = f3;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.colorAccent, R.attr.textColorSecondary});
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…ColorSecondary\n        ))");
        int color = obtainStyledAttributes.getColor(0, -12627531);
        this.l = color;
        this.m = -1333755776;
        obtainStyledAttributes.recycle();
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        int i = z ? -16777216 : -1;
        int i2 = z ? -12434878 : -2499100;
        int i3 = z ? -12828600 : -2038545;
        this.n = b(0.42f, i, color);
        Paint paint = new Paint(1);
        paint.setColor(i3);
        this.o = paint;
        this.p = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setColor(i2);
        this.q = paint2;
        this.r = new Paint(1);
        Paint paint3 = new Paint(1);
        paint3.setColor(i);
        this.s = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(color);
        this.t = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(i);
        this.u = paint5;
        Paint paint6 = new Paint(1);
        paint6.setTextSize(f * 11);
        paint6.setTextAlign(Paint.Align.CENTER);
        this.v = paint6;
        this.w = ud0.c;
        this.z = 1.0f;
    }

    public static int b(float f, int i, int i2) {
        float f2 = 1 - f;
        return Color.rgb(xk1.m1((Color.red(i2) * f) + (Color.red(i) * f2)), xk1.m1((Color.green(i2) * f) + (Color.green(i) * f2)), xk1.m1((Color.blue(i2) * f) + (Color.blue(i) * f2)));
    }

    private final float getTrackY() {
        return getPaddingTop() + this.k;
    }

    public final void a(float f) {
        ValueAnimator valueAnimator;
        if (this.z != f || ((valueAnimator = this.A) != null && valueAnimator.isRunning())) {
            ValueAnimator valueAnimator2 = this.A;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.z, f);
            ofFloat.setDuration(150L);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat.addUpdateListener(new zb0(2, this));
            ofFloat.start();
            this.A = ofFloat;
        }
    }

    public final float c(float f) {
        float paddingLeft = getPaddingLeft();
        float f2 = this.k;
        float f3 = paddingLeft + f2;
        return this.w.size() <= 1 ? f3 : (((((getWidth() - getPaddingRight()) - f2) - f3) * f) / (this.w.size() - 1)) + f3;
    }

    public final void d(float f) {
        int size = this.w.size();
        float paddingLeft = getPaddingLeft();
        float f2 = this.k;
        float f3 = paddingLeft + f2;
        int i = size - 1;
        int F = xk1.F(xk1.m1(xk1.E((f - f3) / (((getWidth() - getPaddingRight()) - f2) - f3), 0.0f, 1.0f) * i), 0, i);
        if (F != this.x) {
            setSelectedIndex(F);
            performHapticFeedback(4);
        }
    }

    public final List<String> getOptions() {
        return this.w;
    }

    public final int getSelectedIndex() {
        return this.x;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        int i;
        xk1.A(canvas, "canvas");
        int size = this.w.size();
        if (size == 0) {
            return;
        }
        float trackY = getTrackY();
        float c = c(this.x);
        float c2 = c(0.0f);
        float f = this.i;
        float f2 = c2 - f;
        float paddingLeft = getPaddingLeft();
        float f3 = f2 < paddingLeft ? paddingLeft : f2;
        float c3 = c(size - 1) + f;
        float width = getWidth() - getPaddingRight();
        float f4 = c3 > width ? width : c3;
        float f5 = this.c / 2;
        float f6 = trackY - f5;
        float f7 = f5 + trackY;
        canvas.drawRoundRect(f3, f6, f4, f7, f5, f5, this.o);
        if (c > f3) {
            Paint paint2 = this.p;
            float f8 = f3;
            paint2.setShader(new LinearGradient(f8, trackY, c, trackY, this.n, this.l, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(f8, f6, c, f7, f5, f5, paint2);
        }
        int i2 = 0;
        while (true) {
            paint = this.u;
            i = this.l;
            if (i2 >= size) {
                break;
            }
            if (i2 != this.x) {
                float c4 = c(i2);
                int i3 = this.x;
                float f9 = this.e;
                float f10 = this.d;
                if (i2 < i3) {
                    float E = c > f3 ? xk1.E((c4 - f3) / (c - f3), 0.0f, 1.0f) : 0.0f;
                    Paint paint3 = this.r;
                    paint3.setColor(b(E, this.n, i));
                    canvas.drawCircle(c4, trackY, f10, paint3);
                    canvas.drawCircle(c4, trackY, f9, this.s);
                } else {
                    canvas.drawCircle(c4, trackY, f10, this.q);
                    canvas.drawCircle(c4, trackY, f9, paint);
                }
            }
            i2++;
        }
        Paint paint4 = this.t;
        paint4.setAlpha(xk1.m1(this.z * 255));
        canvas.drawCircle(c, trackY, this.f, paint4);
        canvas.drawCircle(c, trackY, this.g, paint);
        Paint paint5 = this.v;
        float f11 = ((trackY + this.k) + this.h) - paint5.getFontMetrics().ascent;
        int i4 = 0;
        while (i4 < size) {
            boolean z = i4 == this.x;
            paint5.setColor(z ? i : this.m);
            paint5.setFakeBoldText(z);
            canvas.drawText((String) this.w.get(i4), c(i4), f11, paint5);
            i4++;
        }
        paint5.setFakeBoldText(false);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Paint.FontMetrics fontMetrics = this.v.getFontMetrics();
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i), (int) Math.ceil((fontMetrics.descent - fontMetrics.ascent) + (this.k * 2) + getPaddingBottom() + getPaddingTop() + this.h));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (!isEnabled() || this.w.size() < 2) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            d(motionEvent.getX());
            a(this.j);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                d(motionEvent.getX());
                return true;
            }
            if (actionMasked != 3) {
                return super.onTouchEvent(motionEvent);
            }
        }
        ViewParent parent2 = getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        a(1.0f);
        if (motionEvent.getActionMasked() == 1) {
            d(motionEvent.getX());
            super.performClick();
            wr0 wr0Var = this.y;
            if (wr0Var != null) {
                wr0Var.i(Integer.valueOf(this.x));
            }
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        return super.performClick();
    }

    public final void setOnSelect(wr0 wr0Var) {
        this.y = wr0Var;
    }

    public final void setOptions(List<String> list) {
        xk1.A(list, "value");
        this.w = list;
        if (this.x >= list.size()) {
            setSelectedIndex(list.isEmpty() ? 0 : list.size() - 1);
        }
        requestLayout();
        invalidate();
    }

    public final void setSelectedIndex(int i) {
        this.x = this.w.isEmpty() ? 0 : xk1.F(i, 0, this.w.size() - 1);
        invalidate();
    }
}
