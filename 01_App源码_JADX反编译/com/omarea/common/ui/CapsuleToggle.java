package com.omarea.common.ui;

import a.bb1;
import a.dl1;
import a.mw;
import a.sq;
import a.wr0;
import a.xk1;
import a.zb0;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.omarea.vtools.R;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class CapsuleToggle extends View {
    public static final /* synthetic */ int x = 0;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final RectF f;
    public final RectF g;
    public final Path h;
    public final ArgbEvaluator i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public String o;
    public String p;
    public long q;
    public List r;
    public float s;
    public int t;
    public ValueAnimator u;
    public wr0 v;
    public wr0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleToggle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xk1.A(context, "context");
        this.c = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        paint2.setTextAlign(Paint.Align.CENTER);
        this.e = paint2;
        this.f = new RectF();
        this.g = new RectF();
        this.h = new Path();
        this.i = new ArgbEvaluator();
        this.j = -1447442;
        this.k = -14935010;
        this.l = -1;
        this.m = -7697778;
        this.n = -14935010;
        this.o = "";
        this.p = "";
        this.q = 200L;
        setClickable(true);
        setFocusable(true);
        paint2.setTextSize(TypedValue.applyDimension(2, 13.0f, getResources().getDisplayMetrics()));
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.colorAccent});
        xk1.z(obtainStyledAttributes, "context.theme.obtainStyl…mpat.R.attr.colorAccent))");
        setTrackColorOn(obtainStyledAttributes.getColor(0, this.k));
        obtainStyledAttributes.recycle();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, bb1.f43a);
            xk1.z(obtainStyledAttributes2, "context.obtainStyledAttr….styleable.CapsuleToggle)");
            setTrackColorOff(obtainStyledAttributes2.getColor(10, this.j));
            setTrackColorOn(obtainStyledAttributes2.getColor(11, this.k));
            setThumbColor(obtainStyledAttributes2.getColor(9, this.l));
            this.q = obtainStyledAttributes2.getInteger(0, (int) this.q);
            String string = obtainStyledAttributes2.getString(6);
            setTextLeft(string == null ? "" : string);
            String string2 = obtainStyledAttributes2.getString(7);
            setTextRight(string2 != null ? string2 : "");
            int resourceId = obtainStyledAttributes2.getResourceId(2, 0);
            if (resourceId != 0) {
                String[] stringArray = getResources().getStringArray(resourceId);
                xk1.z(stringArray, "resources.getStringArray(optionsRes)");
                this.r = sq.n2(stringArray);
            }
            paint2.setTextSize(obtainStyledAttributes2.getDimension(8, paint2.getTextSize()));
            setTextColor(obtainStyledAttributes2.getColor(4, this.m));
            setTextColorActive(obtainStyledAttributes2.getColor(5, this.n));
            boolean z = obtainStyledAttributes2.getBoolean(1, false);
            this.t = z ? 1 : 0;
            this.t = xk1.F(obtainStyledAttributes2.getInteger(3, z ? 1 : 0), 0, getStateCount() - 1);
            obtainStyledAttributes2.recycle();
        }
        this.s = this.t;
        paint.setColor(this.l);
        d();
        setOnClickListener(new mw(3, this));
    }

    public static void a(CapsuleToggle capsuleToggle) {
        xk1.A(capsuleToggle, "this$0");
        if (capsuleToggle.getStateCount() <= 2) {
            int stateCount = (capsuleToggle.t + 1) % capsuleToggle.getStateCount();
            capsuleToggle.c(stateCount, true);
            wr0 wr0Var = capsuleToggle.w;
            if (wr0Var != null) {
                wr0Var.i(Integer.valueOf(stateCount));
            }
            wr0 wr0Var2 = capsuleToggle.v;
            if (wr0Var2 != null) {
                wr0Var2.i(Boolean.valueOf(stateCount == 1));
            }
            capsuleToggle.performHapticFeedback(1);
        }
    }

    private final boolean getHasText() {
        if (getOptions().size() >= 2) {
            List<String> options = getOptions();
            if (!(options instanceof Collection) || !options.isEmpty()) {
                Iterator<T> it = options.iterator();
                while (it.hasNext()) {
                    if (((String) it.next()).length() > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final int getStateCount() {
        if (getHasText()) {
            return Math.max(getOptions().size(), 2);
        }
        return 2;
    }

    public final void b(float f) {
        if ((getWidth() - getPaddingLeft()) - getPaddingRight() <= 0) {
            return;
        }
        int F = xk1.F((int) ((f - getPaddingLeft()) / (r0 / r1)), 0, getOptions().size() - 1);
        if (F != this.t) {
            c(F, true);
            wr0 wr0Var = this.w;
            if (wr0Var != null) {
                wr0Var.i(Integer.valueOf(F));
            }
            wr0 wr0Var2 = this.v;
            if (wr0Var2 != null) {
                wr0Var2.i(Boolean.valueOf(F == 1));
            }
            performHapticFeedback(1);
        }
    }

    public final void c(int i, boolean z) {
        int F = xk1.F(i, 0, getStateCount() - 1);
        if (F == this.t) {
            ValueAnimator valueAnimator = this.u;
            if (valueAnimator == null) {
                return;
            }
            xk1.x(valueAnimator);
            if (!valueAnimator.isRunning()) {
                return;
            }
        }
        this.t = F;
        float f = F;
        ValueAnimator valueAnimator2 = this.u;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (!z || getWidth() == 0) {
            this.s = f;
            d();
            invalidate();
            this.u = null;
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f);
        ofFloat.setDuration((long) (Math.abs(f - this.s) * this.q));
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new zb0(1, this));
        ofFloat.start();
        this.u = ofFloat;
    }

    public final void d() {
        int intValue;
        if (getHasText()) {
            intValue = this.j;
        } else {
            Object evaluate = this.i.evaluate(this.s, Integer.valueOf(this.j), Integer.valueOf(this.k));
            xk1.y(evaluate, "null cannot be cast to non-null type kotlin.Int");
            intValue = ((Integer) evaluate).intValue();
        }
        this.c.setColor(intValue);
    }

    public final long getAnimationDuration() {
        return this.q;
    }

    public final List<String> getOptions() {
        List<String> list = this.r;
        return list == null ? xk1.E0(this.o, this.p) : list;
    }

    public final int getSelectedIndex() {
        return this.t;
    }

    public final int getTextColor() {
        return this.m;
    }

    public final int getTextColorActive() {
        return this.n;
    }

    public final String getTextLeft() {
        return this.o;
    }

    public final String getTextRight() {
        return this.p;
    }

    public final int getThumbColor() {
        return this.l;
    }

    public final int getTrackColorOff() {
        return this.j;
    }

    public final int getTrackColorOn() {
        return this.k;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.u = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint;
        float f;
        xk1.A(canvas, "canvas");
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float width = getWidth() - getPaddingRight();
        float height = getHeight() - getPaddingBottom();
        float f2 = (paddingTop + height) / 2.0f;
        RectF rectF = this.f;
        rectF.set(paddingLeft, paddingTop, width, height);
        float f3 = height - paddingTop;
        float f4 = f3 / 2.0f;
        canvas.drawRoundRect(rectF, f4, f4, this.c);
        boolean hasText = getHasText();
        Paint paint2 = this.d;
        RectF rectF2 = this.g;
        if (!hasText) {
            float f5 = f3 * 0.1f;
            float f6 = (width - paddingLeft) / 2.0f;
            float f7 = f6 - (2 * f5);
            float max = Math.max(f4 - f5, 0.0f);
            float f8 = (f6 * this.s) + paddingLeft + f5;
            rectF2.set(f8, paddingTop + f5, f7 + f8, height - f5);
            canvas.drawRoundRect(rectF2, max, max, paint2);
            return;
        }
        int size = getOptions().size();
        float f9 = (width - paddingLeft) / size;
        Paint paint3 = this.e;
        float descent = f2 - ((paint3.descent() + paint3.ascent()) / 2.0f);
        float f10 = f3 * 0.08f;
        float max2 = Math.max(f4 - f10, 0.0f);
        float f11 = 12 * getResources().getDisplayMetrics().density;
        float f12 = f11 - f10;
        float[] fArr = new float[size];
        float[] fArr2 = new float[size];
        int i = 0;
        while (i < size) {
            float f13 = descent;
            float measureText = paint3.measureText(getOptions().get(i));
            fArr[i] = measureText;
            if (i == 0) {
                f = (measureText / 2.0f) + paddingLeft + f11;
                paint = paint3;
            } else {
                paint = paint3;
                f = i == size + (-1) ? (width - f11) - (measureText / 2.0f) : (i * f9) + paddingLeft + (f9 / 2.0f);
            }
            fArr2[i] = f;
            i++;
            descent = f13;
            paint3 = paint;
        }
        float f14 = descent;
        Paint paint4 = paint3;
        float[] fArr3 = new float[size];
        float[] fArr4 = new float[size];
        int i2 = 0;
        while (i2 < size) {
            fArr3[i2] = i2 == 0 ? paddingLeft + f10 : (fArr2[i2] - (fArr[i2] / 2.0f)) - f12;
            fArr4[i2] = i2 == size + (-1) ? width - f10 : (fArr[i2] / 2.0f) + fArr2[i2] + f12;
            i2++;
        }
        int i3 = size - 1;
        int i4 = 0;
        int F = xk1.F((int) Math.floor(this.s), 0, i3);
        int F2 = xk1.F((int) Math.ceil(this.s), 0, i3);
        float f15 = this.s - F;
        float f16 = fArr3[F];
        float f17 = fArr4[F];
        rectF2.set(dl1.c(fArr3[F2], f16, f15, f16), paddingTop + f10, dl1.c(fArr4[F2], f17, f15, f17), height - f10);
        paint4.setColor(this.m);
        int i5 = 0;
        while (i5 < size) {
            canvas.drawText(getOptions().get(i5), fArr2[i5], f14, paint4);
            i5++;
            i4 = i4;
        }
        canvas.drawRoundRect(rectF2, max2, max2, paint2);
        Path path = this.h;
        path.reset();
        path.addRoundRect(rectF2, max2, max2, Path.Direction.CW);
        int save = canvas.save();
        canvas.clipPath(path);
        paint4.setColor(this.n);
        for (int i6 = i4; i6 < size; i6++) {
            canvas.drawText(getOptions().get(i6), fArr2[i6], f14, paint4);
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f = getResources().getDisplayMetrics().density;
        float f2 = 52 * f;
        float f3 = 30 * f;
        if (getHasText()) {
            Paint paint = this.e;
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            f3 = Math.max(f3, (14 * f) + (fontMetrics.descent - fontMetrics.ascent));
            Iterator<T> it = getOptions().iterator();
            float f4 = 0.0f;
            while (it.hasNext()) {
                f4 = Math.max(f4, paint.measureText((String) it.next()));
            }
            f2 = getOptions().size() * Math.max(f3, (20 * f) + f4);
        }
        setMeasuredDimension(View.resolveSize((int) (f2 + getPaddingLeft() + getPaddingRight()), i), View.resolveSize((int) (f3 + getPaddingTop() + getPaddingBottom()), i2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r0 != 2) goto L18;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "event");
        if (getHasText() && getOptions().size() >= 3 && isEnabled()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    b(motionEvent.getX());
                    performClick();
                    return true;
                }
            }
            b(motionEvent.getX());
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAnimationDuration(long j) {
        this.q = j;
    }

    public final void setChecked(boolean z) {
        c(z ? 1 : 0, true);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setAlpha(z ? 1.0f : 0.4f);
    }

    public final void setOnCheckedChangeListener(wr0 wr0Var) {
        this.v = wr0Var;
    }

    public final void setOnIndexChangeListener(wr0 wr0Var) {
        this.w = wr0Var;
    }

    public final void setOptions(List<String> list) {
        this.r = list;
        if (this.t > getStateCount() - 1) {
            int stateCount = getStateCount() - 1;
            this.t = stateCount;
            this.s = stateCount;
        }
        d();
        requestLayout();
        invalidate();
    }

    public final void setTextColor(int i) {
        this.m = i;
        invalidate();
    }

    public final void setTextColorActive(int i) {
        this.n = i;
        invalidate();
    }

    public final void setTextLeft(String str) {
        xk1.A(str, "value");
        this.o = str;
        this.r = null;
        requestLayout();
        invalidate();
    }

    public final void setTextRight(String str) {
        xk1.A(str, "value");
        this.p = str;
        this.r = null;
        requestLayout();
        invalidate();
    }

    public final void setThumbColor(int i) {
        this.l = i;
        this.d.setColor(i);
        invalidate();
    }

    public final void setTrackColorOff(int i) {
        this.j = i;
        invalidate();
    }

    public final void setTrackColorOn(int i) {
        this.k = i;
        invalidate();
    }
}
