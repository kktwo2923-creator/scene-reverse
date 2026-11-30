package com.google.android.material.chip;

import a.a21;
import a.aw;
import a.bo1;
import a.bw;
import a.cw;
import a.dw;
import a.et1;
import a.ew;
import a.fw;
import a.gz;
import a.ik1;
import a.io1;
import a.jb0;
import a.jo1;
import a.lb1;
import a.o41;
import a.q30;
import a.qt1;
import a.tx1;
import a.um;
import a.ux1;
import a.vn1;
import a.we1;
import a.xj1;
import a.xk1;
import a.xs;
import a.ys1;
import a.zs1;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class Chip extends um implements ew, ik1, Checkable {
    public fw g;
    public InsetDrawable h;
    public RippleDrawable i;
    public View.OnClickListener j;
    public CompoundButton.OnCheckedChangeListener k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public int r;
    public CharSequence s;
    public final dw t;
    public boolean u;
    public final Rect v;
    public final RectF w;
    public final bw x;
    public static final Rect y = new Rect();
    public static final int[] z = {R.attr.state_selected};
    public static final int[] A = {R.attr.state_checkable};

    public Chip(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.omarea.vtools.R.attr.chipStyle);
        int resourceId;
        this.v = new Rect();
        this.w = new RectF();
        int i = 0;
        this.x = new bw(i, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        fw fwVar = new fw(context2, attributeSet);
        Context context3 = fwVar.g0;
        int[] iArr = lb1.e;
        TypedArray T0 = q30.T0(context3, attributeSet, iArr, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        fwVar.H0 = T0.hasValue(37);
        Context context4 = fwVar.g0;
        ColorStateList S = q30.S(context4, T0, 24);
        if (fwVar.z != S) {
            fwVar.z = S;
            fwVar.onStateChange(fwVar.getState());
        }
        ColorStateList S2 = q30.S(context4, T0, 11);
        if (fwVar.A != S2) {
            fwVar.A = S2;
            fwVar.onStateChange(fwVar.getState());
        }
        float dimension = T0.getDimension(19, 0.0f);
        if (fwVar.B != dimension) {
            fwVar.B = dimension;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        if (T0.hasValue(12)) {
            fwVar.C(T0.getDimension(12, 0.0f));
        }
        fwVar.H(q30.S(context4, T0, 22));
        fwVar.I(T0.getDimension(23, 0.0f));
        fwVar.R(q30.S(context4, T0, 36));
        String text = T0.getText(5);
        text = text == null ? "" : text;
        boolean equals = TextUtils.equals(fwVar.G, text);
        bo1 bo1Var = fwVar.m0;
        if (!equals) {
            fwVar.G = text;
            bo1Var.d = true;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        vn1 vn1Var = (!T0.hasValue(0) || (resourceId = T0.getResourceId(0, 0)) == 0) ? null : new vn1(context4, resourceId);
        vn1Var.k = T0.getDimension(1, vn1Var.k);
        bo1Var.b(vn1Var, context4);
        int i2 = T0.getInt(3, 0);
        if (i2 == 1) {
            fwVar.E0 = TextUtils.TruncateAt.START;
        } else if (i2 == 2) {
            fwVar.E0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i2 == 3) {
            fwVar.E0 = TextUtils.TruncateAt.END;
        }
        fwVar.G(T0.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            fwVar.G(T0.getBoolean(15, false));
        }
        fwVar.D(q30.W(context4, T0, 14));
        if (T0.hasValue(17)) {
            fwVar.F(q30.S(context4, T0, 17));
        }
        fwVar.E(T0.getDimension(16, -1.0f));
        fwVar.O(T0.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            fwVar.O(T0.getBoolean(26, false));
        }
        fwVar.J(q30.W(context4, T0, 25));
        fwVar.N(q30.S(context4, T0, 30));
        fwVar.L(T0.getDimension(28, 0.0f));
        fwVar.y(T0.getBoolean(6, false));
        fwVar.B(T0.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            fwVar.B(T0.getBoolean(8, false));
        }
        fwVar.z(q30.W(context4, T0, 7));
        if (T0.hasValue(9)) {
            fwVar.A(q30.S(context4, T0, 9));
        }
        fwVar.W = o41.a(context4, T0, 39);
        fwVar.X = o41.a(context4, T0, 33);
        float dimension2 = T0.getDimension(21, 0.0f);
        if (fwVar.Y != dimension2) {
            fwVar.Y = dimension2;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        fwVar.Q(T0.getDimension(35, 0.0f));
        fwVar.P(T0.getDimension(34, 0.0f));
        float dimension3 = T0.getDimension(41, 0.0f);
        if (fwVar.b0 != dimension3) {
            fwVar.b0 = dimension3;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        float dimension4 = T0.getDimension(40, 0.0f);
        if (fwVar.c0 != dimension4) {
            fwVar.c0 = dimension4;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        fwVar.M(T0.getDimension(29, 0.0f));
        fwVar.K(T0.getDimension(27, 0.0f));
        float dimension5 = T0.getDimension(13, 0.0f);
        if (fwVar.f0 != dimension5) {
            fwVar.f0 = dimension5;
            fwVar.invalidateSelf();
            fwVar.w();
        }
        fwVar.G0 = T0.getDimensionPixelSize(4, Integer.MAX_VALUE);
        T0.recycle();
        q30.n(context2, attributeSet, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action);
        q30.r(context2, attributeSet, iArr, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action);
        this.p = obtainStyledAttributes.getBoolean(32, false);
        this.r = (int) Math.ceil(obtainStyledAttributes.getDimension(20, (float) Math.ceil(q30.M(getContext(), 48))));
        obtainStyledAttributes.recycle();
        setChipDrawable(fwVar);
        fwVar.k(et1.i(this));
        q30.n(context2, attributeSet, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action);
        q30.r(context2, attributeSet, iArr, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray obtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.omarea.vtools.R.attr.chipStyle, com.omarea.vtools.R.style.Widget_MaterialComponents_Chip_Action);
        boolean hasValue = obtainStyledAttributes2.hasValue(37);
        obtainStyledAttributes2.recycle();
        this.t = new dw(this, this);
        e();
        if (!hasValue) {
            setOutlineProvider(new cw(this));
        }
        setChecked(this.l);
        setText(fwVar.G);
        setEllipsize(fwVar.E0);
        h();
        if (!this.g.F0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.p) {
            setMinHeight(this.r);
        }
        this.q = zs1.d(this);
        super.setOnCheckedChangeListener(new aw(i, this));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.w;
        rectF.setEmpty();
        if (c() && this.j != null) {
            fw fwVar = this.g;
            Rect bounds = fwVar.getBounds();
            rectF.setEmpty();
            if (fwVar.U()) {
                float f = fwVar.f0 + fwVar.e0 + fwVar.Q + fwVar.d0 + fwVar.c0;
                if (jb0.a(fwVar) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.v;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private vn1 getTextAppearance() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.m0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.n != z2) {
            this.n = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.m != z2) {
            this.m = z2;
            refreshDrawableState();
        }
    }

    public final void b(int i) {
        this.r = i;
        if (!this.p) {
            InsetDrawable insetDrawable = this.h;
            if (insetDrawable == null) {
                int[] iArr = we1.f676a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.h = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = we1.f676a;
                    f();
                    return;
                }
                return;
            }
        }
        int max = Math.max(0, i - ((int) this.g.B));
        int max2 = Math.max(0, i - this.g.getIntrinsicWidth());
        if (max2 <= 0 && max <= 0) {
            InsetDrawable insetDrawable2 = this.h;
            if (insetDrawable2 == null) {
                int[] iArr3 = we1.f676a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.h = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = we1.f676a;
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = max2 > 0 ? max2 / 2 : 0;
        int i3 = max > 0 ? max / 2 : 0;
        if (this.h != null) {
            Rect rect = new Rect();
            this.h.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                int[] iArr5 = we1.f676a;
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.h = new InsetDrawable((Drawable) this.g, i2, i3, i2, i3);
        int[] iArr6 = we1.f676a;
        f();
    }

    public final boolean c() {
        fw fwVar = this.g;
        if (fwVar != null) {
            Object obj = fwVar.N;
            if (obj == null) {
                obj = null;
            } else if (obj instanceof tx1) {
                ((ux1) ((tx1) obj)).getClass();
                obj = null;
            }
            if (obj != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        fw fwVar = this.g;
        return fwVar != null && fwVar.S;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.u) {
            return super.dispatchHoverEvent(motionEvent);
        }
        dw dwVar = this.t;
        AccessibilityManager accessibilityManager = dwVar.h;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x = motionEvent.getX();
                float y2 = motionEvent.getY();
                Chip chip = dwVar.q;
                int i2 = (chip.c() && chip.getCloseIconTouchBounds().contains(x, y2)) ? 1 : 0;
                int i3 = dwVar.m;
                if (i3 != i2) {
                    dwVar.m = i2;
                    dwVar.q(i2, 128);
                    dwVar.q(i3, 256);
                }
                if (i2 != Integer.MIN_VALUE) {
                    return true;
                }
            } else if (action == 10 && (i = dwVar.m) != Integer.MIN_VALUE) {
                if (i == Integer.MIN_VALUE) {
                    return true;
                }
                dwVar.m = Integer.MIN_VALUE;
                dwVar.q(Integer.MIN_VALUE, 128);
                dwVar.q(i, 256);
                return true;
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009d, code lost:
    
        if (r7 == false) goto L57;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean m;
        if (!this.u) {
            return super.dispatchKeyEvent(keyEvent);
        }
        dw dwVar = this.t;
        dwVar.getClass();
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i = 0;
                int i2 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i2 = 33;
                                } else if (keyCode == 21) {
                                    i2 = 17;
                                } else if (keyCode != 22) {
                                    i2 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                m = false;
                                while (i < repeatCount && dwVar.m(i2, null)) {
                                    i++;
                                    m = true;
                                }
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    int i3 = dwVar.l;
                    if (i3 != Integer.MIN_VALUE) {
                        Chip chip = dwVar.q;
                        if (i3 == 0) {
                            chip.performClick();
                        } else if (i3 == 1) {
                            chip.playSoundEffect(0);
                            View.OnClickListener onClickListener = chip.j;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                                i = 1;
                            }
                            if (chip.u) {
                                chip.t.q(1, 1);
                            }
                        }
                    }
                }
            } else if (keyEvent.hasNoModifiers()) {
                m = dwVar.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                m = dwVar.m(1, null);
            }
            if (dwVar.l != Integer.MIN_VALUE) {
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // a.um, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        fw fwVar = this.g;
        if (fwVar == null || !fw.v(fwVar.N)) {
            return;
        }
        fw fwVar2 = this.g;
        ?? isEnabled = isEnabled();
        int i = isEnabled;
        if (this.o) {
            i = isEnabled + 1;
        }
        int i2 = i;
        if (this.n) {
            i2 = i + 1;
        }
        int i3 = i2;
        if (this.m) {
            i3 = i2 + 1;
        }
        int i4 = i3;
        if (isChecked()) {
            i4 = i3 + 1;
        }
        int[] iArr = new int[i4];
        int i5 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i5 = 1;
        }
        if (this.o) {
            iArr[i5] = 16842908;
            i5++;
        }
        if (this.n) {
            iArr[i5] = 16843623;
            i5++;
        }
        if (this.m) {
            iArr[i5] = 16842919;
            i5++;
        }
        if (isChecked()) {
            iArr[i5] = 16842913;
        }
        if (Arrays.equals(fwVar2.A0, iArr)) {
            return;
        }
        fwVar2.A0 = iArr;
        if (fwVar2.U() && fwVar2.x(fwVar2.getState(), iArr)) {
            invalidate();
        }
    }

    public final void e() {
        fw fwVar;
        if (!c() || (fwVar = this.g) == null || !fwVar.M || this.j == null) {
            qt1.o(this, null);
            this.u = false;
        } else {
            qt1.o(this, this.t);
            this.u = true;
        }
    }

    public final void f() {
        this.i = new RippleDrawable(we1.b(this.g.F), getBackgroundDrawable(), null);
        fw fwVar = this.g;
        if (fwVar.B0) {
            fwVar.B0 = false;
            fwVar.C0 = null;
            fwVar.onStateChange(fwVar.getState());
        }
        RippleDrawable rippleDrawable = this.i;
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.q(this, rippleDrawable);
        g();
    }

    public final void g() {
        fw fwVar;
        if (TextUtils.isEmpty(getText()) || (fwVar = this.g) == null) {
            return;
        }
        int s = (int) (fwVar.s() + fwVar.f0 + fwVar.c0);
        fw fwVar2 = this.g;
        int r = (int) (fwVar2.r() + fwVar2.Y + fwVar2.b0);
        if (this.h != null) {
            Rect rect = new Rect();
            this.h.getPadding(rect);
            r += rect.left;
            s += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = qt1.f501a;
        zs1.k(this, r, paddingTop, s, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.s)) {
            return this.s;
        }
        if (!d()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.h;
        return insetDrawable == null ? this.g : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.U;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.V;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.A;
        }
        return null;
    }

    public float getChipCornerRadius() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return Math.max(0.0f, fwVar.t());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.g;
    }

    public float getChipEndPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.f0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        fw fwVar = this.g;
        if (fwVar == null || (drawable = fwVar.I) == 0) {
            return null;
        }
        if (!(drawable instanceof tx1)) {
            return drawable;
        }
        ((ux1) ((tx1) drawable)).getClass();
        return null;
    }

    public float getChipIconSize() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.K;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.J;
        }
        return null;
    }

    public float getChipMinHeight() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.B;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.D;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.E;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        fw fwVar = this.g;
        if (fwVar == null || (drawable = fwVar.N) == 0) {
            return null;
        }
        if (!(drawable instanceof tx1)) {
            return drawable;
        }
        ((ux1) ((tx1) drawable)).getClass();
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.R;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.e0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.Q;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.d0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.P;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.E0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.u) {
            dw dwVar = this.t;
            if (dwVar.l == 1 || dwVar.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public o41 getHideMotionSpec() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.X;
        }
        return null;
    }

    public float getIconEndPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.a0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.Z;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.F;
        }
        return null;
    }

    public xj1 getShapeAppearanceModel() {
        return this.g.c.f124a;
    }

    public o41 getShowMotionSpec() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.W;
        }
        return null;
    }

    public float getTextEndPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.c0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        fw fwVar = this.g;
        if (fwVar != null) {
            return fwVar.b0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        fw fwVar = this.g;
        if (fwVar != null) {
            paint.drawableState = fwVar.getState();
        }
        vn1 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.x);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xk1.u1(this, this.g);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, z);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, A);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.u) {
            dw dwVar = this.t;
            int i2 = dwVar.l;
            if (i2 != Integer.MIN_VALUE) {
                dwVar.j(i2);
            }
            if (z2) {
                dwVar.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(d());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.q != i) {
            this.q = i;
            g();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
    
        if (r0 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        if (r0 != 3) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean contains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.m) {
                        if (!contains) {
                            setCloseIconPressed(false);
                        }
                    }
                }
                if (!super.onTouchEvent(motionEvent)) {
                    return false;
                }
            } else if (this.m) {
                playSoundEffect(0);
                View.OnClickListener onClickListener = this.j;
                if (onClickListener != null) {
                    onClickListener.onClick(this);
                }
                if (this.u) {
                    this.t.q(1, 1);
                }
                z2 = true;
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else {
            if (contains) {
                setCloseIconPressed(true);
            }
            if (!super.onTouchEvent(motionEvent)) {
            }
        }
        return true;
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.s = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.i) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // a.um, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.i) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // a.um, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.y(z2);
        }
    }

    public void setCheckableResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.y(fwVar.g0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        fw fwVar = this.g;
        if (fwVar == null) {
            this.l = z2;
        } else if (fwVar.S) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.z(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.z(q30.V(fwVar.g0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.A(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.A(gz.b(fwVar.g0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.B(fwVar.g0.getResources().getBoolean(i));
        }
    }

    public void setCheckedIconVisible(boolean z2) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.B(z2);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.A == colorStateList) {
            return;
        }
        fwVar.A = colorStateList;
        fwVar.onStateChange(fwVar.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList b;
        fw fwVar = this.g;
        if (fwVar == null || fwVar.A == (b = gz.b(fwVar.g0, i))) {
            return;
        }
        fwVar.A = b;
        fwVar.onStateChange(fwVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.C(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.C(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(fw fwVar) {
        fw fwVar2 = this.g;
        if (fwVar2 != fwVar) {
            if (fwVar2 != null) {
                fwVar2.D0 = new WeakReference(null);
            }
            this.g = fwVar;
            fwVar.F0 = false;
            fwVar.D0 = new WeakReference(this);
            b(this.r);
        }
    }

    public void setChipEndPadding(float f) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.f0 == f) {
            return;
        }
        fwVar.f0 = f;
        fwVar.invalidateSelf();
        fwVar.w();
    }

    public void setChipEndPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            float dimension = fwVar.g0.getResources().getDimension(i);
            if (fwVar.f0 != dimension) {
                fwVar.f0 = dimension;
                fwVar.invalidateSelf();
                fwVar.w();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.D(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.D(q30.V(fwVar.g0, i));
        }
    }

    public void setChipIconSize(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.E(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.E(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.F(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.F(gz.b(fwVar.g0, i));
        }
    }

    public void setChipIconVisible(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.G(fwVar.g0.getResources().getBoolean(i));
        }
    }

    public void setChipIconVisible(boolean z2) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.G(z2);
        }
    }

    public void setChipMinHeight(float f) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.B == f) {
            return;
        }
        fwVar.B = f;
        fwVar.invalidateSelf();
        fwVar.w();
    }

    public void setChipMinHeightResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            float dimension = fwVar.g0.getResources().getDimension(i);
            if (fwVar.B != dimension) {
                fwVar.B = dimension;
                fwVar.invalidateSelf();
                fwVar.w();
            }
        }
    }

    public void setChipStartPadding(float f) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.Y == f) {
            return;
        }
        fwVar.Y = f;
        fwVar.invalidateSelf();
        fwVar.w();
    }

    public void setChipStartPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            float dimension = fwVar.g0.getResources().getDimension(i);
            if (fwVar.Y != dimension) {
                fwVar.Y = dimension;
                fwVar.invalidateSelf();
                fwVar.w();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.H(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.H(gz.b(fwVar.g0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.I(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.I(fwVar.g0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.J(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.R == charSequence) {
            return;
        }
        String str = xs.d;
        Locale locale = Locale.getDefault();
        int i = jo1.f287a;
        xs xsVar = io1.a(locale) == 1 ? xs.g : xs.f;
        fwVar.R = xsVar.c(charSequence, xsVar.c);
        fwVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.K(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.K(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.J(q30.V(fwVar.g0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.L(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.L(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.M(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.M(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.N(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.N(gz.b(fwVar.g0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    public void setCloseIconVisible(boolean z2) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.O(z2);
        }
        e();
    }

    @Override // a.um, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // a.um, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.k(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.g == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.E0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.p = z2;
        b(this.r);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(o41 o41Var) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.X = o41Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.X = o41.b(fwVar.g0, i);
        }
    }

    public void setIconEndPadding(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.P(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.P(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.Q(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.Q(fwVar.g0.getResources().getDimension(i));
        }
    }

    public void setInternalOnCheckedChangeListener(a21 a21Var) {
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.g == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.G0 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.k = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.j = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.R(colorStateList);
        }
        if (this.g.B0) {
            return;
        }
        f();
    }

    public void setRippleColorResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.R(gz.b(fwVar.g0, i));
            if (this.g.B0) {
                return;
            }
            f();
        }
    }

    @Override // a.ik1
    public void setShapeAppearanceModel(xj1 xj1Var) {
        this.g.setShapeAppearanceModel(xj1Var);
    }

    public void setShowMotionSpec(o41 o41Var) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.W = o41Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.W = o41.b(fwVar.g0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (!z2) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z2);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        fw fwVar = this.g;
        if (fwVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(fwVar.F0 ? null : charSequence, bufferType);
        fw fwVar2 = this.g;
        if (fwVar2 == null || TextUtils.equals(fwVar2.G, charSequence)) {
            return;
        }
        fwVar2.G = charSequence;
        fwVar2.m0.d = true;
        fwVar2.invalidateSelf();
        fwVar2.w();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        fw fwVar = this.g;
        if (fwVar != null) {
            Context context = fwVar.g0;
            fwVar.m0.b(new vn1(context, i), context);
        }
        h();
    }

    public void setTextAppearance(vn1 vn1Var) {
        fw fwVar = this.g;
        if (fwVar != null) {
            fwVar.m0.b(vn1Var, fwVar.g0);
        }
        h();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        fw fwVar = this.g;
        if (fwVar != null) {
            Context context2 = fwVar.g0;
            fwVar.m0.b(new vn1(context2, i), context2);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.c0 == f) {
            return;
        }
        fwVar.c0 = f;
        fwVar.invalidateSelf();
        fwVar.w();
    }

    public void setTextEndPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            float dimension = fwVar.g0.getResources().getDimension(i);
            if (fwVar.c0 != dimension) {
                fwVar.c0 = dimension;
                fwVar.invalidateSelf();
                fwVar.w();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        fw fwVar = this.g;
        if (fwVar != null) {
            float applyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            bo1 bo1Var = fwVar.m0;
            vn1 vn1Var = bo1Var.f;
            if (vn1Var != null) {
                vn1Var.k = applyDimension;
                bo1Var.f53a.setTextSize(applyDimension);
                fwVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        fw fwVar = this.g;
        if (fwVar == null || fwVar.b0 == f) {
            return;
        }
        fwVar.b0 = f;
        fwVar.invalidateSelf();
        fwVar.w();
    }

    public void setTextStartPaddingResource(int i) {
        fw fwVar = this.g;
        if (fwVar != null) {
            float dimension = fwVar.g0.getResources().getDimension(i);
            if (fwVar.b0 != dimension) {
                fwVar.b0 = dimension;
                fwVar.invalidateSelf();
                fwVar.w();
            }
        }
    }
}
