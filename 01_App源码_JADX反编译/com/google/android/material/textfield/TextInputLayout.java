package com.google.android.material.textfield;

import a.a50;
import a.bt1;
import a.cc0;
import a.co1;
import a.d;
import a.do1;
import a.du;
import a.dv0;
import a.e21;
import a.eo1;
import a.et;
import a.ev0;
import a.f11;
import a.f21;
import a.fc0;
import a.fo1;
import a.fz;
import a.go1;
import a.gz;
import a.hf0;
import a.hm;
import a.ht1;
import a.ib0;
import a.io1;
import a.jf1;
import a.jo1;
import a.k11;
import a.lb1;
import a.lo1;
import a.mb0;
import a.o10;
import a.of;
import a.p10;
import a.q10;
import a.q30;
import a.ql;
import a.qn;
import a.qt1;
import a.tw;
import a.ul1;
import a.uq1;
import a.vn1;
import a.wj1;
import a.xj1;
import a.xk1;
import a.xs;
import a.yd0;
import a.yi1;
import a.yo;
import a.ys1;
import a.yw;
import a.zd0;
import a.zs1;
import a.zz;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    public static final int[][] A0 = {new int[]{R.attr.state_pressed}, new int[0]};
    public ColorStateList A;
    public ColorStateList B;
    public boolean C;
    public CharSequence D;
    public boolean E;
    public f21 F;
    public f21 G;
    public StateListDrawable H;
    public boolean I;
    public f21 J;
    public f21 K;
    public xj1 L;
    public boolean M;
    public final int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Rect V;
    public final Rect W;
    public final RectF a0;
    public Typeface b0;
    public final FrameLayout c;
    public ColorDrawable c0;
    public final ul1 d;
    public int d0;
    public final zd0 e;
    public final LinkedHashSet e0;
    public EditText f;
    public ColorDrawable f0;
    public CharSequence g;
    public int g0;
    public int h;
    public Drawable h0;
    public int i;
    public ColorStateList i0;
    public int j;
    public ColorStateList j0;
    public int k;
    public int k0;
    public final ev0 l;
    public int l0;
    public boolean m;
    public int m0;
    public int n;
    public ColorStateList n0;
    public boolean o;
    public int o0;
    public fo1 p;
    public int p0;
    public yo q;
    public int q0;
    public int r;
    public int r0;
    public int s;
    public int s0;
    public CharSequence t;
    public boolean t0;
    public boolean u;
    public final tw u0;
    public yo v;
    public boolean v0;
    public ColorStateList w;
    public boolean w0;
    public int x;
    public ValueAnimator x0;
    public hf0 y;
    public boolean y0;
    public hf0 z;
    public boolean z0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, com.omarea.vtools.R.attr.textInputStyle, com.omarea.vtools.R.style.Widget_Design_TextInputLayout), attributeSet, com.omarea.vtools.R.attr.textInputStyle);
        ?? r4;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = new ev0(this);
        this.p = new co1();
        this.V = new Rect();
        this.W = new Rect();
        this.a0 = new RectF();
        this.e0 = new LinkedHashSet();
        tw twVar = new tw(this);
        this.u0 = twVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.c = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = hm.f217a;
        twVar.Q = linearInterpolator;
        twVar.h(false);
        twVar.P = linearInterpolator;
        twVar.h(false);
        if (twVar.g != 8388659) {
            twVar.g = 8388659;
            twVar.h(false);
        }
        int[] iArr = lb1.E;
        q30.n(context2, attributeSet, com.omarea.vtools.R.attr.textInputStyle, com.omarea.vtools.R.style.Widget_Design_TextInputLayout);
        q30.r(context2, attributeSet, iArr, com.omarea.vtools.R.attr.textInputStyle, com.omarea.vtools.R.style.Widget_Design_TextInputLayout, 22, 20, 38, 43, 47);
        ql qlVar = new ql(context2, context2.obtainStyledAttributes(attributeSet, iArr, com.omarea.vtools.R.attr.textInputStyle, com.omarea.vtools.R.style.Widget_Design_TextInputLayout));
        ul1 ul1Var = new ul1(this, qlVar);
        this.d = ul1Var;
        this.C = qlVar.h(46, true);
        setHint(qlVar.A(4));
        this.w0 = qlVar.h(45, true);
        this.v0 = qlVar.h(40, true);
        if (qlVar.C(6)) {
            setMinEms(qlVar.o(6, -1));
        } else if (qlVar.C(3)) {
            setMinWidth(qlVar.k(3, -1));
        }
        if (qlVar.C(5)) {
            setMaxEms(qlVar.o(5, -1));
        } else if (qlVar.C(2)) {
            setMaxWidth(qlVar.k(2, -1));
        }
        this.L = xj1.b(context2, attributeSet, com.omarea.vtools.R.attr.textInputStyle, com.omarea.vtools.R.style.Widget_Design_TextInputLayout).a();
        this.N = context2.getResources().getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.P = qlVar.j(9, 0);
        this.R = qlVar.k(16, context2.getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.S = qlVar.k(17, context2.getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.Q = this.R;
        float dimension = ((TypedArray) qlVar.e).getDimension(13, -1.0f);
        float dimension2 = ((TypedArray) qlVar.e).getDimension(12, -1.0f);
        float dimension3 = ((TypedArray) qlVar.e).getDimension(10, -1.0f);
        float dimension4 = ((TypedArray) qlVar.e).getDimension(11, -1.0f);
        wj1 e = this.L.e();
        if (dimension >= 0.0f) {
            e.e = new d(dimension);
        }
        if (dimension2 >= 0.0f) {
            e.f = new d(dimension2);
        }
        if (dimension3 >= 0.0f) {
            e.g = new d(dimension3);
        }
        if (dimension4 >= 0.0f) {
            e.h = new d(dimension4);
        }
        this.L = e.a();
        ColorStateList R = q30.R(context2, qlVar, 7);
        if (R != null) {
            int defaultColor = R.getDefaultColor();
            this.o0 = defaultColor;
            this.U = defaultColor;
            if (R.isStateful()) {
                this.p0 = R.getColorForState(new int[]{-16842910}, -1);
                this.q0 = R.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.r0 = R.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.q0 = this.o0;
                ColorStateList b = gz.b(context2, com.omarea.vtools.R.color.mtrl_filled_background_color);
                this.p0 = b.getColorForState(new int[]{-16842910}, -1);
                this.r0 = b.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.U = 0;
            this.o0 = 0;
            this.p0 = 0;
            this.q0 = 0;
            this.r0 = 0;
        }
        if (qlVar.C(1)) {
            ColorStateList i = qlVar.i(1);
            this.j0 = i;
            this.i0 = i;
        }
        ColorStateList R2 = q30.R(context2, qlVar, 14);
        this.m0 = ((TypedArray) qlVar.e).getColor(14, 0);
        Object obj = gz.f201a;
        this.k0 = fz.a(context2, com.omarea.vtools.R.color.mtrl_textinput_default_box_stroke_color);
        this.s0 = fz.a(context2, com.omarea.vtools.R.color.mtrl_textinput_disabled_color);
        this.l0 = fz.a(context2, com.omarea.vtools.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (R2 != null) {
            setBoxStrokeColorStateList(R2);
        }
        if (qlVar.C(15)) {
            setBoxStrokeErrorColor(q30.R(context2, qlVar, 15));
        }
        if (qlVar.x(47, -1) != -1) {
            r4 = 0;
            setHintTextAppearance(qlVar.x(47, 0));
        } else {
            r4 = 0;
        }
        int x = qlVar.x(38, r4);
        CharSequence A = qlVar.A(33);
        int o = qlVar.o(32, 1);
        boolean h = qlVar.h(34, r4);
        int x2 = qlVar.x(43, r4);
        boolean h2 = qlVar.h(42, r4);
        CharSequence A2 = qlVar.A(41);
        int x3 = qlVar.x(55, r4);
        CharSequence A3 = qlVar.A(54);
        boolean h3 = qlVar.h(18, r4);
        setCounterMaxLength(qlVar.o(19, -1));
        this.s = qlVar.x(22, 0);
        this.r = qlVar.x(20, 0);
        setBoxBackgroundMode(qlVar.o(8, 0));
        setErrorContentDescription(A);
        setErrorAccessibilityLiveRegion(o);
        setCounterOverflowTextAppearance(this.r);
        setHelperTextTextAppearance(x2);
        setErrorTextAppearance(x);
        setCounterTextAppearance(this.s);
        setPlaceholderText(A3);
        setPlaceholderTextAppearance(x3);
        if (qlVar.C(39)) {
            setErrorTextColor(qlVar.i(39));
        }
        if (qlVar.C(44)) {
            setHelperTextColor(qlVar.i(44));
        }
        if (qlVar.C(48)) {
            setHintTextColor(qlVar.i(48));
        }
        if (qlVar.C(23)) {
            setCounterTextColor(qlVar.i(23));
        }
        if (qlVar.C(21)) {
            setCounterOverflowTextColor(qlVar.i(21));
        }
        if (qlVar.C(56)) {
            setPlaceholderTextColor(qlVar.i(56));
        }
        zd0 zd0Var = new zd0(this, qlVar);
        this.e = zd0Var;
        boolean h4 = qlVar.h(0, true);
        qlVar.K();
        ys1.s(this, 2);
        ht1.l(this, 1);
        frameLayout.addView(ul1Var);
        frameLayout.addView(zd0Var);
        addView(frameLayout);
        setEnabled(h4);
        setHelperTextEnabled(h2);
        setErrorEnabled(h);
        setCounterEnabled(h3);
        setHelperText(A2);
    }

    private Drawable getEditTextBoxBackground() {
        int i;
        EditText editText = this.f;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.F;
        }
        int Q = q30.Q(this.f, com.omarea.vtools.R.attr.colorControlHighlight);
        int i2 = this.O;
        int[][] iArr = A0;
        if (i2 != 2) {
            if (i2 != 1) {
                return null;
            }
            f21 f21Var = this.F;
            int i3 = this.U;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{q30.L0(0.1f, Q, i3), i3}), f21Var, f21Var);
        }
        Context context = getContext();
        f21 f21Var2 = this.F;
        TypedValue p1 = q30.p1(com.omarea.vtools.R.attr.colorSurface, context, "TextInputLayout");
        int i4 = p1.resourceId;
        if (i4 != 0) {
            Object obj = gz.f201a;
            i = fz.a(context, i4);
        } else {
            i = p1.data;
        }
        f21 f21Var3 = new f21(f21Var2.c.f124a);
        int L0 = q30.L0(0.1f, Q, i);
        f21Var3.l(new ColorStateList(iArr, new int[]{L0, 0}));
        f21Var3.setTint(i);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{L0, i});
        f21 f21Var4 = new f21(f21Var2.c.f124a);
        f21Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, f21Var3, f21Var4), f21Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.H == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.H = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.H.addState(new int[0], f(false));
        }
        return this.H;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.G == null) {
            this.G = f(true);
        }
        return this.G;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f = editText;
        int i = this.h;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.j);
        }
        int i2 = this.i;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.k);
        }
        this.I = false;
        i();
        setTextInputAccessibilityDelegate(new eo1(this));
        Typeface typeface = this.f.getTypeface();
        tw twVar = this.u0;
        twVar.m(typeface);
        float textSize = this.f.getTextSize();
        if (twVar.h != textSize) {
            twVar.h = textSize;
            twVar.h(false);
        }
        float letterSpacing = this.f.getLetterSpacing();
        if (twVar.W != letterSpacing) {
            twVar.W = letterSpacing;
            twVar.h(false);
        }
        int gravity = this.f.getGravity();
        int i3 = (gravity & (-113)) | 48;
        if (twVar.g != i3) {
            twVar.g = i3;
            twVar.h(false);
        }
        if (twVar.f != gravity) {
            twVar.f = gravity;
            twVar.h(false);
        }
        this.f.addTextChangedListener(new yi1(1, this));
        if (this.i0 == null) {
            this.i0 = this.f.getHintTextColors();
        }
        if (this.C) {
            if (TextUtils.isEmpty(this.D)) {
                CharSequence hint = this.f.getHint();
                this.g = hint;
                setHint(hint);
                this.f.setHint((CharSequence) null);
            }
            this.E = true;
        }
        if (this.q != null) {
            n(this.f.getText());
        }
        q();
        this.l.b();
        this.d.bringToFront();
        zd0 zd0Var = this.e;
        zd0Var.bringToFront();
        Iterator it = this.e0.iterator();
        while (it.hasNext()) {
            ((yd0) it.next()).a(this);
        }
        zd0Var.l();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.D)) {
            return;
        }
        this.D = charSequence;
        tw twVar = this.u0;
        if (charSequence == null || !TextUtils.equals(twVar.A, charSequence)) {
            twVar.A = charSequence;
            twVar.B = null;
            Bitmap bitmap = twVar.E;
            if (bitmap != null) {
                bitmap.recycle();
                twVar.E = null;
            }
            twVar.h(false);
        }
        if (this.t0) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.u == z) {
            return;
        }
        if (z) {
            yo yoVar = this.v;
            if (yoVar != null) {
                this.c.addView(yoVar);
                this.v.setVisibility(0);
            }
        } else {
            yo yoVar2 = this.v;
            if (yoVar2 != null) {
                yoVar2.setVisibility(8);
            }
            this.v = null;
        }
        this.u = z;
    }

    public final void a(float f) {
        tw twVar = this.u0;
        if (twVar.b == f) {
            return;
        }
        int i = 2;
        if (this.x0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.x0 = valueAnimator;
            valueAnimator.setInterpolator(q30.o1(getContext(), com.omarea.vtools.R.attr.motionEasingEmphasizedInterpolator, hm.b));
            this.x0.setDuration(q30.n1(getContext(), com.omarea.vtools.R.attr.motionDurationMedium4, 167));
            this.x0.addUpdateListener(new et(i, this));
        }
        this.x0.setFloatValues(twVar.b, f);
        this.x0.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.c;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        f21 f21Var = this.F;
        if (f21Var == null) {
            return;
        }
        xj1 xj1Var = f21Var.c.f124a;
        xj1 xj1Var2 = this.L;
        if (xj1Var != xj1Var2) {
            f21Var.setShapeAppearanceModel(xj1Var2);
        }
        if (this.O == 2 && (i = this.Q) > -1 && (i2 = this.T) != 0) {
            f21 f21Var2 = this.F;
            f21Var2.c.k = i;
            f21Var2.invalidateSelf();
            ColorStateList valueOf = ColorStateList.valueOf(i2);
            e21 e21Var = f21Var2.c;
            if (e21Var.d != valueOf) {
                e21Var.d = valueOf;
                f21Var2.onStateChange(f21Var2.getState());
            }
        }
        int i3 = this.U;
        if (this.O == 1) {
            i3 = yw.b(this.U, q30.P(getContext(), com.omarea.vtools.R.attr.colorSurface, 0));
        }
        this.U = i3;
        this.F.l(ColorStateList.valueOf(i3));
        f21 f21Var3 = this.J;
        if (f21Var3 != null && this.K != null) {
            if (this.Q > -1 && this.T != 0) {
                f21Var3.l(this.f.isFocused() ? ColorStateList.valueOf(this.k0) : ColorStateList.valueOf(this.T));
                this.K.l(ColorStateList.valueOf(this.T));
            }
            invalidate();
        }
        r();
    }

    public final int c() {
        float d;
        if (!this.C) {
            return 0;
        }
        int i = this.O;
        tw twVar = this.u0;
        if (i == 0) {
            d = twVar.d();
        } else {
            if (i != 2) {
                return 0;
            }
            d = twVar.d() / 2.0f;
        }
        return (int) d;
    }

    public final hf0 d() {
        hf0 hf0Var = new hf0();
        hf0Var.z = 3;
        hf0Var.e = q30.n1(getContext(), com.omarea.vtools.R.attr.motionDurationShort2, 87);
        hf0Var.f = q30.o1(getContext(), com.omarea.vtools.R.attr.motionEasingLinearInterpolator, hm.f217a);
        return hf0Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.g != null) {
            boolean z = this.E;
            this.E = false;
            CharSequence hint = editText.getHint();
            this.f.setHint(this.g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f.setHint(hint);
                this.E = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.c;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure newChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(newChild, i);
            if (childAt == this.f) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.z0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.z0 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        f21 f21Var;
        int i;
        super.draw(canvas);
        boolean z = this.C;
        tw twVar = this.u0;
        if (z) {
            twVar.getClass();
            int save = canvas.save();
            if (twVar.B != null) {
                RectF rectF = twVar.e;
                if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
                    TextPaint textPaint = twVar.N;
                    textPaint.setTextSize(twVar.G);
                    float f = twVar.p;
                    float f2 = twVar.q;
                    float f3 = twVar.F;
                    if (f3 != 1.0f) {
                        canvas.scale(f3, f3, f, f2);
                    }
                    if (twVar.d0 <= 1 || twVar.C) {
                        canvas.translate(f, f2);
                        twVar.Y.draw(canvas);
                    } else {
                        float lineStart = twVar.p - twVar.Y.getLineStart(0);
                        int alpha = textPaint.getAlpha();
                        canvas.translate(lineStart, f2);
                        float f4 = alpha;
                        textPaint.setAlpha((int) (twVar.b0 * f4));
                        int i2 = Build.VERSION.SDK_INT;
                        if (i2 >= 31) {
                            float f5 = twVar.H;
                            float f6 = twVar.I;
                            float f7 = twVar.J;
                            int i3 = twVar.K;
                            textPaint.setShadowLayer(f5, f6, f7, yw.d(i3, (textPaint.getAlpha() * Color.alpha(i3)) / 255));
                        }
                        twVar.Y.draw(canvas);
                        textPaint.setAlpha((int) (twVar.a0 * f4));
                        if (i2 >= 31) {
                            float f8 = twVar.H;
                            float f9 = twVar.I;
                            float f10 = twVar.J;
                            int i4 = twVar.K;
                            textPaint.setShadowLayer(f8, f9, f10, yw.d(i4, (Color.alpha(i4) * textPaint.getAlpha()) / 255));
                        }
                        int lineBaseline = twVar.Y.getLineBaseline(0);
                        CharSequence charSequence = twVar.c0;
                        float f11 = lineBaseline;
                        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, textPaint);
                        if (i2 >= 31) {
                            textPaint.setShadowLayer(twVar.H, twVar.I, twVar.J, twVar.K);
                        }
                        String trim = twVar.c0.toString().trim();
                        if (trim.endsWith("…")) {
                            i = 0;
                            trim = trim.substring(0, trim.length() - 1);
                        } else {
                            i = 0;
                        }
                        String str = trim;
                        textPaint.setAlpha(alpha);
                        canvas.drawText(str, 0, Math.min(twVar.Y.getLineEnd(i), str.length()), 0.0f, f11, (Paint) textPaint);
                    }
                    canvas.restoreToCount(save);
                }
            }
        }
        if (this.K == null || (f21Var = this.J) == null) {
            return;
        }
        f21Var.draw(canvas);
        if (this.f.isFocused()) {
            Rect bounds = this.K.getBounds();
            Rect bounds2 = this.J.getBounds();
            float f12 = twVar.b;
            int centerX = bounds2.centerX();
            bounds.left = hm.c(f12, centerX, bounds2.left);
            bounds.right = hm.c(f12, centerX, bounds2.right);
            this.K.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.y0) {
            return;
        }
        this.y0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        tw twVar = this.u0;
        if (twVar != null) {
            twVar.L = drawableState;
            ColorStateList colorStateList2 = twVar.k;
            if ((colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = twVar.j) != null && colorStateList.isStateful())) {
                twVar.h(false);
                z = true;
                if (this.f != null) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    t(bt1.c(this) && isEnabled(), false);
                }
                q();
                w();
                if (z) {
                    invalidate();
                }
                this.y0 = false;
            }
        }
        z = false;
        if (this.f != null) {
        }
        q();
        w();
        if (z) {
        }
        this.y0 = false;
    }

    public final boolean e() {
        return this.C && !TextUtils.isEmpty(this.D) && (this.F instanceof q10);
    }

    public final f21 f(boolean z) {
        int i;
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f;
        float popupElevation = editText instanceof k11 ? ((k11) editText).getPopupElevation() : getResources().getDimensionPixelOffset(com.omarea.vtools.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        jf1 jf1Var = new jf1();
        jf1 jf1Var2 = new jf1();
        jf1 jf1Var3 = new jf1();
        jf1 jf1Var4 = new jf1();
        fc0 Q = xk1.Q();
        fc0 Q2 = xk1.Q();
        fc0 Q3 = xk1.Q();
        fc0 Q4 = xk1.Q();
        d dVar = new d(f);
        d dVar2 = new d(f);
        d dVar3 = new d(dimensionPixelOffset);
        d dVar4 = new d(dimensionPixelOffset);
        xj1 xj1Var = new xj1();
        xj1Var.f716a = jf1Var;
        xj1Var.b = jf1Var2;
        xj1Var.c = jf1Var3;
        xj1Var.d = jf1Var4;
        xj1Var.e = dVar;
        xj1Var.f = dVar2;
        xj1Var.g = dVar4;
        xj1Var.h = dVar3;
        xj1Var.i = Q;
        xj1Var.j = Q2;
        xj1Var.k = Q3;
        xj1Var.l = Q4;
        Context context = getContext();
        Paint paint = f21.y;
        TypedValue p1 = q30.p1(com.omarea.vtools.R.attr.colorSurface, context, f21.class.getSimpleName());
        int i2 = p1.resourceId;
        if (i2 != 0) {
            Object obj = gz.f201a;
            i = fz.a(context, i2);
        } else {
            i = p1.data;
        }
        f21 f21Var = new f21();
        f21Var.j(context);
        f21Var.l(ColorStateList.valueOf(i));
        f21Var.k(popupElevation);
        f21Var.setShapeAppearanceModel(xj1Var);
        e21 e21Var = f21Var.c;
        if (e21Var.h == null) {
            e21Var.h = new Rect();
        }
        f21Var.c.h.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        f21Var.invalidateSelf();
        return f21Var;
    }

    public final int g(int i, boolean z) {
        int compoundPaddingLeft = this.f.getCompoundPaddingLeft() + i;
        return (getPrefixText() == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public f21 getBoxBackground() {
        int i = this.O;
        if (i == 1 || i == 2) {
            return this.F;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.U;
    }

    public int getBoxBackgroundMode() {
        return this.O;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean G0 = q30.G0(this);
        RectF rectF = this.a0;
        return G0 ? this.L.h.a(rectF) : this.L.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean G0 = q30.G0(this);
        RectF rectF = this.a0;
        return G0 ? this.L.g.a(rectF) : this.L.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean G0 = q30.G0(this);
        RectF rectF = this.a0;
        return G0 ? this.L.e.a(rectF) : this.L.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean G0 = q30.G0(this);
        RectF rectF = this.a0;
        return G0 ? this.L.f.a(rectF) : this.L.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.m0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.n0;
    }

    public int getBoxStrokeWidth() {
        return this.R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.S;
    }

    public int getCounterMaxLength() {
        return this.n;
    }

    public CharSequence getCounterOverflowDescription() {
        yo yoVar;
        if (this.m && this.o && (yoVar = this.q) != null) {
            return yoVar.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.B;
    }

    public ColorStateList getCounterTextColor() {
        return this.A;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.i0;
    }

    public EditText getEditText() {
        return this.f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.e.i.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.e.i.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.e.o;
    }

    public int getEndIconMode() {
        return this.e.k;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.e.p;
    }

    public CheckableImageButton getEndIconView() {
        return this.e.i;
    }

    public CharSequence getError() {
        ev0 ev0Var = this.l;
        if (ev0Var.q) {
            return ev0Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.l.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.l.s;
    }

    public int getErrorCurrentTextColors() {
        yo yoVar = this.l.r;
        if (yoVar != null) {
            return yoVar.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.e.e.getDrawable();
    }

    public CharSequence getHelperText() {
        ev0 ev0Var = this.l;
        if (ev0Var.x) {
            return ev0Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        yo yoVar = this.l.y;
        if (yoVar != null) {
            return yoVar.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.C) {
            return this.D;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.u0.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        tw twVar = this.u0;
        return twVar.e(twVar.k);
    }

    public ColorStateList getHintTextColor() {
        return this.j0;
    }

    public fo1 getLengthCounter() {
        return this.p;
    }

    public int getMaxEms() {
        return this.i;
    }

    public int getMaxWidth() {
        return this.k;
    }

    public int getMinEms() {
        return this.h;
    }

    public int getMinWidth() {
        return this.j;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.e.i.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.e.i.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.u) {
            return this.t;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.x;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.w;
    }

    public CharSequence getPrefixText() {
        return this.d.e;
    }

    public ColorStateList getPrefixTextColor() {
        return this.d.d.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.d.d;
    }

    public xj1 getShapeAppearanceModel() {
        return this.L;
    }

    public CharSequence getStartIconContentDescription() {
        return this.d.f.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.d.f.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.d.i;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.d.j;
    }

    public CharSequence getSuffixText() {
        return this.e.r;
    }

    public ColorStateList getSuffixTextColor() {
        return this.e.s.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.e.s;
    }

    public Typeface getTypeface() {
        return this.b0;
    }

    public final int h(int i, boolean z) {
        int compoundPaddingRight = i - this.f.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    public final void i() {
        int i = this.O;
        if (i == 0) {
            this.F = null;
            this.J = null;
            this.K = null;
        } else if (i == 1) {
            this.F = new f21(this.L);
            this.J = new f21();
            this.K = new f21();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.O + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.C || (this.F instanceof q10)) {
                this.F = new f21(this.L);
            } else {
                xj1 xj1Var = this.L;
                int i2 = q10.A;
                if (xj1Var == null) {
                    xj1Var = new xj1();
                }
                this.F = new p10(new o10(xj1Var, new RectF()));
            }
            this.J = null;
            this.K = null;
        }
        r();
        w();
        if (this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.P = getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (q30.E0(getContext())) {
                this.P = getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f != null && this.O == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.f;
                WeakHashMap weakHashMap = qt1.f501a;
                zs1.k(editText, zs1.f(editText), getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_filled_edittext_font_2_0_padding_top), zs1.e(this.f), getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (q30.E0(getContext())) {
                EditText editText2 = this.f;
                WeakHashMap weakHashMap2 = qt1.f501a;
                zs1.k(editText2, zs1.f(editText2), getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_filled_edittext_font_1_3_padding_top), zs1.e(this.f), getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.O != 0) {
            s();
        }
        EditText editText3 = this.f;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.O;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public final void j() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int i;
        int i2;
        if (e()) {
            int width = this.f.getWidth();
            int gravity = this.f.getGravity();
            tw twVar = this.u0;
            boolean b = twVar.b(twVar.A);
            twVar.C = b;
            Rect rect = twVar.d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (b) {
                        i2 = rect.left;
                        f3 = i2;
                    } else {
                        f = rect.right;
                        f2 = twVar.Z;
                    }
                } else if (b) {
                    f = rect.right;
                    f2 = twVar.Z;
                } else {
                    i2 = rect.left;
                    f3 = i2;
                }
                float max = Math.max(f3, rect.left);
                rectF = this.a0;
                rectF.left = max;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (twVar.Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (twVar.C) {
                        f4 = max + twVar.Z;
                    } else {
                        i = rect.right;
                        f4 = i;
                    }
                } else if (twVar.C) {
                    i = rect.right;
                    f4 = i;
                } else {
                    f4 = twVar.Z + max;
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = twVar.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f5 = rectF.left;
                float f6 = this.N;
                rectF.left = f5 - f6;
                rectF.right += f6;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.Q);
                q10 q10Var = (q10) this.F;
                q10Var.getClass();
                q10Var.p(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f2 = twVar.Z / 2.0f;
            f3 = f - f2;
            float max2 = Math.max(f3, rect.left);
            rectF = this.a0;
            rectF.left = max2;
            rectF.top = rect.top;
            if (gravity != 17) {
            }
            f4 = (width / 2.0f) + (twVar.Z / 2.0f);
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = twVar.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(TextView textView, int i) {
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(com.omarea.vtools.R.style.TextAppearance_AppCompat_Caption);
        Context context = getContext();
        Object obj = gz.f201a;
        textView.setTextColor(fz.a(context, com.omarea.vtools.R.color.design_error));
    }

    public final boolean m() {
        ev0 ev0Var = this.l;
        return (ev0Var.o != 1 || ev0Var.r == null || TextUtils.isEmpty(ev0Var.p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((co1) this.p).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.o;
        int i = this.n;
        String str = null;
        if (i == -1) {
            this.q.setText(String.valueOf(length));
            this.q.setContentDescription(null);
            this.o = false;
        } else {
            this.o = length > i;
            Context context = getContext();
            this.q.setContentDescription(context.getString(this.o ? com.omarea.vtools.R.string.character_counter_overflowed_content_description : com.omarea.vtools.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.n)));
            if (z != this.o) {
                o();
            }
            String str2 = xs.d;
            Locale locale = Locale.getDefault();
            int i2 = jo1.f287a;
            xs xsVar = io1.a(locale) == 1 ? xs.g : xs.f;
            yo yoVar = this.q;
            String string = getContext().getString(com.omarea.vtools.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.n));
            if (string == null) {
                xsVar.getClass();
            } else {
                str = xsVar.c(string, xsVar.c).toString();
            }
            yoVar.setText(str);
        }
        if (this.f == null || z == this.o) {
            return;
        }
        t(false, false);
        w();
        q();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        yo yoVar = this.q;
        if (yoVar != null) {
            l(yoVar, this.o ? this.r : this.s);
            if (!this.o && (colorStateList2 = this.A) != null) {
                this.q.setTextColor(colorStateList2);
            }
            if (!this.o || (colorStateList = this.B) == null) {
                return;
            }
            this.q.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.u0.g(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f;
        if (editText != null) {
            Rect rect = this.V;
            a50.a(this, editText, rect);
            f21 f21Var = this.J;
            if (f21Var != null) {
                int i5 = rect.bottom;
                f21Var.setBounds(rect.left, i5 - this.R, rect.right, i5);
            }
            f21 f21Var2 = this.K;
            if (f21Var2 != null) {
                int i6 = rect.bottom;
                f21Var2.setBounds(rect.left, i6 - this.S, rect.right, i6);
            }
            if (this.C) {
                float textSize = this.f.getTextSize();
                tw twVar = this.u0;
                if (twVar.h != textSize) {
                    twVar.h = textSize;
                    twVar.h(false);
                }
                int gravity = this.f.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (twVar.g != i7) {
                    twVar.g = i7;
                    twVar.h(false);
                }
                if (twVar.f != gravity) {
                    twVar.f = gravity;
                    twVar.h(false);
                }
                if (this.f == null) {
                    throw new IllegalStateException();
                }
                boolean G0 = q30.G0(this);
                int i8 = rect.bottom;
                Rect rect2 = this.W;
                rect2.bottom = i8;
                int i9 = this.O;
                if (i9 == 1) {
                    rect2.left = g(rect.left, G0);
                    rect2.top = rect.top + this.P;
                    rect2.right = h(rect.right, G0);
                } else if (i9 != 2) {
                    rect2.left = g(rect.left, G0);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, G0);
                } else {
                    rect2.left = this.f.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.f.getPaddingRight();
                }
                int i10 = rect2.left;
                int i11 = rect2.top;
                int i12 = rect2.right;
                int i13 = rect2.bottom;
                Rect rect3 = twVar.d;
                if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                    rect3.set(i10, i11, i12, i13);
                    twVar.M = true;
                }
                if (this.f == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = twVar.O;
                textPaint.setTextSize(twVar.h);
                textPaint.setTypeface(twVar.u);
                textPaint.setLetterSpacing(twVar.W);
                float f = -textPaint.ascent();
                rect2.left = this.f.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.O != 1 || this.f.getMinLines() > 1) ? rect.top + this.f.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.f.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.O != 1 || this.f.getMinLines() > 1) ? rect.bottom - this.f.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i14 = rect2.left;
                int i15 = rect2.top;
                int i16 = rect2.right;
                Rect rect4 = twVar.c;
                if (rect4.left != i14 || rect4.top != i15 || rect4.right != i16 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i14, i15, i16, compoundPaddingBottom);
                    twVar.M = true;
                }
                twVar.h(false);
                if (!e() || this.t0) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        int max;
        super.onMeasure(i, i2);
        EditText editText2 = this.f;
        int i3 = 1;
        zd0 zd0Var = this.e;
        boolean z = false;
        if (editText2 != null && this.f.getMeasuredHeight() < (max = Math.max(zd0Var.getMeasuredHeight(), this.d.getMeasuredHeight()))) {
            this.f.setMinimumHeight(max);
            z = true;
        }
        boolean p = p();
        if (z || p) {
            this.f.post(new do1(this, i3));
        }
        if (this.v != null && (editText = this.f) != null) {
            this.v.setGravity(editText.getGravity());
            this.v.setPadding(this.f.getCompoundPaddingLeft(), this.f.getCompoundPaddingTop(), this.f.getCompoundPaddingRight(), this.f.getCompoundPaddingBottom());
        }
        zd0Var.l();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof go1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        go1 go1Var = (go1) parcelable;
        super.onRestoreInstanceState(go1Var.c);
        setError(go1Var.e);
        if (go1Var.f) {
            post(new do1(this, 0));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.M) {
            zz zzVar = this.L.e;
            RectF rectF = this.a0;
            float a2 = zzVar.a(rectF);
            float a3 = this.L.f.a(rectF);
            float a4 = this.L.h.a(rectF);
            float a5 = this.L.g.a(rectF);
            xj1 xj1Var = this.L;
            xk1 xk1Var = xj1Var.f716a;
            xk1 xk1Var2 = xj1Var.b;
            xk1 xk1Var3 = xj1Var.d;
            xk1 xk1Var4 = xj1Var.c;
            fc0 Q = xk1.Q();
            fc0 Q2 = xk1.Q();
            fc0 Q3 = xk1.Q();
            fc0 Q4 = xk1.Q();
            wj1.b(xk1Var2);
            wj1.b(xk1Var);
            wj1.b(xk1Var4);
            wj1.b(xk1Var3);
            d dVar = new d(a3);
            d dVar2 = new d(a2);
            d dVar3 = new d(a5);
            d dVar4 = new d(a4);
            xj1 xj1Var2 = new xj1();
            xj1Var2.f716a = xk1Var2;
            xj1Var2.b = xk1Var;
            xj1Var2.c = xk1Var3;
            xj1Var2.d = xk1Var4;
            xj1Var2.e = dVar;
            xj1Var2.f = dVar2;
            xj1Var2.g = dVar4;
            xj1Var2.h = dVar3;
            xj1Var2.i = Q;
            xj1Var2.j = Q2;
            xj1Var2.k = Q3;
            xj1Var2.l = Q4;
            this.M = z;
            setShapeAppearanceModel(xj1Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        go1 go1Var = new go1(super.onSaveInstanceState());
        if (m()) {
            go1Var.e = getError();
        }
        zd0 zd0Var = this.e;
        go1Var.f = zd0Var.k != 0 && zd0Var.i.isChecked();
        return go1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p() {
        boolean z;
        zd0 zd0Var;
        Drawable[] a2;
        ColorDrawable colorDrawable;
        Drawable drawable;
        ColorDrawable colorDrawable2;
        if (this.f == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            ul1 ul1Var = this.d;
            if (ul1Var.getMeasuredWidth() > 0) {
                int measuredWidth = ul1Var.getMeasuredWidth() - this.f.getPaddingLeft();
                if (this.c0 == null || this.d0 != measuredWidth) {
                    ColorDrawable colorDrawable3 = new ColorDrawable();
                    this.c0 = colorDrawable3;
                    this.d0 = measuredWidth;
                    colorDrawable3.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] a3 = lo1.a(this.f);
                Drawable drawable2 = a3[0];
                ColorDrawable colorDrawable4 = this.c0;
                if (drawable2 != colorDrawable4) {
                    lo1.e(this.f, colorDrawable4, a3[1], a3[2], a3[3]);
                    z = true;
                    zd0Var = this.e;
                    if ((!zd0Var.d() || ((zd0Var.k != 0 && zd0Var.c()) || zd0Var.r != null)) && zd0Var.getMeasuredWidth() > 0) {
                        int measuredWidth2 = zd0Var.s.getMeasuredWidth() - this.f.getPaddingRight();
                        if (!zd0Var.d()) {
                            checkableImageButton = zd0Var.e;
                        } else if (zd0Var.k != 0 && zd0Var.c()) {
                            checkableImageButton = zd0Var.i;
                        }
                        if (checkableImageButton != null) {
                            measuredWidth2 = f11.c((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()) + checkableImageButton.getMeasuredWidth() + measuredWidth2;
                        }
                        a2 = lo1.a(this.f);
                        colorDrawable = this.f0;
                        if (colorDrawable != null || this.g0 == measuredWidth2) {
                            if (colorDrawable == null) {
                                ColorDrawable colorDrawable5 = new ColorDrawable();
                                this.f0 = colorDrawable5;
                                this.g0 = measuredWidth2;
                                colorDrawable5.setBounds(0, 0, measuredWidth2, 1);
                            }
                            drawable = a2[2];
                            colorDrawable2 = this.f0;
                            if (drawable == colorDrawable2) {
                                this.h0 = drawable;
                                lo1.e(this.f, a2[0], a2[1], colorDrawable2, a2[3]);
                            } else {
                                z2 = z;
                            }
                        } else {
                            this.g0 = measuredWidth2;
                            colorDrawable.setBounds(0, 0, measuredWidth2, 1);
                            lo1.e(this.f, a2[0], a2[1], this.f0, a2[3]);
                        }
                    } else {
                        if (this.f0 == null) {
                            return z;
                        }
                        Drawable[] a4 = lo1.a(this.f);
                        if (a4[2] == this.f0) {
                            lo1.e(this.f, a4[0], a4[1], this.h0, a4[3]);
                        } else {
                            z2 = z;
                        }
                        this.f0 = null;
                    }
                    return z2;
                }
                z = false;
                zd0Var = this.e;
                if (zd0Var.d()) {
                }
                int measuredWidth22 = zd0Var.s.getMeasuredWidth() - this.f.getPaddingRight();
                if (!zd0Var.d()) {
                }
                if (checkableImageButton != null) {
                }
                a2 = lo1.a(this.f);
                colorDrawable = this.f0;
                if (colorDrawable != null) {
                }
                if (colorDrawable == null) {
                }
                drawable = a2[2];
                colorDrawable2 = this.f0;
                if (drawable == colorDrawable2) {
                }
                return z2;
            }
        }
        if (this.c0 != null) {
            Drawable[] a5 = lo1.a(this.f);
            lo1.e(this.f, null, a5[1], a5[2], a5[3]);
            this.c0 = null;
            z = true;
            zd0Var = this.e;
            if (zd0Var.d()) {
            }
            int measuredWidth222 = zd0Var.s.getMeasuredWidth() - this.f.getPaddingRight();
            if (!zd0Var.d()) {
            }
            if (checkableImageButton != null) {
            }
            a2 = lo1.a(this.f);
            colorDrawable = this.f0;
            if (colorDrawable != null) {
            }
            if (colorDrawable == null) {
            }
            drawable = a2[2];
            colorDrawable2 = this.f0;
            if (drawable == colorDrawable2) {
            }
            return z2;
        }
        z = false;
        zd0Var = this.e;
        if (zd0Var.d()) {
        }
        int measuredWidth2222 = zd0Var.s.getMeasuredWidth() - this.f.getPaddingRight();
        if (!zd0Var.d()) {
        }
        if (checkableImageButton != null) {
        }
        a2 = lo1.a(this.f);
        colorDrawable = this.f0;
        if (colorDrawable != null) {
        }
        if (colorDrawable == null) {
        }
        drawable = a2[2];
        colorDrawable2 = this.f0;
        if (drawable == colorDrawable2) {
        }
        return z2;
    }

    public final void q() {
        Drawable background;
        yo yoVar;
        EditText editText = this.f;
        if (editText == null || this.O != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = mb0.f371a;
        Drawable mutate = background.mutate();
        if (m()) {
            mutate.setColorFilter(qn.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.o && (yoVar = this.q) != null) {
            mutate.setColorFilter(qn.c(yoVar.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            mutate.clearColorFilter();
            this.f.refreshDrawableState();
        }
    }

    public final void r() {
        EditText editText = this.f;
        if (editText == null || this.F == null) {
            return;
        }
        if ((this.I || editText.getBackground() == null) && this.O != 0) {
            EditText editText2 = this.f;
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.q(editText2, editTextBoxBackground);
            this.I = true;
        }
    }

    public final void s() {
        if (this.O != 1) {
            FrameLayout frameLayout = this.c;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int c = c();
            if (c != layoutParams.topMargin) {
                layoutParams.topMargin = c;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.U != i) {
            this.U = i;
            this.o0 = i;
            this.q0 = i;
            this.r0 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        Context context = getContext();
        Object obj = gz.f201a;
        setBoxBackgroundColor(fz.a(context, i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.o0 = defaultColor;
        this.U = defaultColor;
        this.p0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.q0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.r0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.O) {
            return;
        }
        this.O = i;
        if (this.f != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.P = i;
    }

    public void setBoxCornerFamily(int i) {
        wj1 e = this.L.e();
        zz zzVar = this.L.e;
        xk1 O = xk1.O(i);
        e.f679a = O;
        wj1.b(O);
        e.e = zzVar;
        zz zzVar2 = this.L.f;
        xk1 O2 = xk1.O(i);
        e.b = O2;
        wj1.b(O2);
        e.f = zzVar2;
        zz zzVar3 = this.L.h;
        xk1 O3 = xk1.O(i);
        e.d = O3;
        wj1.b(O3);
        e.h = zzVar3;
        zz zzVar4 = this.L.g;
        xk1 O4 = xk1.O(i);
        e.c = O4;
        wj1.b(O4);
        e.g = zzVar4;
        this.L = e.a();
        b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.m0 != i) {
            this.m0 = i;
            w();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.k0 = colorStateList.getDefaultColor();
            this.s0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.l0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.m0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.m0 != colorStateList.getDefaultColor()) {
            this.m0 = colorStateList.getDefaultColor();
        }
        w();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.n0 != colorStateList) {
            this.n0 = colorStateList;
            w();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.R = i;
        w();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.S = i;
        w();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.m != z) {
            ev0 ev0Var = this.l;
            if (z) {
                yo yoVar = new yo(getContext(), null);
                this.q = yoVar;
                yoVar.setId(com.omarea.vtools.R.id.textinput_counter);
                Typeface typeface = this.b0;
                if (typeface != null) {
                    this.q.setTypeface(typeface);
                }
                this.q.setMaxLines(1);
                ev0Var.a(this.q, 2);
                f11.h((ViewGroup.MarginLayoutParams) this.q.getLayoutParams(), getResources().getDimensionPixelOffset(com.omarea.vtools.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.q != null) {
                    EditText editText = this.f;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                ev0Var.g(this.q, 2);
                this.q = null;
            }
            this.m = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.n != i) {
            if (i > 0) {
                this.n = i;
            } else {
                this.n = -1;
            }
            if (!this.m || this.q == null) {
                return;
            }
            EditText editText = this.f;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.r != i) {
            this.r = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.B != colorStateList) {
            this.B = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.s != i) {
            this.s = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            o();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.i0 = colorStateList;
        this.j0 = colorStateList;
        if (this.f != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.e.i.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.e.i.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        zd0 zd0Var = this.e;
        CharSequence text = i != 0 ? zd0Var.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = zd0Var.i;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.e.i;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(int i) {
        zd0 zd0Var = this.e;
        Drawable V = i != 0 ? q30.V(zd0Var.getContext(), i) : null;
        CheckableImageButton checkableImageButton = zd0Var.i;
        checkableImageButton.setImageDrawable(V);
        if (V != null) {
            ColorStateList colorStateList = zd0Var.m;
            PorterDuff.Mode mode = zd0Var.n;
            TextInputLayout textInputLayout = zd0Var.c;
            xk1.e(textInputLayout, checkableImageButton, colorStateList, mode);
            xk1.h1(textInputLayout, checkableImageButton, zd0Var.m);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        zd0 zd0Var = this.e;
        CheckableImageButton checkableImageButton = zd0Var.i;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = zd0Var.m;
            PorterDuff.Mode mode = zd0Var.n;
            TextInputLayout textInputLayout = zd0Var.c;
            xk1.e(textInputLayout, checkableImageButton, colorStateList, mode);
            xk1.h1(textInputLayout, checkableImageButton, zd0Var.m);
        }
    }

    public void setEndIconMinSize(int i) {
        zd0 zd0Var = this.e;
        if (i < 0) {
            zd0Var.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != zd0Var.o) {
            zd0Var.o = i;
            CheckableImageButton checkableImageButton = zd0Var.i;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = zd0Var.e;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.e.f(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        zd0 zd0Var = this.e;
        View.OnLongClickListener onLongClickListener = zd0Var.q;
        CheckableImageButton checkableImageButton = zd0Var.i;
        checkableImageButton.setOnClickListener(onClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        zd0 zd0Var = this.e;
        zd0Var.q = onLongClickListener;
        CheckableImageButton checkableImageButton = zd0Var.i;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        zd0 zd0Var = this.e;
        zd0Var.p = scaleType;
        zd0Var.i.setScaleType(scaleType);
        zd0Var.e.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        zd0 zd0Var = this.e;
        if (zd0Var.m != colorStateList) {
            zd0Var.m = colorStateList;
            xk1.e(zd0Var.c, zd0Var.i, colorStateList, zd0Var.n);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        zd0 zd0Var = this.e;
        if (zd0Var.n != mode) {
            zd0Var.n = mode;
            xk1.e(zd0Var.c, zd0Var.i, zd0Var.m, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.e.g(z);
    }

    public void setError(CharSequence charSequence) {
        ev0 ev0Var = this.l;
        if (!ev0Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            ev0Var.f();
            return;
        }
        ev0Var.c();
        ev0Var.p = charSequence;
        ev0Var.r.setText(charSequence);
        int i = ev0Var.n;
        if (i != 1) {
            ev0Var.o = 1;
        }
        ev0Var.i(i, ev0Var.o, ev0Var.h(ev0Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        ev0 ev0Var = this.l;
        ev0Var.t = i;
        yo yoVar = ev0Var.r;
        if (yoVar != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            bt1.f(yoVar, i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        ev0 ev0Var = this.l;
        ev0Var.s = charSequence;
        yo yoVar = ev0Var.r;
        if (yoVar != null) {
            yoVar.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        ev0 ev0Var = this.l;
        if (ev0Var.q == z) {
            return;
        }
        ev0Var.c();
        TextInputLayout textInputLayout = ev0Var.h;
        if (z) {
            yo yoVar = new yo(ev0Var.g, null);
            ev0Var.r = yoVar;
            yoVar.setId(com.omarea.vtools.R.id.textinput_error);
            ev0Var.r.setTextAlignment(5);
            Typeface typeface = ev0Var.B;
            if (typeface != null) {
                ev0Var.r.setTypeface(typeface);
            }
            int i = ev0Var.u;
            ev0Var.u = i;
            yo yoVar2 = ev0Var.r;
            if (yoVar2 != null) {
                textInputLayout.l(yoVar2, i);
            }
            ColorStateList colorStateList = ev0Var.v;
            ev0Var.v = colorStateList;
            yo yoVar3 = ev0Var.r;
            if (yoVar3 != null && colorStateList != null) {
                yoVar3.setTextColor(colorStateList);
            }
            CharSequence charSequence = ev0Var.s;
            ev0Var.s = charSequence;
            yo yoVar4 = ev0Var.r;
            if (yoVar4 != null) {
                yoVar4.setContentDescription(charSequence);
            }
            int i2 = ev0Var.t;
            ev0Var.t = i2;
            yo yoVar5 = ev0Var.r;
            if (yoVar5 != null) {
                WeakHashMap weakHashMap = qt1.f501a;
                bt1.f(yoVar5, i2);
            }
            ev0Var.r.setVisibility(4);
            ev0Var.a(ev0Var.r, 0);
        } else {
            ev0Var.f();
            ev0Var.g(ev0Var.r, 0);
            ev0Var.r = null;
            textInputLayout.q();
            textInputLayout.w();
        }
        ev0Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        zd0 zd0Var = this.e;
        zd0Var.h(i != 0 ? q30.V(zd0Var.getContext(), i) : null);
        xk1.h1(zd0Var.c, zd0Var.e, zd0Var.f);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.e.h(drawable);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        zd0 zd0Var = this.e;
        CheckableImageButton checkableImageButton = zd0Var.e;
        View.OnLongClickListener onLongClickListener = zd0Var.h;
        checkableImageButton.setOnClickListener(onClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        zd0 zd0Var = this.e;
        zd0Var.h = onLongClickListener;
        CheckableImageButton checkableImageButton = zd0Var.e;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        zd0 zd0Var = this.e;
        if (zd0Var.f != colorStateList) {
            zd0Var.f = colorStateList;
            xk1.e(zd0Var.c, zd0Var.e, colorStateList, zd0Var.g);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        zd0 zd0Var = this.e;
        if (zd0Var.g != mode) {
            zd0Var.g = mode;
            xk1.e(zd0Var.c, zd0Var.e, zd0Var.f, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        ev0 ev0Var = this.l;
        ev0Var.u = i;
        yo yoVar = ev0Var.r;
        if (yoVar != null) {
            ev0Var.h.l(yoVar, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        ev0 ev0Var = this.l;
        ev0Var.v = colorStateList;
        yo yoVar = ev0Var.r;
        if (yoVar == null || colorStateList == null) {
            return;
        }
        yoVar.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        ev0 ev0Var = this.l;
        if (isEmpty) {
            if (ev0Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!ev0Var.x) {
            setHelperTextEnabled(true);
        }
        ev0Var.c();
        ev0Var.w = charSequence;
        ev0Var.y.setText(charSequence);
        int i = ev0Var.n;
        if (i != 2) {
            ev0Var.o = 2;
        }
        ev0Var.i(i, ev0Var.o, ev0Var.h(ev0Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        ev0 ev0Var = this.l;
        ev0Var.A = colorStateList;
        yo yoVar = ev0Var.y;
        if (yoVar == null || colorStateList == null) {
            return;
        }
        yoVar.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        ev0 ev0Var = this.l;
        if (ev0Var.x == z) {
            return;
        }
        ev0Var.c();
        if (z) {
            yo yoVar = new yo(ev0Var.g, null);
            ev0Var.y = yoVar;
            yoVar.setId(com.omarea.vtools.R.id.textinput_helper_text);
            ev0Var.y.setTextAlignment(5);
            Typeface typeface = ev0Var.B;
            if (typeface != null) {
                ev0Var.y.setTypeface(typeface);
            }
            ev0Var.y.setVisibility(4);
            bt1.f(ev0Var.y, 1);
            int i = ev0Var.z;
            ev0Var.z = i;
            yo yoVar2 = ev0Var.y;
            if (yoVar2 != null) {
                yoVar2.setTextAppearance(i);
            }
            ColorStateList colorStateList = ev0Var.A;
            ev0Var.A = colorStateList;
            yo yoVar3 = ev0Var.y;
            if (yoVar3 != null && colorStateList != null) {
                yoVar3.setTextColor(colorStateList);
            }
            ev0Var.a(ev0Var.y, 1);
            ev0Var.y.setAccessibilityDelegate(new dv0(ev0Var));
        } else {
            ev0Var.c();
            int i2 = ev0Var.n;
            if (i2 == 2) {
                ev0Var.o = 0;
            }
            ev0Var.i(i2, ev0Var.o, ev0Var.h(ev0Var.y, ""));
            ev0Var.g(ev0Var.y, 1);
            ev0Var.y = null;
            TextInputLayout textInputLayout = ev0Var.h;
            textInputLayout.q();
            textInputLayout.w();
        }
        ev0Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        ev0 ev0Var = this.l;
        ev0Var.z = i;
        yo yoVar = ev0Var.y;
        if (yoVar != null) {
            yoVar.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHint(CharSequence charSequence) {
        if (this.C) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.w0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.C) {
            this.C = z;
            if (z) {
                CharSequence hint = this.f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.D)) {
                        setHint(hint);
                    }
                    this.f.setHint((CharSequence) null);
                }
                this.E = true;
            } else {
                this.E = false;
                if (!TextUtils.isEmpty(this.D) && TextUtils.isEmpty(this.f.getHint())) {
                    this.f.setHint(this.D);
                }
                setHintInternal(null);
            }
            if (this.f != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        tw twVar = this.u0;
        View view = twVar.f599a;
        vn1 vn1Var = new vn1(view.getContext(), i);
        ColorStateList colorStateList = vn1Var.j;
        if (colorStateList != null) {
            twVar.k = colorStateList;
        }
        float f = vn1Var.k;
        if (f != 0.0f) {
            twVar.i = f;
        }
        ColorStateList colorStateList2 = vn1Var.f654a;
        if (colorStateList2 != null) {
            twVar.U = colorStateList2;
        }
        twVar.S = vn1Var.e;
        twVar.T = vn1Var.f;
        twVar.R = vn1Var.g;
        twVar.V = vn1Var.i;
        du duVar = twVar.y;
        if (duVar != null) {
            duVar.G = true;
        }
        of ofVar = new of(twVar);
        vn1Var.a();
        twVar.y = new du(ofVar, vn1Var.n);
        vn1Var.c(view.getContext(), twVar.y);
        twVar.h(false);
        this.j0 = twVar.k;
        if (this.f != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.j0 != colorStateList) {
            if (this.i0 == null) {
                tw twVar = this.u0;
                if (twVar.k != colorStateList) {
                    twVar.k = colorStateList;
                    twVar.h(false);
                }
            }
            this.j0 = colorStateList;
            if (this.f != null) {
                t(false, false);
            }
        }
    }

    public void setLengthCounter(fo1 fo1Var) {
        this.p = fo1Var;
    }

    public void setMaxEms(int i) {
        this.i = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.k = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.h = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.j = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        zd0 zd0Var = this.e;
        zd0Var.i.setContentDescription(i != 0 ? zd0Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.e.i.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        zd0 zd0Var = this.e;
        zd0Var.i.setImageDrawable(i != 0 ? q30.V(zd0Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.e.i.setImageDrawable(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        zd0 zd0Var = this.e;
        if (z && zd0Var.k != 1) {
            zd0Var.f(1);
        } else if (z) {
            zd0Var.getClass();
        } else {
            zd0Var.f(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        zd0 zd0Var = this.e;
        zd0Var.m = colorStateList;
        xk1.e(zd0Var.c, zd0Var.i, colorStateList, zd0Var.n);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        zd0 zd0Var = this.e;
        zd0Var.n = mode;
        xk1.e(zd0Var.c, zd0Var.i, zd0Var.m, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.v == null) {
            yo yoVar = new yo(getContext(), null);
            this.v = yoVar;
            yoVar.setId(com.omarea.vtools.R.id.textinput_placeholder);
            ys1.s(this.v, 2);
            hf0 d = d();
            this.y = d;
            d.d = 67L;
            this.z = d();
            setPlaceholderTextAppearance(this.x);
            setPlaceholderTextColor(this.w);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.u) {
                setPlaceholderTextEnabled(true);
            }
            this.t = charSequence;
        }
        EditText editText = this.f;
        u(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.x = i;
        yo yoVar = this.v;
        if (yoVar != null) {
            yoVar.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.w != colorStateList) {
            this.w = colorStateList;
            yo yoVar = this.v;
            if (yoVar == null || colorStateList == null) {
                return;
            }
            yoVar.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        ul1 ul1Var = this.d;
        ul1Var.getClass();
        ul1Var.e = TextUtils.isEmpty(charSequence) ? null : charSequence;
        ul1Var.d.setText(charSequence);
        ul1Var.d();
    }

    public void setPrefixTextAppearance(int i) {
        this.d.d.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.d.d.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(xj1 xj1Var) {
        f21 f21Var = this.F;
        if (f21Var == null || f21Var.c.f124a == xj1Var) {
            return;
        }
        this.L = xj1Var;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.d.f.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.d.f;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? q30.V(getContext(), i) : null);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.d.a(drawable);
    }

    public void setStartIconMinSize(int i) {
        ul1 ul1Var = this.d;
        if (i < 0) {
            ul1Var.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != ul1Var.i) {
            ul1Var.i = i;
            CheckableImageButton checkableImageButton = ul1Var.f;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        ul1 ul1Var = this.d;
        View.OnLongClickListener onLongClickListener = ul1Var.k;
        CheckableImageButton checkableImageButton = ul1Var.f;
        checkableImageButton.setOnClickListener(onClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ul1 ul1Var = this.d;
        ul1Var.k = onLongClickListener;
        CheckableImageButton checkableImageButton = ul1Var.f;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        xk1.s1(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        ul1 ul1Var = this.d;
        ul1Var.j = scaleType;
        ul1Var.f.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        ul1 ul1Var = this.d;
        if (ul1Var.g != colorStateList) {
            ul1Var.g = colorStateList;
            xk1.e(ul1Var.c, ul1Var.f, colorStateList, ul1Var.h);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        ul1 ul1Var = this.d;
        if (ul1Var.h != mode) {
            ul1Var.h = mode;
            xk1.e(ul1Var.c, ul1Var.f, ul1Var.g, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.d.b(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        zd0 zd0Var = this.e;
        zd0Var.getClass();
        zd0Var.r = TextUtils.isEmpty(charSequence) ? null : charSequence;
        zd0Var.s.setText(charSequence);
        zd0Var.m();
    }

    public void setSuffixTextAppearance(int i) {
        this.e.s.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.e.s.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(eo1 eo1Var) {
        EditText editText = this.f;
        if (editText != null) {
            qt1.o(editText, eo1Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.b0) {
            this.b0 = typeface;
            this.u0.m(typeface);
            ev0 ev0Var = this.l;
            if (typeface != ev0Var.B) {
                ev0Var.B = typeface;
                yo yoVar = ev0Var.r;
                if (yoVar != null) {
                    yoVar.setTypeface(typeface);
                }
                yo yoVar2 = ev0Var.y;
                if (yoVar2 != null) {
                    yoVar2.setTypeface(typeface);
                }
            }
            yo yoVar3 = this.q;
            if (yoVar3 != null) {
                yoVar3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z, boolean z2) {
        ColorStateList colorStateList;
        yo yoVar;
        boolean isEnabled = isEnabled();
        EditText editText = this.f;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.i0;
        tw twVar = this.u0;
        if (colorStateList2 != null) {
            twVar.i(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.i0;
            twVar.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.s0) : this.s0));
        } else if (m()) {
            yo yoVar2 = this.l.r;
            twVar.i(yoVar2 != null ? yoVar2.getTextColors() : null);
        } else if (this.o && (yoVar = this.q) != null) {
            twVar.i(yoVar.getTextColors());
        } else if (z4 && (colorStateList = this.j0) != null && twVar.k != colorStateList) {
            twVar.k = colorStateList;
            twVar.h(false);
        }
        zd0 zd0Var = this.e;
        ul1 ul1Var = this.d;
        if (z3 || !this.v0 || (isEnabled() && z4)) {
            if (z2 || this.t0) {
                ValueAnimator valueAnimator = this.x0;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.x0.cancel();
                }
                if (z && this.w0) {
                    a(1.0f);
                } else {
                    twVar.k(1.0f);
                }
                this.t0 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.f;
                u(editText3 != null ? editText3.getText() : null);
                ul1Var.l = false;
                ul1Var.d();
                zd0Var.t = false;
                zd0Var.m();
                return;
            }
            return;
        }
        if (z2 || !this.t0) {
            ValueAnimator valueAnimator2 = this.x0;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.x0.cancel();
            }
            if (z && this.w0) {
                a(0.0f);
            } else {
                twVar.k(0.0f);
            }
            if (e() && (!((q10) this.F).z.v.isEmpty()) && e()) {
                ((q10) this.F).p(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.t0 = true;
            yo yoVar3 = this.v;
            if (yoVar3 != null && this.u) {
                yoVar3.setText((CharSequence) null);
                uq1.a(this.c, this.z);
                this.v.setVisibility(4);
            }
            ul1Var.l = true;
            ul1Var.d();
            zd0Var.t = true;
            zd0Var.m();
        }
    }

    public final void u(Editable editable) {
        ((co1) this.p).getClass();
        FrameLayout frameLayout = this.c;
        if ((editable != null && editable.length() != 0) || this.t0) {
            yo yoVar = this.v;
            if (yoVar == null || !this.u) {
                return;
            }
            yoVar.setText((CharSequence) null);
            uq1.a(frameLayout, this.z);
            this.v.setVisibility(4);
            return;
        }
        if (this.v == null || !this.u || TextUtils.isEmpty(this.t)) {
            return;
        }
        this.v.setText(this.t);
        uq1.a(frameLayout, this.y);
        this.v.setVisibility(0);
        this.v.bringToFront();
        announceForAccessibility(this.t);
    }

    public final void v(boolean z, boolean z2) {
        int defaultColor = this.n0.getDefaultColor();
        int colorForState = this.n0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.n0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.T = colorForState2;
        } else if (z2) {
            this.T = colorForState;
        } else {
            this.T = defaultColor;
        }
    }

    public final void w() {
        yo yoVar;
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        EditText editText;
        EditText editText2;
        if (this.F == null || this.O == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.f) != null && editText.isHovered());
        if (m() || (this.q != null && this.o)) {
            z = true;
        }
        if (!isEnabled()) {
            this.T = this.s0;
        } else if (m()) {
            if (this.n0 != null) {
                v(z2, z3);
            } else {
                this.T = getErrorCurrentTextColors();
            }
        } else if (!this.o || (yoVar = this.q) == null) {
            if (z2) {
                this.T = this.m0;
            } else if (z3) {
                this.T = this.l0;
            } else {
                this.T = this.k0;
            }
        } else if (this.n0 != null) {
            v(z2, z3);
        } else {
            this.T = yoVar.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            Context context = getContext();
            TypedValue l1 = q30.l1(context, com.omarea.vtools.R.attr.colorControlActivated);
            ColorStateList colorStateList = null;
            if (l1 != null) {
                int i = l1.resourceId;
                if (i != 0) {
                    colorStateList = gz.b(context, i);
                } else {
                    int i2 = l1.data;
                    if (i2 != 0) {
                        colorStateList = ColorStateList.valueOf(i2);
                    }
                }
            }
            EditText editText3 = this.f;
            if (editText3 != null) {
                textCursorDrawable = editText3.getTextCursorDrawable();
                if (textCursorDrawable != null && colorStateList != null) {
                    textCursorDrawable2 = this.f.getTextCursorDrawable();
                    if (z) {
                        ColorStateList colorStateList2 = this.n0;
                        if (colorStateList2 == null) {
                            colorStateList2 = ColorStateList.valueOf(this.T);
                        }
                        colorStateList = colorStateList2;
                    }
                    ib0.h(textCursorDrawable2, colorStateList);
                }
            }
        }
        zd0 zd0Var = this.e;
        zd0Var.k();
        CheckableImageButton checkableImageButton = zd0Var.e;
        ColorStateList colorStateList3 = zd0Var.f;
        TextInputLayout textInputLayout = zd0Var.c;
        xk1.h1(textInputLayout, checkableImageButton, colorStateList3);
        ColorStateList colorStateList4 = zd0Var.m;
        CheckableImageButton checkableImageButton2 = zd0Var.i;
        xk1.h1(textInputLayout, checkableImageButton2, colorStateList4);
        if (zd0Var.b() instanceof cc0) {
            if (!textInputLayout.m() || checkableImageButton2.getDrawable() == null) {
                xk1.e(textInputLayout, checkableImageButton2, zd0Var.m, zd0Var.n);
            } else {
                Drawable mutate = checkableImageButton2.getDrawable().mutate();
                ib0.g(mutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton2.setImageDrawable(mutate);
            }
        }
        ul1 ul1Var = this.d;
        xk1.h1(ul1Var.c, ul1Var.f, ul1Var.g);
        if (this.O == 2) {
            int i3 = this.Q;
            if (z2 && isEnabled()) {
                this.Q = this.S;
            } else {
                this.Q = this.R;
            }
            if (this.Q != i3 && e() && !this.t0) {
                if (e()) {
                    ((q10) this.F).p(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.O == 1) {
            if (!isEnabled()) {
                this.U = this.p0;
            } else if (z3 && !z2) {
                this.U = this.r0;
            } else if (z2) {
                this.U = this.q0;
            } else {
                this.U = this.o0;
            }
        }
        b();
    }
}
