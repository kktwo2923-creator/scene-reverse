package com.google.android.material.button;

import a.d;
import a.dl1;
import a.gz;
import a.ib0;
import a.ik1;
import a.l11;
import a.lb1;
import a.lo1;
import a.m11;
import a.n11;
import a.of;
import a.q30;
import a.qt1;
import a.sm;
import a.we1;
import a.wj1;
import a.xj1;
import a.xk1;
import a.zs1;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class MaterialButton extends sm implements Checkable, ik1 {
    public static final int[] t = {R.attr.state_checkable};
    public static final int[] u = {R.attr.state_checked};
    public final n11 f;
    public final LinkedHashSet g;
    public l11 h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public Drawable k;
    public String l;
    public int m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;

    public MaterialButton(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, com.omarea.vtools.R.attr.materialButtonStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Button), attributeSet, com.omarea.vtools.R.attr.materialButtonStyle);
        this.g = new LinkedHashSet();
        this.q = false;
        this.r = false;
        Context context2 = getContext();
        TypedArray T0 = q30.T0(context2, attributeSet, lb1.m, com.omarea.vtools.R.attr.materialButtonStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.p = T0.getDimensionPixelSize(12, 0);
        int i = T0.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.i = q30.Z0(i, mode);
        this.j = q30.S(getContext(), T0, 14);
        this.k = q30.W(getContext(), T0, 10);
        this.s = T0.getInteger(11, 1);
        this.m = T0.getDimensionPixelSize(13, 0);
        n11 n11Var = new n11(this, xj1.b(context2, attributeSet, com.omarea.vtools.R.attr.materialButtonStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Button).a());
        this.f = n11Var;
        n11Var.c = T0.getDimensionPixelOffset(1, 0);
        n11Var.d = T0.getDimensionPixelOffset(2, 0);
        n11Var.e = T0.getDimensionPixelOffset(3, 0);
        n11Var.f = T0.getDimensionPixelOffset(4, 0);
        if (T0.hasValue(8)) {
            int dimensionPixelSize = T0.getDimensionPixelSize(8, -1);
            n11Var.g = dimensionPixelSize;
            float f = dimensionPixelSize;
            wj1 e = n11Var.b.e();
            e.e = new d(f);
            e.f = new d(f);
            e.g = new d(f);
            e.h = new d(f);
            n11Var.c(e.a());
            n11Var.p = true;
        }
        n11Var.h = T0.getDimensionPixelSize(20, 0);
        n11Var.i = q30.Z0(T0.getInt(7, -1), mode);
        n11Var.j = q30.S(getContext(), T0, 6);
        n11Var.k = q30.S(getContext(), T0, 19);
        n11Var.l = q30.S(getContext(), T0, 16);
        n11Var.q = T0.getBoolean(5, false);
        n11Var.t = T0.getDimensionPixelSize(9, 0);
        n11Var.r = T0.getBoolean(21, true);
        WeakHashMap weakHashMap = qt1.f501a;
        int f2 = zs1.f(this);
        int paddingTop = getPaddingTop();
        int e2 = zs1.e(this);
        int paddingBottom = getPaddingBottom();
        if (T0.hasValue(0)) {
            n11Var.o = true;
            setSupportBackgroundTintList(n11Var.j);
            setSupportBackgroundTintMode(n11Var.i);
        } else {
            n11Var.e();
        }
        zs1.k(this, f2 + n11Var.c, paddingTop + n11Var.e, e2 + n11Var.d, paddingBottom + n11Var.f);
        T0.recycle();
        setCompoundDrawablePadding(this.p);
        d(this.k != null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String charSequence = getText().toString();
        if (getTransformationMethod() != null) {
            charSequence = getTransformationMethod().getTransformation(charSequence, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(charSequence, 0, charSequence.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float f = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            f = Math.max(f, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(f);
    }

    public final boolean a() {
        n11 n11Var = this.f;
        return n11Var != null && n11Var.q;
    }

    public final boolean b() {
        n11 n11Var = this.f;
        return (n11Var == null || n11Var.o) ? false : true;
    }

    public final void c() {
        int i = this.s;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        if (z) {
            lo1.e(this, this.k, null, null, null);
            return;
        }
        if (i == 3 || i == 4) {
            lo1.e(this, null, null, this.k, null);
        } else if (i == 16 || i == 32) {
            lo1.e(this, null, this.k, null, null);
        }
    }

    public final void d(boolean z) {
        Drawable drawable = this.k;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.k = mutate;
            ib0.h(mutate, this.j);
            PorterDuff.Mode mode = this.i;
            if (mode != null) {
                ib0.i(this.k, mode);
            }
            int i = this.m;
            if (i == 0) {
                i = this.k.getIntrinsicWidth();
            }
            int i2 = this.m;
            if (i2 == 0) {
                i2 = this.k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.k;
            int i3 = this.n;
            int i4 = this.o;
            drawable2.setBounds(i3, i4, i + i3, i2 + i4);
            this.k.setVisible(true, z);
        }
        if (z) {
            c();
            return;
        }
        Drawable[] a2 = lo1.a(this);
        Drawable drawable3 = a2[0];
        Drawable drawable4 = a2[1];
        Drawable drawable5 = a2[2];
        int i5 = this.s;
        if (((i5 == 1 || i5 == 2) && drawable3 != this.k) || (((i5 == 3 || i5 == 4) && drawable5 != this.k) || ((i5 == 16 || i5 == 32) && drawable4 != this.k))) {
            c();
        }
    }

    public final void e(int i, int i2) {
        if (this.k == null || getLayout() == null) {
            return;
        }
        int i3 = this.s;
        if (!(i3 == 1 || i3 == 2) && i3 != 3 && i3 != 4) {
            if (i3 == 16 || i3 == 32) {
                this.n = 0;
                if (i3 == 16) {
                    this.o = 0;
                    d(false);
                    return;
                }
                int i4 = this.m;
                if (i4 == 0) {
                    i4 = this.k.getIntrinsicHeight();
                }
                int max = Math.max(0, (((((i2 - getTextHeight()) - getPaddingTop()) - i4) - this.p) - getPaddingBottom()) / 2);
                if (this.o != max) {
                    this.o = max;
                    d(false);
                    return;
                }
                return;
            }
            return;
        }
        this.o = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i5 = this.s;
        if (i5 == 1 || i5 == 3 || ((i5 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i5 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.n = 0;
            d(false);
            return;
        }
        int i6 = this.m;
        if (i6 == 0) {
            i6 = this.k.getIntrinsicWidth();
        }
        int textLayoutWidth = i - getTextLayoutWidth();
        WeakHashMap weakHashMap = qt1.f501a;
        int e = (((textLayoutWidth - zs1.e(this)) - i6) - this.p) - zs1.f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            e /= 2;
        }
        if ((zs1.d(this) == 1) != (this.s == 4)) {
            e = -e;
        }
        if (this.n != e) {
            this.n = e;
            d(false);
        }
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.l)) {
            return (a() ? CompoundButton.class : Button.class).getName();
        }
        return this.l;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (b()) {
            return this.f.g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.k;
    }

    public int getIconGravity() {
        return this.s;
    }

    public int getIconPadding() {
        return this.p;
    }

    public int getIconSize() {
        return this.m;
    }

    public ColorStateList getIconTint() {
        return this.j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.i;
    }

    public int getInsetBottom() {
        return this.f.f;
    }

    public int getInsetTop() {
        return this.f.e;
    }

    public ColorStateList getRippleColor() {
        if (b()) {
            return this.f.l;
        }
        return null;
    }

    public xj1 getShapeAppearanceModel() {
        if (b()) {
            return this.f.b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (b()) {
            return this.f.k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (b()) {
            return this.f.h;
        }
        return 0;
    }

    @Override // a.sm
    public ColorStateList getSupportBackgroundTintList() {
        return b() ? this.f.j : super.getSupportBackgroundTintList();
    }

    @Override // a.sm
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return b() ? this.f.i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.q;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (b()) {
            xk1.u1(this, this.f.b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (a()) {
            View.mergeDrawableStates(onCreateDrawableState, t);
        }
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, u);
        }
        return onCreateDrawableState;
    }

    @Override // a.sm, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // a.sm, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // a.sm, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof m11)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m11 m11Var = (m11) parcelable;
        super.onRestoreInstanceState(m11Var.c);
        setChecked(m11Var.e);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        m11 m11Var = new m11(super.onSaveInstanceState());
        m11Var.e = this.q;
        return m11Var;
    }

    @Override // a.sm, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f.r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.k != null) {
            if (this.k.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.l = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!b()) {
            super.setBackgroundColor(i);
            return;
        }
        n11 n11Var = this.f;
        if (n11Var.b(false) != null) {
            n11Var.b(false).setTint(i);
        }
    }

    @Override // a.sm, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!b()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
        n11 n11Var = this.f;
        n11Var.o = true;
        ColorStateList colorStateList = n11Var.j;
        MaterialButton materialButton = n11Var.f397a;
        materialButton.setSupportBackgroundTintList(colorStateList);
        materialButton.setSupportBackgroundTintMode(n11Var.i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // a.sm, android.view.View
    public void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? q30.V(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z) {
        if (b()) {
            this.f.q = z;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (a() && isEnabled() && this.q != z) {
            this.q = z;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
                boolean z2 = this.q;
                if (!materialButtonToggleGroup.h) {
                    materialButtonToggleGroup.b(getId(), z2);
                }
            }
            if (this.r) {
                return;
            }
            this.r = true;
            Iterator it = this.g.iterator();
            if (it.hasNext()) {
                dl1.t(it.next());
                throw null;
            }
            this.r = false;
        }
    }

    public void setCornerRadius(int i) {
        if (b()) {
            n11 n11Var = this.f;
            if (n11Var.p && n11Var.g == i) {
                return;
            }
            n11Var.g = i;
            n11Var.p = true;
            float f = i;
            wj1 e = n11Var.b.e();
            e.e = new d(f);
            e.f = new d(f);
            e.g = new d(f);
            e.h = new d(f);
            n11Var.c(e.a());
        }
    }

    public void setCornerRadiusResource(int i) {
        if (b()) {
            setCornerRadius(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        if (b()) {
            this.f.b(false).k(f);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.k != drawable) {
            this.k = drawable;
            d(true);
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i) {
        if (this.s != i) {
            this.s = i;
            e(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i) {
        if (this.p != i) {
            this.p = i;
            setCompoundDrawablePadding(i);
        }
    }

    public void setIconResource(int i) {
        setIcon(i != 0 ? q30.V(getContext(), i) : null);
    }

    public void setIconSize(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.m != i) {
            this.m = i;
            d(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.j != colorStateList) {
            this.j = colorStateList;
            d(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.i != mode) {
            this.i = mode;
            d(false);
        }
    }

    public void setIconTintResource(int i) {
        setIconTint(gz.b(getContext(), i));
    }

    public void setInsetBottom(int i) {
        n11 n11Var = this.f;
        n11Var.d(n11Var.e, i);
    }

    public void setInsetTop(int i) {
        n11 n11Var = this.f;
        n11Var.d(i, n11Var.f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(l11 l11Var) {
        this.h = l11Var;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        l11 l11Var = this.h;
        if (l11Var != null) {
            ((MaterialButtonToggleGroup) ((of) l11Var).c).invalidate();
        }
        super.setPressed(z);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (b()) {
            n11 n11Var = this.f;
            if (n11Var.l != colorStateList) {
                n11Var.l = colorStateList;
                MaterialButton materialButton = n11Var.f397a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(we1.b(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i) {
        if (b()) {
            setRippleColor(gz.b(getContext(), i));
        }
    }

    @Override // a.ik1
    public void setShapeAppearanceModel(xj1 xj1Var) {
        if (!b()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f.c(xj1Var);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z) {
        if (b()) {
            n11 n11Var = this.f;
            n11Var.n = z;
            n11Var.f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (b()) {
            n11 n11Var = this.f;
            if (n11Var.k != colorStateList) {
                n11Var.k = colorStateList;
                n11Var.f();
            }
        }
    }

    public void setStrokeColorResource(int i) {
        if (b()) {
            setStrokeColor(gz.b(getContext(), i));
        }
    }

    public void setStrokeWidth(int i) {
        if (b()) {
            n11 n11Var = this.f;
            if (n11Var.h != i) {
                n11Var.h = i;
                n11Var.f();
            }
        }
    }

    public void setStrokeWidthResource(int i) {
        if (b()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i));
        }
    }

    @Override // a.sm
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!b()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        n11 n11Var = this.f;
        if (n11Var.j != colorStateList) {
            n11Var.j = colorStateList;
            if (n11Var.b(false) != null) {
                ib0.h(n11Var.b(false), n11Var.j);
            }
        }
    }

    @Override // a.sm
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!b()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        n11 n11Var = this.f;
        if (n11Var.i != mode) {
            n11Var.i = mode;
            if (n11Var.b(false) == null || n11Var.i == null) {
                return;
            }
            ib0.i(n11Var.b(false), n11Var.i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i) {
        super.setTextAlignment(i);
        e(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z) {
        this.f.r = z;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.q);
    }
}
