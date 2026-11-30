package androidx.appcompat.view.menu;

import a.e2;
import a.f2;
import a.hq1;
import a.m2;
import a.mb1;
import a.n21;
import a.o21;
import a.p31;
import a.w21;
import a.yo;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

/* loaded from: classes.dex */
public class ActionMenuItemView extends yo implements p31, View.OnClickListener, m2 {
    public w21 j;
    public CharSequence k;
    public Drawable l;
    public n21 m;
    public e2 n;
    public f2 o;
    public boolean p;
    public boolean q;
    public final int r;
    public int s;
    public final int t;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.p = m();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mb1.c, 0, 0);
        this.r = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.t = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.s = -1;
        setSaveEnabled(false);
    }

    @Override // a.p31
    public final void a(w21 w21Var) {
        this.j = w21Var;
        setIcon(w21Var.getIcon());
        setTitle(w21Var.getTitleCondensed());
        setId(w21Var.f669a);
        setVisibility(w21Var.isVisible() ? 0 : 8);
        setEnabled(w21Var.isEnabled());
        if (w21Var.hasSubMenu() && this.n == null) {
            this.n = new e2(this);
        }
    }

    @Override // a.m2
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // a.m2
    public final boolean c() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.j.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // a.p31
    public w21 getItemData() {
        return this.j;
    }

    public final boolean m() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void n() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.k);
        if (this.l != null && ((this.j.y & 4) != 4 || (!this.p && !this.q))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.k : null);
        CharSequence charSequence = this.j.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.j.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.j.r;
        if (TextUtils.isEmpty(charSequence2)) {
            hq1.a(this, z3 ? null : this.j.e);
        } else {
            hq1.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        n21 n21Var = this.m;
        if (n21Var != null) {
            n21Var.e(this.j);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.p = m();
        n();
    }

    @Override // a.yo, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.s) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.r;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (z || this.l == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.l.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e2 e2Var;
        if (this.j.hasSubMenu() && (e2Var = this.n) != null && e2Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.q != z) {
            this.q = z;
            w21 w21Var = this.j;
            if (w21Var != null) {
                o21 o21Var = w21Var.n;
                o21Var.k = true;
                o21Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.l = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.t;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        n();
    }

    public void setItemInvoker(n21 n21Var) {
        this.m = n21Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.s = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(f2 f2Var) {
        this.o = f2Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.k = charSequence;
        n();
    }
}
