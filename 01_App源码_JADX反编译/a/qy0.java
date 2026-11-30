package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class qy0 extends ViewGroup {
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public float i;
    public boolean j;
    public int[] k;
    public int[] l;
    public Drawable m;
    public int n;
    public int o;
    public int p;
    public int q;

    public qy0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = true;
        this.d = -1;
        this.e = 0;
        this.g = 8388659;
        int[] iArr = mb1.n;
        ql qlVar = new ql(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
        qt1.n(this, context, iArr, attributeSet, (TypedArray) qlVar.e, i);
        int o = qlVar.o(1, -1);
        if (o >= 0) {
            setOrientation(o);
        }
        int o2 = qlVar.o(0, -1);
        if (o2 >= 0) {
            setGravity(o2);
        }
        boolean h = qlVar.h(2, true);
        if (!h) {
            setBaselineAligned(h);
        }
        this.i = ((TypedArray) qlVar.e).getFloat(4, -1.0f);
        this.d = qlVar.o(3, -1);
        this.j = qlVar.h(7, false);
        setDividerDrawable(qlVar.l(5));
        this.p = qlVar.o(8, 0);
        this.q = qlVar.k(6, 0);
        qlVar.K();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof py0;
    }

    public final void f(Canvas canvas, int i) {
        this.m.setBounds(getPaddingLeft() + this.q, i, (getWidth() - getPaddingRight()) - this.q, this.o + i);
        this.m.draw(canvas);
    }

    public final void g(Canvas canvas, int i) {
        this.m.setBounds(i, getPaddingTop() + this.q, this.n + i, (getHeight() - getPaddingBottom()) - this.q);
        this.m.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.d < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.d;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.d == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int i3 = this.e;
        if (this.f == 1 && (i = this.g & 112) != 48) {
            if (i == 16) {
                i3 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.h) / 2;
            } else if (i == 80) {
                i3 = ((getBottom() - getTop()) - getPaddingBottom()) - this.h;
            }
        }
        return i3 + ((LinearLayout.LayoutParams) ((py0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.d;
    }

    public Drawable getDividerDrawable() {
        return this.m;
    }

    public int getDividerPadding() {
        return this.q;
    }

    public int getDividerWidth() {
        return this.n;
    }

    public int getGravity() {
        return this.g;
    }

    public int getOrientation() {
        return this.f;
    }

    public int getShowDividers() {
        return this.p;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public py0 generateDefaultLayoutParams() {
        int i = this.f;
        if (i == 0) {
            return new py0(-2, -2);
        }
        if (i == 1) {
            return new py0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public py0 generateLayoutParams(AttributeSet attributeSet) {
        return new py0(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public py0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new py0(layoutParams);
    }

    public final boolean k(int i) {
        if (i == 0) {
            return (this.p & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.p & 4) != 0;
        }
        if ((this.p & 2) == 0) {
            return false;
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (getChildAt(i2).getVisibility() != 8) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.m == null) {
            return;
        }
        int i2 = 0;
        if (this.f == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i2 < virtualChildCount) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() != 8 && k(i2)) {
                    f(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((py0) childAt.getLayoutParams())).topMargin) - this.o);
                }
                i2++;
            }
            if (k(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                f(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.o : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((py0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean a2 = hv1.a(this);
        while (i2 < virtualChildCount2) {
            View childAt3 = getChildAt(i2);
            if (childAt3 != null && childAt3.getVisibility() != 8 && k(i2)) {
                py0 py0Var = (py0) childAt3.getLayoutParams();
                g(canvas, a2 ? childAt3.getRight() + ((LinearLayout.LayoutParams) py0Var).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) py0Var).leftMargin) - this.n);
            }
            i2++;
        }
        if (k(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                py0 py0Var2 = (py0) childAt4.getLayoutParams();
                if (a2) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) py0Var2).leftMargin;
                    i = this.n;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) py0Var2).rightMargin;
                }
            } else if (a2) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.n;
                right = left - i;
            }
            g(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0190  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18 = 8;
        if (this.f == 1) {
            int paddingLeft = getPaddingLeft();
            int i19 = i3 - i;
            int paddingRight = i19 - getPaddingRight();
            int paddingRight2 = (i19 - paddingLeft) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i20 = this.g;
            int i21 = i20 & 112;
            int i22 = 8388615 & i20;
            int paddingTop = i21 != 16 ? i21 != 80 ? getPaddingTop() : ((getPaddingTop() + i4) - i2) - this.h : getPaddingTop() + (((i4 - i2) - this.h) / 2);
            int i23 = 0;
            while (i23 < virtualChildCount) {
                View childAt = getChildAt(i23);
                if (childAt != null && childAt.getVisibility() != i18) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    py0 py0Var = (py0) childAt.getLayoutParams();
                    int i24 = ((LinearLayout.LayoutParams) py0Var).gravity;
                    if (i24 < 0) {
                        i24 = i22;
                    }
                    WeakHashMap weakHashMap = qt1.f501a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i24, zs1.d(this)) & 7;
                    if (absoluteGravity == 1) {
                        i15 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) py0Var).leftMargin;
                        i16 = ((LinearLayout.LayoutParams) py0Var).rightMargin;
                    } else if (absoluteGravity != 5) {
                        i17 = ((LinearLayout.LayoutParams) py0Var).leftMargin + paddingLeft;
                        if (k(i23)) {
                            paddingTop += this.o;
                        }
                        int i25 = paddingTop + ((LinearLayout.LayoutParams) py0Var).topMargin;
                        childAt.layout(i17, i25, measuredWidth + i17, i25 + measuredHeight);
                        paddingTop = measuredHeight + ((LinearLayout.LayoutParams) py0Var).bottomMargin + i25;
                    } else {
                        i15 = paddingRight - measuredWidth;
                        i16 = ((LinearLayout.LayoutParams) py0Var).rightMargin;
                    }
                    i17 = i15 - i16;
                    if (k(i23)) {
                    }
                    int i252 = paddingTop + ((LinearLayout.LayoutParams) py0Var).topMargin;
                    childAt.layout(i17, i252, measuredWidth + i17, i252 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) py0Var).bottomMargin + i252;
                }
                i23++;
                i18 = 8;
            }
            return;
        }
        boolean a2 = hv1.a(this);
        int paddingTop2 = getPaddingTop();
        int i26 = i4 - i2;
        int paddingBottom = i26 - getPaddingBottom();
        int paddingBottom2 = (i26 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i27 = this.g;
        int i28 = 8388615 & i27;
        int i29 = i27 & 112;
        boolean z2 = this.c;
        int[] iArr = this.k;
        int[] iArr2 = this.l;
        WeakHashMap weakHashMap2 = qt1.f501a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i28, zs1.d(this));
        int paddingLeft2 = absoluteGravity2 != 1 ? absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i3) - i) - this.h : getPaddingLeft() + (((i3 - i) - this.h) / 2);
        if (a2) {
            i6 = virtualChildCount2 - 1;
            i5 = -1;
        } else {
            i5 = 1;
            i6 = 0;
        }
        int i30 = 0;
        while (i30 < virtualChildCount2) {
            int i31 = (i5 * i30) + i6;
            View childAt2 = getChildAt(i31);
            if (childAt2 == null) {
                i7 = i6;
            } else {
                i7 = i6;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight2 = childAt2.getMeasuredHeight();
                    py0 py0Var2 = (py0) childAt2.getLayoutParams();
                    i8 = i5;
                    if (z2) {
                        i9 = virtualChildCount2;
                        if (((LinearLayout.LayoutParams) py0Var2).height != -1) {
                            i10 = childAt2.getBaseline();
                            i11 = ((LinearLayout.LayoutParams) py0Var2).gravity;
                            if (i11 < 0) {
                                i11 = i29;
                            }
                            i12 = i11 & 112;
                            i13 = i29;
                            if (i12 != 16) {
                                i14 = ((((paddingBottom2 - measuredHeight2) / 2) + paddingTop2) + ((LinearLayout.LayoutParams) py0Var2).topMargin) - ((LinearLayout.LayoutParams) py0Var2).bottomMargin;
                            } else if (i12 == 48) {
                                i14 = ((LinearLayout.LayoutParams) py0Var2).topMargin + paddingTop2;
                                if (i10 != -1) {
                                    i14 = (iArr[1] - i10) + i14;
                                }
                            } else if (i12 != 80) {
                                i14 = paddingTop2;
                            } else {
                                i14 = (paddingBottom - measuredHeight2) - ((LinearLayout.LayoutParams) py0Var2).bottomMargin;
                                if (i10 != -1) {
                                    i14 -= iArr2[2] - (childAt2.getMeasuredHeight() - i10);
                                }
                            }
                            if (k(i31)) {
                                paddingLeft2 += this.n;
                            }
                            int i32 = paddingLeft2 + ((LinearLayout.LayoutParams) py0Var2).leftMargin;
                            childAt2.layout(i32, i14, i32 + measuredWidth2, i14 + measuredHeight2);
                            paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) py0Var2).rightMargin + i32;
                            i30++;
                            i6 = i7;
                            i5 = i8;
                            virtualChildCount2 = i9;
                            i29 = i13;
                        }
                    } else {
                        i9 = virtualChildCount2;
                    }
                    i10 = -1;
                    i11 = ((LinearLayout.LayoutParams) py0Var2).gravity;
                    if (i11 < 0) {
                    }
                    i12 = i11 & 112;
                    i13 = i29;
                    if (i12 != 16) {
                    }
                    if (k(i31)) {
                    }
                    int i322 = paddingLeft2 + ((LinearLayout.LayoutParams) py0Var2).leftMargin;
                    childAt2.layout(i322, i14, i322 + measuredWidth2, i14 + measuredHeight2);
                    paddingLeft2 = measuredWidth2 + ((LinearLayout.LayoutParams) py0Var2).rightMargin + i322;
                    i30++;
                    i6 = i7;
                    i5 = i8;
                    virtualChildCount2 = i9;
                    i29 = i13;
                }
            }
            i8 = i5;
            i9 = virtualChildCount2;
            i13 = i29;
            i30++;
            i6 = i7;
            i5 = i8;
            virtualChildCount2 = i9;
            i29 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x02e0, code lost:
    
        if (((android.widget.LinearLayout.LayoutParams) r13).width == (-1)) goto L148;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06b4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        char c;
        int i3;
        int max;
        float f;
        int i4;
        int i5;
        int i6;
        int i7;
        char c2;
        int i8;
        int i9;
        int i10;
        int i11;
        float f2;
        int i12;
        int i13;
        boolean z;
        int baseline;
        int i14;
        int i15;
        float f3;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z2;
        boolean z3;
        py0 py0Var;
        boolean z4;
        int i21;
        boolean z5;
        int i22;
        int i23;
        int baseline2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        boolean z6;
        py0 py0Var2;
        boolean z7;
        int i34;
        boolean z8;
        int max2;
        int i35 = -2;
        int i36 = 1073741824;
        int i37 = 8;
        int i38 = Integer.MIN_VALUE;
        float f4 = 0.0f;
        boolean z9 = true;
        if (this.f == 1) {
            this.h = 0;
            int virtualChildCount = getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int i39 = this.d;
            boolean z10 = this.j;
            boolean z11 = true;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            boolean z12 = false;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            boolean z13 = false;
            float f5 = 0.0f;
            while (i40 < virtualChildCount) {
                View childAt = getChildAt(i40);
                if (childAt == null) {
                    this.h = this.h;
                } else if (childAt.getVisibility() != i37) {
                    if (k(i40)) {
                        this.h += this.o;
                    }
                    py0 py0Var3 = (py0) childAt.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) py0Var3).weight;
                    f5 += f6;
                    if (mode2 == i36 && ((LinearLayout.LayoutParams) py0Var3).height == 0 && f6 > f4) {
                        int i46 = this.h;
                        this.h = Math.max(i46, ((LinearLayout.LayoutParams) py0Var3).topMargin + i46 + ((LinearLayout.LayoutParams) py0Var3).bottomMargin);
                        i29 = i39;
                        i31 = mode2;
                        i32 = mode;
                        i33 = virtualChildCount;
                        py0Var2 = py0Var3;
                        z7 = true;
                        z6 = true;
                    } else {
                        if (((LinearLayout.LayoutParams) py0Var3).height != 0 || f6 <= f4) {
                            i28 = i38;
                        } else {
                            ((LinearLayout.LayoutParams) py0Var3).height = i35;
                            i28 = 0;
                        }
                        if (f5 == f4) {
                            i30 = this.h;
                            i29 = i39;
                        } else {
                            i29 = i39;
                            i30 = 0;
                        }
                        i31 = mode2;
                        i32 = mode;
                        i33 = virtualChildCount;
                        z6 = true;
                        py0Var2 = py0Var3;
                        measureChildWithMargins(childAt, i, 0, i2, i30);
                        if (i28 != i38) {
                            ((LinearLayout.LayoutParams) py0Var2).height = i28;
                        }
                        int measuredHeight = childAt.getMeasuredHeight();
                        int i47 = this.h;
                        this.h = Math.max(i47, i47 + measuredHeight + ((LinearLayout.LayoutParams) py0Var2).topMargin + ((LinearLayout.LayoutParams) py0Var2).bottomMargin);
                        int i48 = i43;
                        if (z10) {
                            i43 = Math.max(measuredHeight, i48);
                        }
                        z7 = z12;
                    }
                    if (i29 >= 0 && i29 == i40 + 1) {
                        this.e = this.h;
                    }
                    if (i40 < i29 && ((LinearLayout.LayoutParams) py0Var2).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    i34 = i32;
                    if (i34 == 1073741824 || ((LinearLayout.LayoutParams) py0Var2).width != -1) {
                        z8 = false;
                    } else {
                        z8 = z6;
                        z13 = z8;
                    }
                    int i49 = ((LinearLayout.LayoutParams) py0Var2).leftMargin + ((LinearLayout.LayoutParams) py0Var2).rightMargin;
                    int measuredWidth = childAt.getMeasuredWidth() + i49;
                    max2 = Math.max(i44, measuredWidth);
                    int combineMeasuredStates = View.combineMeasuredStates(i45, childAt.getMeasuredState());
                    boolean z14 = (z11 && ((LinearLayout.LayoutParams) py0Var2).width == -1) ? z6 : false;
                    if (((LinearLayout.LayoutParams) py0Var2).weight > 0.0f) {
                        if (!z8) {
                            i49 = measuredWidth;
                        }
                        i42 = Math.max(i42, i49);
                    } else {
                        int i50 = i42;
                        if (!z8) {
                            i49 = measuredWidth;
                        }
                        i41 = Math.max(i41, i49);
                        i42 = i50;
                    }
                    z12 = z7;
                    i45 = combineMeasuredStates;
                    z11 = z14;
                    i40++;
                    mode = i34;
                    i44 = max2;
                    i39 = i29;
                    z9 = z6;
                    mode2 = i31;
                    virtualChildCount = i33;
                    i35 = -2;
                    i36 = 1073741824;
                    i37 = 8;
                    i38 = Integer.MIN_VALUE;
                    f4 = 0.0f;
                }
                i29 = i39;
                i31 = mode2;
                i34 = mode;
                i33 = virtualChildCount;
                max2 = i44;
                z6 = true;
                i40++;
                mode = i34;
                i44 = max2;
                i39 = i29;
                z9 = z6;
                mode2 = i31;
                virtualChildCount = i33;
                i35 = -2;
                i36 = 1073741824;
                i37 = 8;
                i38 = Integer.MIN_VALUE;
                f4 = 0.0f;
            }
            int i51 = mode2;
            int i52 = mode;
            int i53 = virtualChildCount;
            boolean z15 = z9;
            int i54 = i41;
            int i55 = i42;
            int i56 = i43;
            int i57 = i44;
            int i58 = i45;
            if (this.h > 0 && k(i53)) {
                this.h += this.o;
            }
            int i59 = i51;
            if (z10 && (i59 == Integer.MIN_VALUE || i59 == 0)) {
                this.h = 0;
                for (int i60 = 0; i60 < i53; i60++) {
                    View childAt2 = getChildAt(i60);
                    if (childAt2 == null) {
                        this.h = this.h;
                    } else if (childAt2.getVisibility() != 8) {
                        py0 py0Var4 = (py0) childAt2.getLayoutParams();
                        int i61 = this.h;
                        this.h = Math.max(i61, i61 + i56 + ((LinearLayout.LayoutParams) py0Var4).topMargin + ((LinearLayout.LayoutParams) py0Var4).bottomMargin);
                    }
                }
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop() + this.h;
            this.h = paddingBottom;
            int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, 0);
            int i62 = (16777215 & resolveSizeAndState) - this.h;
            if (z12 || (i62 != 0 && f5 > 0.0f)) {
                float f7 = this.i;
                if (f7 > 0.0f) {
                    f5 = f7;
                }
                this.h = 0;
                int i63 = 0;
                while (i63 < i53) {
                    View childAt3 = getChildAt(i63);
                    if (childAt3.getVisibility() == 8) {
                        i25 = i59;
                    } else {
                        py0 py0Var5 = (py0) childAt3.getLayoutParams();
                        float f8 = ((LinearLayout.LayoutParams) py0Var5).weight;
                        if (f8 > 0.0f) {
                            int i64 = (int) ((i62 * f8) / f5);
                            f5 -= f8;
                            int i65 = i62 - i64;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) py0Var5).leftMargin + ((LinearLayout.LayoutParams) py0Var5).rightMargin, ((LinearLayout.LayoutParams) py0Var5).width);
                            if (((LinearLayout.LayoutParams) py0Var5).height == 0) {
                                i27 = 1073741824;
                                if (i59 == 1073741824) {
                                    if (i64 <= 0) {
                                        i64 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i64, 1073741824));
                                    i58 = View.combineMeasuredStates(i58, childAt3.getMeasuredState() & (-256));
                                    i62 = i65;
                                }
                            } else {
                                i27 = 1073741824;
                            }
                            int measuredHeight2 = childAt3.getMeasuredHeight() + i64;
                            if (measuredHeight2 < 0) {
                                measuredHeight2 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight2, i27));
                            i58 = View.combineMeasuredStates(i58, childAt3.getMeasuredState() & (-256));
                            i62 = i65;
                        }
                        int i66 = ((LinearLayout.LayoutParams) py0Var5).leftMargin + ((LinearLayout.LayoutParams) py0Var5).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i66;
                        int max3 = Math.max(i57, measuredWidth2);
                        if (i52 != 1073741824) {
                            i25 = i59;
                            i26 = -1;
                        } else {
                            i25 = i59;
                            i26 = -1;
                        }
                        i66 = measuredWidth2;
                        i54 = Math.max(i54, i66);
                        boolean z16 = (z11 && ((LinearLayout.LayoutParams) py0Var5).width == i26) ? z15 : false;
                        int i67 = this.h;
                        this.h = Math.max(i67, childAt3.getMeasuredHeight() + i67 + ((LinearLayout.LayoutParams) py0Var5).topMargin + ((LinearLayout.LayoutParams) py0Var5).bottomMargin);
                        z11 = z16;
                        i57 = max3;
                    }
                    i63++;
                    i59 = i25;
                }
                this.h = getPaddingBottom() + getPaddingTop() + this.h;
            } else {
                i54 = Math.max(i54, i55);
                if (z10 && i59 != 1073741824) {
                    for (int i68 = 0; i68 < i53; i68++) {
                        View childAt4 = getChildAt(i68);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((py0) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i56, 1073741824));
                        }
                    }
                }
            }
            int i69 = i57;
            if (z11 || i52 == 1073741824) {
                i54 = i69;
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + i54, getSuggestedMinimumWidth()), i, i58), resolveSizeAndState);
            if (z13) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
                for (int i70 = 0; i70 < i53; i70++) {
                    View childAt5 = getChildAt(i70);
                    if (childAt5.getVisibility() != 8) {
                        py0 py0Var6 = (py0) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) py0Var6).width == -1) {
                            int i71 = ((LinearLayout.LayoutParams) py0Var6).height;
                            ((LinearLayout.LayoutParams) py0Var6).height = childAt5.getMeasuredHeight();
                            measureChildWithMargins(childAt5, makeMeasureSpec, 0, i2, 0);
                            ((LinearLayout.LayoutParams) py0Var6).height = i71;
                        }
                    }
                }
                return;
            }
            return;
        }
        this.h = 0;
        int virtualChildCount2 = getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        if (this.k == null || this.l == null) {
            this.k = new int[4];
            this.l = new int[4];
        }
        int[] iArr = this.k;
        int[] iArr2 = this.l;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z17 = this.c;
        boolean z18 = this.j;
        boolean z19 = mode3 == 1073741824;
        boolean z20 = true;
        int i72 = 0;
        float f9 = 0.0f;
        int i73 = 0;
        int i74 = 0;
        int i75 = 0;
        int i76 = 0;
        int i77 = 0;
        boolean z21 = false;
        boolean z22 = false;
        while (i74 < virtualChildCount2) {
            View childAt6 = getChildAt(i74);
            if (childAt6 == null) {
                this.h = this.h;
                i20 = i74;
                z2 = z18;
                z3 = z17;
            } else {
                int i78 = i72;
                int i79 = i73;
                if (childAt6.getVisibility() == 8) {
                    z3 = z17;
                    i72 = i78;
                    i73 = i79;
                    i20 = i74;
                    z2 = z18;
                } else {
                    if (k(i74)) {
                        this.h += this.n;
                    }
                    py0 py0Var7 = (py0) childAt6.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) py0Var7).weight;
                    float f11 = f9 + f10;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) py0Var7).width == 0 && f10 > 0.0f) {
                        if (z19) {
                            i24 = i74;
                            this.h = ((LinearLayout.LayoutParams) py0Var7).leftMargin + ((LinearLayout.LayoutParams) py0Var7).rightMargin + this.h;
                        } else {
                            i24 = i74;
                            int i80 = this.h;
                            this.h = Math.max(i80, ((LinearLayout.LayoutParams) py0Var7).leftMargin + i80 + ((LinearLayout.LayoutParams) py0Var7).rightMargin);
                        }
                        if (z17) {
                            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(makeMeasureSpec2, makeMeasureSpec2);
                            py0Var = py0Var7;
                            i17 = i78;
                            i18 = i79;
                            i20 = i24;
                            z2 = z18;
                            z3 = z17;
                        } else {
                            py0Var = py0Var7;
                            i17 = i78;
                            i18 = i79;
                            i20 = i24;
                            i21 = 1073741824;
                            z2 = z18;
                            z3 = z17;
                            z4 = true;
                            if (mode4 == i21 && ((LinearLayout.LayoutParams) py0Var).height == -1) {
                                z5 = true;
                                z22 = true;
                            } else {
                                z5 = false;
                            }
                            i22 = ((LinearLayout.LayoutParams) py0Var).topMargin + ((LinearLayout.LayoutParams) py0Var).bottomMargin;
                            int measuredHeight3 = childAt6.getMeasuredHeight() + i22;
                            int combineMeasuredStates2 = View.combineMeasuredStates(i75, childAt6.getMeasuredState());
                            if (z3 || (baseline2 = childAt6.getBaseline()) == -1) {
                                i23 = i22;
                            } else {
                                int i81 = ((LinearLayout.LayoutParams) py0Var).gravity;
                                if (i81 < 0) {
                                    i81 = this.g;
                                }
                                int i82 = (((i81 & 112) >> 4) & (-2)) >> 1;
                                i23 = i22;
                                iArr[i82] = Math.max(iArr[i82], baseline2);
                                iArr2[i82] = Math.max(iArr2[i82], measuredHeight3 - baseline2);
                            }
                            int max4 = Math.max(i18, measuredHeight3);
                            boolean z23 = !z20 && ((LinearLayout.LayoutParams) py0Var).height == -1;
                            if (((LinearLayout.LayoutParams) py0Var).weight <= 0.0f) {
                                if (z5) {
                                    measuredHeight3 = i23;
                                }
                                i77 = Math.max(i77, measuredHeight3);
                                i72 = i17;
                            } else {
                                if (z5) {
                                    measuredHeight3 = i23;
                                }
                                i72 = Math.max(i17, measuredHeight3);
                            }
                            i73 = max4;
                            i75 = combineMeasuredStates2;
                            z21 = z4;
                            z20 = z23;
                            f9 = f11;
                        }
                    } else {
                        int i83 = i74;
                        if (((LinearLayout.LayoutParams) py0Var7).width == 0) {
                            f3 = 0.0f;
                            if (f10 > 0.0f) {
                                ((LinearLayout.LayoutParams) py0Var7).width = -2;
                                i16 = 0;
                                i17 = i78;
                                i18 = i79;
                                i19 = i16;
                                i20 = i83;
                                z2 = z18;
                                z3 = z17;
                                measureChildWithMargins(childAt6, i, f11 != f3 ? this.h : 0, i2, 0);
                                if (i19 == Integer.MIN_VALUE) {
                                    py0Var = py0Var7;
                                    ((LinearLayout.LayoutParams) py0Var).width = i19;
                                } else {
                                    py0Var = py0Var7;
                                }
                                int measuredWidth3 = childAt6.getMeasuredWidth();
                                if (z19) {
                                    int i84 = this.h;
                                    this.h = Math.max(i84, i84 + measuredWidth3 + ((LinearLayout.LayoutParams) py0Var).leftMargin + ((LinearLayout.LayoutParams) py0Var).rightMargin);
                                } else {
                                    this.h = ((LinearLayout.LayoutParams) py0Var).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) py0Var).rightMargin + this.h;
                                }
                                if (z2) {
                                    i76 = Math.max(measuredWidth3, i76);
                                }
                            }
                        } else {
                            f3 = 0.0f;
                        }
                        i16 = Integer.MIN_VALUE;
                        i17 = i78;
                        i18 = i79;
                        i19 = i16;
                        i20 = i83;
                        z2 = z18;
                        z3 = z17;
                        measureChildWithMargins(childAt6, i, f11 != f3 ? this.h : 0, i2, 0);
                        if (i19 == Integer.MIN_VALUE) {
                        }
                        int measuredWidth32 = childAt6.getMeasuredWidth();
                        if (z19) {
                        }
                        if (z2) {
                        }
                    }
                    z4 = z21;
                    i21 = 1073741824;
                    if (mode4 == i21) {
                    }
                    z5 = false;
                    i22 = ((LinearLayout.LayoutParams) py0Var).topMargin + ((LinearLayout.LayoutParams) py0Var).bottomMargin;
                    int measuredHeight32 = childAt6.getMeasuredHeight() + i22;
                    int combineMeasuredStates22 = View.combineMeasuredStates(i75, childAt6.getMeasuredState());
                    if (z3) {
                    }
                    i23 = i22;
                    int max42 = Math.max(i18, measuredHeight32);
                    if (z20) {
                    }
                    if (((LinearLayout.LayoutParams) py0Var).weight <= 0.0f) {
                    }
                    i73 = max42;
                    i75 = combineMeasuredStates22;
                    z21 = z4;
                    z20 = z23;
                    f9 = f11;
                }
            }
            i74 = i20 + 1;
            z18 = z2;
            z17 = z3;
        }
        int i85 = i73;
        boolean z24 = z18;
        boolean z25 = z17;
        if (this.h > 0 && k(virtualChildCount2)) {
            this.h += this.n;
        }
        int i86 = iArr[1];
        if (i86 == -1 && iArr[0] == -1 && iArr[2] == -1) {
            c = 3;
            if (iArr[3] == -1) {
                max = i85;
                i3 = i75;
                if (z24 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
                    this.h = 0;
                    for (i15 = 0; i15 < virtualChildCount2; i15++) {
                        View childAt7 = getChildAt(i15);
                        if (childAt7 == null) {
                            this.h = this.h;
                        } else if (childAt7.getVisibility() != 8) {
                            py0 py0Var8 = (py0) childAt7.getLayoutParams();
                            if (z19) {
                                this.h = ((LinearLayout.LayoutParams) py0Var8).leftMargin + i76 + ((LinearLayout.LayoutParams) py0Var8).rightMargin + this.h;
                            } else {
                                int i87 = this.h;
                                this.h = Math.max(i87, i87 + i76 + ((LinearLayout.LayoutParams) py0Var8).leftMargin + ((LinearLayout.LayoutParams) py0Var8).rightMargin);
                            }
                        }
                    }
                }
                int paddingRight = getPaddingRight() + getPaddingLeft() + this.h;
                this.h = paddingRight;
                int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, 0);
                int i88 = (16777215 & resolveSizeAndState2) - this.h;
                if (!z21 || (i88 != 0 && f9 > 0.0f)) {
                    f = this.i;
                    if (f > 0.0f) {
                        f9 = f;
                    }
                    iArr[3] = -1;
                    iArr[2] = -1;
                    iArr[1] = -1;
                    iArr[0] = -1;
                    iArr2[3] = -1;
                    iArr2[2] = -1;
                    iArr2[1] = -1;
                    iArr2[0] = -1;
                    this.h = 0;
                    int i89 = i3;
                    max = -1;
                    i4 = 0;
                    while (i4 < virtualChildCount2) {
                        View childAt8 = getChildAt(i4);
                        if (childAt8 == null || childAt8.getVisibility() == 8) {
                            i9 = i88;
                            i10 = virtualChildCount2;
                        } else {
                            py0 py0Var9 = (py0) childAt8.getLayoutParams();
                            float f12 = ((LinearLayout.LayoutParams) py0Var9).weight;
                            if (f12 > 0.0f) {
                                i10 = virtualChildCount2;
                                int i90 = (int) ((i88 * f12) / f9);
                                float f13 = f9 - f12;
                                int i91 = i88 - i90;
                                int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) py0Var9).topMargin + ((LinearLayout.LayoutParams) py0Var9).bottomMargin, ((LinearLayout.LayoutParams) py0Var9).height);
                                if (((LinearLayout.LayoutParams) py0Var9).width == 0) {
                                    i14 = 1073741824;
                                    if (mode3 == 1073741824) {
                                        if (i90 <= 0) {
                                            i90 = 0;
                                        }
                                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(i90, 1073741824), childMeasureSpec2);
                                        i89 = View.combineMeasuredStates(i89, childAt8.getMeasuredState() & (-16777216));
                                        f9 = f13;
                                        i11 = i91;
                                    }
                                } else {
                                    i14 = 1073741824;
                                }
                                int measuredWidth4 = childAt8.getMeasuredWidth() + i90;
                                if (measuredWidth4 < 0) {
                                    measuredWidth4 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i14), childMeasureSpec2);
                                i89 = View.combineMeasuredStates(i89, childAt8.getMeasuredState() & (-16777216));
                                f9 = f13;
                                i11 = i91;
                            } else {
                                i11 = i88;
                                i10 = virtualChildCount2;
                            }
                            if (z19) {
                                f2 = f9;
                                this.h = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) py0Var9).leftMargin + ((LinearLayout.LayoutParams) py0Var9).rightMargin + this.h;
                                i12 = i11;
                            } else {
                                f2 = f9;
                                int i92 = this.h;
                                i12 = i11;
                                this.h = Math.max(i92, childAt8.getMeasuredWidth() + i92 + ((LinearLayout.LayoutParams) py0Var9).leftMargin + ((LinearLayout.LayoutParams) py0Var9).rightMargin);
                            }
                            boolean z26 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) py0Var9).height == -1;
                            int i93 = ((LinearLayout.LayoutParams) py0Var9).topMargin + ((LinearLayout.LayoutParams) py0Var9).bottomMargin;
                            int measuredHeight4 = childAt8.getMeasuredHeight() + i93;
                            max = Math.max(max, measuredHeight4);
                            if (!z26) {
                                i93 = measuredHeight4;
                            }
                            i72 = Math.max(i72, i93);
                            if (z20) {
                                i13 = -1;
                                if (((LinearLayout.LayoutParams) py0Var9).height == -1) {
                                    z = true;
                                    if (!z25 && (baseline = childAt8.getBaseline()) != i13) {
                                        int i94 = ((LinearLayout.LayoutParams) py0Var9).gravity;
                                        if (i94 < 0) {
                                            i94 = this.g;
                                        }
                                        int i95 = (((i94 & 112) >> 4) & (-2)) >> 1;
                                        iArr[i95] = Math.max(iArr[i95], baseline);
                                        iArr2[i95] = Math.max(iArr2[i95], measuredHeight4 - baseline);
                                    }
                                    z20 = z;
                                    i9 = i12;
                                    f9 = f2;
                                }
                            } else {
                                i13 = -1;
                            }
                            z = false;
                            if (!z25) {
                            }
                            z20 = z;
                            i9 = i12;
                            f9 = f2;
                        }
                        i4++;
                        i88 = i9;
                        virtualChildCount2 = i10;
                    }
                    i5 = i2;
                    i6 = virtualChildCount2;
                    this.h = getPaddingRight() + getPaddingLeft() + this.h;
                    i7 = iArr[1];
                    if (i7 != -1 && iArr[0] == -1 && iArr[2] == -1) {
                        c2 = 3;
                        if (iArr[3] == -1) {
                            i8 = 0;
                            i3 = i89;
                        }
                    } else {
                        c2 = 3;
                    }
                    i8 = 0;
                    max = Math.max(max, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i7, iArr[2]))));
                    i3 = i89;
                } else {
                    i72 = Math.max(i72, i77);
                    if (z24 && mode3 != 1073741824) {
                        for (int i96 = 0; i96 < virtualChildCount2; i96++) {
                            View childAt9 = getChildAt(i96);
                            if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((py0) childAt9.getLayoutParams())).weight > 0.0f) {
                                childAt9.measure(View.MeasureSpec.makeMeasureSpec(i76, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                            }
                        }
                    }
                    i5 = i2;
                    i6 = virtualChildCount2;
                    i8 = 0;
                }
                if (!z20 || mode4 == 1073741824) {
                    i72 = max;
                }
                setMeasuredDimension((i3 & (-16777216)) | resolveSizeAndState2, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i72, getSuggestedMinimumHeight()), i5, i3 << 16));
                if (z22) {
                    return;
                }
                int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
                int i97 = i6;
                while (i8 < i97) {
                    View childAt10 = getChildAt(i8);
                    if (childAt10.getVisibility() != 8) {
                        py0 py0Var10 = (py0) childAt10.getLayoutParams();
                        if (((LinearLayout.LayoutParams) py0Var10).height == -1) {
                            int i98 = ((LinearLayout.LayoutParams) py0Var10).width;
                            ((LinearLayout.LayoutParams) py0Var10).width = childAt10.getMeasuredWidth();
                            measureChildWithMargins(childAt10, i, 0, makeMeasureSpec3, 0);
                            ((LinearLayout.LayoutParams) py0Var10).width = i98;
                        }
                    }
                    i8++;
                }
                return;
            }
        } else {
            c = 3;
        }
        i3 = i75;
        max = Math.max(i85, Math.max(iArr2[3], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c], Math.max(iArr[0], Math.max(i86, iArr[2]))));
        if (z24) {
            this.h = 0;
            while (i15 < virtualChildCount2) {
            }
        }
        int paddingRight2 = getPaddingRight() + getPaddingLeft() + this.h;
        this.h = paddingRight2;
        int resolveSizeAndState22 = View.resolveSizeAndState(Math.max(paddingRight2, getSuggestedMinimumWidth()), i, 0);
        int i882 = (16777215 & resolveSizeAndState22) - this.h;
        if (z21) {
        }
        f = this.i;
        if (f > 0.0f) {
        }
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        this.h = 0;
        int i892 = i3;
        max = -1;
        i4 = 0;
        while (i4 < virtualChildCount2) {
        }
        i5 = i2;
        i6 = virtualChildCount2;
        this.h = getPaddingRight() + getPaddingLeft() + this.h;
        i7 = iArr[1];
        if (i7 != -1) {
        }
        c2 = 3;
        i8 = 0;
        max = Math.max(max, Math.max(iArr2[c2], Math.max(iArr2[0], Math.max(iArr2[1], iArr2[2]))) + Math.max(iArr[c2], Math.max(iArr[0], Math.max(i7, iArr[2]))));
        i3 = i892;
        if (!z20) {
        }
        i72 = max;
        setMeasuredDimension((i3 & (-16777216)) | resolveSizeAndState22, View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + i72, getSuggestedMinimumHeight()), i5, i3 << 16));
        if (z22) {
        }
    }

    public void setBaselineAligned(boolean z) {
        this.c = z;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.d = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.m) {
            return;
        }
        this.m = drawable;
        if (drawable != null) {
            this.n = drawable.getIntrinsicWidth();
            this.o = drawable.getIntrinsicHeight();
        } else {
            this.n = 0;
            this.o = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.q = i;
    }

    public void setGravity(int i) {
        if (this.g != i) {
            if ((8388615 & i) == 0) {
                i |= 8388611;
            }
            if ((i & 112) == 0) {
                i |= 48;
            }
            this.g = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & 8388615;
        int i3 = this.g;
        if ((8388615 & i3) != i2) {
            this.g = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z) {
        this.j = z;
    }

    public void setOrientation(int i) {
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.p) {
            requestLayout();
        }
        this.p = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & 112;
        int i3 = this.g;
        if ((i3 & 112) != i2) {
            this.g = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.i = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
