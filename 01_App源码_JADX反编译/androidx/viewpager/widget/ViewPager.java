package androidx.viewpager.widget;

import a.dn1;
import a.et1;
import a.ez;
import a.gz;
import a.nx;
import a.qt1;
import a.qu1;
import a.ru1;
import a.rz0;
import a.sn;
import a.su1;
import a.t61;
import a.tu1;
import a.ut1;
import a.uu1;
import a.vu1;
import a.vz;
import a.ys1;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] W = {R.attr.layout_gravity};
    public static final vz a0 = new vz(3);
    public static final ut1 b0 = new ut1(4);
    public int A;
    public final int B;
    public float C;
    public float D;
    public float E;
    public float F;
    public int G;
    public VelocityTracker H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final EdgeEffect M;
    public final EdgeEffect N;
    public boolean O;
    public boolean P;
    public int Q;
    public ArrayList R;
    public uu1 S;
    public ArrayList T;
    public final nx U;
    public int V;
    public int c;
    public final ArrayList d;
    public final ru1 e;
    public final Rect f;
    public t61 g;
    public int h;
    public int i;
    public final Scroller j;
    public boolean k;
    public rz0 l;
    public int m;
    public Drawable n;
    public int o;
    public int p;
    public float q;
    public float r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public int w;
    public boolean x;
    public boolean y;
    public final int z;

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new ArrayList();
        this.e = new ru1();
        this.f = new Rect();
        this.i = -1;
        this.q = -3.4028235E38f;
        this.r = Float.MAX_VALUE;
        this.w = 1;
        this.G = -1;
        this.O = true;
        this.U = new nx(9, this);
        this.V = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.j = new Scroller(context2, b0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f = context2.getResources().getDisplayMetrics().density;
        this.B = viewConfiguration.getScaledPagingTouchSlop();
        this.I = (int) (400.0f * f);
        this.J = viewConfiguration.getScaledMaximumFlingVelocity();
        this.M = new EdgeEffect(context2);
        this.N = new EdgeEffect(context2);
        this.K = (int) (25.0f * f);
        this.L = (int) (2.0f * f);
        this.z = (int) (f * 16.0f);
        qt1.o(this, new tu1(0, this));
        if (ys1.c(this) == 0) {
            ys1.s(this, 1);
        }
        et1.u(this, new sn(this));
    }

    public static boolean c(int i, int i2, int i3, View view, boolean z) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && c(i, i5 - childAt.getLeft(), i4 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
    }

    public final ru1 a(int i, int i2) {
        ru1 ru1Var = new ru1();
        ru1Var.b = i;
        ru1Var.f523a = this.g.e(this, i);
        this.g.getClass();
        ru1Var.d = 1.0f;
        ArrayList arrayList = this.d;
        if (i2 < 0 || i2 >= arrayList.size()) {
            arrayList.add(ru1Var);
        } else {
            arrayList.add(i2, ru1Var);
        }
        return ru1Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ru1 h;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (h = h(childAt)) != null && h.b == this.h) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        ru1 h;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (h = h(childAt)) != null && h.b == this.h) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        su1 su1Var = (su1) layoutParams;
        boolean z = su1Var.f560a | (view.getClass().getAnnotation(qu1.class) != null);
        su1Var.f560a = z;
        if (!this.t) {
            super.addView(view, i, layoutParams);
        } else {
            if (z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            su1Var.d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int i) {
        View findNextFocus;
        boolean z;
        int i2;
        boolean requestFocus;
        View findFocus = findFocus();
        if (findFocus != this) {
            if (findFocus != null) {
                for (ViewParent parent = findFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                    if (parent == this) {
                        break;
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(findFocus.getClass().getSimpleName());
                for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    sb.append(" => ");
                    sb.append(parent2.getClass().getSimpleName());
                }
                Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
            boolean z2 = true;
            z = false;
            if (findNextFocus == null && findNextFocus != findFocus) {
                Rect rect = this.f;
                if (i == 17) {
                    int i3 = g(findNextFocus, rect).left;
                    int i4 = g(findFocus, rect).left;
                    if (findFocus == null || i3 < i4) {
                        requestFocus = findNextFocus.requestFocus();
                    } else {
                        int i5 = this.h;
                        if (i5 > 0) {
                            this.v = false;
                            u(i5 - 1, 0, true, false);
                            z = z2;
                        }
                        z2 = false;
                        z = z2;
                    }
                } else if (i == 66) {
                    requestFocus = (findFocus == null || g(findNextFocus, rect).left > g(findFocus, rect).left) ? findNextFocus.requestFocus() : m();
                }
                z = requestFocus;
            } else if (i != 17 || i == 1) {
                i2 = this.h;
                if (i2 > 0) {
                    this.v = false;
                    u(i2 - 1, 0, true, false);
                    z = z2;
                }
                z2 = false;
                z = z2;
            } else if (i == 66 || i == 2) {
                z = m();
            }
            if (z) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
            }
            return z;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i);
        boolean z22 = true;
        z = false;
        if (findNextFocus == null) {
        }
        if (i != 17) {
        }
        i2 = this.h;
        if (i2 > 0) {
        }
        z22 = false;
        z = z22;
        if (z) {
        }
        return z;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.g == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) clientWidth) * this.q)) : i > 0 && scrollX < ((int) (((float) clientWidth) * this.r));
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof su1) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.k = true;
        if (this.j.isFinished() || !this.j.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.j.getCurrX();
        int currY = this.j.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!n(currX)) {
                this.j.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.k(this);
    }

    public final void d(boolean z) {
        boolean z2 = this.V == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.j.isFinished()) {
                this.j.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.j.getCurrX();
                int currY = this.j.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        n(currX);
                    }
                }
            }
        }
        this.v = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            ru1 ru1Var = (ru1) arrayList.get(i);
            if (ru1Var.c) {
                ru1Var.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            nx nxVar = this.U;
            if (!z) {
                nxVar.run();
            } else {
                WeakHashMap weakHashMap = qt1.f501a;
                ys1.m(this, nxVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean b;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode == 22) {
                    b = keyEvent.hasModifiers(2) ? m() : b(66);
                } else if (keyCode == 61) {
                    if (keyEvent.hasNoModifiers()) {
                        b = b(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        b = b(1);
                    }
                }
                if (b) {
                    return true;
                }
            } else if (keyEvent.hasModifiers(2)) {
                int i = this.h;
                if (i > 0) {
                    this.v = false;
                    u(i - 1, 0, true, false);
                    return true;
                }
            } else {
                b = b(17);
                if (b) {
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ru1 h;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (h = h(childAt)) != null && h.b == this.h && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z;
        t61 t61Var;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0 && (overScrollMode != 1 || (t61Var = this.g) == null || t61Var.c() <= 1)) {
            this.M.finish();
            this.N.finish();
            return;
        }
        if (this.M.isFinished()) {
            z = false;
        } else {
            int save = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate(getPaddingTop() + (-height), this.q * width);
            this.M.setSize(height, width);
            z = this.M.draw(canvas);
            canvas.restoreToCount(save);
        }
        if (!this.N.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.r + 1.0f)) * width2);
            this.N.setSize(height2, width2);
            z |= this.N.draw(canvas);
            canvas.restoreToCount(save2);
        }
        if (z) {
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public final void e() {
        int c = this.g.c();
        this.c = c;
        ArrayList arrayList = this.d;
        boolean z = arrayList.size() < (this.w * 2) + 1 && arrayList.size() < c;
        int i = this.h;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ru1 ru1Var = (ru1) arrayList.get(i2);
            t61 t61Var = this.g;
            Object obj = ru1Var.f523a;
            t61Var.getClass();
        }
        Collections.sort(arrayList, a0);
        if (z) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                su1 su1Var = (su1) getChildAt(i3).getLayoutParams();
                if (!su1Var.f560a) {
                    su1Var.c = 0.0f;
                }
            }
            u(i, 0, false, true);
            requestLayout();
        }
    }

    public final void f(int i) {
        uu1 uu1Var = this.S;
        if (uu1Var != null) {
            uu1Var.b(i);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                uu1 uu1Var2 = (uu1) this.R.get(i2);
                if (uu1Var2 != null) {
                    uu1Var2.b(i);
                }
            }
        }
    }

    public final Rect g(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        su1 su1Var = new su1(-1, -1);
        su1Var.c = 0.0f;
        return su1Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        su1 su1Var = new su1(context, attributeSet);
        su1Var.c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W);
        su1Var.b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return su1Var;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public t61 getAdapter() {
        return this.g;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        throw null;
    }

    public int getCurrentItem() {
        return this.h;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.m;
    }

    public final ru1 h(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return null;
            }
            ru1 ru1Var = (ru1) arrayList.get(i);
            if (this.g.f(view, ru1Var.f523a)) {
                return ru1Var;
            }
            i++;
        }
    }

    public final ru1 i() {
        ru1 ru1Var;
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.m / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        ru1 ru1Var2 = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (true) {
            ArrayList arrayList = this.d;
            if (i2 >= arrayList.size()) {
                return ru1Var2;
            }
            ru1 ru1Var3 = (ru1) arrayList.get(i2);
            if (z || ru1Var3.b == (i = i3 + 1)) {
                ru1Var = ru1Var3;
            } else {
                float f4 = f + f3 + f2;
                ru1 ru1Var4 = this.e;
                ru1Var4.e = f4;
                ru1Var4.b = i;
                this.g.getClass();
                ru1Var4.d = 1.0f;
                i2--;
                ru1Var = ru1Var4;
            }
            f = ru1Var.e;
            float f5 = ru1Var.d + f + f2;
            if (!z && scrollX < f) {
                return ru1Var2;
            }
            if (scrollX < f5 || i2 == arrayList.size() - 1) {
                break;
            }
            int i4 = ru1Var.b;
            float f6 = ru1Var.d;
            i2++;
            z = false;
            ru1 ru1Var5 = ru1Var;
            i3 = i4;
            f3 = f6;
            ru1Var2 = ru1Var5;
        }
        return ru1Var;
    }

    public final ru1 j(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i2 >= arrayList.size()) {
                return null;
            }
            ru1 ru1Var = (ru1) arrayList.get(i2);
            if (ru1Var.b == i) {
                return ru1Var;
            }
            i2++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(float f, int i, int i2) {
        int max;
        int i3;
        int left;
        if (this.Q > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                su1 su1Var = (su1) childAt.getLayoutParams();
                if (su1Var.f560a) {
                    int i5 = su1Var.b & 7;
                    if (i5 != 1) {
                        if (i5 == 3) {
                            i3 = childAt.getWidth() + paddingLeft;
                        } else if (i5 != 5) {
                            i3 = paddingLeft;
                        } else {
                            max = (width - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i3;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i6 = max;
                    i3 = paddingLeft;
                    paddingLeft = i6;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i3;
                }
            }
        }
        uu1 uu1Var = this.S;
        if (uu1Var != null) {
            uu1Var.c(f, i);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                uu1 uu1Var2 = (uu1) this.R.get(i7);
                if (uu1Var2 != null) {
                    uu1Var2.c(f, i);
                }
            }
        }
        this.P = true;
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.G) {
            int i = actionIndex == 0 ? 1 : 0;
            this.C = motionEvent.getX(i);
            this.G = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.H;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean m() {
        t61 t61Var = this.g;
        if (t61Var == null || this.h >= t61Var.c() - 1) {
            return false;
        }
        int i = this.h + 1;
        this.v = false;
        u(i, 0, true, false);
        return true;
    }

    public final boolean n(int i) {
        if (this.d.size() == 0) {
            if (this.O) {
                return false;
            }
            this.P = false;
            k(0.0f, 0, 0);
            if (this.P) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ru1 i2 = i();
        int clientWidth = getClientWidth();
        int i3 = this.m;
        int i4 = clientWidth + i3;
        float f = clientWidth;
        int i5 = i2.b;
        float f2 = ((i / f) - i2.e) / (i2.d + (i3 / f));
        this.P = false;
        k(f2, i5, (int) (i4 * f2));
        if (this.P) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    public final boolean o(float f) {
        boolean z;
        boolean z2;
        float f2 = this.C - f;
        this.C = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.q * clientWidth;
        float f4 = this.r * clientWidth;
        ArrayList arrayList = this.d;
        boolean z3 = false;
        ru1 ru1Var = (ru1) arrayList.get(0);
        ru1 ru1Var2 = (ru1) arrayList.get(arrayList.size() - 1);
        if (ru1Var.b != 0) {
            f3 = ru1Var.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (ru1Var2.b != this.g.c() - 1) {
            f4 = ru1Var2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.M.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.N.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.C = (scrollX - i) + this.C;
        scrollTo(i, getScrollY());
        n(i);
        return z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.U);
        Scroller scroller = this.j;
        if (scroller != null && !scroller.isFinished()) {
            this.j.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ArrayList arrayList;
        float f2;
        super.onDraw(canvas);
        if (this.m <= 0 || this.n == null) {
            return;
        }
        ArrayList arrayList2 = this.d;
        if (arrayList2.size() <= 0 || this.g == null) {
            return;
        }
        int scrollX = getScrollX();
        float width = getWidth();
        float f3 = this.m / width;
        int i2 = 0;
        ru1 ru1Var = (ru1) arrayList2.get(0);
        float f4 = ru1Var.e;
        int size = arrayList2.size();
        int i3 = ru1Var.b;
        int i4 = ((ru1) arrayList2.get(size - 1)).b;
        while (i3 < i4) {
            while (true) {
                i = ru1Var.b;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                ru1Var = (ru1) arrayList2.get(i2);
            }
            if (i3 == i) {
                float f5 = ru1Var.e;
                float f6 = ru1Var.d;
                f = (f5 + f6) * width;
                f4 = f5 + f6 + f3;
            } else {
                this.g.getClass();
                f = (f4 + 1.0f) * width;
                f4 = 1.0f + f3 + f4;
            }
            if (this.m + f > scrollX) {
                arrayList = arrayList2;
                f2 = f3;
                this.n.setBounds(Math.round(f), this.o, Math.round(this.m + f), this.p);
                this.n.draw(canvas);
            } else {
                arrayList = arrayList2;
                f2 = f3;
            }
            if (f > scrollX + r3) {
                return;
            }
            i3++;
            arrayList2 = arrayList;
            f3 = f2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            s();
            return false;
        }
        if (action != 0) {
            if (this.x) {
                return true;
            }
            if (this.y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = motionEvent.getPointerId(0);
            this.y = false;
            this.k = true;
            this.j.computeScrollOffset();
            if (this.V != 2 || Math.abs(this.j.getFinalX() - this.j.getCurrX()) <= this.L) {
                d(false);
                this.x = false;
            } else {
                this.j.abortAnimation();
                this.v = false;
                p();
                this.x = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.G;
            if (i != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(findPointerIndex);
                float f = x2 - this.C;
                float abs = Math.abs(f);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.F);
                if (f != 0.0f) {
                    float f2 = this.C;
                    if ((f2 >= this.A || f <= 0.0f) && ((f2 <= getWidth() - this.A || f >= 0.0f) && c((int) f, (int) x2, (int) y2, this, false))) {
                        this.C = x2;
                        this.D = y2;
                        this.y = true;
                        return false;
                    }
                }
                float f3 = this.B;
                if (abs > f3 && abs * 0.5f > abs2) {
                    this.x = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f4 = this.E;
                    float f5 = this.B;
                    this.C = f > 0.0f ? f4 + f5 : f4 - f5;
                    this.D = y2;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > f3) {
                    this.y = true;
                }
                if (this.x && o(x2)) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.k(this);
                }
            }
        } else if (action == 6) {
            l(motionEvent);
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        return this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ru1 h;
        int max;
        int i5;
        int max2;
        int i6;
        int childCount = getChildCount();
        int i7 = i3 - i;
        int i8 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                su1 su1Var = (su1) childAt.getLayoutParams();
                if (su1Var.f560a) {
                    int i11 = su1Var.b;
                    int i12 = i11 & 7;
                    int i13 = i11 & 112;
                    if (i12 != 1) {
                        if (i12 == 3) {
                            i5 = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i12 != 5) {
                            i5 = paddingLeft;
                        } else {
                            max = (i7 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i13 == 16) {
                            if (i13 == 48) {
                                i6 = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i13 != 80) {
                                i6 = paddingTop;
                            } else {
                                max2 = (i8 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i14 = paddingLeft + scrollX;
                            childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + paddingTop);
                            i9++;
                            paddingTop = i6;
                            paddingLeft = i5;
                        } else {
                            max2 = Math.max((i8 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i15 = max2;
                        i6 = paddingTop;
                        paddingTop = i15;
                        int i142 = paddingLeft + scrollX;
                        childAt.layout(i142, paddingTop, childAt.getMeasuredWidth() + i142, childAt.getMeasuredHeight() + paddingTop);
                        i9++;
                        paddingTop = i6;
                        paddingLeft = i5;
                    } else {
                        max = Math.max((i7 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i16 = max;
                    i5 = paddingLeft;
                    paddingLeft = i16;
                    if (i13 == 16) {
                    }
                    int i152 = max2;
                    i6 = paddingTop;
                    paddingTop = i152;
                    int i1422 = paddingLeft + scrollX;
                    childAt.layout(i1422, paddingTop, childAt.getMeasuredWidth() + i1422, childAt.getMeasuredHeight() + paddingTop);
                    i9++;
                    paddingTop = i6;
                    paddingLeft = i5;
                }
            }
        }
        int i17 = (i7 - paddingLeft) - paddingRight;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                su1 su1Var2 = (su1) childAt2.getLayoutParams();
                if (!su1Var2.f560a && (h = h(childAt2)) != null) {
                    float f = i17;
                    int i19 = ((int) (h.e * f)) + paddingLeft;
                    if (su1Var2.d) {
                        su1Var2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * su1Var2.c), 1073741824), View.MeasureSpec.makeMeasureSpec((i8 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i19, paddingTop, childAt2.getMeasuredWidth() + i19, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.o = paddingTop;
        this.p = i8 - paddingBottom;
        this.Q = i9;
        if (this.O) {
            z2 = false;
            t(this.h, 0, false, false);
        } else {
            z2 = false;
        }
        this.O = z2;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        su1 su1Var;
        su1 su1Var2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.A = Math.min(measuredWidth / 10, this.z);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (su1Var2 = (su1) childAt.getLayoutParams()) != null && su1Var2.f560a) {
                int i6 = su1Var2.b;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = Integer.MIN_VALUE;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) su1Var2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) su1Var2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.s = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.t = true;
        p();
        this.t = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((su1Var = (su1) childAt2.getLayoutParams()) == null || !su1Var.f560a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * su1Var.c), 1073741824), this.s);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ru1 h;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (h = h(childAt)) != null && h.b == this.h && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof vu1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        vu1 vu1Var = (vu1) parcelable;
        super.onRestoreInstanceState(vu1Var.c);
        t61 t61Var = this.g;
        ClassLoader classLoader = vu1Var.g;
        if (t61Var != null) {
            t61Var.g();
            u(vu1Var.e, 0, false, true);
        } else {
            this.i = vu1Var.e;
            Parcelable parcelable2 = vu1Var.f;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        vu1 vu1Var = new vu1(super.onSaveInstanceState());
        vu1Var.e = this.h;
        t61 t61Var = this.g;
        if (t61Var != null) {
            t61Var.h();
            vu1Var.f = null;
        }
        return vu1Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.m;
            r(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0180  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t61 t61Var;
        boolean s;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (t61Var = this.g) == null || t61Var.c() == 0) {
            return false;
        }
        if (this.H == null) {
            this.H = VelocityTracker.obtain();
        }
        this.H.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.j.abortAnimation();
            this.v = false;
            p();
            float x = motionEvent.getX();
            this.E = x;
            this.C = x;
            float y = motionEvent.getY();
            this.F = y;
            this.D = y;
            this.G = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.x) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.G);
                    if (findPointerIndex == -1) {
                        s = s();
                        if (s) {
                        }
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.C);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.D);
                        if (abs > this.B && abs > abs2) {
                            this.x = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            float f = this.E;
                            this.C = x2 - f > 0.0f ? f + this.B : f - this.B;
                            this.D = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent2 = getParent();
                            if (parent2 != null) {
                                parent2.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.x) {
                    s = o(motionEvent.getX(motionEvent.findPointerIndex(this.G)));
                    if (s) {
                    }
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.C = motionEvent.getX(actionIndex);
                    this.G = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    l(motionEvent);
                    this.C = motionEvent.getX(motionEvent.findPointerIndex(this.G));
                }
            } else if (this.x) {
                t(this.h, 0, true, false);
                s = s();
                if (s) {
                    WeakHashMap weakHashMap = qt1.f501a;
                    ys1.k(this);
                }
            }
        } else if (this.x) {
            VelocityTracker velocityTracker = this.H;
            velocityTracker.computeCurrentVelocity(1000, this.J);
            int xVelocity = (int) velocityTracker.getXVelocity(this.G);
            this.v = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ru1 i = i();
            float f2 = clientWidth;
            int i2 = i.b;
            float f3 = ((scrollX / f2) - i.e) / (i.d + (this.m / f2));
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.G)) - this.E)) <= this.K || Math.abs(xVelocity) <= this.I) {
                i2 += (int) (f3 + (i2 >= this.h ? 0.4f : 0.6f));
            } else if (xVelocity <= 0) {
                i2++;
            }
            ArrayList arrayList = this.d;
            if (arrayList.size() > 0) {
                i2 = Math.max(((ru1) arrayList.get(0)).b, Math.min(i2, ((ru1) arrayList.get(arrayList.size() - 1)).b));
            }
            u(i2, xVelocity, true, true);
            s = s();
            if (s) {
            }
        }
        return true;
    }

    public final void p() {
        q(this.h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        if (r10 == r11) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(int i) {
        ru1 ru1Var;
        String hexString;
        ArrayList arrayList;
        ru1 ru1Var2;
        ru1 ru1Var3;
        ru1 h;
        int i2;
        int i3;
        ru1 ru1Var4;
        ru1 ru1Var5;
        ru1 ru1Var6;
        int i4 = this.h;
        if (i4 != i) {
            ru1Var = j(i4);
            this.h = i;
        } else {
            ru1Var = null;
        }
        if (this.g == null || this.v || getWindowToken() == null) {
            return;
        }
        this.g.j(this);
        int i5 = this.w;
        int max = Math.max(0, this.h - i5);
        int c = this.g.c();
        int min = Math.min(c - 1, this.h + i5);
        if (c != this.c) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.c + ", found: " + c + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.g.getClass());
        }
        int i6 = 0;
        while (true) {
            arrayList = this.d;
            if (i6 >= arrayList.size()) {
                break;
            }
            ru1Var2 = (ru1) arrayList.get(i6);
            int i7 = ru1Var2.b;
            int i8 = this.h;
            if (i7 < i8) {
                i6++;
            }
        }
        ru1Var2 = null;
        if (ru1Var2 == null && c > 0) {
            ru1Var2 = a(this.h, i6);
        }
        if (ru1Var2 != null) {
            int i9 = i6 - 1;
            ru1 ru1Var7 = i9 >= 0 ? (ru1) arrayList.get(i9) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (getPaddingLeft() / clientWidth) + (2.0f - ru1Var2.d);
            float f = 0.0f;
            for (int i10 = this.h - 1; i10 >= 0; i10--) {
                if (f >= paddingLeft && i10 < max) {
                    if (ru1Var7 == null) {
                        break;
                    }
                    if (i10 == ru1Var7.b && !ru1Var7.c) {
                        arrayList.remove(i9);
                        this.g.a(this, ru1Var7.f523a);
                        i9--;
                        i6--;
                        if (i9 >= 0) {
                            ru1Var6 = (ru1) arrayList.get(i9);
                            ru1Var7 = ru1Var6;
                        }
                        ru1Var6 = null;
                        ru1Var7 = ru1Var6;
                    }
                } else if (ru1Var7 == null || i10 != ru1Var7.b) {
                    f += a(i10, i9 + 1).d;
                    i6++;
                    if (i9 >= 0) {
                        ru1Var6 = (ru1) arrayList.get(i9);
                        ru1Var7 = ru1Var6;
                    }
                    ru1Var6 = null;
                    ru1Var7 = ru1Var6;
                } else {
                    f += ru1Var7.d;
                    i9--;
                    if (i9 >= 0) {
                        ru1Var6 = (ru1) arrayList.get(i9);
                        ru1Var7 = ru1Var6;
                    }
                    ru1Var6 = null;
                    ru1Var7 = ru1Var6;
                }
            }
            float f2 = ru1Var2.d;
            int i11 = i6 + 1;
            if (f2 < 2.0f) {
                ru1 ru1Var8 = i11 < arrayList.size() ? (ru1) arrayList.get(i11) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i12 = i11;
                for (int i13 = this.h + 1; i13 < c; i13++) {
                    if (f2 >= paddingRight && i13 > min) {
                        if (ru1Var8 == null) {
                            break;
                        }
                        if (i13 == ru1Var8.b && !ru1Var8.c) {
                            arrayList.remove(i12);
                            this.g.a(this, ru1Var8.f523a);
                            if (i12 < arrayList.size()) {
                                ru1Var8 = (ru1) arrayList.get(i12);
                            }
                            ru1Var8 = null;
                        }
                    } else if (ru1Var8 == null || i13 != ru1Var8.b) {
                        ru1 a2 = a(i13, i12);
                        i12++;
                        f2 += a2.d;
                        if (i12 < arrayList.size()) {
                            ru1Var8 = (ru1) arrayList.get(i12);
                        }
                        ru1Var8 = null;
                    } else {
                        f2 += ru1Var8.d;
                        i12++;
                        if (i12 < arrayList.size()) {
                            ru1Var8 = (ru1) arrayList.get(i12);
                        }
                        ru1Var8 = null;
                    }
                }
            }
            int c2 = this.g.c();
            int clientWidth2 = getClientWidth();
            float f3 = clientWidth2 > 0 ? this.m / clientWidth2 : 0.0f;
            if (ru1Var != null) {
                int i14 = ru1Var.b;
                int i15 = ru1Var2.b;
                if (i14 < i15) {
                    float f4 = ru1Var.e + ru1Var.d + f3;
                    int i16 = i14 + 1;
                    int i17 = 0;
                    while (i16 <= ru1Var2.b && i17 < arrayList.size()) {
                        Object obj = arrayList.get(i17);
                        while (true) {
                            ru1Var5 = (ru1) obj;
                            if (i16 <= ru1Var5.b || i17 >= arrayList.size() - 1) {
                                break;
                            }
                            i17++;
                            obj = arrayList.get(i17);
                        }
                        while (i16 < ru1Var5.b) {
                            this.g.getClass();
                            f4 += 1.0f + f3;
                            i16++;
                        }
                        ru1Var5.e = f4;
                        f4 += ru1Var5.d + f3;
                        i16++;
                    }
                } else if (i14 > i15) {
                    int size = arrayList.size() - 1;
                    float f5 = ru1Var.e;
                    while (true) {
                        i14--;
                        if (i14 < ru1Var2.b || size < 0) {
                            break;
                        }
                        Object obj2 = arrayList.get(size);
                        while (true) {
                            ru1Var4 = (ru1) obj2;
                            if (i14 >= ru1Var4.b || size <= 0) {
                                break;
                            }
                            size--;
                            obj2 = arrayList.get(size);
                        }
                        while (i14 > ru1Var4.b) {
                            this.g.getClass();
                            f5 -= 1.0f + f3;
                            i14--;
                        }
                        f5 -= ru1Var4.d + f3;
                        ru1Var4.e = f5;
                    }
                }
            }
            int size2 = arrayList.size();
            float f6 = ru1Var2.e;
            int i18 = ru1Var2.b;
            int i19 = i18 - 1;
            this.q = i18 == 0 ? f6 : -3.4028235E38f;
            int i20 = c2 - 1;
            this.r = i18 == i20 ? (ru1Var2.d + f6) - 1.0f : Float.MAX_VALUE;
            int i21 = i6 - 1;
            while (i21 >= 0) {
                ru1 ru1Var9 = (ru1) arrayList.get(i21);
                while (true) {
                    i3 = ru1Var9.b;
                    if (i19 <= i3) {
                        break;
                    }
                    i19--;
                    this.g.getClass();
                    f6 -= 1.0f + f3;
                }
                f6 -= ru1Var9.d + f3;
                ru1Var9.e = f6;
                if (i3 == 0) {
                    this.q = f6;
                }
                i21--;
                i19--;
            }
            float f7 = ru1Var2.e + ru1Var2.d + f3;
            int i22 = ru1Var2.b;
            while (true) {
                i22++;
                if (i11 >= size2) {
                    break;
                }
                ru1 ru1Var10 = (ru1) arrayList.get(i11);
                while (true) {
                    i2 = ru1Var10.b;
                    if (i22 >= i2) {
                        break;
                    }
                    i22++;
                    this.g.getClass();
                    f7 += 1.0f + f3;
                }
                if (i2 == i20) {
                    this.r = (ru1Var10.d + f7) - 1.0f;
                }
                ru1Var10.e = f7;
                f7 += ru1Var10.d + f3;
                i11++;
            }
            this.g.i(ru1Var2.f523a);
        }
        this.g.b();
        int childCount = getChildCount();
        for (int i23 = 0; i23 < childCount; i23++) {
            View childAt = getChildAt(i23);
            su1 su1Var = (su1) childAt.getLayoutParams();
            su1Var.getClass();
            if (!su1Var.f560a && su1Var.c == 0.0f && (h = h(childAt)) != null) {
                su1Var.c = h.d;
                su1Var.e = h.b;
            }
        }
        if (hasFocus()) {
            View findFocus = findFocus();
            if (findFocus != null) {
                while (true) {
                    Object parent = findFocus.getParent();
                    if (parent == this) {
                        ru1Var3 = h(findFocus);
                        break;
                    } else if (parent == null || !(parent instanceof View)) {
                        break;
                    } else {
                        findFocus = (View) parent;
                    }
                }
            }
            ru1Var3 = null;
            if (ru1Var3 == null || ru1Var3.b != this.h) {
                for (int i24 = 0; i24 < getChildCount(); i24++) {
                    View childAt2 = getChildAt(i24);
                    ru1 h2 = h(childAt2);
                    if (h2 != null && h2.b == this.h && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public final void r(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.d.isEmpty()) {
            if (!this.j.isFinished()) {
                this.j.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        ru1 j = j(this.h);
        int min = (int) ((j != null ? Math.min(j.e, this.r) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            d(false);
            scrollTo(min, getScrollY());
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final boolean s() {
        this.G = -1;
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.H;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.H = null;
        }
        this.M.onRelease();
        this.N.onRelease();
        return this.M.isFinished() || this.N.isFinished();
    }

    public void setAdapter(t61 t61Var) {
        ArrayList arrayList;
        t61 t61Var2 = this.g;
        if (t61Var2 != null) {
            synchronized (t61Var2) {
                t61Var2.b = null;
            }
            this.g.j(this);
            int i = 0;
            while (true) {
                arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                }
                ru1 ru1Var = (ru1) arrayList.get(i);
                t61 t61Var3 = this.g;
                int i2 = ru1Var.b;
                t61Var3.a(this, ru1Var.f523a);
                i++;
            }
            this.g.b();
            arrayList.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((su1) getChildAt(i3).getLayoutParams()).f560a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.h = 0;
            scrollTo(0, 0);
        }
        this.g = t61Var;
        this.c = 0;
        if (t61Var != null) {
            if (this.l == null) {
                this.l = new rz0(2, this);
            }
            t61 t61Var4 = this.g;
            rz0 rz0Var = this.l;
            synchronized (t61Var4) {
                t61Var4.b = rz0Var;
            }
            this.v = false;
            boolean z = this.O;
            this.O = true;
            this.c = this.g.c();
            if (this.i >= 0) {
                this.g.g();
                u(this.i, 0, false, true);
                this.i = -1;
            } else if (z) {
                requestLayout();
            } else {
                p();
            }
        }
        ArrayList arrayList2 = this.T;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        int size = this.T.size();
        for (int i4 = 0; i4 < size; i4++) {
            dn1 dn1Var = (dn1) this.T.get(i4);
            TabLayout tabLayout = dn1Var.b;
            if (tabLayout.Q == this) {
                tabLayout.i(t61Var, dn1Var.f112a);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.v = false;
        u(i, 0, !this.O, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.w) {
            this.w = i;
            p();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(uu1 uu1Var) {
        this.S = uu1Var;
    }

    public void setPageMargin(int i) {
        int i2 = this.m;
        this.m = i;
        int width = getWidth();
        r(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(int i) {
        Context context = getContext();
        Object obj = gz.f201a;
        setPageMarginDrawable(ez.b(context, i));
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.V == i) {
            return;
        }
        this.V = i;
        uu1 uu1Var = this.S;
        if (uu1Var != null) {
            uu1Var.a(i);
        }
        ArrayList arrayList = this.R;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                uu1 uu1Var2 = (uu1) this.R.get(i2);
                if (uu1Var2 != null) {
                    uu1Var2.a(i);
                }
            }
        }
    }

    public final void t(int i, int i2, boolean z, boolean z2) {
        int scrollX;
        int abs;
        ru1 j = j(i);
        int max = j != null ? (int) (Math.max(this.q, Math.min(j.e, this.r)) * getClientWidth()) : 0;
        if (!z) {
            if (z2) {
                f(i);
            }
            d(false);
            scrollTo(max, 0);
            n(max);
            return;
        }
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
        } else {
            Scroller scroller = this.j;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.k ? this.j.getCurrX() : this.j.getStartX();
                this.j.abortAnimation();
                setScrollingCacheEnabled(false);
            }
            int i3 = scrollX;
            int scrollY = getScrollY();
            int i4 = max - i3;
            int i5 = 0 - scrollY;
            if (i4 == 0 && i5 == 0) {
                d(false);
                p();
                setScrollState(0);
            } else {
                setScrollingCacheEnabled(true);
                setScrollState(2);
                int clientWidth = getClientWidth();
                int i6 = clientWidth / 2;
                float f = clientWidth;
                float f2 = i6;
                float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i4) * 1.0f) / f) - 0.5f) * 0.47123894f)) * f2) + f2;
                int abs2 = Math.abs(i2);
                if (abs2 > 0) {
                    abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
                } else {
                    this.g.getClass();
                    abs = (int) (((Math.abs(i4) / ((f * 1.0f) + this.m)) + 1.0f) * 100.0f);
                }
                int min = Math.min(abs, 600);
                this.k = false;
                this.j.startScroll(i3, scrollY, i4, i5, min);
                WeakHashMap weakHashMap = qt1.f501a;
                ys1.k(this);
            }
        }
        if (z2) {
            f(i);
        }
    }

    public final void u(int i, int i2, boolean z, boolean z2) {
        t61 t61Var = this.g;
        if (t61Var == null || t61Var.c() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.d;
        if (!z2 && this.h == i && arrayList.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.g.c()) {
            i = this.g.c() - 1;
        }
        int i3 = this.w;
        int i4 = this.h;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                ((ru1) arrayList.get(i5)).c = true;
            }
        }
        boolean z3 = this.h != i;
        if (!this.O) {
            q(i);
            t(i, i2, z, z3);
        } else {
            this.h = i;
            if (z3) {
                f(i);
            }
            requestLayout();
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }
}
