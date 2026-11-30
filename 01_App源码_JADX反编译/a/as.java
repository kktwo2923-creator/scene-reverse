package a;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.omarea.vtools.R;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class as {

    /* renamed from: a, reason: collision with root package name */
    public final int f29a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;
    public final ViewGroup g;
    public final Context h;
    public final zr i;
    public final az j;
    public int k;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public final AccessibilityManager s;
    public static final lf0 u = hm.b;
    public static final LinearInterpolator v = hm.f217a;
    public static final vy0 w = hm.d;
    public static final int[] y = {R.attr.snackbarStyle};
    public static final String z = as.class.getSimpleName();
    public static final Handler x = new Handler(Looper.getMainLooper(), new ur());
    public final vr l = new vr(this, 0);
    public final xr t = new xr(this);

    public as(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        if (snackbarContentLayout == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (snackbarContentLayout2 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.g = viewGroup;
        this.j = snackbarContentLayout2;
        this.h = context;
        q30.s(context, q30.B, "Theme.AppCompat");
        LayoutInflater from = LayoutInflater.from(context);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(y);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        zr zrVar = (zr) from.inflate(resourceId != -1 ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar, viewGroup, false);
        this.i = zrVar;
        zrVar.setBaseTransientBottomBar(this);
        float actionTextColorAlpha = zrVar.getActionTextColorAlpha();
        if (actionTextColorAlpha != 1.0f) {
            snackbarContentLayout.d.setTextColor(q30.L0(actionTextColorAlpha, q30.Q(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.d.getCurrentTextColor()));
        }
        snackbarContentLayout.setMaxInlineActionWidth(zrVar.getMaxInlineActionWidth());
        zrVar.addView(snackbarContentLayout);
        WeakHashMap weakHashMap = qt1.f501a;
        bt1.f(zrVar, 1);
        ys1.s(zrVar, 1);
        zrVar.setFitsSystemWindows(true);
        et1.u(zrVar, new wr(this));
        qt1.o(zrVar, new tu1(4, this));
        this.s = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = q30.n1(context, R.attr.motionDurationLong2, 250);
        this.f29a = q30.n1(context, R.attr.motionDurationLong2, 150);
        this.b = q30.n1(context, R.attr.motionDurationMedium1, 75);
        this.d = q30.o1(context, R.attr.motionEasingEmphasizedInterpolator, v);
        this.f = q30.o1(context, R.attr.motionEasingEmphasizedInterpolator, w);
        this.e = q30.o1(context, R.attr.motionEasingEmphasizedInterpolator, u);
    }

    public final void a(int i) {
        bl1 b = bl1.b();
        xr xrVar = this.t;
        synchronized (b.f52a) {
            try {
                if (b.c(xrVar)) {
                    b.a(b.c, i);
                } else {
                    al1 al1Var = b.d;
                    if (al1Var != null && xrVar != null && al1Var.f25a.get() == xrVar) {
                        b.a(b.d, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        bl1 b = bl1.b();
        xr xrVar = this.t;
        synchronized (b.f52a) {
            try {
                if (b.c(xrVar)) {
                    b.c = null;
                    if (b.d != null) {
                        b.g();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ViewParent parent = this.i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.i);
        }
    }

    public final void c() {
        bl1 b = bl1.b();
        xr xrVar = this.t;
        synchronized (b.f52a) {
            try {
                if (b.c(xrVar)) {
                    b.f(b.c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z2 = true;
        AccessibilityManager accessibilityManager = this.s;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z2 = false;
        }
        zr zrVar = this.i;
        if (z2) {
            zrVar.post(new vr(this, 2));
            return;
        }
        if (zrVar.getParent() != null) {
            zrVar.setVisibility(0);
        }
        c();
    }

    public final void e() {
        zr zrVar = this.i;
        ViewGroup.LayoutParams layoutParams = zrVar.getLayoutParams();
        boolean z2 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = z;
        if (!z2) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (zrVar.l == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (zrVar.getParent() == null) {
            return;
        }
        int i = this.m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = zrVar.l;
        int i2 = rect.bottom + i;
        int i3 = rect.left + this.n;
        int i4 = rect.right + this.o;
        int i5 = rect.top;
        boolean z3 = (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) ? false : true;
        if (z3) {
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i4;
            marginLayoutParams.topMargin = i5;
            zrVar.requestLayout();
        }
        if ((z3 || this.q != this.p) && Build.VERSION.SDK_INT >= 29 && this.p > 0) {
            ViewGroup.LayoutParams layoutParams2 = zrVar.getLayoutParams();
            if ((layoutParams2 instanceof sz) && (((sz) layoutParams2).f566a instanceof SwipeDismissBehavior)) {
                vr vrVar = this.l;
                zrVar.removeCallbacks(vrVar);
                zrVar.post(vrVar);
            }
        }
    }
}
