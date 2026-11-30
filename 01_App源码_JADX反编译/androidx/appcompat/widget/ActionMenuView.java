package androidx.appcompat.widget;

import a.fc0;
import a.g2;
import a.hv1;
import a.k2;
import a.l2;
import a.m2;
import a.m21;
import a.m31;
import a.n2;
import a.n21;
import a.o2;
import a.o21;
import a.py0;
import a.q31;
import a.qy0;
import a.ux0;
import a.w21;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* loaded from: classes.dex */
public class ActionMenuView extends qy0 implements n21, q31 {
    public final int A;
    public final int B;
    public o2 C;
    public o21 r;
    public Context s;
    public int t;
    public boolean u;
    public l2 v;
    public m31 w;
    public m21 x;
    public boolean y;
    public int z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.A = (int) (56.0f * f);
        this.B = (int) (f * 4.0f);
        this.s = context;
        this.t = 0;
    }

    public static n2 l() {
        n2 n2Var = new n2(-2, -2);
        n2Var.f398a = false;
        ((LinearLayout.LayoutParams) n2Var).gravity = 16;
        return n2Var;
    }

    public static n2 m(ViewGroup.LayoutParams layoutParams) {
        n2 n2Var;
        if (layoutParams == null) {
            return l();
        }
        if (layoutParams instanceof n2) {
            n2 n2Var2 = (n2) layoutParams;
            n2Var = new n2(n2Var2);
            n2Var.f398a = n2Var2.f398a;
        } else {
            n2Var = new n2(layoutParams);
        }
        if (((LinearLayout.LayoutParams) n2Var).gravity <= 0) {
            ((LinearLayout.LayoutParams) n2Var).gravity = 16;
        }
        return n2Var;
    }

    @Override // a.qy0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof n2;
    }

    @Override // a.q31
    public final void d(o21 o21Var) {
        this.r = o21Var;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // a.n21
    public final boolean e(w21 w21Var) {
        return this.r.q(w21Var, null, 0);
    }

    @Override // a.qy0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return l();
    }

    @Override // a.qy0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new n2(getContext(), attributeSet);
    }

    @Override // a.qy0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public Menu getMenu() {
        if (this.r == null) {
            Context context = getContext();
            o21 o21Var = new o21(context);
            this.r = o21Var;
            o21Var.e = new ux0(5, this);
            l2 l2Var = new l2(context);
            this.v = l2Var;
            l2Var.n = true;
            l2Var.o = true;
            m31 m31Var = this.w;
            if (m31Var == null) {
                m31Var = new fc0(4, (Object) null);
            }
            l2Var.g = m31Var;
            this.r.b(l2Var, this.s);
            l2 l2Var2 = this.v;
            l2Var2.j = this;
            this.r = l2Var2.e;
        }
        return this.r;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        l2 l2Var = this.v;
        k2 k2Var = l2Var.k;
        if (k2Var != null) {
            return k2Var.getDrawable();
        }
        if (l2Var.m) {
            return l2Var.l;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.t;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // a.qy0
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ py0 generateDefaultLayoutParams() {
        return l();
    }

    @Override // a.qy0
    /* renamed from: i */
    public final py0 generateLayoutParams(AttributeSet attributeSet) {
        return new n2(getContext(), attributeSet);
    }

    @Override // a.qy0
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ py0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m(layoutParams);
    }

    public final boolean n(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof m2)) {
            z = ((m2) childAt).b();
        }
        return (i <= 0 || !(childAt2 instanceof m2)) ? z : z | ((m2) childAt2).c();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        l2 l2Var = this.v;
        if (l2Var != null) {
            l2Var.g();
            if (this.v.k()) {
                this.v.f();
                this.v.l();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l2 l2Var = this.v;
        if (l2Var != null) {
            l2Var.f();
            g2 g2Var = l2Var.v;
            if (g2Var == null || !g2Var.b()) {
                return;
            }
            g2Var.j.dismiss();
        }
    }

    @Override // a.qy0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int i5;
        if (!this.y) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean a2 = hv1.a(this);
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                n2 n2Var = (n2) childAt.getLayoutParams();
                if (n2Var.f398a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (n(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a2) {
                        i5 = getPaddingLeft() + ((LinearLayout.LayoutParams) n2Var).leftMargin;
                        width = i5 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) n2Var).rightMargin;
                        i5 = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(i5, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) n2Var).leftMargin) + ((LinearLayout.LayoutParams) n2Var).rightMargin;
                    n(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        int max = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (a2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                n2 n2Var2 = (n2) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !n2Var2.f398a) {
                    int i16 = width2 - ((LinearLayout.LayoutParams) n2Var2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((LinearLayout.LayoutParams) n2Var2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            n2 n2Var3 = (n2) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !n2Var3.f398a) {
                int i19 = paddingLeft + ((LinearLayout.LayoutParams) n2Var3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft = measuredWidth4 + ((LinearLayout.LayoutParams) n2Var3).rightMargin + max + i19;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @Override // a.qy0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        ?? r1;
        int i10;
        int i11;
        int i12;
        o21 o21Var;
        boolean z2 = this.y;
        boolean z3 = View.MeasureSpec.getMode(i) == 1073741824;
        this.y = z3;
        if (z2 != z3) {
            this.z = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.y && (o21Var = this.r) != null && size != this.z) {
            this.z = size;
            o21Var.p(true);
        }
        int childCount = getChildCount();
        if (!this.y || childCount <= 0) {
            for (int i13 = 0; i13 < childCount; i13++) {
                n2 n2Var = (n2) getChildAt(i13).getLayoutParams();
                ((LinearLayout.LayoutParams) n2Var).rightMargin = 0;
                ((LinearLayout.LayoutParams) n2Var).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i14 = size2 - paddingRight;
        int i15 = this.A;
        int i16 = i14 / i15;
        int i17 = i14 % i15;
        if (i16 == 0) {
            setMeasuredDimension(i14, 0);
            return;
        }
        int i18 = (i17 / i16) + i15;
        int childCount2 = getChildCount();
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        boolean z4 = false;
        int i22 = 0;
        int i23 = 0;
        long j = 0;
        while (true) {
            i3 = this.B;
            if (i21 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i21);
            int i24 = size3;
            if (childAt.getVisibility() == 8) {
                i10 = i14;
                i11 = paddingBottom;
            } else {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i25 = i19 + 1;
                if (z5) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                n2 n2Var2 = (n2) childAt.getLayoutParams();
                n2Var2.f = false;
                n2Var2.c = 0;
                n2Var2.b = 0;
                n2Var2.d = false;
                ((LinearLayout.LayoutParams) n2Var2).leftMargin = 0;
                ((LinearLayout.LayoutParams) n2Var2).rightMargin = 0;
                n2Var2.e = z5 && (TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()) ^ true);
                int i26 = n2Var2.f398a ? 1 : i16;
                n2 n2Var3 = (n2) childAt.getLayoutParams();
                i10 = i14;
                i11 = paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z5 ? (ActionMenuItemView) childAt : null;
                boolean z6 = actionMenuItemView != null && (TextUtils.isEmpty(actionMenuItemView.getText()) ^ true);
                if (i26 <= 0 || (z6 && i26 < 2)) {
                    i12 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i26 * i18, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i12 = measuredWidth / i18;
                    if (measuredWidth % i18 != 0) {
                        i12++;
                    }
                    if (z6 && i12 < 2) {
                        i12 = 2;
                    }
                }
                n2Var3.d = !n2Var3.f398a && z6;
                n2Var3.b = i12;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i12 * i18, 1073741824), makeMeasureSpec);
                i20 = Math.max(i20, i12);
                if (n2Var2.d) {
                    i22++;
                }
                if (n2Var2.f398a) {
                    z4 = true;
                }
                i16 -= i12;
                i23 = Math.max(i23, childAt.getMeasuredHeight());
                if (i12 == 1) {
                    j |= 1 << i21;
                }
                i19 = i25;
            }
            i21++;
            size3 = i24;
            paddingBottom = i11;
            i14 = i10;
        }
        int i27 = i14;
        int i28 = size3;
        int i29 = i23;
        boolean z7 = z4 && i19 == 2;
        boolean z8 = false;
        while (i22 > 0 && i16 > 0) {
            int i30 = Integer.MAX_VALUE;
            int i31 = 0;
            int i32 = 0;
            long j2 = 0;
            while (i32 < childCount2) {
                int i33 = i29;
                n2 n2Var4 = (n2) getChildAt(i32).getLayoutParams();
                boolean z9 = z8;
                if (n2Var4.d) {
                    int i34 = n2Var4.b;
                    if (i34 < i30) {
                        j2 = 1 << i32;
                        i30 = i34;
                        i31 = 1;
                    } else if (i34 == i30) {
                        i31++;
                        j2 |= 1 << i32;
                    }
                }
                i32++;
                z8 = z9;
                i29 = i33;
            }
            i5 = i29;
            z = z8;
            j |= j2;
            if (i31 > i16) {
                i4 = mode;
                break;
            }
            int i35 = i30 + 1;
            int i36 = 0;
            while (i36 < childCount2) {
                View childAt2 = getChildAt(i36);
                n2 n2Var5 = (n2) childAt2.getLayoutParams();
                int i37 = mode;
                int i38 = childMeasureSpec;
                int i39 = childCount2;
                long j3 = 1 << i36;
                if ((j2 & j3) != 0) {
                    if (z7 && n2Var5.e) {
                        r1 = 1;
                        r1 = 1;
                        if (i16 == 1) {
                            childAt2.setPadding(i3 + i18, 0, i3, 0);
                        }
                    } else {
                        r1 = 1;
                    }
                    n2Var5.b += r1;
                    n2Var5.f = r1;
                    i16--;
                } else if (n2Var5.b == i35) {
                    j |= j3;
                }
                i36++;
                childMeasureSpec = i38;
                mode = i37;
                childCount2 = i39;
            }
            i29 = i5;
            z8 = true;
        }
        i4 = mode;
        i5 = i29;
        z = z8;
        int i40 = childMeasureSpec;
        int i41 = childCount2;
        boolean z10 = !z4 && i19 == 1;
        if (i16 <= 0 || j == 0 || (i16 >= i19 - 1 && !z10 && i20 <= 1)) {
            i6 = i41;
        } else {
            float bitCount = Long.bitCount(j);
            if (!z10) {
                if ((j & 1) != 0 && !((n2) getChildAt(0).getLayoutParams()).e) {
                    bitCount -= 0.5f;
                }
                int i42 = i41 - 1;
                if ((j & (1 << i42)) != 0 && !((n2) getChildAt(i42).getLayoutParams()).e) {
                    bitCount -= 0.5f;
                }
            }
            int i43 = bitCount > 0.0f ? (int) ((i16 * i18) / bitCount) : 0;
            i6 = i41;
            for (int i44 = 0; i44 < i6; i44++) {
                if ((j & (1 << i44)) != 0) {
                    View childAt3 = getChildAt(i44);
                    n2 n2Var6 = (n2) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        n2Var6.c = i43;
                        n2Var6.f = true;
                        if (i44 == 0 && !n2Var6.e) {
                            ((LinearLayout.LayoutParams) n2Var6).leftMargin = (-i43) / 2;
                        }
                        z = true;
                    } else if (n2Var6.f398a) {
                        n2Var6.c = i43;
                        n2Var6.f = true;
                        ((LinearLayout.LayoutParams) n2Var6).rightMargin = (-i43) / 2;
                        z = true;
                    } else {
                        if (i44 != 0) {
                            ((LinearLayout.LayoutParams) n2Var6).leftMargin = i43 / 2;
                        }
                        if (i44 != i6 - 1) {
                            ((LinearLayout.LayoutParams) n2Var6).rightMargin = i43 / 2;
                        }
                    }
                }
            }
        }
        if (z) {
            int i45 = 0;
            while (i45 < i6) {
                View childAt4 = getChildAt(i45);
                n2 n2Var7 = (n2) childAt4.getLayoutParams();
                if (n2Var7.f) {
                    i9 = i40;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((n2Var7.b * i18) + n2Var7.c, 1073741824), i9);
                } else {
                    i9 = i40;
                }
                i45++;
                i40 = i9;
            }
        }
        if (i4 != 1073741824) {
            i8 = i27;
            i7 = i5;
        } else {
            i7 = i28;
            i8 = i27;
        }
        setMeasuredDimension(i8, i7);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.v.s = z;
    }

    public void setOnMenuItemClickListener(o2 o2Var) {
        this.C = o2Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        l2 l2Var = this.v;
        k2 k2Var = l2Var.k;
        if (k2Var != null) {
            k2Var.setImageDrawable(drawable);
        } else {
            l2Var.m = true;
            l2Var.l = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.u = z;
    }

    public void setPopupTheme(int i) {
        if (this.t != i) {
            this.t = i;
            if (i == 0) {
                this.s = getContext();
            } else {
                this.s = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(l2 l2Var) {
        this.v = l2Var;
        l2Var.j = this;
        this.r = l2Var.e;
    }
}
