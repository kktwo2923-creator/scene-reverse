package com.google.android.flexbox;

import a.ah0;
import a.kb1;
import a.qt1;
import a.vg0;
import a.wg0;
import a.wk1;
import a.wl;
import a.xg0;
import a.yg0;
import a.zg0;
import a.zs1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class FlexboxLayout extends ViewGroup implements vg0 {
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Drawable i;
    public Drawable j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int[] o;
    public SparseIntArray p;
    public final zg0 q;
    public List r;
    public final wl s;

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.h = -1;
        this.q = new zg0(this);
        this.r = new ArrayList();
        this.s = new wl(3);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kb1.f308a, 0, 0);
        this.c = obtainStyledAttributes.getInt(5, 0);
        this.d = obtainStyledAttributes.getInt(6, 0);
        this.e = obtainStyledAttributes.getInt(7, 0);
        this.f = obtainStyledAttributes.getInt(1, 0);
        this.g = obtainStyledAttributes.getInt(0, 0);
        this.h = obtainStyledAttributes.getInt(8, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i = obtainStyledAttributes.getInt(9, 0);
        if (i != 0) {
            this.l = i;
            this.k = i;
        }
        int i2 = obtainStyledAttributes.getInt(11, 0);
        if (i2 != 0) {
            this.l = i2;
        }
        int i3 = obtainStyledAttributes.getInt(10, 0);
        if (i3 != 0) {
            this.k = i3;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // a.vg0
    public final View a(int i) {
        return getChildAt(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.p == null) {
            this.p = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.p;
        zg0 zg0Var = this.q;
        vg0 vg0Var = zg0Var.f767a;
        int flexItemCount = vg0Var.getFlexItemCount();
        ArrayList f = zg0Var.f(flexItemCount);
        yg0 yg0Var = new yg0();
        if (view == null || !(layoutParams instanceof wg0)) {
            yg0Var.d = 1;
        } else {
            yg0Var.d = ((wg0) layoutParams).getOrder();
        }
        if (i == -1 || i == flexItemCount) {
            yg0Var.c = flexItemCount;
        } else if (i < vg0Var.getFlexItemCount()) {
            yg0Var.c = i;
            for (int i2 = i; i2 < flexItemCount; i2++) {
                ((yg0) f.get(i2)).c++;
            }
        } else {
            yg0Var.c = flexItemCount;
        }
        f.add(yg0Var);
        this.o = zg0.r(flexItemCount + 1, f, sparseIntArray);
        super.addView(view, i, layoutParams);
    }

    @Override // a.vg0
    public final int b(View view, int i, int i2) {
        int i3;
        int i4;
        if (j()) {
            i3 = p(i, i2) ? this.n : 0;
            if ((this.l & 4) <= 0) {
                return i3;
            }
            i4 = this.n;
        } else {
            i3 = p(i, i2) ? this.m : 0;
            if ((this.k & 4) <= 0) {
                return i3;
            }
            i4 = this.m;
        }
        return i3 + i4;
    }

    @Override // a.vg0
    public final void c(xg0 xg0Var) {
        if (j()) {
            if ((this.l & 4) > 0) {
                int i = xg0Var.e;
                int i2 = this.n;
                xg0Var.e = i + i2;
                xg0Var.f += i2;
                return;
            }
            return;
        }
        if ((this.k & 4) > 0) {
            int i3 = xg0Var.e;
            int i4 = this.m;
            xg0Var.e = i3 + i4;
            xg0Var.f += i4;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ah0;
    }

    @Override // a.vg0
    public final void d(View view, int i, int i2, xg0 xg0Var) {
        if (p(i, i2)) {
            if (j()) {
                int i3 = xg0Var.e;
                int i4 = this.n;
                xg0Var.e = i3 + i4;
                xg0Var.f += i4;
                return;
            }
            int i5 = xg0Var.e;
            int i6 = this.m;
            xg0Var.e = i5 + i6;
            xg0Var.f += i6;
        }
    }

    @Override // a.vg0
    public final int e(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    public final void f(Canvas canvas, boolean z, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.r.size();
        for (int i = 0; i < size; i++) {
            xg0 xg0Var = (xg0) this.r.get(i);
            for (int i2 = 0; i2 < xg0Var.h; i2++) {
                int i3 = xg0Var.o + i2;
                View o = o(i3);
                if (o != null && o.getVisibility() != 8) {
                    ah0 ah0Var = (ah0) o.getLayoutParams();
                    if (p(i3, i2)) {
                        n(canvas, z ? o.getRight() + ((ViewGroup.MarginLayoutParams) ah0Var).rightMargin : (o.getLeft() - ((ViewGroup.MarginLayoutParams) ah0Var).leftMargin) - this.n, xg0Var.b, xg0Var.g);
                    }
                    if (i2 == xg0Var.h - 1 && (this.l & 4) > 0) {
                        n(canvas, z ? (o.getLeft() - ((ViewGroup.MarginLayoutParams) ah0Var).leftMargin) - this.n : o.getRight() + ((ViewGroup.MarginLayoutParams) ah0Var).rightMargin, xg0Var.b, xg0Var.g);
                    }
                }
            }
            if (q(i)) {
                m(canvas, paddingLeft, z2 ? xg0Var.d : xg0Var.b - this.m, max);
            }
            if (r(i) && (this.k & 4) > 0) {
                m(canvas, paddingLeft, z2 ? xg0Var.b - this.m : xg0Var.d, max);
            }
        }
    }

    @Override // a.vg0
    public final View g(int i) {
        return o(i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ah0 ah0Var = new ah0(context, attributeSet);
        ah0Var.c = 1;
        ah0Var.d = 0.0f;
        ah0Var.e = 1.0f;
        ah0Var.f = -1;
        ah0Var.g = -1.0f;
        ah0Var.h = -1;
        ah0Var.i = -1;
        ah0Var.j = 16777215;
        ah0Var.k = 16777215;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kb1.b);
        ah0Var.c = obtainStyledAttributes.getInt(8, 1);
        ah0Var.d = obtainStyledAttributes.getFloat(2, 0.0f);
        ah0Var.e = obtainStyledAttributes.getFloat(3, 1.0f);
        ah0Var.f = obtainStyledAttributes.getInt(0, -1);
        ah0Var.g = obtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        ah0Var.h = obtainStyledAttributes.getDimensionPixelSize(7, -1);
        ah0Var.i = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        ah0Var.j = obtainStyledAttributes.getDimensionPixelSize(5, 16777215);
        ah0Var.k = obtainStyledAttributes.getDimensionPixelSize(4, 16777215);
        ah0Var.l = obtainStyledAttributes.getBoolean(9, false);
        obtainStyledAttributes.recycle();
        return ah0Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ah0) {
            ah0 ah0Var = (ah0) layoutParams;
            ah0 ah0Var2 = new ah0(ah0Var);
            ah0Var2.c = 1;
            ah0Var2.d = 0.0f;
            ah0Var2.e = 1.0f;
            ah0Var2.f = -1;
            ah0Var2.g = -1.0f;
            ah0Var2.h = -1;
            ah0Var2.i = -1;
            ah0Var2.j = 16777215;
            ah0Var2.k = 16777215;
            ah0Var2.c = ah0Var.c;
            ah0Var2.d = ah0Var.d;
            ah0Var2.e = ah0Var.e;
            ah0Var2.f = ah0Var.f;
            ah0Var2.g = ah0Var.g;
            ah0Var2.h = ah0Var.h;
            ah0Var2.i = ah0Var.i;
            ah0Var2.j = ah0Var.j;
            ah0Var2.k = ah0Var.k;
            ah0Var2.l = ah0Var.l;
            return ah0Var2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ah0 ah0Var3 = new ah0((ViewGroup.MarginLayoutParams) layoutParams);
            ah0Var3.c = 1;
            ah0Var3.d = 0.0f;
            ah0Var3.e = 1.0f;
            ah0Var3.f = -1;
            ah0Var3.g = -1.0f;
            ah0Var3.h = -1;
            ah0Var3.i = -1;
            ah0Var3.j = 16777215;
            ah0Var3.k = 16777215;
            return ah0Var3;
        }
        ah0 ah0Var4 = new ah0(layoutParams);
        ah0Var4.c = 1;
        ah0Var4.d = 0.0f;
        ah0Var4.e = 1.0f;
        ah0Var4.f = -1;
        ah0Var4.g = -1.0f;
        ah0Var4.h = -1;
        ah0Var4.i = -1;
        ah0Var4.j = 16777215;
        ah0Var4.k = 16777215;
        return ah0Var4;
    }

    @Override // a.vg0
    public int getAlignContent() {
        return this.g;
    }

    @Override // a.vg0
    public int getAlignItems() {
        return this.f;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.i;
    }

    public Drawable getDividerDrawableVertical() {
        return this.j;
    }

    @Override // a.vg0
    public int getFlexDirection() {
        return this.c;
    }

    @Override // a.vg0
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<xg0> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.r.size());
        for (xg0 xg0Var : this.r) {
            if (xg0Var.a() != 0) {
                arrayList.add(xg0Var);
            }
        }
        return arrayList;
    }

    @Override // a.vg0
    public List<xg0> getFlexLinesInternal() {
        return this.r;
    }

    @Override // a.vg0
    public int getFlexWrap() {
        return this.d;
    }

    public int getJustifyContent() {
        return this.e;
    }

    @Override // a.vg0
    public int getLargestMainSize() {
        Iterator it = this.r.iterator();
        int i = Integer.MIN_VALUE;
        while (it.hasNext()) {
            i = Math.max(i, ((xg0) it.next()).e);
        }
        return i;
    }

    @Override // a.vg0
    public int getMaxLine() {
        return this.h;
    }

    public int getShowDividerHorizontal() {
        return this.k;
    }

    public int getShowDividerVertical() {
        return this.l;
    }

    @Override // a.vg0
    public int getSumOfCrossSize() {
        int size = this.r.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            xg0 xg0Var = (xg0) this.r.get(i2);
            if (q(i2)) {
                i += j() ? this.m : this.n;
            }
            if (r(i2)) {
                i += j() ? this.m : this.n;
            }
            i += xg0Var.g;
        }
        return i;
    }

    @Override // a.vg0
    public final void h(View view, int i) {
    }

    @Override // a.vg0
    public final int i(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // a.vg0
    public final boolean j() {
        int i = this.c;
        return i == 0 || i == 1;
    }

    @Override // a.vg0
    public final int k(View view) {
        return 0;
    }

    public final void l(Canvas canvas, boolean z, boolean z2) {
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.r.size();
        for (int i = 0; i < size; i++) {
            xg0 xg0Var = (xg0) this.r.get(i);
            for (int i2 = 0; i2 < xg0Var.h; i2++) {
                int i3 = xg0Var.o + i2;
                View o = o(i3);
                if (o != null && o.getVisibility() != 8) {
                    ah0 ah0Var = (ah0) o.getLayoutParams();
                    if (p(i3, i2)) {
                        m(canvas, xg0Var.f711a, z2 ? o.getBottom() + ((ViewGroup.MarginLayoutParams) ah0Var).bottomMargin : (o.getTop() - ((ViewGroup.MarginLayoutParams) ah0Var).topMargin) - this.m, xg0Var.g);
                    }
                    if (i2 == xg0Var.h - 1 && (this.k & 4) > 0) {
                        m(canvas, xg0Var.f711a, z2 ? (o.getTop() - ((ViewGroup.MarginLayoutParams) ah0Var).topMargin) - this.m : o.getBottom() + ((ViewGroup.MarginLayoutParams) ah0Var).bottomMargin, xg0Var.g);
                    }
                }
            }
            if (q(i)) {
                n(canvas, z ? xg0Var.c : xg0Var.f711a - this.n, paddingTop, max);
            }
            if (r(i) && (this.l & 4) > 0) {
                n(canvas, z ? xg0Var.f711a - this.n : xg0Var.c, paddingTop, max);
            }
        }
    }

    public final void m(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.i;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.m + i2);
        this.i.draw(canvas);
    }

    public final void n(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.j;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.n + i, i3 + i2);
        this.j.draw(canvas);
    }

    public final View o(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.o;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.j == null && this.i == null) {
            return;
        }
        if (this.k == 0 && this.l == 0) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        int i = this.c;
        if (i == 0) {
            f(canvas, d == 1, this.d == 2);
            return;
        }
        if (i == 1) {
            f(canvas, d != 1, this.d == 2);
            return;
        }
        if (i == 2) {
            boolean z = d == 1;
            if (this.d == 2) {
                z = !z;
            }
            l(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = d == 1;
        if (this.d == 2) {
            z2 = !z2;
        }
        l(canvas, z2, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        int i5 = this.c;
        if (i5 == 0) {
            s(d == 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 1) {
            s(d != 1, i, i2, i3, i4);
            return;
        }
        if (i5 == 2) {
            z2 = d == 1;
            if (this.d == 2) {
                z2 = !z2;
            }
            t(i, i2, i3, i4, z2, false);
            return;
        }
        if (i5 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.c);
        }
        z2 = d == 1;
        if (this.d == 2) {
            z2 = !z2;
        }
        t(i, i2, i3, i4, z2, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        wl wlVar;
        if (this.p == null) {
            this.p = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.p;
        zg0 zg0Var = this.q;
        vg0 vg0Var = zg0Var.f767a;
        int flexItemCount = vg0Var.getFlexItemCount();
        if (sparseIntArray.size() == flexItemCount) {
            for (int i4 = 0; i4 < flexItemCount; i4++) {
                View a2 = vg0Var.a(i4);
                if (a2 == null || ((wg0) a2.getLayoutParams()).getOrder() == sparseIntArray.get(i4)) {
                }
            }
            i3 = this.c;
            wlVar = this.s;
            if (i3 == 0 && i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    throw new IllegalStateException("Invalid value for the flex direction is set: " + this.c);
                }
                this.r.clear();
                wlVar.e = null;
                wlVar.d = 0;
                this.q.b(this.s, i2, i, Integer.MAX_VALUE, 0, -1, null);
                this.r = (List) wlVar.e;
                zg0Var.h(i, i2, 0);
                zg0Var.g(i, i2, getPaddingRight() + getPaddingLeft());
                zg0Var.u(0);
                u(this.c, i, i2, wlVar.d);
                return;
            }
            this.r.clear();
            wlVar.e = null;
            wlVar.d = 0;
            this.q.b(this.s, i, i2, Integer.MAX_VALUE, 0, -1, null);
            this.r = (List) wlVar.e;
            zg0Var.h(i, i2, 0);
            if (this.f == 3) {
                for (xg0 xg0Var : this.r) {
                    int i5 = Integer.MIN_VALUE;
                    for (int i6 = 0; i6 < xg0Var.h; i6++) {
                        View o = o(xg0Var.o + i6);
                        if (o != null && o.getVisibility() != 8) {
                            ah0 ah0Var = (ah0) o.getLayoutParams();
                            i5 = this.d != 2 ? Math.max(i5, o.getMeasuredHeight() + Math.max(xg0Var.l - o.getBaseline(), ((ViewGroup.MarginLayoutParams) ah0Var).topMargin) + ((ViewGroup.MarginLayoutParams) ah0Var).bottomMargin) : Math.max(i5, o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ah0Var).topMargin + Math.max(o.getBaseline() + (xg0Var.l - o.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) ah0Var).bottomMargin));
                        }
                    }
                    xg0Var.g = i5;
                }
            }
            zg0Var.g(i, i2, getPaddingBottom() + getPaddingTop());
            zg0Var.u(0);
            u(this.c, i, i2, wlVar.d);
        }
        SparseIntArray sparseIntArray2 = this.p;
        int flexItemCount2 = zg0Var.f767a.getFlexItemCount();
        this.o = zg0.r(flexItemCount2, zg0Var.f(flexItemCount2), sparseIntArray2);
        i3 = this.c;
        wlVar = this.s;
        if (i3 == 0) {
        }
        this.r.clear();
        wlVar.e = null;
        wlVar.d = 0;
        this.q.b(this.s, i, i2, Integer.MAX_VALUE, 0, -1, null);
        this.r = (List) wlVar.e;
        zg0Var.h(i, i2, 0);
        if (this.f == 3) {
        }
        zg0Var.g(i, i2, getPaddingBottom() + getPaddingTop());
        zg0Var.u(0);
        u(this.c, i, i2, wlVar.d);
    }

    public final boolean p(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View o = o(i - i3);
            if (o != null && o.getVisibility() != 8) {
                return j() ? (this.l & 2) != 0 : (this.k & 2) != 0;
            }
        }
        return j() ? (this.l & 1) != 0 : (this.k & 1) != 0;
    }

    public final boolean q(int i) {
        if (i < 0 || i >= this.r.size()) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (((xg0) this.r.get(i2)).a() > 0) {
                return j() ? (this.k & 2) != 0 : (this.l & 2) != 0;
            }
        }
        return j() ? (this.k & 1) != 0 : (this.l & 1) != 0;
    }

    public final boolean r(int i) {
        if (i < 0 || i >= this.r.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.r.size(); i2++) {
            if (((xg0) this.r.get(i2)).a() > 0) {
                return false;
            }
        }
        return j() ? (this.k & 4) != 0 : (this.l & 4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        float f4;
        int i9;
        char c2;
        int i10;
        ah0 ah0Var;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i11 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.r.size();
        int i12 = 0;
        while (i12 < size) {
            xg0 xg0Var = (xg0) this.r.get(i12);
            if (q(i12)) {
                int i13 = this.m;
                paddingBottom -= i13;
                paddingTop += i13;
            }
            int i14 = this.e;
            char c3 = 4;
            int i15 = 1;
            if (i14 == 0) {
                f = paddingLeft;
                f2 = i11 - paddingRight;
            } else if (i14 == 1) {
                int i16 = xg0Var.e;
                f2 = i16 - paddingLeft;
                f = (i11 - i16) + paddingRight;
            } else if (i14 != 2) {
                if (i14 == 3) {
                    f = paddingLeft;
                    f3 = (i11 - xg0Var.e) / (xg0Var.a() != 1 ? r10 - 1 : 1.0f);
                    f2 = i11 - paddingRight;
                } else if (i14 == 4) {
                    int a2 = xg0Var.a();
                    f3 = a2 != 0 ? (i11 - xg0Var.e) / a2 : 0.0f;
                    float f5 = f3 / 2.0f;
                    f = paddingLeft + f5;
                    f2 = (i11 - paddingRight) - f5;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.e);
                    }
                    f3 = xg0Var.a() != 0 ? (i11 - xg0Var.e) / (r7 + 1) : 0.0f;
                    f = paddingLeft + f3;
                    f2 = (i11 - paddingRight) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < xg0Var.h) {
                    int i17 = xg0Var.o + i5;
                    View o = o(i17);
                    if (o == null) {
                        i6 = paddingLeft;
                        i7 = i15;
                        i8 = i5;
                        c = c3;
                    } else if (o.getVisibility() == 8) {
                        i6 = paddingLeft;
                        i7 = i15;
                        i8 = i5;
                        c = 4;
                    } else {
                        ah0 ah0Var2 = (ah0) o.getLayoutParams();
                        float f6 = f + ((ViewGroup.MarginLayoutParams) ah0Var2).leftMargin;
                        float f7 = f2 - ((ViewGroup.MarginLayoutParams) ah0Var2).rightMargin;
                        if (p(i17, i5)) {
                            int i18 = this.n;
                            float f8 = i18;
                            f6 += f8;
                            i9 = i18;
                            f4 = f7 - f8;
                        } else {
                            f4 = f7;
                            i9 = 0;
                        }
                        if (i5 == xg0Var.h - i15) {
                            c2 = 4;
                            if ((this.l & 4) > 0) {
                                i10 = this.n;
                                if (this.d == 2) {
                                    i6 = paddingLeft;
                                    i7 = i15;
                                    i8 = i5;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    if (z) {
                                        this.q.o(o, xg0Var, Math.round(f4) - o.getMeasuredWidth(), paddingTop, Math.round(f4), o.getMeasuredHeight() + paddingTop);
                                    } else {
                                        this.q.o(o, xg0Var, Math.round(f6), paddingTop, o.getMeasuredWidth() + Math.round(f6), o.getMeasuredHeight() + paddingTop);
                                    }
                                } else if (z) {
                                    i7 = i15;
                                    i8 = i5;
                                    i6 = paddingLeft;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    this.q.o(o, xg0Var, Math.round(f4) - o.getMeasuredWidth(), paddingBottom - o.getMeasuredHeight(), Math.round(f4), paddingBottom);
                                } else {
                                    i6 = paddingLeft;
                                    i7 = i15;
                                    i8 = i5;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    this.q.o(o, xg0Var, Math.round(f6), paddingBottom - o.getMeasuredHeight(), o.getMeasuredWidth() + Math.round(f6), paddingBottom);
                                }
                                f = f6 + o.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) ah0Var).rightMargin;
                                float measuredWidth = f4 - ((o.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) ah0Var).leftMargin);
                                if (z) {
                                    xg0Var.b(o, i9, 0, i10, 0);
                                } else {
                                    xg0Var.b(o, i10, 0, i9, 0);
                                }
                                f2 = measuredWidth;
                            }
                        } else {
                            c2 = 4;
                        }
                        i10 = 0;
                        if (this.d == 2) {
                        }
                        f = f6 + o.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) ah0Var).rightMargin;
                        float measuredWidth2 = f4 - ((o.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) ah0Var).leftMargin);
                        if (z) {
                        }
                        f2 = measuredWidth2;
                    }
                    i5 = i8 + 1;
                    c3 = c;
                    i15 = i7;
                    paddingLeft = i6;
                }
                int i19 = paddingLeft;
                int i20 = xg0Var.g;
                paddingTop += i20;
                paddingBottom -= i20;
                i12++;
                paddingLeft = i19;
            } else {
                int i21 = xg0Var.e;
                f = paddingLeft + ((i11 - i21) / 2.0f);
                f2 = (i11 - paddingRight) - ((i11 - i21) / 2.0f);
            }
            f3 = 0.0f;
            float max2 = Math.max(f3, 0.0f);
            i5 = 0;
            while (i5 < xg0Var.h) {
            }
            int i192 = paddingLeft;
            int i202 = xg0Var.g;
            paddingTop += i202;
            paddingBottom -= i202;
            i12++;
            paddingLeft = i192;
        }
    }

    public void setAlignContent(int i) {
        if (this.g != i) {
            this.g = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f != i) {
            this.f = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.i) {
            return;
        }
        this.i = drawable;
        if (drawable != null) {
            this.m = drawable.getIntrinsicHeight();
        } else {
            this.m = 0;
        }
        if (this.i == null && this.j == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.j) {
            return;
        }
        this.j = drawable;
        if (drawable != null) {
            this.n = drawable.getIntrinsicWidth();
        } else {
            this.n = 0;
        }
        if (this.i == null && this.j == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    @Override // a.vg0
    public void setFlexLines(List<xg0> list) {
        this.r = list;
    }

    public void setFlexWrap(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.h != i) {
            this.h = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.k) {
            this.k = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.l) {
            this.l = i;
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        float f;
        int i5;
        float f2;
        float f3;
        int i6;
        int i7;
        boolean z3;
        char c;
        float f4;
        float f5;
        int i8;
        char c2;
        int i9;
        ah0 ah0Var;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i10 = i4 - i2;
        int i11 = (i3 - i) - paddingRight;
        int size = this.r.size();
        for (int i12 = 0; i12 < size; i12++) {
            xg0 xg0Var = (xg0) this.r.get(i12);
            if (q(i12)) {
                int i13 = this.n;
                paddingLeft += i13;
                i11 -= i13;
            }
            int i14 = this.e;
            char c3 = 4;
            boolean z4 = true;
            if (i14 == 0) {
                f = paddingTop;
                i5 = i10 - paddingBottom;
            } else if (i14 == 1) {
                int i15 = xg0Var.e;
                f = (i10 - i15) + paddingBottom;
                i5 = i15 - paddingTop;
            } else if (i14 != 2) {
                if (i14 == 3) {
                    f = paddingTop;
                    f3 = (i10 - xg0Var.e) / (xg0Var.a() != 1 ? r7 - 1 : 1.0f);
                    f2 = i10 - paddingBottom;
                } else if (i14 == 4) {
                    int a2 = xg0Var.a();
                    f3 = a2 != 0 ? (i10 - xg0Var.e) / a2 : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i10 - paddingBottom) - f6;
                } else {
                    if (i14 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.e);
                    }
                    f3 = xg0Var.a() != 0 ? (i10 - xg0Var.e) / (r10 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i10 - paddingBottom) - f3;
                }
                float max = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < xg0Var.h) {
                    int i16 = xg0Var.o + i6;
                    View o = o(i16);
                    if (o == null) {
                        i7 = i6;
                        z3 = z4;
                        c = c3;
                    } else if (o.getVisibility() == 8) {
                        i7 = i6;
                        z3 = true;
                        c = 4;
                    } else {
                        ah0 ah0Var2 = (ah0) o.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) ah0Var2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) ah0Var2).bottomMargin;
                        if (p(i16, i6)) {
                            int i17 = this.m;
                            float f9 = i17;
                            f4 = f7 + f9;
                            i8 = i17;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        if (i6 == xg0Var.h - 1) {
                            c2 = 4;
                            if ((this.k & 4) > 0) {
                                i9 = this.m;
                                if (z) {
                                    i7 = i6;
                                    z3 = true;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    if (z2) {
                                        this.q.p(o, xg0Var, false, paddingLeft, Math.round(f5) - o.getMeasuredHeight(), o.getMeasuredWidth() + paddingLeft, Math.round(f5));
                                    } else {
                                        this.q.p(o, xg0Var, false, paddingLeft, Math.round(f4), o.getMeasuredWidth() + paddingLeft, o.getMeasuredHeight() + Math.round(f4));
                                    }
                                } else if (z2) {
                                    i7 = i6;
                                    z3 = true;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    this.q.p(o, xg0Var, true, i11 - o.getMeasuredWidth(), Math.round(f5) - o.getMeasuredHeight(), i11, Math.round(f5));
                                } else {
                                    i7 = i6;
                                    z3 = true;
                                    ah0Var = ah0Var2;
                                    c = c2;
                                    this.q.p(o, xg0Var, true, i11 - o.getMeasuredWidth(), Math.round(f4), i11, o.getMeasuredHeight() + Math.round(f4));
                                }
                                ah0 ah0Var3 = ah0Var;
                                float measuredHeight = o.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) ah0Var3).bottomMargin + f4;
                                float measuredHeight2 = f5 - ((o.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) ah0Var3).topMargin);
                                if (z2) {
                                    xg0Var.b(o, 0, i8, 0, i9);
                                } else {
                                    xg0Var.b(o, 0, i9, 0, i8);
                                }
                                f = measuredHeight;
                                f2 = measuredHeight2;
                            }
                        } else {
                            c2 = 4;
                        }
                        i9 = 0;
                        if (z) {
                        }
                        ah0 ah0Var32 = ah0Var;
                        float measuredHeight3 = o.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) ah0Var32).bottomMargin + f4;
                        float measuredHeight22 = f5 - ((o.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) ah0Var32).topMargin);
                        if (z2) {
                        }
                        f = measuredHeight3;
                        f2 = measuredHeight22;
                    }
                    i6 = i7 + 1;
                    z4 = z3;
                    c3 = c;
                }
                int i18 = xg0Var.g;
                paddingLeft += i18;
                i11 -= i18;
            } else {
                int i19 = xg0Var.e;
                f2 = (i10 - paddingBottom) - ((i10 - i19) / 2.0f);
                f = paddingTop + ((i10 - i19) / 2.0f);
                f3 = 0.0f;
                float max2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < xg0Var.h) {
                }
                int i182 = xg0Var.g;
                paddingLeft += i182;
                i11 -= i182;
            }
            f2 = i5;
            f3 = 0.0f;
            float max22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < xg0Var.h) {
            }
            int i1822 = xg0Var.g;
            paddingLeft += i1822;
            i11 -= i1822;
        }
    }

    public final void u(int i, int i2, int i3, int i4) {
        int paddingBottom;
        int largestMainSize;
        int resolveSizeAndState;
        int resolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException(wk1.d("Invalid flex direction: ", i));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            resolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(wk1.d("Unknown width mode is set: ", mode));
            }
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = paddingBottom;
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            resolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i3, i4);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(wk1.d("Unknown height mode is set: ", mode2));
            }
            if (size2 < paddingBottom) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }
}
