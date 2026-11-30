package com.google.android.material.internal;

import a.he1;
import a.hq1;
import a.ib0;
import a.lo1;
import a.oe1;
import a.p31;
import a.py0;
import a.ql0;
import a.qt1;
import a.tu1;
import a.w21;
import a.ys1;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends ql0 implements p31 {
    public static final int[] H = {R.attr.state_checked};
    public final CheckedTextView A;
    public FrameLayout B;
    public w21 C;
    public ColorStateList D;
    public boolean E;
    public Drawable F;
    public final tu1 G;
    public int x;
    public boolean y;
    public boolean z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        tu1 tu1Var = new tu1(3, this);
        this.G = tu1Var;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.omarea.vtools.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.omarea.vtools.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.omarea.vtools.R.id.design_menu_item_text);
        this.A = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        qt1.o(checkedTextView, tu1Var);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.B == null) {
                this.B = (FrameLayout) ((ViewStub) findViewById(com.omarea.vtools.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.B.removeAllViews();
            this.B.addView(view);
        }
    }

    @Override // a.p31
    public final void a(w21 w21Var) {
        StateListDrawable stateListDrawable;
        this.C = w21Var;
        int i = w21Var.f669a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(w21Var.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.omarea.vtools.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(H, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.q(this, stateListDrawable);
        }
        setCheckable(w21Var.isCheckable());
        setChecked(w21Var.isChecked());
        setEnabled(w21Var.isEnabled());
        setTitle(w21Var.e);
        setIcon(w21Var.getIcon());
        setActionView(w21Var.getActionView());
        setContentDescription(w21Var.q);
        hq1.a(this, w21Var.r);
        w21 w21Var2 = this.C;
        CharSequence charSequence = w21Var2.e;
        CheckedTextView checkedTextView = this.A;
        if (charSequence == null && w21Var2.getIcon() == null && this.C.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.B;
            if (frameLayout != null) {
                py0 py0Var = (py0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) py0Var).width = -1;
                this.B.setLayoutParams(py0Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.B;
        if (frameLayout2 != null) {
            py0 py0Var2 = (py0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) py0Var2).width = -2;
            this.B.setLayoutParams(py0Var2);
        }
    }

    @Override // a.p31
    public w21 getItemData() {
        return this.C;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 1);
        w21 w21Var = this.C;
        if (w21Var != null && w21Var.isCheckable() && this.C.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, H);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.z != z) {
            this.z = z;
            this.G.h(this.A, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.A;
        checkedTextView.setChecked(z);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.E) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                ib0.h(drawable, this.D);
            }
            int i = this.x;
            drawable.setBounds(0, 0, i, i);
        } else if (this.y) {
            if (this.F == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = oe1.f435a;
                Drawable a2 = he1.a(resources, com.omarea.vtools.R.drawable.navigation_empty_icon, theme);
                this.F = a2;
                if (a2 != null) {
                    int i2 = this.x;
                    a2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.F;
        }
        lo1.e(this.A, drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.A.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.x = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.D = colorStateList;
        this.E = colorStateList != null;
        w21 w21Var = this.C;
        if (w21Var != null) {
            setIcon(w21Var.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.A.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.y = z;
    }

    public void setTextAppearance(int i) {
        this.A.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.A.setText(charSequence);
    }
}
