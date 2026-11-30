package com.google.android.material.tabs;

import a.bt1;
import a.cn1;
import a.dl1;
import a.dn1;
import a.en1;
import a.et;
import a.et1;
import a.f21;
import a.fn1;
import a.gz;
import a.hm;
import a.hn1;
import a.ib0;
import a.in1;
import a.jn1;
import a.lb1;
import a.ln1;
import a.mb1;
import a.mc0;
import a.mn1;
import a.nv1;
import a.q30;
import a.q81;
import a.qt1;
import a.qu1;
import a.r81;
import a.rz0;
import a.sn;
import a.t61;
import a.vk1;
import a.xk1;
import a.xn1;
import a.ys1;
import a.zs1;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.preference.PreferenceManager;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.viewpager.widget.ViewPager;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

@qu1
/* loaded from: classes.dex */
public class TabLayout extends HorizontalScrollView {
    public static final r81 b0 = new r81(16);
    public final int A;
    public int B;
    public final int C;
    public int D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public nv1 K;
    public final TimeInterpolator L;
    public en1 M;
    public final ArrayList N;
    public mn1 O;
    public ValueAnimator P;
    public ViewPager Q;
    public t61 R;
    public rz0 S;
    public jn1 T;
    public dn1 U;
    public boolean V;
    public int W;
    public final q81 a0;
    public int c;
    public final ArrayList d;
    public in1 e;
    public final hn1 f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public ColorStateList n;
    public ColorStateList o;
    public ColorStateList p;
    public Drawable q;
    public int r;
    public final PorterDuff.Mode s;
    public final float t;
    public final float u;
    public final int v;
    public int w;
    public final int x;
    public final int y;
    public final int z;

