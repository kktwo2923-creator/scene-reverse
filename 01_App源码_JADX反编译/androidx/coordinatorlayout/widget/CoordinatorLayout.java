package androidx.coordinatorlayout.widget;

import a.a51;
import a.b51;
import a.bt1;
import a.c51;
import a.ct1;
import a.cu1;
import a.et1;
import a.ez;
import a.fb1;
import a.gz;
import a.hm1;
import a.jb0;
import a.lx1;
import a.oz;
import a.pz;
import a.q81;
import a.qt1;
import a.qz;
import a.r81;
import a.rt0;
import a.rz;
import a.sk1;
import a.sz;
import a.tz;
import a.ux0;
import a.uz;
import a.vz;
import a.ys1;
import a.zs1;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements a51, b51 {
    public static final String v;
    public static final Class[] w;
    public static final ThreadLocal x;
    public static final vz y;
    public static final r81 z;
    public final ArrayList c;
    public final hm1 d;
    public final ArrayList e;
    public final ArrayList f;
    public final int[] g;
    public final int[] h;
    public boolean i;
    public boolean j;
    public final int[] k;
    public View l;
    public View m;
    public tz n;
    public boolean o;
    public lx1 p;
    public boolean q;
    public Drawable r;
    public ViewGroup.OnHierarchyChangeListener s;
    public ux0 t;
    public final c51 u;

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        v = r0 != null ? r0.getName() : null;
        y = new vz(0);
        w = new Class[]{Context.class, AttributeSet.class};
        x = new ThreadLocal();
        z = new r81(12);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.c = new ArrayList();
        this.d = new hm1(2);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = new int[2];
        this.h = new int[2];
        this.u = new c51();
        int[] iArr = fb1.f148a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.k = intArray;
            float f = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i = 0; i < length; i++) {
                this.k[i] = (int) (r1[i] * f);
            }
        }
        this.r = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new rz(this));
        WeakHashMap weakHashMap = qt1.f501a;
        if (ys1.c(this) == 0) {
            ys1.s(this, 1);
        }
    }

    public static Rect g() {
        Rect rect = (Rect) z.a();
        return rect == null ? new Rect() : rect;
    }

    public static void m(int i, Rect rect, Rect rect2, sz szVar, int i2, int i3) {
        int i4 = szVar.c;
        if (i4 == 0) {
            i4 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = szVar.d;
        if ((i5 & 7) == 0) {
            i5 |= 8388611;
        }
        if ((i5 & 112) == 0) {
            i5 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i5, i);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        int width = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int height = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            width -= i2 / 2;
        } else if (i6 != 5) {
            width -= i2;
        }
        if (i7 == 16) {
            height -= i3 / 2;
        } else if (i7 != 80) {
            height -= i3;
        }
        rect2.set(width, height, i2 + width, i3 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static sz o(View view) {
        sz szVar = (sz) view.getLayoutParams();
        if (!szVar.b) {
            if (view instanceof oz) {
                pz behavior = ((oz) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                szVar.b(behavior);
                szVar.b = true;
            } else {
                qz qzVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    qzVar = (qz) cls.getAnnotation(qz.class);
                    if (qzVar != null) {
                        break;
                    }
                }
                if (qzVar != null) {
                    try {
                        szVar.b((pz) qzVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + qzVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                szVar.b = true;
            }
        }
        return szVar;
    }

    public static void w(View view, int i) {
        sz szVar = (sz) view.getLayoutParams();
        int i2 = szVar.i;
        if (i2 != i) {
            WeakHashMap weakHashMap = qt1.f501a;
            view.offsetLeftAndRight(i - i2);
            szVar.i = i;
        }
    }

    public static void x(View view, int i) {
        sz szVar = (sz) view.getLayoutParams();
        int i2 = szVar.j;
        if (i2 != i) {
            WeakHashMap weakHashMap = qt1.f501a;
            view.offsetTopAndBottom(i - i2);
            szVar.j = i;
        }
    }

    @Override // a.a51
    public final void a(View view, View view2, int i, int i2) {
        c51 c51Var = this.u;
        if (i2 == 1) {
            c51Var.b = i;
        } else {
            c51Var.f68a = i;
        }
        this.m = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            ((sz) getChildAt(i3).getLayoutParams()).getClass();
        }
    }

    @Override // a.a51
    public final void b(View view, int i) {
        c51 c51Var = this.u;
        if (i == 1) {
            c51Var.b = 0;
        } else {
            c51Var.f68a = 0;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            sz szVar = (sz) childAt.getLayoutParams();
            if (szVar.a(i)) {
                pz pzVar = szVar.f566a;
                if (pzVar != null) {
                    pzVar.q(this, childAt, view, i);
                }
                if (i == 0) {
                    szVar.n = false;
                } else if (i == 1) {
                    szVar.o = false;
                }
                szVar.p = false;
            }
        }
        this.m = null;
    }

    @Override // a.a51
    public final void c(View view, int i, int i2, int[] iArr, int i3) {
        pz pzVar;
        int childCount = getChildCount();
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                sz szVar = (sz) childAt.getLayoutParams();
                if (szVar.a(i3) && (pzVar = szVar.f566a) != null) {
                    int[] iArr2 = this.g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    pzVar.k(this, childAt, view, i, i2, iArr2, i3);
                    int[] iArr3 = this.g;
                    i4 = i > 0 ? Math.max(i4, iArr3[0]) : Math.min(i4, iArr3[0]);
                    i5 = i2 > 0 ? Math.max(i5, iArr3[1]) : Math.min(i5, iArr3[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = i4;
        iArr[1] = i5;
        if (z2) {
            q(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof sz) && super.checkLayoutParams(layoutParams);
    }

    @Override // a.b51
    public final void d(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        pz pzVar;
        int childCount = getChildCount();
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                sz szVar = (sz) childAt.getLayoutParams();
                if (szVar.a(i5) && (pzVar = szVar.f566a) != null) {
                    int[] iArr2 = this.g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    pzVar.l(this, childAt, i2, i3, i4, iArr2);
                    i6 = i3 > 0 ? Math.max(i6, iArr2[0]) : Math.min(i6, iArr2[0]);
                    i7 = i4 > 0 ? Math.max(i7, iArr2[1]) : Math.min(i7, iArr2[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i6;
        iArr[1] = iArr[1] + i7;
        if (z2) {
            q(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pz pzVar = ((sz) view.getLayoutParams()).f566a;
        if (pzVar != null) {
            pzVar.getClass();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // a.a51
    public final void e(View view, int i, int i2, int i3, int i4, int i5) {
        d(view, i, i2, i3, i4, 0, this.h);
    }

    @Override // a.a51
    public final boolean f(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                sz szVar = (sz) childAt.getLayoutParams();
                pz pzVar = szVar.f566a;
                if (pzVar != null) {
                    boolean p = pzVar.p(this, childAt, view, i, i2);
                    z2 |= p;
                    if (i2 == 0) {
                        szVar.n = p;
                    } else if (i2 == 1) {
                        szVar.o = p;
                    }
                } else if (i2 == 0) {
                    szVar.n = false;
                } else if (i2 == 1) {
                    szVar.o = false;
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new sz();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new sz(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof sz ? new sz((sz) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new sz((ViewGroup.MarginLayoutParams) layoutParams) : new sz(layoutParams);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.c);
    }

    public final lx1 getLastWindowInsets() {
        return this.p;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        c51 c51Var = this.u;
        return c51Var.b | c51Var.f68a;
    }

    public Drawable getStatusBarBackground() {
        return this.r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final void h(sz szVar, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) szVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) szVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) szVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) szVar).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    public final void i(View view) {
        List list = (List) ((sk1) this.d.f).getOrDefault(view, null);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            View view2 = (View) list.get(i);
            pz pzVar = ((sz) view2.getLayoutParams()).f566a;
            if (pzVar != null) {
                pzVar.d(this, view2, view);
            }
        }
    }

    public final void j(View view, Rect rect, boolean z2) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            l(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public final ArrayList k(View view) {
        hm1 hm1Var = this.d;
        int i = ((sk1) hm1Var.f).e;
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) ((sk1) hm1Var.f).j(i2);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(((sk1) hm1Var.f).h(i2));
            }
        }
        ArrayList arrayList3 = this.f;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    public final void l(View view, Rect rect) {
        ThreadLocal threadLocal = cu1.f87a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = cu1.f87a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        cu1.a(this, view, matrix);
        ThreadLocal threadLocal3 = cu1.b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public final int n(int i) {
        int[] iArr = this.k;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        }
        if (i >= 0 && i < iArr.length) {
            return iArr[i];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        v(false);
        if (this.o) {
            if (this.n == null) {
                this.n = new tz(i, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.n);
        }
        if (this.p == null) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (ys1.b(this)) {
                ct1.c(this);
            }
        }
        this.j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.o && this.n != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.n);
        }
        View view = this.m;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.j = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.q || this.r == null) {
            return;
        }
        lx1 lx1Var = this.p;
        int d = lx1Var != null ? lx1Var.d() : 0;
        if (d > 0) {
            this.r.setBounds(0, 0, getWidth(), d);
            this.r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean t = t(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        pz pzVar;
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) arrayList.get(i5);
            if (view.getVisibility() != 8 && ((pzVar = ((sz) view.getLayoutParams()).f566a) == null || !pzVar.h(this, view, d))) {
                r(view, d);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0190, code lost:
    
        if (r0.i(r30, r19, r25, r20, r26) == false) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0193  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        pz pzVar;
        int i8;
        ArrayList arrayList;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        u();
        int childCount = getChildCount();
        int i16 = 0;
        int i17 = 0;
        loop0: while (true) {
            if (i17 >= childCount) {
                z2 = false;
                break;
            }
            View childAt = getChildAt(i17);
            hm1 hm1Var = this.d;
            int i18 = ((sk1) hm1Var.f).e;
            for (int i19 = 0; i19 < i18; i19++) {
                ArrayList arrayList2 = (ArrayList) ((sk1) hm1Var.f).j(i19);
                if (arrayList2 != null && arrayList2.contains(childAt)) {
                    z2 = true;
                    break loop0;
                }
            }
            i17++;
        }
        if (z2 != this.o) {
            if (z2) {
                if (this.j) {
                    if (this.n == null) {
                        this.n = new tz(i16, this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.n);
                }
                this.o = true;
            } else {
                if (this.j && this.n != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.n);
                }
                this.o = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        boolean z4 = d == 1;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i20 = paddingLeft + paddingRight;
        int i21 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        boolean z5 = this.p != null && ys1.b(this);
        ArrayList arrayList3 = this.c;
        int size3 = arrayList3.size();
        int i22 = suggestedMinimumWidth;
        int i23 = suggestedMinimumHeight;
        int i24 = 0;
        int i25 = 0;
        while (i25 < size3) {
            View view = (View) arrayList3.get(i25);
            int i26 = i24;
            if (view.getVisibility() == 8) {
                i8 = size3;
                arrayList = arrayList3;
                i13 = paddingLeft;
                i9 = paddingRight;
                i10 = d;
                i24 = i26;
                z3 = false;
                i15 = i25;
            } else {
                sz szVar = (sz) view.getLayoutParams();
                int i27 = szVar.e;
                if (i27 < 0 || mode == 0) {
                    i3 = i25;
                    i4 = i23;
                } else {
                    int n = n(i27);
                    i3 = i25;
                    int i28 = szVar.c;
                    if (i28 == 0) {
                        i28 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i28, d) & 7;
                    i4 = i23;
                    if ((absoluteGravity == 3 && !z4) || (absoluteGravity == 5 && z4)) {
                        i5 = Math.max(0, (size - paddingRight) - n);
                    } else if ((absoluteGravity == 5 && !z4) || (absoluteGravity == 3 && z4)) {
                        i5 = Math.max(0, n - paddingLeft);
                    }
                    if (z5 || ys1.b(view)) {
                        i6 = i;
                        i7 = i2;
                    } else {
                        int c = this.p.c() + this.p.b();
                        int a2 = this.p.a() + this.p.d();
                        i6 = View.MeasureSpec.makeMeasureSpec(size - c, mode);
                        i7 = View.MeasureSpec.makeMeasureSpec(size2 - a2, mode2);
                    }
                    pzVar = szVar.f566a;
                    if (pzVar == null) {
                        i15 = i3;
                        i9 = paddingRight;
                        i11 = i4;
                        z3 = false;
                        i13 = paddingLeft;
                        i14 = i26;
                        i10 = d;
                        i12 = i22;
                        i8 = size3;
                        arrayList = arrayList3;
                    } else {
                        i8 = size3;
                        arrayList = arrayList3;
                        i9 = paddingRight;
                        i10 = d;
                        i11 = i4;
                        i12 = i22;
                        i13 = paddingLeft;
                        i14 = i26;
                        i15 = i3;
                        z3 = false;
                    }
                    measureChildWithMargins(view, i6, i5, i7, 0);
                    int max = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) szVar).leftMargin + ((ViewGroup.MarginLayoutParams) szVar).rightMargin);
                    int max2 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) szVar).topMargin + ((ViewGroup.MarginLayoutParams) szVar).bottomMargin);
                    i22 = max;
                    i24 = View.combineMeasuredStates(i14, view.getMeasuredState());
                    i23 = max2;
                }
                i5 = 0;
                if (z5) {
                }
                i6 = i;
                i7 = i2;
                pzVar = szVar.f566a;
                if (pzVar == null) {
                }
                measureChildWithMargins(view, i6, i5, i7, 0);
                int max3 = Math.max(i12, view.getMeasuredWidth() + i20 + ((ViewGroup.MarginLayoutParams) szVar).leftMargin + ((ViewGroup.MarginLayoutParams) szVar).rightMargin);
                int max22 = Math.max(i11, view.getMeasuredHeight() + i21 + ((ViewGroup.MarginLayoutParams) szVar).topMargin + ((ViewGroup.MarginLayoutParams) szVar).bottomMargin);
                i22 = max3;
                i24 = View.combineMeasuredStates(i14, view.getMeasuredState());
                i23 = max22;
            }
            i25 = i15 + 1;
            paddingLeft = i13;
            paddingRight = i9;
            d = i10;
            size3 = i8;
            arrayList3 = arrayList;
        }
        int i29 = i24;
        setMeasuredDimension(View.resolveSizeAndState(i22, i, (-16777216) & i29), View.resolveSizeAndState(i23, i2, i29 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                sz szVar = (sz) childAt.getLayoutParams();
                if (szVar.a(0)) {
                    pz pzVar = szVar.f566a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        pz pzVar;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                sz szVar = (sz) childAt.getLayoutParams();
                if (szVar.a(0) && (pzVar = szVar.f566a) != null) {
                    z2 |= pzVar.j(view);
                }
            }
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        c(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        e(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof uz)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        uz uzVar = (uz) parcelable;
        super.onRestoreInstanceState(uzVar.c);
        SparseArray sparseArray = uzVar.e;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            pz pzVar = o(childAt).f566a;
            if (id != -1 && pzVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                pzVar.n(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable o;
        uz uzVar = new uz(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            pz pzVar = ((sz) childAt.getLayoutParams()).f566a;
            if (id != -1 && pzVar != null && (o = pzVar.o(childAt)) != null) {
                sparseArray.append(id, o);
            }
        }
        uzVar.e = sparseArray;
        return uzVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        return f(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        b(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        boolean r;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.l == null) {
            z2 = t(motionEvent, 1);
        } else {
            z2 = false;
        }
        pz pzVar = ((sz) this.l.getLayoutParams()).f566a;
        if (pzVar != null) {
            r = pzVar.r(this, this.l, motionEvent);
            motionEvent2 = null;
            if (this.l != null) {
                r |= super.onTouchEvent(motionEvent);
            } else if (z2) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return r;
        }
        r = false;
        motionEvent2 = null;
        if (this.l != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        v(false);
        return r;
    }

    public final boolean p(View view, int i, int i2) {
        r81 r81Var = z;
        Rect g = g();
        l(view, g);
        try {
            return g.contains(i, i2);
        } finally {
            g.setEmpty();
            r81Var.b(g);
        }
    }

    public final void q(int i) {
        int i2;
        Rect rect;
        int i3;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        boolean z4;
        int width;
        int i4;
        int i5;
        int i6;
        int height;
        int i7;
        int i8;
        int i9;
        int i10;
        sz szVar;
        ArrayList arrayList2;
        int i11;
        Rect rect2;
        int i12;
        View view;
        r81 r81Var;
        sz szVar2;
        int i13;
        boolean z5;
        pz pzVar;
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        ArrayList arrayList3 = this.c;
        int size = arrayList3.size();
        Rect g = g();
        Rect g2 = g();
        Rect g3 = g();
        int i14 = 0;
        while (true) {
            r81 r81Var2 = z;
            if (i14 >= size) {
                Rect rect3 = g3;
                g.setEmpty();
                r81Var2.b(g);
                g2.setEmpty();
                r81Var2.b(g2);
                rect3.setEmpty();
                r81Var2.b(rect3);
                return;
            }
            View view2 = (View) arrayList3.get(i14);
            sz szVar3 = (sz) view2.getLayoutParams();
            if (i != 0 || view2.getVisibility() != 8) {
                int i15 = 0;
                while (i15 < i14) {
                    if (szVar3.l == ((View) arrayList3.get(i15))) {
                        sz szVar4 = (sz) view2.getLayoutParams();
                        if (szVar4.k != null) {
                            Rect g4 = g();
                            Rect g5 = g();
                            arrayList2 = arrayList3;
                            Rect g6 = g();
                            i10 = i15;
                            l(szVar4.k, g4);
                            j(view2, g5, false);
                            int measuredWidth = view2.getMeasuredWidth();
                            i11 = size;
                            int measuredHeight = view2.getMeasuredHeight();
                            i12 = i14;
                            szVar = szVar3;
                            view = view2;
                            rect2 = g3;
                            r81Var = r81Var2;
                            m(d, g4, g6, szVar4, measuredWidth, measuredHeight);
                            if (g6.left == g5.left && g6.top == g5.top) {
                                szVar2 = szVar4;
                                i13 = measuredWidth;
                                z5 = false;
                            } else {
                                szVar2 = szVar4;
                                i13 = measuredWidth;
                                z5 = true;
                            }
                            h(szVar2, g6, i13, measuredHeight);
                            int i16 = g6.left - g5.left;
                            int i17 = g6.top - g5.top;
                            if (i16 != 0) {
                                WeakHashMap weakHashMap2 = qt1.f501a;
                                view.offsetLeftAndRight(i16);
                            }
                            if (i17 != 0) {
                                WeakHashMap weakHashMap3 = qt1.f501a;
                                view.offsetTopAndBottom(i17);
                            }
                            if (z5 && (pzVar = szVar2.f566a) != null) {
                                pzVar.d(this, view, szVar2.k);
                            }
                            g4.setEmpty();
                            r81Var.b(g4);
                            g5.setEmpty();
                            r81Var.b(g5);
                            g6.setEmpty();
                            r81Var.b(g6);
                            i15 = i10 + 1;
                            r81Var2 = r81Var;
                            view2 = view;
                            arrayList3 = arrayList2;
                            size = i11;
                            i14 = i12;
                            szVar3 = szVar;
                            g3 = rect2;
                        }
                    }
                    i10 = i15;
                    szVar = szVar3;
                    arrayList2 = arrayList3;
                    i11 = size;
                    rect2 = g3;
                    i12 = i14;
                    view = view2;
                    r81Var = r81Var2;
                    i15 = i10 + 1;
                    r81Var2 = r81Var;
                    view2 = view;
                    arrayList3 = arrayList2;
                    size = i11;
                    i14 = i12;
                    szVar3 = szVar;
                    g3 = rect2;
                }
                sz szVar5 = szVar3;
                ArrayList arrayList4 = arrayList3;
                int i18 = size;
                Rect rect4 = g3;
                i2 = i14;
                View view3 = view2;
                q81 q81Var = r81Var2;
                j(view3, g2, true);
                if (szVar5.g != 0 && !g2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(szVar5.g, d);
                    int i19 = absoluteGravity & 112;
                    if (i19 == 48) {
                        g.top = Math.max(g.top, g2.bottom);
                    } else if (i19 == 80) {
                        g.bottom = Math.max(g.bottom, getHeight() - g2.top);
                    }
                    int i20 = absoluteGravity & 7;
                    if (i20 == 3) {
                        g.left = Math.max(g.left, g2.right);
                    } else if (i20 == 5) {
                        g.right = Math.max(g.right, getWidth() - g2.left);
                    }
                }
                if (szVar5.h != 0 && view3.getVisibility() == 0) {
                    WeakHashMap weakHashMap4 = qt1.f501a;
                    if (bt1.c(view3) && view3.getWidth() > 0 && view3.getHeight() > 0) {
                        sz szVar6 = (sz) view3.getLayoutParams();
                        pz pzVar2 = szVar6.f566a;
                        Rect g7 = g();
                        Rect g8 = g();
                        g8.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                        if (pzVar2 == null || !pzVar2.a(view3, g7)) {
                            g7.set(g8);
                        } else if (!g8.contains(g7)) {
                            throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + g7.toShortString() + " | Bounds:" + g8.toShortString());
                        }
                        g8.setEmpty();
                        q81Var.b(g8);
                        if (g7.isEmpty()) {
                            g7.setEmpty();
                            q81Var.b(g7);
                        } else {
                            int absoluteGravity2 = Gravity.getAbsoluteGravity(szVar6.h, d);
                            if ((absoluteGravity2 & 48) != 48 || (i8 = (g7.top - ((ViewGroup.MarginLayoutParams) szVar6).topMargin) - szVar6.j) >= (i9 = g.top)) {
                                z3 = false;
                            } else {
                                x(view3, i9 - i8);
                                z3 = true;
                            }
                            if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - g7.bottom) - ((ViewGroup.MarginLayoutParams) szVar6).bottomMargin) + szVar6.j) < (i7 = g.bottom)) {
                                x(view3, height - i7);
                            } else if (!z3) {
                                x(view3, 0);
                            }
                            if ((absoluteGravity2 & 3) != 3 || (i5 = (g7.left - ((ViewGroup.MarginLayoutParams) szVar6).leftMargin) - szVar6.i) >= (i6 = g.left)) {
                                z4 = false;
                            } else {
                                w(view3, i6 - i5);
                                z4 = true;
                            }
                            if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - g7.right) - ((ViewGroup.MarginLayoutParams) szVar6).rightMargin) + szVar6.i) < (i4 = g.right)) {
                                w(view3, width - i4);
                            } else if (!z4) {
                                w(view3, 0);
                            }
                            g7.setEmpty();
                            q81Var.b(g7);
                        }
                    }
                }
                if (i != 2) {
                    rect = rect4;
                    rect.set(((sz) view3.getLayoutParams()).q);
                    if (rect.equals(g2)) {
                        arrayList = arrayList4;
                        i3 = i18;
                    } else {
                        ((sz) view3.getLayoutParams()).q.set(g2);
                    }
                } else {
                    rect = rect4;
                }
                int i21 = i2 + 1;
                i3 = i18;
                while (true) {
                    arrayList = arrayList4;
                    if (i21 >= i3) {
                        break;
                    }
                    View view4 = (View) arrayList.get(i21);
                    sz szVar7 = (sz) view4.getLayoutParams();
                    pz pzVar3 = szVar7.f566a;
                    if (pzVar3 != null && pzVar3.b(view4, view3)) {
                        if (i == 0 && szVar7.p) {
                            szVar7.p = false;
                        } else {
                            if (i != 2) {
                                z2 = pzVar3.d(this, view4, view3);
                            } else {
                                pzVar3.e(this, view3);
                                z2 = true;
                            }
                            if (i == 1) {
                                szVar7.p = z2;
                            }
                        }
                    }
                    i21++;
                    arrayList4 = arrayList;
                }
            } else {
                arrayList = arrayList3;
                i3 = size;
                rect = g3;
                i2 = i14;
            }
            i14 = i2 + 1;
            g3 = rect;
            size = i3;
            arrayList3 = arrayList;
        }
    }

    public final void r(View view, int i) {
        Rect g;
        Rect g2;
        sz szVar = (sz) view.getLayoutParams();
        View view2 = szVar.k;
        if (view2 == null && szVar.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        r81 r81Var = z;
        if (view2 != null) {
            g = g();
            g2 = g();
            try {
                l(view2, g);
                sz szVar2 = (sz) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                m(i, g, g2, szVar2, measuredWidth, measuredHeight);
                h(szVar2, g2, measuredWidth, measuredHeight);
                view.layout(g2.left, g2.top, g2.right, g2.bottom);
                return;
            } finally {
                g.setEmpty();
                r81Var.b(g);
                g2.setEmpty();
                r81Var.b(g2);
            }
        }
        int i2 = szVar.e;
        if (i2 < 0) {
            sz szVar3 = (sz) view.getLayoutParams();
            g = g();
            g.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) szVar3).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) szVar3).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) szVar3).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) szVar3).bottomMargin);
            if (this.p != null) {
                WeakHashMap weakHashMap = qt1.f501a;
                if (ys1.b(this) && !ys1.b(view)) {
                    g.left = this.p.b() + g.left;
                    g.top = this.p.d() + g.top;
                    g.right -= this.p.c();
                    g.bottom -= this.p.a();
                }
            }
            g2 = g();
            int i3 = szVar3.c;
            if ((i3 & 7) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & 112) == 0) {
                i3 |= 48;
            }
            rt0.b(i3, view.getMeasuredWidth(), view.getMeasuredHeight(), g, g2, i);
            view.layout(g2.left, g2.top, g2.right, g2.bottom);
            return;
        }
        sz szVar4 = (sz) view.getLayoutParams();
        int i4 = szVar4.c;
        if (i4 == 0) {
            i4 = 8388661;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i4, i);
        int i5 = absoluteGravity & 7;
        int i6 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i == 1) {
            i2 = width - i2;
        }
        int n = n(i2) - measuredWidth2;
        if (i5 == 1) {
            n += measuredWidth2 / 2;
        } else if (i5 == 5) {
            n += measuredWidth2;
        }
        int i7 = i6 != 16 ? i6 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) szVar4).leftMargin, Math.min(n, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) szVar4).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) szVar4).topMargin, Math.min(i7, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) szVar4).bottomMargin));
        view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        pz pzVar = ((sz) view.getLayoutParams()).f566a;
        if (pzVar == null || !pzVar.m(this, view, rect, z2)) {
            return super.requestChildRectangleOnScreen(view, rect, z2);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (!z2 || this.i) {
            return;
        }
        v(false);
        this.i = true;
    }

    public final void s(View view, int i, int i2, int i3) {
        measureChildWithMargins(view, i, i2, i3, 0);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.s = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable mutate = drawable != null ? drawable.mutate() : null;
            this.r = mutate;
            if (mutate != null) {
                if (mutate.isStateful()) {
                    this.r.setState(getDrawableState());
                }
                Drawable drawable3 = this.r;
                WeakHashMap weakHashMap = qt1.f501a;
                jb0.b(drawable3, zs1.d(this));
                this.r.setVisible(getVisibility() == 0, false);
                this.r.setCallback(this);
            }
            WeakHashMap weakHashMap2 = qt1.f501a;
            ys1.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(int i) {
        Drawable drawable;
        if (i != 0) {
            Context context = getContext();
            Object obj = gz.f201a;
            drawable = ez.b(context, i);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z2 = i == 0;
        Drawable drawable = this.r;
        if (drawable == null || drawable.isVisible() == z2) {
            return;
        }
        this.r.setVisible(z2, false);
    }

    public final boolean t(MotionEvent motionEvent, int i) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.e;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i2 = childCount - 1; i2 >= 0; i2--) {
            arrayList.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i2) : i2));
        }
        vz vzVar = y;
        if (vzVar != null) {
            Collections.sort(arrayList, vzVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z3 = false;
        boolean z4 = false;
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) arrayList.get(i3);
            sz szVar = (sz) view.getLayoutParams();
            pz pzVar = szVar.f566a;
            if (!(z3 || z4) || actionMasked == 0) {
                if (!z3 && pzVar != null) {
                    if (i == 0) {
                        z3 = pzVar.g(this, view, motionEvent);
                    } else if (i == 1) {
                        z3 = pzVar.r(this, view, motionEvent);
                    }
                    if (z3) {
                        this.l = view;
                    }
                }
                if (szVar.f566a == null) {
                    szVar.m = false;
                }
                boolean z5 = szVar.m;
                if (z5) {
                    z2 = true;
                } else {
                    szVar.m = z5;
                    z2 = z5;
                }
                z4 = z2 && !z5;
                if (z2 && !z4) {
                    break;
                }
            } else if (pzVar != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    pzVar.g(this, view, motionEvent2);
                } else if (i == 1) {
                    pzVar.r(this, view, motionEvent2);
                }
            }
        }
        arrayList.clear();
        return z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0106, code lost:
    
        if ((android.view.Gravity.getAbsoluteGravity(r6.h, r10) & r11) == r11) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        hm1 hm1Var = this.d;
        int i = ((sk1) hm1Var.f).e;
        for (int i2 = 0; i2 < i; i2++) {
            ArrayList arrayList2 = (ArrayList) ((sk1) hm1Var.f).j(i2);
            if (arrayList2 != null) {
                arrayList2.clear();
                ((q81) hm1Var.c).b(arrayList2);
            }
        }
        ((sk1) hm1Var.f).clear();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            sz o = o(childAt);
            int i4 = o.f;
            if (i4 == -1) {
                o.l = null;
                o.k = null;
            } else {
                View view = o.k;
                if (view != null && view.getId() == i4) {
                    View view2 = o.k;
                    for (ViewParent parent = view2.getParent(); parent != this; parent = parent.getParent()) {
                        if (parent == null || parent == childAt) {
                            o.l = null;
                            o.k = null;
                        } else {
                            if (parent instanceof View) {
                                view2 = parent;
                            }
                        }
                    }
                    o.l = view2;
                }
                View findViewById = findViewById(i4);
                o.k = findViewById;
                if (findViewById == null) {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i4) + " to anchor view " + childAt);
                    }
                    o.l = null;
                    o.k = null;
                } else if (findViewById != this) {
                    for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                        if (parent2 != childAt) {
                            if (parent2 instanceof View) {
                                findViewById = parent2;
                            }
                        } else {
                            if (!isInEditMode()) {
                                throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                            }
                            o.l = null;
                            o.k = null;
                        }
                    }
                    o.l = findViewById;
                } else {
                    if (!isInEditMode()) {
                        throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                    }
                    o.l = null;
                    o.k = null;
                }
            }
            if (!((sk1) hm1Var.f).containsKey(childAt)) {
                ((sk1) hm1Var.f).put(childAt, null);
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                if (i5 != i3) {
                    View childAt2 = getChildAt(i5);
                    if (childAt2 != o.l) {
                        WeakHashMap weakHashMap = qt1.f501a;
                        int d = zs1.d(this);
                        int absoluteGravity = Gravity.getAbsoluteGravity(((sz) childAt2.getLayoutParams()).g, d);
                        if (absoluteGravity != 0) {
                        }
                        pz pzVar = o.f566a;
                        if (pzVar == null) {
                            continue;
                        } else if (!pzVar.b(childAt, childAt2)) {
                            continue;
                        }
                    }
                    if (!((sk1) hm1Var.f).containsKey(childAt2) && !((sk1) hm1Var.f).containsKey(childAt2)) {
                        ((sk1) hm1Var.f).put(childAt2, null);
                    }
                    if (!((sk1) hm1Var.f).containsKey(childAt2) || !((sk1) hm1Var.f).containsKey(childAt)) {
                        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
                    }
                    ArrayList arrayList3 = (ArrayList) ((sk1) hm1Var.f).getOrDefault(childAt2, null);
                    if (arrayList3 == null) {
                        arrayList3 = (ArrayList) ((q81) hm1Var.c).a();
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        ((sk1) hm1Var.f).put(childAt2, arrayList3);
                    }
                    arrayList3.add(childAt);
                }
            }
        }
        ((ArrayList) hm1Var.e).clear();
        ((HashSet) hm1Var.d).clear();
        int i6 = ((sk1) hm1Var.f).e;
        for (int i7 = 0; i7 < i6; i7++) {
            hm1Var.k(((sk1) hm1Var.f).h(i7), (ArrayList) hm1Var.e, (HashSet) hm1Var.d);
        }
        arrayList.addAll((ArrayList) hm1Var.e);
        Collections.reverse(arrayList);
    }

    public final void v(boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            pz pzVar = ((sz) childAt.getLayoutParams()).f566a;
            if (pzVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    pzVar.g(this, childAt, obtain);
                } else {
                    pzVar.r(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((sz) getChildAt(i2).getLayoutParams()).m = false;
        }
        this.l = null;
        this.i = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.r;
    }

    public final void y() {
        WeakHashMap weakHashMap = qt1.f501a;
        if (!ys1.b(this)) {
            et1.u(this, null);
            return;
        }
        if (this.t == null) {
            this.t = new ux0(8, this);
        }
        et1.u(this, this.t);
        setSystemUiVisibility(1280);
    }
}
