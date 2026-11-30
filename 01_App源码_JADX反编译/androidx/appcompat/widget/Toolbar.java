package androidx.appcompat.widget;

import a.aq1;
import a.bq1;
import a.bt1;
import a.dl1;
import a.e1;
import a.f11;
import a.fq1;
import a.hq1;
import a.hv1;
import a.l2;
import a.lf1;
import a.m21;
import a.m31;
import a.mb1;
import a.mm1;
import a.nx;
import a.o21;
import a.pl;
import a.q30;
import a.ql;
import a.qt1;
import a.s30;
import a.t21;
import a.un;
import a.vp1;
import a.w21;
import a.wp1;
import a.xp1;
import a.yo;
import a.yp1;
import a.ys1;
import a.zp1;
import a.zs1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public CharSequence A;
    public ColorStateList B;
    public ColorStateList C;
    public boolean D;
    public boolean E;
    public final ArrayList F;
    public final ArrayList G;
    public final int[] H;
    public final t21 I;
    public ArrayList J;
    public aq1 K;
    public final wp1 L;
    public fq1 M;
    public l2 N;
    public yp1 O;
    public m31 P;
    public m21 Q;
    public boolean R;
    public OnBackInvokedCallback S;
    public OnBackInvokedDispatcher T;
    public boolean U;
    public final nx V;
    public ActionMenuView c;
    public yo d;
    public yo e;
    public un f;
    public AppCompatImageView g;
    public final Drawable h;
    public final CharSequence i;
    public un j;
    public View k;
    public Context l;
    public int m;
    public int n;
    public int o;
    public final int p;
    public final int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public lf1 v;
    public int w;
    public int x;
    public final int y;
    public CharSequence z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.toolbarStyle);
        this.y = 8388627;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new int[2];
        this.I = new t21(new vp1(this, 0));
        this.J = new ArrayList();
        this.L = new wp1(this);
        this.V = new nx(4, this);
        Context context2 = getContext();
        int[] iArr = mb1.x;
        ql G = ql.G(context2, attributeSet, iArr, R.attr.toolbarStyle);
        qt1.n(this, context, iArr, attributeSet, (TypedArray) G.e, R.attr.toolbarStyle);
        this.n = G.x(28, 0);
        this.o = G.x(19, 0);
        this.y = ((TypedArray) G.e).getInteger(0, 8388627);
        this.p = ((TypedArray) G.e).getInteger(2, 48);
        int j = G.j(22, 0);
        j = G.C(27) ? G.j(27, j) : j;
        this.u = j;
        this.t = j;
        this.s = j;
        this.r = j;
        int j2 = G.j(25, -1);
        if (j2 >= 0) {
            this.r = j2;
        }
        int j3 = G.j(24, -1);
        if (j3 >= 0) {
            this.s = j3;
        }
        int j4 = G.j(26, -1);
        if (j4 >= 0) {
            this.t = j4;
        }
        int j5 = G.j(23, -1);
        if (j5 >= 0) {
            this.u = j5;
        }
        this.q = G.k(13, -1);
        int j6 = G.j(9, Integer.MIN_VALUE);
        int j7 = G.j(5, Integer.MIN_VALUE);
        int k = G.k(7, 0);
        int k2 = G.k(8, 0);
        d();
        lf1 lf1Var = this.v;
        lf1Var.h = false;
        if (k != Integer.MIN_VALUE) {
            lf1Var.e = k;
            lf1Var.f346a = k;
        }
        if (k2 != Integer.MIN_VALUE) {
            lf1Var.f = k2;
            lf1Var.b = k2;
        }
        if (j6 != Integer.MIN_VALUE || j7 != Integer.MIN_VALUE) {
            lf1Var.a(j6, j7);
        }
        this.w = G.j(10, Integer.MIN_VALUE);
        this.x = G.j(6, Integer.MIN_VALUE);
        this.h = G.l(4);
        this.i = G.A(3);
        CharSequence A = G.A(21);
        if (!TextUtils.isEmpty(A)) {
            setTitle(A);
        }
        CharSequence A2 = G.A(18);
        if (!TextUtils.isEmpty(A2)) {
            setSubtitle(A2);
        }
        this.l = getContext();
        setPopupTheme(G.x(17, 0));
        Drawable l = G.l(16);
        if (l != null) {
            setNavigationIcon(l);
        }
        CharSequence A3 = G.A(15);
        if (!TextUtils.isEmpty(A3)) {
            setNavigationContentDescription(A3);
        }
        Drawable l2 = G.l(11);
        if (l2 != null) {
            setLogo(l2);
        }
        CharSequence A4 = G.A(12);
        if (!TextUtils.isEmpty(A4)) {
            setLogoDescription(A4);
        }
        if (G.C(29)) {
            setTitleTextColor(G.i(29));
        }
        if (G.C(20)) {
            setSubtitleTextColor(G.i(20));
        }
        if (G.C(14)) {
            n(G.x(14, 0));
        }
        G.K();
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new mm1(getContext());
    }

    public static zp1 h() {
        zp1 zp1Var = new zp1(-2, -2);
        zp1Var.b = 0;
        zp1Var.f123a = 8388627;
        return zp1Var;
    }

    public static zp1 i(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof zp1) {
            zp1 zp1Var = (zp1) layoutParams;
            zp1 zp1Var2 = new zp1(zp1Var);
            zp1Var2.b = 0;
            zp1Var2.b = zp1Var.b;
            return zp1Var2;
        }
        if (layoutParams instanceof e1) {
            zp1 zp1Var3 = new zp1((e1) layoutParams);
            zp1Var3.b = 0;
            return zp1Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            zp1 zp1Var4 = new zp1(layoutParams);
            zp1Var4.b = 0;
            return zp1Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        zp1 zp1Var5 = new zp1(marginLayoutParams);
        zp1Var5.b = 0;
        ((ViewGroup.MarginLayoutParams) zp1Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) zp1Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) zp1Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) zp1Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return zp1Var5;
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return f11.b(marginLayoutParams) + f11.c(marginLayoutParams);
    }

    public static int m(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i) {
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z = zs1.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, zs1.d(this));
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                zp1 zp1Var = (zp1) childAt.getLayoutParams();
                if (zp1Var.b == 0 && v(childAt) && j(zp1Var.f123a) == absoluteGravity) {
                    arrayList.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            zp1 zp1Var2 = (zp1) childAt2.getLayoutParams();
            if (zp1Var2.b == 0 && v(childAt2) && j(zp1Var2.f123a) == absoluteGravity) {
                arrayList.add(childAt2);
            }
        }
    }

    public final void b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        zp1 h = layoutParams == null ? h() : !checkLayoutParams(layoutParams) ? i(layoutParams) : (zp1) layoutParams;
        h.b = 1;
        if (!z || this.k == null) {
            addView(view, h);
        } else {
            view.setLayoutParams(h);
            this.G.add(view);
        }
    }

    public final void c() {
        if (this.j == null) {
            un unVar = new un(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.j = unVar;
            unVar.setImageDrawable(this.h);
            this.j.setContentDescription(this.i);
            zp1 h = h();
            h.f123a = (this.p & 112) | 8388611;
            h.b = 2;
            this.j.setLayoutParams(h);
            this.j.setOnClickListener(new pl(1, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof zp1);
    }

    public final void d() {
        if (this.v == null) {
            lf1 lf1Var = new lf1();
            lf1Var.f346a = 0;
            lf1Var.b = 0;
            lf1Var.c = Integer.MIN_VALUE;
            lf1Var.d = Integer.MIN_VALUE;
            lf1Var.e = 0;
            lf1Var.f = 0;
            lf1Var.g = false;
            lf1Var.h = false;
            this.v = lf1Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.c;
        if (actionMenuView.r == null) {
            o21 o21Var = (o21) actionMenuView.getMenu();
            if (this.O == null) {
                this.O = new yp1(this);
            }
            this.c.setExpandedActionViewsExclusive(true);
            o21Var.b(this.O, this.l);
            x();
        }
    }

    public final void f() {
        if (this.c == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.c = actionMenuView;
            actionMenuView.setPopupTheme(this.m);
            this.c.setOnMenuItemClickListener(this.L);
            ActionMenuView actionMenuView2 = this.c;
            m31 m31Var = this.P;
            wp1 wp1Var = new wp1(this);
            actionMenuView2.w = m31Var;
            actionMenuView2.x = wp1Var;
            zp1 h = h();
            h.f123a = (this.p & 112) | 8388613;
            this.c.setLayoutParams(h);
            b(this.c, false);
        }
    }

    public final void g() {
        if (this.f == null) {
            this.f = new un(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            zp1 h = h();
            h.f123a = (this.p & 112) | 8388611;
            this.f.setLayoutParams(h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        zp1 zp1Var = new zp1(context, attributeSet);
        zp1Var.f123a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mb1.b);
        zp1Var.f123a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        zp1Var.b = 0;
        return zp1Var;
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        un unVar = this.j;
        if (unVar != null) {
            return unVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        un unVar = this.j;
        if (unVar != null) {
            return unVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            return lf1Var.g ? lf1Var.f346a : lf1Var.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.x;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            return lf1Var.f346a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            return lf1Var.b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        lf1 lf1Var = this.v;
        if (lf1Var != null) {
            return lf1Var.g ? lf1Var.b : lf1Var.f346a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.w;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        o21 o21Var;
        ActionMenuView actionMenuView = this.c;
        return (actionMenuView == null || (o21Var = actionMenuView.r) == null || !o21Var.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.x, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = qt1.f501a;
        return zs1.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.w, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.c.getMenu();
    }

    public View getNavButtonView() {
        return this.f;
    }

    public CharSequence getNavigationContentDescription() {
        un unVar = this.f;
        if (unVar != null) {
            return unVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        un unVar = this.f;
        if (unVar != null) {
            return unVar.getDrawable();
        }
        return null;
    }

    public l2 getOuterActionMenuPresenter() {
        return this.N;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.c.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.l;
    }

    public int getPopupTheme() {
        return this.m;
    }

    public CharSequence getSubtitle() {
        return this.A;
    }

    public final TextView getSubtitleTextView() {
        return this.e;
    }

    public CharSequence getTitle() {
        return this.z;
    }

    public int getTitleMarginBottom() {
        return this.u;
    }

    public int getTitleMarginEnd() {
        return this.s;
    }

    public int getTitleMarginStart() {
        return this.r;
    }

    public int getTitleMarginTop() {
        return this.t;
    }

    public final TextView getTitleTextView() {
        return this.d;
    }

    public s30 getWrapper() {
        if (this.M == null) {
            this.M = new fq1(this, true);
        }
        return this.M;
    }

    public final int j(int i) {
        WeakHashMap weakHashMap = qt1.f501a;
        int d = zs1.d(this);
        int absoluteGravity = Gravity.getAbsoluteGravity(i, d) & 7;
        return (absoluteGravity == 1 || absoluteGravity == 3 || absoluteGravity == 5) ? absoluteGravity : d == 1 ? 5 : 3;
    }

    public final int k(View view, int i) {
        zp1 zp1Var = (zp1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = zp1Var.f123a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.y & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) zp1Var).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) zp1Var).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) zp1Var).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    public void n(int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public final void o() {
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = this.I.b.iterator();
        if (it2.hasNext()) {
            dl1.t(it2.next());
            throw null;
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.J = currentMenuItems2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        x();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.V);
        x();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.E = false;
        }
        if (!this.E) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.E = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.E = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0293 A[LOOP:0: B:40:0x0291->B:41:0x0293, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02af A[LOOP:1: B:44:0x02ad->B:45:0x02af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02ce A[LOOP:2: B:48:0x02cc->B:49:0x02ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x031c A[LOOP:3: B:57:0x031a->B:58:0x031c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x021d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        boolean v;
        boolean v2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int paddingTop;
        int i13;
        int i14;
        int i15;
        int i16;
        int size;
        int i17;
        int i18;
        int size2;
        int i19;
        int size3;
        int i20;
        int i21;
        int i22;
        int size4;
        WeakHashMap weakHashMap = qt1.f501a;
        boolean z2 = zs1.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i23 = width - paddingRight;
        int[] iArr = this.H;
        iArr[1] = 0;
        iArr[0] = 0;
        int d = ys1.d(this);
        int min = d >= 0 ? Math.min(d, i4 - i2) : 0;
        if (!v(this.f)) {
            i5 = paddingLeft;
        } else {
            if (z2) {
                i6 = s(this.f, i23, min, iArr);
                i5 = paddingLeft;
                if (v(this.j)) {
                    if (z2) {
                        i6 = s(this.j, i6, min, iArr);
                    } else {
                        i5 = r(this.j, i5, min, iArr);
                    }
                }
                if (v(this.c)) {
                    if (z2) {
                        i5 = r(this.c, i5, min, iArr);
                    } else {
                        i6 = s(this.c, i6, min, iArr);
                    }
                }
                int currentContentInsetLeft = getCurrentContentInsetLeft();
                int currentContentInsetRight = getCurrentContentInsetRight();
                iArr[0] = Math.max(0, currentContentInsetLeft - i5);
                iArr[1] = Math.max(0, currentContentInsetRight - (i23 - i6));
                int max = Math.max(i5, currentContentInsetLeft);
                int min2 = Math.min(i6, i23 - currentContentInsetRight);
                if (v(this.k)) {
                    if (z2) {
                        min2 = s(this.k, min2, min, iArr);
                    } else {
                        max = r(this.k, max, min, iArr);
                    }
                }
                if (v(this.g)) {
                    if (z2) {
                        min2 = s(this.g, min2, min, iArr);
                    } else {
                        max = r(this.g, max, min, iArr);
                    }
                }
                v = v(this.d);
                v2 = v(this.e);
                if (v) {
                    i7 = paddingRight;
                    i8 = 0;
                } else {
                    zp1 zp1Var = (zp1) this.d.getLayoutParams();
                    i7 = paddingRight;
                    i8 = ((ViewGroup.MarginLayoutParams) zp1Var).bottomMargin + this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) zp1Var).topMargin;
                }
                if (v2) {
                    i9 = width;
                } else {
                    zp1 zp1Var2 = (zp1) this.e.getLayoutParams();
                    i9 = width;
                    i8 += this.e.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) zp1Var2).topMargin + ((ViewGroup.MarginLayoutParams) zp1Var2).bottomMargin;
                }
                if (!v || v2) {
                    yo yoVar = !v ? this.d : this.e;
                    yo yoVar2 = !v2 ? this.e : this.d;
                    zp1 zp1Var3 = (zp1) yoVar.getLayoutParams();
                    zp1 zp1Var4 = (zp1) yoVar2.getLayoutParams();
                    boolean z3 = (!v && this.d.getMeasuredWidth() > 0) || (v2 && this.e.getMeasuredWidth() > 0);
                    i10 = this.y & 112;
                    i11 = paddingLeft;
                    if (i10 != 48) {
                        i12 = min;
                        paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) zp1Var3).topMargin + this.t;
                    } else if (i10 != 80) {
                        int i24 = (((height - paddingTop2) - paddingBottom) - i8) / 2;
                        i12 = min;
                        int i25 = ((ViewGroup.MarginLayoutParams) zp1Var3).topMargin + this.t;
                        if (i24 < i25) {
                            i24 = i25;
                        } else {
                            int i26 = (((height - paddingBottom) - i8) - i24) - paddingTop2;
                            int i27 = ((ViewGroup.MarginLayoutParams) zp1Var3).bottomMargin;
                            int i28 = this.u;
                            if (i26 < i27 + i28) {
                                i24 = Math.max(0, i24 - ((((ViewGroup.MarginLayoutParams) zp1Var4).bottomMargin + i28) - i26));
                            }
                        }
                        paddingTop = paddingTop2 + i24;
                    } else {
                        i12 = min;
                        paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) zp1Var4).bottomMargin) - this.u) - i8;
                    }
                    if (z2) {
                        int i29 = (z3 ? this.r : 0) - iArr[0];
                        max += Math.max(0, i29);
                        iArr[0] = Math.max(0, -i29);
                        if (v) {
                            zp1 zp1Var5 = (zp1) this.d.getLayoutParams();
                            int measuredWidth = this.d.getMeasuredWidth() + max;
                            int measuredHeight = this.d.getMeasuredHeight() + paddingTop;
                            this.d.layout(max, paddingTop, measuredWidth, measuredHeight);
                            i13 = measuredWidth + this.s;
                            paddingTop = measuredHeight + ((ViewGroup.MarginLayoutParams) zp1Var5).bottomMargin;
                        } else {
                            i13 = max;
                        }
                        if (v2) {
                            int i30 = paddingTop + ((ViewGroup.MarginLayoutParams) ((zp1) this.e.getLayoutParams())).topMargin;
                            int measuredWidth2 = this.e.getMeasuredWidth() + max;
                            this.e.layout(max, i30, measuredWidth2, this.e.getMeasuredHeight() + i30);
                            i14 = measuredWidth2 + this.s;
                        } else {
                            i14 = max;
                        }
                        if (z3) {
                            max = Math.max(i13, i14);
                        }
                    } else {
                        int i31 = (z3 ? this.r : 0) - iArr[1];
                        min2 -= Math.max(0, i31);
                        iArr[1] = Math.max(0, -i31);
                        if (v) {
                            zp1 zp1Var6 = (zp1) this.d.getLayoutParams();
                            int measuredWidth3 = min2 - this.d.getMeasuredWidth();
                            int measuredHeight2 = this.d.getMeasuredHeight() + paddingTop;
                            this.d.layout(measuredWidth3, paddingTop, min2, measuredHeight2);
                            i15 = measuredWidth3 - this.s;
                            paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) zp1Var6).bottomMargin;
                        } else {
                            i15 = min2;
                        }
                        if (v2) {
                            int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((zp1) this.e.getLayoutParams())).topMargin;
                            this.e.layout(min2 - this.e.getMeasuredWidth(), i32, min2, this.e.getMeasuredHeight() + i32);
                            i16 = min2 - this.s;
                        } else {
                            i16 = min2;
                        }
                        if (z3) {
                            min2 = Math.min(i15, i16);
                        }
                    }
                } else {
                    i11 = paddingLeft;
                    i12 = min;
                }
                ArrayList arrayList = this.F;
                a(arrayList, 3);
                size = arrayList.size();
                i17 = max;
                for (i18 = 0; i18 < size; i18++) {
                    i17 = r((View) arrayList.get(i18), i17, i12, iArr);
                }
                int i33 = i12;
                a(arrayList, 5);
                size2 = arrayList.size();
                for (i19 = 0; i19 < size2; i19++) {
                    min2 = s((View) arrayList.get(i19), min2, i33, iArr);
                }
                a(arrayList, 1);
                int i34 = iArr[0];
                int i35 = iArr[1];
                size3 = arrayList.size();
                int i36 = i34;
                i20 = 0;
                int i37 = 0;
                while (i20 < size3) {
                    View view = (View) arrayList.get(i20);
                    zp1 zp1Var7 = (zp1) view.getLayoutParams();
                    int i38 = ((ViewGroup.MarginLayoutParams) zp1Var7).leftMargin - i36;
                    int i39 = ((ViewGroup.MarginLayoutParams) zp1Var7).rightMargin - i35;
                    int max2 = Math.max(0, i38);
                    int max3 = Math.max(0, i39);
                    int max4 = Math.max(0, -i38);
                    int max5 = Math.max(0, -i39);
                    i37 += view.getMeasuredWidth() + max2 + max3;
                    i20++;
                    i35 = max5;
                    i36 = max4;
                }
                i22 = ((((i9 - i11) - i7) / 2) + i11) - (i37 / 2);
                int i40 = i37 + i22;
                if (i22 >= i17) {
                    i17 = i40 > min2 ? i22 - (i40 - min2) : i22;
                }
                size4 = arrayList.size();
                for (i21 = 0; i21 < size4; i21++) {
                    i17 = r((View) arrayList.get(i21), i17, i33, iArr);
                }
                arrayList.clear();
            }
            i5 = r(this.f, paddingLeft, min, iArr);
        }
        i6 = i23;
        if (v(this.j)) {
        }
        if (v(this.c)) {
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - i5);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i23 - i6));
        int max6 = Math.max(i5, currentContentInsetLeft2);
        int min22 = Math.min(i6, i23 - currentContentInsetRight2);
        if (v(this.k)) {
        }
        if (v(this.g)) {
        }
        v = v(this.d);
        v2 = v(this.e);
        if (v) {
        }
        if (v2) {
        }
        if (v) {
        }
        if (!v) {
        }
        if (!v2) {
        }
        zp1 zp1Var32 = (zp1) yoVar.getLayoutParams();
        zp1 zp1Var42 = (zp1) yoVar2.getLayoutParams();
        if (v) {
        }
        i10 = this.y & 112;
        i11 = paddingLeft;
        if (i10 != 48) {
        }
        if (z2) {
        }
        ArrayList arrayList2 = this.F;
        a(arrayList2, 3);
        size = arrayList2.size();
        i17 = max6;
        while (i18 < size) {
        }
        int i332 = i12;
        a(arrayList2, 5);
        size2 = arrayList2.size();
        while (i19 < size2) {
        }
        a(arrayList2, 1);
        int i342 = iArr[0];
        int i352 = iArr[1];
        size3 = arrayList2.size();
        int i362 = i342;
        i20 = 0;
        int i372 = 0;
        while (i20 < size3) {
        }
        i22 = ((((i9 - i11) - i7) / 2) + i11) - (i372 / 2);
        int i402 = i372 + i22;
        if (i22 >= i17) {
        }
        size4 = arrayList2.size();
        while (i21 < size4) {
        }
        arrayList2.clear();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean a2 = hv1.a(this);
        int i10 = !a2 ? 1 : 0;
        int i11 = 0;
        if (v(this.f)) {
            u(this.f, i, 0, i2, this.q);
            i3 = l(this.f) + this.f.getMeasuredWidth();
            i4 = Math.max(0, m(this.f) + this.f.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.f.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (v(this.j)) {
            u(this.j, i, 0, i2, this.q);
            i3 = l(this.j) + this.j.getMeasuredWidth();
            i4 = Math.max(i4, m(this.j) + this.j.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.j.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        int[] iArr = this.H;
        iArr[a2 ? 1 : 0] = max2;
        if (v(this.c)) {
            u(this.c, i, max, i2, this.q);
            i6 = l(this.c) + this.c.getMeasuredWidth();
            i4 = Math.max(i4, m(this.c) + this.c.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.c.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = Math.max(currentContentInsetEnd, i6) + max;
        iArr[i10] = Math.max(0, currentContentInsetEnd - i6);
        if (v(this.k)) {
            max3 += t(this.k, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, m(this.k) + this.k.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.k.getMeasuredState());
        }
        if (v(this.g)) {
            max3 += t(this.g, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, m(this.g) + this.g.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.g.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (((zp1) childAt.getLayoutParams()).b == 0 && v(childAt)) {
                max3 += t(childAt, i, max3, i2, 0, iArr);
                i4 = Math.max(i4, m(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
            }
        }
        int i13 = this.t + this.u;
        int i14 = this.r + this.s;
        if (v(this.d)) {
            t(this.d, i, max3 + i14, i2, i13, iArr);
            int l = l(this.d) + this.d.getMeasuredWidth();
            i7 = m(this.d) + this.d.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.d.getMeasuredState());
            i9 = l;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (v(this.e)) {
            i9 = Math.max(i9, t(this.e, i, max3 + i14, i2, i7 + i13, iArr));
            i7 += m(this.e) + this.e.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.e.getMeasuredState());
        }
        int max4 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max3 + i9, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.R) {
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!v(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i11);
        }
        i11 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof bq1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        bq1 bq1Var = (bq1) parcelable;
        super.onRestoreInstanceState(bq1Var.c);
        ActionMenuView actionMenuView = this.c;
        o21 o21Var = actionMenuView != null ? actionMenuView.r : null;
        int i = bq1Var.e;
        if (i != 0 && this.O != null && o21Var != null && (findItem = o21Var.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (bq1Var.f) {
            nx nxVar = this.V;
            removeCallbacks(nxVar);
            post(nxVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        d();
        lf1 lf1Var = this.v;
        boolean z = i == 1;
        if (z == lf1Var.g) {
            return;
        }
        lf1Var.g = z;
        if (!lf1Var.h) {
            lf1Var.f346a = lf1Var.e;
            lf1Var.b = lf1Var.f;
            return;
        }
        if (z) {
            int i2 = lf1Var.d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = lf1Var.e;
            }
            lf1Var.f346a = i2;
            int i3 = lf1Var.c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = lf1Var.f;
            }
            lf1Var.b = i3;
            return;
        }
        int i4 = lf1Var.c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = lf1Var.e;
        }
        lf1Var.f346a = i4;
        int i5 = lf1Var.d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = lf1Var.f;
        }
        lf1Var.b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        w21 w21Var;
        bq1 bq1Var = new bq1(super.onSaveInstanceState());
        yp1 yp1Var = this.O;
        if (yp1Var != null && (w21Var = yp1Var.d) != null) {
            bq1Var.e = w21Var.f669a;
        }
        bq1Var.f = q();
        return bq1Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.D = false;
        }
        if (!this.D) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.D = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.D = false;
        }
        return true;
    }

    public final boolean p(View view) {
        return view.getParent() == this || this.G.contains(view);
    }

    public final boolean q() {
        l2 l2Var;
        ActionMenuView actionMenuView = this.c;
        return (actionMenuView == null || (l2Var = actionMenuView.v) == null || !l2Var.k()) ? false : true;
    }

    public final int r(View view, int i, int i2, int[] iArr) {
        zp1 zp1Var = (zp1) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) zp1Var).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int k = k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, k, max + measuredWidth, view.getMeasuredHeight() + k);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) zp1Var).rightMargin + max;
    }

    public final int s(View view, int i, int i2, int[] iArr) {
        zp1 zp1Var = (zp1) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) zp1Var).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int k = k(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, k, max, view.getMeasuredHeight() + k);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) zp1Var).leftMargin);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.U != z) {
            this.U = z;
            x();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        un unVar = this.j;
        if (unVar != null) {
            unVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(q30.V(getContext(), i));
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.j.setImageDrawable(drawable);
        } else {
            un unVar = this.j;
            if (unVar != null) {
                unVar.setImageDrawable(this.h);
            }
        }
    }

    public void setCollapsible(boolean z) {
        this.R = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.x) {
            this.x = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.w) {
            this.w = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(q30.V(getContext(), i));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.g == null) {
                this.g = new AppCompatImageView(getContext(), null);
            }
            if (!p(this.g)) {
                b(this.g, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.g;
            if (appCompatImageView != null && p(appCompatImageView)) {
                removeView(this.g);
                this.G.remove(this.g);
            }
        }
        AppCompatImageView appCompatImageView2 = this.g;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.g == null) {
            this.g = new AppCompatImageView(getContext(), null);
        }
        AppCompatImageView appCompatImageView = this.g;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        un unVar = this.f;
        if (unVar != null) {
            unVar.setContentDescription(charSequence);
            hq1.a(this.f, charSequence);
        }
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(q30.V(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!p(this.f)) {
                b(this.f, true);
            }
        } else {
            un unVar = this.f;
            if (unVar != null && p(unVar)) {
                removeView(this.f);
                this.G.remove(this.f);
            }
        }
        un unVar2 = this.f;
        if (unVar2 != null) {
            unVar2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(aq1 aq1Var) {
        this.K = aq1Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.c.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.m != i) {
            this.m = i;
            if (i == 0) {
                this.l = getContext();
            } else {
                this.l = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            yo yoVar = this.e;
            if (yoVar != null && p(yoVar)) {
                removeView(this.e);
                this.G.remove(this.e);
            }
        } else {
            if (this.e == null) {
                Context context = getContext();
                yo yoVar2 = new yo(context, null);
                this.e = yoVar2;
                yoVar2.setSingleLine();
                this.e.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.o;
                if (i != 0) {
                    this.e.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.C;
                if (colorStateList != null) {
                    this.e.setTextColor(colorStateList);
                }
            }
            if (!p(this.e)) {
                b(this.e, true);
            }
        }
        yo yoVar3 = this.e;
        if (yoVar3 != null) {
            yoVar3.setText(charSequence);
        }
        this.A = charSequence;
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.C = colorStateList;
        yo yoVar = this.e;
        if (yoVar != null) {
            yoVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            yo yoVar = this.d;
            if (yoVar != null && p(yoVar)) {
                removeView(this.d);
                this.G.remove(this.d);
            }
        } else {
            if (this.d == null) {
                Context context = getContext();
                yo yoVar2 = new yo(context, null);
                this.d = yoVar2;
                yoVar2.setSingleLine();
                this.d.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.n;
                if (i != 0) {
                    this.d.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.B;
                if (colorStateList != null) {
                    this.d.setTextColor(colorStateList);
                }
            }
            if (!p(this.d)) {
                b(this.d, true);
            }
        }
        yo yoVar3 = this.d;
        if (yoVar3 != null) {
            yoVar3.setText(charSequence);
        }
        this.z = charSequence;
    }

    public void setTitleMarginBottom(int i) {
        this.u = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.s = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.r = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.t = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        yo yoVar = this.d;
        if (yoVar != null) {
            yoVar.setTextColor(colorStateList);
        }
    }

    public final int t(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public final void u(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean v(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean w() {
        l2 l2Var;
        ActionMenuView actionMenuView = this.c;
        return (actionMenuView == null || (l2Var = actionMenuView.v) == null || !l2Var.l()) ? false : true;
    }

    public final void x() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a2 = xp1.a(this);
            yp1 yp1Var = this.O;
            boolean z = false;
            int i = 1;
            if (((yp1Var == null || yp1Var.d == null) ? false : true) && a2 != null) {
                WeakHashMap weakHashMap = qt1.f501a;
                if (bt1.b(this) && this.U) {
                    z = true;
                }
            }
            if (z && this.T == null) {
                if (this.S == null) {
                    this.S = xp1.b(new vp1(this, i));
                }
                xp1.c(a2, this.S);
                this.T = a2;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.T) == null) {
                return;
            }
            xp1.d(onBackInvokedDispatcher, this.S);
            this.T = null;
        }
    }
}