    public TabLayout(Context context, AttributeSet attributeSet) {
        super(xk1.Q1(context, attributeSet, R.attr.tabStyle, R.style.Widget_Design_TabLayout), attributeSet, R.attr.tabStyle);
        this.c = -1;
        this.d = new ArrayList();
        this.m = -1;
        this.r = 0;
        this.w = Integer.MAX_VALUE;
        this.H = -1;
        this.N = new ArrayList();
        this.a0 = new q81(12, 1);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        hn1 hn1Var = new hn1(this, context2);
        this.f = hn1Var;
        super.addView(hn1Var, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray T0 = q30.T0(context2, attributeSet, lb1.B, R.attr.tabStyle, R.style.Widget_Design_TabLayout, 24);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            f21 f21Var = new f21();
            f21Var.l(ColorStateList.valueOf(colorDrawable.getColor()));
            f21Var.j(context2);
            WeakHashMap weakHashMap = qt1.f501a;
            f21Var.k(et1.i(this));
            ys1.q(this, f21Var);
        }
        setSelectedTabIndicator(q30.W(context2, T0, 5));
        setSelectedTabIndicatorColor(T0.getColor(8, 0));
        hn1Var.b(T0.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(T0.getInt(10, 0));
        setTabIndicatorAnimationMode(T0.getInt(7, 0));
        setTabIndicatorFullWidth(T0.getBoolean(9, true));
        int dimensionPixelSize = T0.getDimensionPixelSize(16, 0);
        this.j = dimensionPixelSize;
        this.i = dimensionPixelSize;
        this.h = dimensionPixelSize;
        this.g = dimensionPixelSize;
        this.g = T0.getDimensionPixelSize(19, dimensionPixelSize);
        this.h = T0.getDimensionPixelSize(20, dimensionPixelSize);
        this.i = T0.getDimensionPixelSize(18, dimensionPixelSize);
        this.j = T0.getDimensionPixelSize(17, dimensionPixelSize);
        if (q30.m1(R.attr.isMaterial3Theme, context2, false)) {
            this.k = R.attr.textAppearanceTitleSmall;
        } else {
            this.k = R.attr.textAppearanceButton;
        }
        int resourceId = T0.getResourceId(24, R.style.TextAppearance_Design_Tab);
        this.l = resourceId;
        int[] iArr = mb1.w;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.t = dimensionPixelSize2;
            this.n = q30.S(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (T0.hasValue(22)) {
                this.m = T0.getResourceId(22, resourceId);
            }
            int i = this.m;
            if (i != -1) {
                obtainStyledAttributes = context2.obtainStyledAttributes(i, iArr);
                try {
                    obtainStyledAttributes.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList S = q30.S(context2, obtainStyledAttributes, 3);
                    if (S != null) {
                        this.n = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{S.getColorForState(new int[]{android.R.attr.state_selected}, S.getDefaultColor()), this.n.getDefaultColor()});
                    }
                } finally {
                }
            }
            if (T0.hasValue(25)) {
                this.n = q30.S(context2, T0, 25);
            }
            if (T0.hasValue(23)) {
                this.n = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{T0.getColor(23, 0), this.n.getDefaultColor()});
            }
            this.o = q30.S(context2, T0, 3);
            this.s = q30.Z0(T0.getInt(4, -1), null);
            this.p = q30.S(context2, T0, 21);
            this.C = T0.getInt(6, 300);
            this.L = q30.o1(context2, R.attr.motionEasingEmphasizedInterpolator, hm.b);
            this.x = T0.getDimensionPixelSize(14, -1);
            this.y = T0.getDimensionPixelSize(13, -1);
            this.v = T0.getResourceId(0, 0);
            this.A = T0.getDimensionPixelSize(1, 0);
            this.E = T0.getInt(15, 1);
            this.B = T0.getInt(2, 0);
            this.F = T0.getBoolean(12, false);
            this.J = T0.getBoolean(26, false);
            T0.recycle();
            Resources resources = getResources();
            this.u = resources.getDimensionPixelSize(R.dimen.design_tab_text_size_2line);
            this.z = resources.getDimensionPixelSize(R.dimen.design_tab_scrollable_min_width);
            c();
        } finally {
        }
    }

    private int getDefaultHeight() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            in1 in1Var = (in1) arrayList.get(i);
            if (in1Var == null || in1Var.f251a == null || TextUtils.isEmpty(in1Var.b)) {
                i++;
            } else if (!this.F) {
                return 72;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i = this.x;
        if (i != -1) {
            return i;
        }
        int i2 = this.E;
        if (i2 == 0 || i2 == 2) {
            return this.z;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i) {
        hn1 hn1Var = this.f;
        int childCount = hn1Var.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = hn1Var.getChildAt(i2);
                if ((i2 != i || childAt.isSelected()) && (i2 == i || !childAt.isSelected())) {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                } else {
                    childAt.setSelected(i2 == i);
                    childAt.setActivated(i2 == i);
                    if (childAt instanceof ln1) {
                        ((ln1) childAt).g();
                    }
                }
                i2++;
            }
        }
    }

    public final void a(en1 en1Var) {
        ArrayList arrayList = this.N;
        if (arrayList.contains(en1Var)) {
            return;
        }
        arrayList.add(en1Var);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void b(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap = qt1.f501a;
            if (bt1.c(this)) {
                hn1 hn1Var = this.f;
                int childCount = hn1Var.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    if (hn1Var.getChildAt(i2).getWidth() > 0) {
                    }
                }
                int scrollX = getScrollX();
                int d = d(i, 0.0f);
                if (scrollX != d) {
                    e();
                    this.P.setIntValues(scrollX, d);
                    this.P.start();
                }
                ValueAnimator valueAnimator = hn1Var.c;
                if (valueAnimator != null && valueAnimator.isRunning() && hn1Var.d.c != i) {
                    hn1Var.c.cancel();
                }
                hn1Var.d(i, this.C, true);
                return;
            }
        }
        j(i, 0.0f, true, true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r0 != 2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i = this.E;
        int max = (i == 0 || i == 2) ? Math.max(0, this.A - this.g) : 0;
        WeakHashMap weakHashMap = qt1.f501a;
        hn1 hn1Var = this.f;
        zs1.k(hn1Var, max, 0, 0, 0);
        int i2 = this.E;
        if (i2 == 0) {
            int i3 = this.B;
            if (i3 == 0) {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            } else if (i3 == 1) {
                hn1Var.setGravity(1);
            }
            hn1Var.setGravity(8388611);
        } else if (i2 == 1 || i2 == 2) {
            if (this.B == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            hn1Var.setGravity(1);
        }
        l(true);
    }

    public final int d(int i, float f) {
        hn1 hn1Var;
        View childAt;
        int i2 = this.E;
        if ((i2 != 0 && i2 != 2) || (childAt = (hn1Var = this.f).getChildAt(i)) == null) {
            return 0;
        }
        int i3 = i + 1;
        View childAt2 = i3 < hn1Var.getChildCount() ? hn1Var.getChildAt(i3) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i4 = (int) ((width + width2) * 0.5f * f);
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.d(this) == 0 ? left + i4 : left - i4;
    }

    public final void e() {
        if (this.P == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.P = valueAnimator;
            valueAnimator.setInterpolator(this.L);
            this.P.setDuration(this.C);
            this.P.addUpdateListener(new et(1, this));
        }
    }

    public final in1 f(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return (in1) this.d.get(i);
    }

    public final void g() {
        q81 q81Var;
        ln1 ln1Var;
        r81 r81Var;
        int currentItem;
        hn1 hn1Var = this.f;
        int childCount = hn1Var.getChildCount() - 1;
        while (true) {
            q81Var = this.a0;
            ln1Var = null;
            if (childCount < 0) {
                break;
            }
            ln1 ln1Var2 = (ln1) hn1Var.getChildAt(childCount);
            hn1Var.removeViewAt(childCount);
            if (ln1Var2 != null) {
                ln1Var2.setTab(null);
                ln1Var2.setSelected(false);
                q81Var.b(ln1Var2);
            }
            requestLayout();
            childCount--;
        }
        ArrayList arrayList = this.d;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            r81Var = b0;
            if (!hasNext) {
                break;
            }
            in1 in1Var = (in1) it.next();
            it.remove();
            in1Var.f = null;
            in1Var.g = null;
            in1Var.f251a = null;
            in1Var.h = -1;
            in1Var.b = null;
            in1Var.c = null;
            in1Var.d = -1;
            in1Var.e = null;
            r81Var.b(in1Var);
        }
        this.e = null;
        t61 t61Var = this.R;
        if (t61Var != null) {
            int c = t61Var.c();
            int i = 0;
            while (i < c) {
                in1 in1Var2 = (in1) r81Var.a();
                if (in1Var2 == null) {
                    in1Var2 = new in1();
                    in1Var2.d = -1;
                    in1Var2.h = -1;
                }
                in1Var2.f = this;
                ln1 ln1Var3 = q81Var != null ? (ln1) q81Var.a() : ln1Var;
                if (ln1Var3 == null) {
                    ln1Var3 = new ln1(this, getContext());
                }
                ln1Var3.setTab(in1Var2);
                ln1Var3.setFocusable(true);
                ln1Var3.setMinimumWidth(getTabMinWidth());
                if (TextUtils.isEmpty(in1Var2.c)) {
                    ln1Var3.setContentDescription(in1Var2.b);
                } else {
                    ln1Var3.setContentDescription(in1Var2.c);
                }
                in1Var2.g = ln1Var3;
                int i2 = in1Var2.h;
                if (i2 != -1) {
                    ln1Var3.setId(i2);
                }
                CharSequence d = this.R.d();
                if (TextUtils.isEmpty(in1Var2.c) && !TextUtils.isEmpty(d)) {
                    in1Var2.g.setContentDescription(d);
                }
                in1Var2.b = d;
                ln1 ln1Var4 = in1Var2.g;
                if (ln1Var4 != null) {
                    ln1Var4.e();
                }
                int size = arrayList.size();
                if (in1Var2.f != this) {
                    throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
                }
                in1Var2.d = size;
                arrayList.add(size, in1Var2);
                int size2 = arrayList.size();
                int i3 = -1;
                for (int i4 = size + 1; i4 < size2; i4++) {
                    if (((in1) arrayList.get(i4)).d == this.c) {
                        i3 = i4;
                    }
                    ((in1) arrayList.get(i4)).d = i4;
                }
                this.c = i3;
                ln1 ln1Var5 = in1Var2.g;
                ln1Var5.setSelected(false);
                ln1Var5.setActivated(false);
                int i5 = in1Var2.d;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (this.E == 1 && this.B == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                hn1Var.addView(ln1Var5, i5, layoutParams);
                i++;
                ln1Var = null;
            }
            ViewPager viewPager = this.Q;
            if (viewPager == null || c <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            h(f(currentItem), true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        in1 in1Var = this.e;
        if (in1Var != null) {
            return in1Var.d;
        }
        return -1;
    }

    public int getTabCount() {
        return this.d.size();
    }

    public int getTabGravity() {
        return this.B;
    }

    public ColorStateList getTabIconTint() {
        return this.o;
    }

    public int getTabIndicatorAnimationMode() {
        return this.I;
    }

    public int getTabIndicatorGravity() {
        return this.D;
    }

    public int getTabMaxWidth() {
        return this.w;
    }

    public int getTabMode() {
        return this.E;
    }

    public ColorStateList getTabRippleColor() {
        return this.p;
    }

    public Drawable getTabSelectedIndicator() {
        return this.q;
    }

    public ColorStateList getTabTextColors() {
        return this.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0131, code lost:
    
        if (r14.a() != false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0156, code lost:
    
        if (a.q30.i(r5, android.provider.DocumentsContract.buildDocumentUriUsingTree(r2, android.provider.DocumentsContract.getTreeDocumentId(r2))) == false) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(in1 in1Var, boolean z) {
        int i;
        char c;
        boolean isExternalStorageManager;
        Intent createAccessIntent;
        String str;
        int i2;
        Uri parse;
        vk1 vk1Var;
        xn1 xn1Var;
        String canonicalPath;
        in1 in1Var2 = this.e;
        ArrayList arrayList = this.N;
        int i3 = 1;
        if (in1Var2 == in1Var) {
            if (in1Var2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    ((en1) arrayList.get(size)).getClass();
                }
                b(in1Var.d);
                return;
            }
            return;
        }
        char c2 = 65535;
        int i4 = in1Var != null ? in1Var.d : -1;
        if (z) {
            if ((in1Var2 == null || in1Var2.d == -1) && i4 != -1) {
                j(i4, 0.0f, true, true, true);
            } else {
                b(i4);
            }
            if (i4 != -1) {
                setSelectedTabView(i4);
            }
        }
        this.e = in1Var;
        if (in1Var2 != null && in1Var2.f != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((en1) arrayList.get(size2)).getClass();
            }
        }
        if (in1Var != null) {
            int size3 = arrayList.size() - 1;
            while (size3 >= 0) {
                mn1 mn1Var = (mn1) ((en1) arrayList.get(size3));
                int i5 = mn1Var.f385a;
                Object[] objArr = 0;
                int i6 = 0;
                Object obj = mn1Var.b;
                switch (i5) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        i = i3;
                        c = c2;
                        ((ViewPager) obj).setCurrentItem(in1Var.d);
                        break;
                    case 1:
                        cn1 cn1Var = (cn1) obj;
                        boolean z2 = cn1Var.f;
                        TabLayout tabLayout = cn1Var.f81a;
                        if (z2) {
                            i = 1;
                        } else {
                            int tabCount = tabLayout.getTabCount();
                            for (int i7 = 0; i7 < tabCount; i7++) {
                                in1 f = tabLayout.f(i7);
                                if (f != null) {
                                    f.e = (View) cn1Var.e.get(i7);
                                    ln1 ln1Var = f.g;
                                    if (ln1Var != null) {
                                        ln1Var.e();
                                    }
                                }
                            }
                            i = 1;
                            cn1Var.f = true;
                        }
                        int selectedTabPosition = tabLayout.getSelectedTabPosition();
                        c = 65535;
                        if (selectedTabPosition > -1) {
                            int tabCount2 = tabLayout.getTabCount();
                            while (i6 < tabCount2) {
                                in1 f2 = tabLayout.f(i6);
                                View view = f2 != null ? f2.e : null;
                                if (view != null) {
                                    view.setAlpha(i6 == selectedTabPosition ? 1.0f : 0.3f);
                                }
                                i6++;
                            }
                            break;
                        } else {
                            break;
                        }
                    default:
                        if (in1Var.d == 2 && Build.VERSION.SDK_INT >= 30) {
                            isExternalStorageManager = Environment.isExternalStorageManager();
                            if (!isExternalStorageManager) {
                                ActivityApplications activityApplications = (ActivityApplications) obj;
                                sn snVar = activityApplications.i;
                                Context context = activityApplications.getContext();
                                snVar.getClass();
                                String str2 = activityApplications.n;
                                File file = new File(str2);
                                if (!file.canWrite()) {
                                    if (snVar.r(file, context) == null) {
                                        String string = PreferenceManager.getDefaultSharedPreferences(context).getString(str2, "");
                                        if (string == null || string.isEmpty()) {
                                            Uri parse2 = Uri.parse(string);
                                            break;
                                        }
                                    } else {
                                        String r = snVar.r(file, context);
                                        if (r != null) {
                                            try {
                                                canonicalPath = file.getCanonicalPath();
                                            } catch (IOException unused) {
                                            } catch (Exception unused2) {
                                            }
                                            if (!r.equals(canonicalPath)) {
                                                str = canonicalPath.substring(r.length() + i3);
                                                i2 = 0;
                                                String string2 = PreferenceManager.getDefaultSharedPreferences(context).getString(r, null);
                                                parse = string2 == null ? Uri.parse(string2) : null;
                                                if (parse != null) {
                                                    vk1Var = new vk1(objArr == true ? 1 : 0, context, DocumentsContract.buildDocumentUriUsingTree(parse, DocumentsContract.getTreeDocumentId(parse)), i3);
                                                    if (i2 == 0) {
                                                        String[] split = str.split("/");
                                                        for (int i8 = 0; i8 < split.length; i8++) {
                                                            String str3 = split[i8];
                                                            xn1[] f3 = vk1Var.f();
                                                            int length = f3.length;
                                                            int i9 = 0;
                                                            while (true) {
                                                                if (i9 < length) {
                                                                    xn1Var = f3[i9];
                                                                    if (!str3.equals(xn1Var.d())) {
                                                                        i9++;
                                                                    }
                                                                } else {
                                                                    xn1Var = null;
                                                                }
                                                            }
                                                            vk1Var = xn1Var == null ? vk1Var.b(split[i8]) : xn1Var;
                                                        }
                                                    }
                                                    if (vk1Var != null) {
                                                        break;
                                                    }
                                                    Toast.makeText(activityApplications.getContext(), activityApplications.getString(R.string.please_choose_backup_dir), 0).show();
                                                    Object systemService = activityApplications.getSystemService((Class<Object>) StorageManager.class);
                                                    xk1.z(systemService, "getSystemService(StorageManager::class.java)");
                                                    StorageVolume storageVolume = ((StorageManager) systemService).getStorageVolume(new File(str2));
                                                    createAccessIntent = storageVolume != null ? storageVolume.createAccessIntent(null) : null;
                                                    if (createAccessIntent == null) {
                                                        createAccessIntent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                                                    }
                                                    activityApplications.startActivityForResult(createAccessIntent, 8000);
                                                }
                                            }
                                            str = null;
                                            i2 = i3;
                                            String string22 = PreferenceManager.getDefaultSharedPreferences(context).getString(r, null);
                                            if (string22 == null) {
                                            }
                                            if (parse != null) {
                                            }
                                        }
                                        vk1Var = null;
                                        if (vk1Var != null) {
                                        }
                                        Toast.makeText(activityApplications.getContext(), activityApplications.getString(R.string.please_choose_backup_dir), 0).show();
                                        Object systemService2 = activityApplications.getSystemService((Class<Object>) StorageManager.class);
                                        xk1.z(systemService2, "getSystemService(StorageManager::class.java)");
                                        StorageVolume storageVolume2 = ((StorageManager) systemService2).getStorageVolume(new File(str2));
                                        if (storageVolume2 != null) {
                                        }
                                        if (createAccessIntent == null) {
                                        }
                                        activityApplications.startActivityForResult(createAccessIntent, 8000);
                                    }
                                }
                            }
                        }
                        c = 65535;
                        i = 1;
                        break;
                }
                size3--;
                c2 = c;
                i3 = i;
            }
        }
    }

    public final void i(t61 t61Var, boolean z) {
        rz0 rz0Var;
        t61 t61Var2 = this.R;
        if (t61Var2 != null && (rz0Var = this.S) != null) {
            t61Var2.f574a.unregisterObserver(rz0Var);
        }
        this.R = t61Var;
        if (z && t61Var != null) {
            if (this.S == null) {
                this.S = new rz0(3, this);
            }
            t61Var.f574a.registerObserver(this.S);
        }
        g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0092, code lost:
    
        if (r10 == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i, float f, boolean z, boolean z2, boolean z3) {
        float f2 = i + f;
        int round = Math.round(f2);
        if (round >= 0) {
            hn1 hn1Var = this.f;
            if (round >= hn1Var.getChildCount()) {
                return;
            }
            if (z2) {
                hn1Var.getClass();
                hn1Var.d.c = Math.round(f2);
                ValueAnimator valueAnimator = hn1Var.c;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    hn1Var.c.cancel();
                }
                hn1Var.c(hn1Var.getChildAt(i), hn1Var.getChildAt(i + 1), f);
            }
            ValueAnimator valueAnimator2 = this.P;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.P.cancel();
            }
            int d = d(i, f);
            int scrollX = getScrollX();
            boolean z4 = (i < getSelectedTabPosition() && d >= scrollX) || (i > getSelectedTabPosition() && d <= scrollX) || i == getSelectedTabPosition();
            WeakHashMap weakHashMap = qt1.f501a;
            if (zs1.d(this) != 1 ? !z4 : !((i < getSelectedTabPosition() && d <= scrollX) || ((i > getSelectedTabPosition() && d >= scrollX) || i == getSelectedTabPosition()))) {
                if (this.W != 1) {
                }
            }
            if (i < 0) {
                d = 0;
            }
            scrollTo(d, 0);
            if (z) {
                setSelectedTabView(round);
            }
        }
    }

    public final void k(ViewPager viewPager, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.Q;
        if (viewPager2 != null) {
            jn1 jn1Var = this.T;
            if (jn1Var != null && (arrayList2 = viewPager2.R) != null) {
                arrayList2.remove(jn1Var);
            }
            dn1 dn1Var = this.U;
            if (dn1Var != null && (arrayList = this.Q.T) != null) {
                arrayList.remove(dn1Var);
            }
        }
        mn1 mn1Var = this.O;
        if (mn1Var != null) {
            this.N.remove(mn1Var);
            this.O = null;
        }
        if (viewPager != null) {
            this.Q = viewPager;
            if (this.T == null) {
                this.T = new jn1(this);
            }
            jn1 jn1Var2 = this.T;
            jn1Var2.c = 0;
            jn1Var2.b = 0;
            if (viewPager.R == null) {
                viewPager.R = new ArrayList();
            }
            viewPager.R.add(jn1Var2);
            mn1 mn1Var2 = new mn1(0, viewPager);
            this.O = mn1Var2;
            a(mn1Var2);
            t61 adapter = viewPager.getAdapter();
            if (adapter != null) {
                i(adapter, true);
            }
            if (this.U == null) {
                this.U = new dn1(this);
            }
            dn1 dn1Var2 = this.U;
            dn1Var2.f112a = true;
            if (viewPager.T == null) {
                viewPager.T = new ArrayList();
            }
            viewPager.T.add(dn1Var2);
            j(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.Q = null;
            i(null, false);
        }
        this.V = z;
    }

    public final void l(boolean z) {
        int i = 0;
        while (true) {
            hn1 hn1Var = this.f;
            if (i >= hn1Var.getChildCount()) {
                return;
            }
            View childAt = hn1Var.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
            if (this.E == 1 && this.B == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            if (z) {
                childAt.requestLayout();
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof f21) {
            xk1.u1(this, (f21) background);
        }
        if (this.Q == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                k((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.V) {
            setupWithViewPager(null);
            this.V = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ln1 ln1Var;
        Drawable drawable;
        int i = 0;
        while (true) {
            hn1 hn1Var = this.f;
            if (i >= hn1Var.getChildCount()) {
                super.onDraw(canvas);
                return;
            }
            View childAt = hn1Var.getChildAt(i);
            if ((childAt instanceof ln1) && (drawable = (ln1Var = (ln1) childAt).k) != null) {
                drawable.setBounds(ln1Var.getLeft(), ln1Var.getTop(), ln1Var.getRight(), ln1Var.getBottom());
                ln1Var.k.draw(canvas);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return (getTabMode() == 0 || getTabMode() == 2) && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int round = Math.round(q30.M(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + round, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i2) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int i3 = this.y;
            if (i3 <= 0) {
                i3 = (int) (size - q30.M(getContext(), 56));
            }
            this.w = i3;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i4 = this.E;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                        return;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
                }
                if (i4 != 2) {
                    return;
                }
            }
            if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || getTabMode() == 0 || getTabMode() == 2) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof f21) {
            ((f21) background).k(f);
        }
    }

    public void setInlineLabel(boolean z) {
        if (this.F == z) {
            return;
        }
        this.F = z;
        int i = 0;
        while (true) {
            hn1 hn1Var = this.f;
            if (i >= hn1Var.getChildCount()) {
                c();
                return;
            }
            View childAt = hn1Var.getChildAt(i);
            if (childAt instanceof ln1) {
                ln1 ln1Var = (ln1) childAt;
                ln1Var.setOrientation(!ln1Var.m.F ? 1 : 0);
                TextView textView = ln1Var.i;
                if (textView == null && ln1Var.j == null) {
                    ln1Var.h(ln1Var.d, ln1Var.e, true);
                } else {
                    ln1Var.h(textView, ln1Var.j, false);
                }
            }
            i++;
        }
    }

    public void setInlineLabelResource(int i) {
        setInlineLabel(getResources().getBoolean(i));
    }

    @Deprecated
    public void setOnTabSelectedListener(en1 en1Var) {
        en1 en1Var2 = this.M;
        if (en1Var2 != null) {
            this.N.remove(en1Var2);
        }
        this.M = en1Var;
        if (en1Var != null) {
            a(en1Var);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(fn1 fn1Var) {
        setOnTabSelectedListener((en1) fn1Var);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        e();
        this.P.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(int i) {
        if (i != 0) {
            setSelectedTabIndicator(q30.V(getContext(), i));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = drawable.mutate();
        this.q = mutate;
        int i = this.r;
        if (i != 0) {
            ib0.g(mutate, i);
        } else {
            ib0.h(mutate, null);
        }
        int i2 = this.H;
        if (i2 == -1) {
            i2 = this.q.getIntrinsicHeight();
        }
        this.f.b(i2);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.r = i;
        Drawable drawable = this.q;
        if (i != 0) {
            ib0.g(drawable, i);
        } else {
            ib0.h(drawable, null);
        }
        l(false);
    }

    public void setSelectedTabIndicatorGravity(int i) {
        if (this.D != i) {
            this.D = i;
            WeakHashMap weakHashMap = qt1.f501a;
            ys1.k(this.f);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i) {
        this.H = i;
        this.f.b(i);
    }

    public void setTabGravity(int i) {
        if (this.B != i) {
            this.B = i;
            c();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ln1 ln1Var = ((in1) arrayList.get(i)).g;
                if (ln1Var != null) {
                    ln1Var.e();
                }
            }
        }
    }

    public void setTabIconTintResource(int i) {
        setTabIconTint(gz.b(getContext(), i));
    }

    public void setTabIndicatorAnimationMode(int i) {
        this.I = i;
        int i2 = 1;
        if (i == 0) {
            this.K = new nv1(i2);
        } else if (i == 1) {
            this.K = new mc0(0);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(dl1.d(i, " is not a valid TabIndicatorAnimationMode"));
            }
            this.K = new mc0(i2);
        }
    }

    public void setTabIndicatorFullWidth(boolean z) {
        this.G = z;
        int i = hn1.e;
        hn1 hn1Var = this.f;
        hn1Var.a(hn1Var.d.getSelectedTabPosition());
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.k(hn1Var);
    }

    public void setTabMode(int i) {
        if (i != this.E) {
            this.E = i;
            c();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.p == colorStateList) {
            return;
        }
        this.p = colorStateList;
        int i = 0;
        while (true) {
            hn1 hn1Var = this.f;
            if (i >= hn1Var.getChildCount()) {
                return;
            }
            View childAt = hn1Var.getChildAt(i);
            if (childAt instanceof ln1) {
                Context context = getContext();
                int i2 = ln1.n;
                ((ln1) childAt).f(context);
            }
            i++;
        }
    }

    public void setTabRippleColorResource(int i) {
        setTabRippleColor(gz.b(getContext(), i));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ln1 ln1Var = ((in1) arrayList.get(i)).g;
                if (ln1Var != null) {
                    ln1Var.e();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(t61 t61Var) {
        i(t61Var, false);
    }

    public void setUnboundedRipple(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        int i = 0;
        while (true) {
            hn1 hn1Var = this.f;
            if (i >= hn1Var.getChildCount()) {
                return;
            }
            View childAt = hn1Var.getChildAt(i);
            if (childAt instanceof ln1) {
                Context context = getContext();
                int i2 = ln1.n;
                ((ln1) childAt).f(context);
            }
            i++;
        }
    }

    public void setUnboundedRippleResource(int i) {
        setUnboundedRipple(getResources().getBoolean(i));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        k(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }
}
