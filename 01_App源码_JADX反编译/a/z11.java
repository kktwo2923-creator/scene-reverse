package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class z11 extends um {
    public static final int[] A = {R.attr.state_indeterminate};
    public static final int[] B = {R.attr.state_error};
    public static final int[][] C = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public static final int D = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    public final LinkedHashSet g;
    public final LinkedHashSet h;
    public ColorStateList i;
    public boolean j;
    public boolean k;
    public boolean l;
    public CharSequence m;
    public Drawable n;
    public Drawable o;
    public boolean p;
    public ColorStateList q;
    public ColorStateList r;
    public PorterDuff.Mode s;
    public int t;
    public int[] u;
    public boolean v;
    public CharSequence w;
    public CompoundButton.OnCheckedChangeListener x;
    public final gm y;
    public final x11 z;

    public z11(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        Context context2 = getContext();
        gm gmVar = new gm(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = oe1.f435a;
        Drawable a2 = he1.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        gmVar.c = a2;
        a2.setCallback(gmVar.h);
        new fm(gmVar.c.getConstantState());
        this.y = gmVar;
        this.z = new x11(this);
        Context context3 = getContext();
        this.n = wx.a(this);
        this.q = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = lb1.q;
        q30.n(context3, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox);
        q30.r(context3, attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        ql qlVar = new ql(context3, context3.obtainStyledAttributes(attributeSet, iArr, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox));
        this.o = qlVar.l(2);
        if (this.n != null && q30.m1(R.attr.isMaterial3Theme, context3, false)) {
            int x = qlVar.x(0, 0);
            int x2 = qlVar.x(1, 0);
            if (x == D && x2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.n = q30.V(context3, R.drawable.mtrl_checkbox_button);
                this.p = true;
                if (this.o == null) {
                    this.o = q30.V(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.r = q30.R(context3, qlVar, 3);
        this.s = q30.Z0(qlVar.o(4, -1), PorterDuff.Mode.SRC_IN);
        this.j = qlVar.h(10, false);
        this.k = qlVar.h(6, true);
        this.l = qlVar.h(9, false);
        this.m = qlVar.A(8);
        if (qlVar.C(7)) {
            setCheckedState(qlVar.o(7, 0));
        }
        qlVar.K();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.t;
        return i == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.i == null) {
            int Q = q30.Q(this, R.attr.colorControlActivated);
            int Q2 = q30.Q(this, R.attr.colorError);
            int Q3 = q30.Q(this, R.attr.colorSurface);
            int Q4 = q30.Q(this, R.attr.colorOnSurface);
            this.i = new ColorStateList(C, new int[]{q30.L0(1.0f, Q3, Q2), q30.L0(1.0f, Q3, Q), q30.L0(0.54f, Q3, Q4), q30.L0(0.38f, Q3, Q4), q30.L0(0.38f, Q3, Q4)});
        }
        return this.i;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.q;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        int intrinsicWidth;
        int intrinsicHeight;
        int i;
        int i2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        j1 j1Var;
        Drawable drawable = this.n;
        ColorStateList colorStateList3 = this.q;
        PorterDuff.Mode b = vx.b(this);
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (b != null) {
                ib0.i(drawable, b);
            }
        }
        this.n = drawable;
        Drawable drawable2 = this.o;
        ColorStateList colorStateList4 = this.r;
        PorterDuff.Mode mode = this.s;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (colorStateList4 != null) {
            drawable2 = drawable2.mutate();
            if (mode != null) {
                ib0.i(drawable2, mode);
            }
        }
        this.o = drawable2;
        if (this.p) {
            gm gmVar = this.y;
            if (gmVar != null) {
                Drawable drawable3 = gmVar.c;
                x11 x11Var = this.z;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
                    if (x11Var.f697a == null) {
                        x11Var.f697a = new dm(x11Var);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(x11Var.f697a);
                }
                ArrayList arrayList = gmVar.g;
                em emVar = gmVar.d;
                if (arrayList != null && x11Var != null) {
                    arrayList.remove(x11Var);
                    if (gmVar.g.size() == 0 && (j1Var = gmVar.f) != null) {
                        emVar.b.removeListener(j1Var);
                        gmVar.f = null;
                    }
                }
                Drawable drawable4 = gmVar.c;
                if (drawable4 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                    if (x11Var.f697a == null) {
                        x11Var.f697a = new dm(x11Var);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(x11Var.f697a);
                } else if (x11Var != null) {
                    if (gmVar.g == null) {
                        gmVar.g = new ArrayList();
                    }
                    if (!gmVar.g.contains(x11Var)) {
                        gmVar.g.add(x11Var);
                        if (gmVar.f == null) {
                            gmVar.f = new j1(2, gmVar);
                        }
                        emVar.b.addListener(gmVar.f);
                    }
                }
            }
            Drawable drawable5 = this.n;
            if ((drawable5 instanceof AnimatedStateListDrawable) && gmVar != null) {
                ((AnimatedStateListDrawable) drawable5).addTransition(R.id.checked, R.id.unchecked, gmVar, false);
                ((AnimatedStateListDrawable) this.n).addTransition(R.id.indeterminate, R.id.unchecked, gmVar, false);
            }
        }
        Drawable drawable6 = this.n;
        if (drawable6 != null && (colorStateList2 = this.q) != null) {
            ib0.h(drawable6, colorStateList2);
        }
        Drawable drawable7 = this.o;
        if (drawable7 != null && (colorStateList = this.r) != null) {
            ib0.h(drawable7, colorStateList);
        }
        Drawable drawable8 = this.n;
        Drawable drawable9 = this.o;
        if (drawable8 == null) {
            drawable8 = drawable9;
        } else if (drawable9 != null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable8, drawable9});
            if (drawable9.getIntrinsicWidth() == -1 || drawable9.getIntrinsicHeight() == -1) {
                intrinsicWidth = drawable8.getIntrinsicWidth();
                intrinsicHeight = drawable8.getIntrinsicHeight();
            } else {
                if (drawable9.getIntrinsicWidth() > drawable8.getIntrinsicWidth() || drawable9.getIntrinsicHeight() > drawable8.getIntrinsicHeight()) {
                    float intrinsicWidth2 = drawable9.getIntrinsicWidth() / drawable9.getIntrinsicHeight();
                    if (intrinsicWidth2 >= drawable8.getIntrinsicWidth() / drawable8.getIntrinsicHeight()) {
                        i2 = drawable8.getIntrinsicWidth();
                        i = (int) (i2 / intrinsicWidth2);
                    } else {
                        intrinsicHeight = drawable8.getIntrinsicHeight();
                        intrinsicWidth = (int) (intrinsicWidth2 * intrinsicHeight);
                    }
                } else {
                    i2 = drawable9.getIntrinsicWidth();
                    i = drawable9.getIntrinsicHeight();
                }
                layerDrawable.setLayerSize(1, i2, i);
                layerDrawable.setLayerGravity(1, 17);
                drawable8 = layerDrawable;
            }
            int i3 = intrinsicWidth;
            i = intrinsicHeight;
            i2 = i3;
            layerDrawable.setLayerSize(1, i2, i);
            layerDrawable.setLayerGravity(1, 17);
            drawable8 = layerDrawable;
        }
        super.setButtonDrawable(drawable8);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.n;
    }

    public Drawable getButtonIconDrawable() {
        return this.o;
    }

    public ColorStateList getButtonIconTintList() {
        return this.r;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.s;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.q;
    }

    public int getCheckedState() {
        return this.t;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.m;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.t == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.j && this.q == null && this.r == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, A);
        }
        if (this.l) {
            View.mergeDrawableStates(onCreateDrawableState, B);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = onCreateDrawableState[i2];
            if (i3 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.u = copyOf;
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable a2;
        if (!this.k || !TextUtils.isEmpty(getText()) || (a2 = wx.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - a2.getIntrinsicWidth()) / 2) * (q30.G0(this) ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = a2.getBounds();
            ib0.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.l) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.m));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof y11)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        y11 y11Var = (y11) parcelable;
        super.onRestoreInstanceState(y11Var.getSuperState());
        setCheckedState(y11Var.c);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        y11 y11Var = new y11(super.onSaveInstanceState());
        y11Var.c = getCheckedState();
        return y11Var;
    }

    @Override // a.um, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(q30.V(getContext(), i));
    }

    @Override // a.um, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.n = drawable;
        this.p = false;
        a();
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.o = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(q30.V(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.r == colorStateList) {
            return;
        }
        this.r = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.s == mode) {
            return;
        }
        this.s = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.q == colorStateList) {
            return;
        }
        this.q = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.k = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.t != i) {
            this.t = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.w == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.v) {
                return;
            }
            this.v = true;
            LinkedHashSet linkedHashSet = this.h;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    dl1.t(it.next());
                    throw null;
                }
            }
            if (this.t != 2 && (onCheckedChangeListener = this.x) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.v = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.m = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        refreshDrawableState();
        Iterator it = this.g.iterator();
        if (it.hasNext()) {
            dl1.t(it.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.x = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.w = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.j = z;
        if (z) {
            vx.c(this, getMaterialThemeColorsTintList());
        } else {
            vx.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }
}
