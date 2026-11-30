package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class zr extends FrameLayout {
    public static final yr n = new yr();
    public as c;
    public final xj1 d;
    public int e;
    public final float f;
    public final float g;
    public final int h;
    public final int i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public Rect l;
    public boolean m;

    /* JADX WARN: Multi-variable type inference failed */
    public zr(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, 0, 0), attributeSet);
        GradientDrawable gradientDrawable;
        Context context2 = getContext();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, lb1.A);
        if (obtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = qt1.f501a;
            et1.s(this, dimensionPixelSize);
        }
        this.e = obtainStyledAttributes.getInt(2, 0);
        if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
            this.d = xj1.b(context2, attributeSet, 0, 0).a();
        }
        this.f = obtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(q30.S(context2, obtainStyledAttributes, 4));
        setBackgroundTintMode(q30.Z0(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.g = obtainStyledAttributes.getFloat(1, 1.0f);
        this.h = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.i = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        obtainStyledAttributes.recycle();
        setOnTouchListener(n);
        setFocusable(true);
        if (getBackground() == null) {
            int L0 = q30.L0(getBackgroundOverlayColorAlpha(), q30.Q(this, R.attr.colorSurface), q30.Q(this, R.attr.colorOnSurface));
            xj1 xj1Var = this.d;
            if (xj1Var != null) {
                lf0 lf0Var = as.u;
                f21 f21Var = new f21(xj1Var);
                f21Var.l(ColorStateList.valueOf(L0));
                gradientDrawable = f21Var;
            } else {
                Resources resources = getResources();
                lf0 lf0Var2 = as.u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(L0);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                ib0.h(gradientDrawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = qt1.f501a;
            ys1.q(this, gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(as asVar) {
        this.c = asVar;
    }

    public float getActionTextColorAlpha() {
        return this.g;
    }

    public int getAnimationMode() {
        return this.e;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f;
    }

    public int getMaxInlineActionWidth() {
        return this.i;
    }

    public int getMaxWidth() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Insets mandatorySystemGestureInsets;
        int i;
        super.onAttachedToWindow();
        as asVar = this.c;
        if (asVar != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                WindowInsets rootWindowInsets = asVar.i.getRootWindowInsets();
                if (rootWindowInsets != null) {
                    mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
                    i = mandatorySystemGestureInsets.bottom;
                    asVar.p = i;
                    asVar.e();
                }
            } else {
                asVar.getClass();
            }
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ct1.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        int i;
        boolean z;
        al1 al1Var;
        super.onDetachedFromWindow();
        as asVar = this.c;
        if (asVar != null) {
            bl1 b = bl1.b();
            xr xrVar = asVar.t;
            synchronized (b.f52a) {
                i = 1;
                if (!b.c(xrVar) && ((al1Var = b.d) == null || xrVar == null || al1Var.f25a.get() != xrVar)) {
                    z = false;
                }
                z = true;
            }
            if (z) {
                as.x.post(new vr(asVar, i));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        as asVar = this.c;
        if (asVar == null || !asVar.r) {
            return;
        }
        asVar.d();
        asVar.r = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.h;
        if (i3 <= 0 || getMeasuredWidth() <= i3) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
    }

    public void setAnimationMode(int i) {
        this.e = i;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.j != null) {
            drawable = drawable.mutate();
            ib0.h(drawable, this.j);
            ib0.i(drawable, this.k);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            ib0.h(mutate, colorStateList);
            ib0.i(mutate, this.k);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.k = mode;
        if (getBackground() != null) {
            Drawable mutate = getBackground().mutate();
            ib0.i(mutate, mode);
            if (mutate != getBackground()) {
                super.setBackgroundDrawable(mutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (this.m || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.l = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        as asVar = this.c;
        if (asVar != null) {
            lf0 lf0Var = as.u;
            asVar.e();
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : n);
        super.setOnClickListener(onClickListener);
    }
}
