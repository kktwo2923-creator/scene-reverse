package a;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.vtools.R;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class p5 extends pm {
    public static final /* synthetic */ int c = 0;
    private Context ctx;
    private final boolean floatingAppBar;
    private int floatingStatusBarTop;
    public so1 themeMode;

    public static final void access$refreshScrollableInsets(p5 p5Var, View view) {
        p5Var.getClass();
        view.post(new vp(view, 19, p5Var));
    }

    public static /* synthetic */ void autoLayout$default(p5 p5Var, Configuration configuration, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: autoLayout");
        }
        if ((i & 1) != 0) {
            configuration = null;
        }
        p5Var.autoLayout(configuration);
    }

    public static /* synthetic */ void excludeFromRecent$default(p5 p5Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: excludeFromRecent");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        p5Var.excludeFromRecent(z);
    }

    public static /* synthetic */ void fullScreen$default(p5 p5Var, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fullScreen");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        p5Var.fullScreen(z);
    }

    public static lx1 h(p5 p5Var, View view, boolean z, View view2, lx1 lx1Var) {
        xk1.A(p5Var, "this$0");
        xk1.A(view, "$mainView");
        xk1.A(view2, "v");
        lv0 f = lx1Var.f364a.f(7);
        xk1.z(f, "insets.getInsets(WindowI…Compat.Type.systemBars())");
        boolean floatingAppBar = p5Var.getFloatingAppBar();
        int i = f.b;
        int i2 = floatingAppBar ? 0 : i;
        if (p5Var.getFloatingAppBar()) {
            p5Var.floatingStatusBarTop = i;
            View findViewById = view.findViewById(R.id.toolbar);
            if (findViewById != null) {
                ViewParent parent = findViewById.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), i, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    if (viewGroup.getTag(R.id.tag_floating_app_bar) == null) {
                        viewGroup.setTag(R.id.tag_floating_app_bar, Boolean.TRUE);
                        p5Var.getWindow().setStatusBarColor(0);
                        rx1 h = qt1.h(p5Var.getWindow().getDecorView());
                        if (h != null) {
                            h.b(p5Var.getThemeMode().b);
                        }
                        TypedArray obtainStyledAttributes = p5Var.obtainStyledAttributes(new int[]{android.R.attr.statusBarColor});
                        try {
                            int color = obtainStyledAttributes.getColor(0, -16777216);
                            obtainStyledAttributes.close();
                            viewGroup.setBackgroundColor(yw.d(color, 179));
                            tb1 tb1Var = new tb1(viewGroup, !p5Var.getThemeMode().b);
                            viewGroup.addOnAttachStateChangeListener(tb1Var.n);
                            if (viewGroup.isAttachedToWindow()) {
                                viewGroup.getViewTreeObserver().addOnPreDrawListener(tb1Var.m);
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                if (obtainStyledAttributes != null) {
                                    try {
                                        obtainStyledAttributes.close();
                                    } catch (Throwable th3) {
                                        xk1.b(th, th3);
                                    }
                                }
                                throw th2;
                            }
                        }
                    }
                }
            }
        }
        int i3 = f.c;
        int i4 = f.f361a;
        int i5 = f.d;
        if (!z) {
            i(view2, i5);
            view2.setPadding(i4, i2, i3, view2.getPaddingBottom());
            int i6 = Build.VERSION.SDK_INT;
            cx1 bx1Var = i6 >= 30 ? new bx1(lx1Var) : i6 >= 29 ? new ax1(lx1Var) : new yw1(lx1Var);
            bx1Var.c(7, lv0.e);
            return bx1Var.b();
        }
        if (o(view2)) {
            p5Var.j(view2, i5);
            view2.setPadding(i4, i2, i3, view2.getPaddingBottom());
        } else {
            view2.setPadding(i4, i2, i3, 0);
        }
        int i7 = Build.VERSION.SDK_INT;
        cx1 bx1Var2 = i7 >= 30 ? new bx1(lx1Var) : i7 >= 29 ? new ax1(lx1Var) : new yw1(lx1Var);
        bx1Var2.c(7, lv0.b(0, 0, 0, i5));
        return bx1Var2.b();
    }

    public static void i(View view, int i) {
        if (view.getTag(R.id.tag_nav_bar_original_padding) == null) {
            view.setTag(R.id.tag_nav_bar_original_padding, Integer.valueOf(view.getPaddingBottom()));
        }
        Object tag = view.getTag(R.id.tag_nav_bar_original_padding);
        xk1.y(tag, "null cannot be cast to non-null type kotlin.Int");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), ((Integer) tag).intValue() + i);
    }

    public static boolean o(View view) {
        return (view instanceof NestedScrollView) || (view instanceof ScrollView) || (view instanceof RecyclerView) || (view instanceof ListView);
    }

    @Override // a.pm, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        xk1.A(context, "newBase");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale != null && xk1.g(locale.getLanguage(), "zh")) {
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
            context = context.createConfigurationContext(configuration);
            xk1.z(context, "context.createConfigurationContext(config)");
        }
        ym1 ym1Var = fe1.d;
        if (mz.z().b()) {
            context = new ug1(context);
        }
        this.ctx = context;
        super.attachBaseContext(context);
    }

    public void autoLayout(Configuration configuration) {
        rx1 h = qt1.h(getWindow().getDecorView());
        if (configuration == null) {
            configuration = getResources().getConfiguration();
        }
        if (getDisplayRatio() <= 1.7777778f || configuration.orientation != 2) {
            if (h != null) {
                h.f528a.y(7);
            }
            if (h != null) {
                h.f528a.y(128);
                return;
            }
            return;
        }
        if (h != null) {
            h.f528a.n(7);
        }
        if (h != null) {
            h.f528a.n(128);
        }
    }

    public final void continueOnBackPressed(a61 a61Var) {
        xk1.A(a61Var, "<this>");
        a61Var.b(false);
        getOnBackPressedDispatcher().b();
        a61Var.b(true);
    }

    public final void excludeFromRecent(boolean z) {
        try {
            Object systemService = getSystemService("activity");
            xk1.y(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            for (ActivityManager.AppTask appTask : ((ActivityManager) systemService).getAppTasks()) {
                if (appTask.getTaskInfo().id == getTaskId()) {
                    appTask.setExcludeFromRecents(z);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void fullScreen(boolean z) {
        rx1 h = qt1.h(getWindow().getDecorView());
        if (z) {
            if (h != null) {
                h.f528a.n(7);
            }
            if (h != null) {
                h.f528a.n(1);
            }
            h51.b.a(this);
            return;
        }
        if (h != null) {
            h.f528a.y(7);
        }
        if (h != null) {
            h.f528a.y(1);
        }
    }

    @Override // android.content.ContextWrapper
    public Context getBaseContext() {
        Context context = this.ctx;
        if (context != null) {
            return context;
        }
        xk1.C1("ctx");
        throw null;
    }

    public final Context getContext() {
        return this;
    }

    public final float getDisplayRatio() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        return i > i2 ? i / i2 : i2 / i;
    }

    public boolean getFloatingAppBar() {
        return this.floatingAppBar;
    }

    @Override // a.pm, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Context context = this.ctx;
        if (context == null) {
            xk1.C1("ctx");
            throw null;
        }
        Resources resources = context.getResources();
        xk1.z(resources, "ctx.resources");
        return resources;
    }

    public final so1 getThemeMode() {
        so1 so1Var = this.themeMode;
        if (so1Var != null) {
            return so1Var;
        }
        xk1.C1("themeMode");
        throw null;
    }

    public final void j(View view, int i) {
        if (o(view)) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).setClipToPadding(false);
            }
            if (getFloatingAppBar() && getFloatingAppBar()) {
                if (view.getTag(R.id.tag_floating_bar_original_top_padding) == null) {
                    view.setTag(R.id.tag_floating_bar_original_top_padding, Integer.valueOf(view.getPaddingTop()));
                }
                Object tag = view.getTag(R.id.tag_floating_bar_original_top_padding);
                xk1.y(tag, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) tag).intValue();
                int paddingLeft = view.getPaddingLeft();
                int i2 = intValue + this.floatingStatusBarTop;
                TypedValue typedValue = new TypedValue();
                view.setPadding(paddingLeft, i2 + (getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics()) : (int) (getResources().getDisplayMetrics().density * 56.0f)), view.getPaddingRight(), view.getPaddingBottom());
            }
            i(view, i);
        }
    }

    public final void k() {
        ViewGroup viewGroup = (ViewGroup) findViewById(android.R.id.content);
        if (viewGroup == null) {
            return;
        }
        co1 co1Var = new co1();
        WeakHashMap weakHashMap = qt1.f501a;
        et1.u(viewGroup, co1Var);
        ct1.c(viewGroup);
        final View childAt = viewGroup.getChildAt(0);
        if (childAt == null || childAt.getFitsSystemWindows()) {
            return;
        }
        final boolean n = n();
        et1.u(childAt, new z51() { // from class: a.m5
            @Override // a.z51
            public final lx1 u(View view, lx1 lx1Var) {
                return p5.h(p5.this, childAt, n, view, lx1Var);
            }
        });
        if (n) {
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                viewGroup2.setOnHierarchyChangeListener(new n5(this, childAt));
            }
            childAt.post(new vp(childAt, 19, this));
        }
        ct1.c(childAt);
    }

    public final void l() {
        boolean n = n();
        if (n) {
            getWindow().setNavigationBarColor(0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(!n);
        }
        rx1 h = qt1.h(getWindow().getDecorView());
        if (h == null) {
            return;
        }
        h.a(getThemeMode().b);
    }

    public final void m(View view) {
        if (o(view)) {
            if (view.getTag(R.id.tag_nav_bar_scrollable) == null) {
                view.setTag(R.id.tag_nav_bar_scrollable, Boolean.TRUE);
                l6 l6Var = new l6(this);
                WeakHashMap weakHashMap = qt1.f501a;
                et1.u(view, l6Var);
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                xk1.z(childAt, "view.getChildAt(i)");
                m(childAt);
            }
        }
    }

    public final boolean n() {
        int identifier;
        return Build.VERSION.SDK_INT >= 29 && (identifier = getResources().getIdentifier("config_navBarInteractionMode", "integer", "android")) > 0 && getResources().getInteger(identifier) == 2;
    }

    @Override // a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        setThemeMode(to1.e(this));
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public void onCreate(Bundle bundle) {
        ym1 ym1Var = fe1.d;
        if (mz.z().b()) {
            LayoutInflater layoutInflater = getLayoutInflater();
            xk1.z(layoutInflater, "activity.layoutInflater");
            layoutInflater.setFactory2(new vx0(this, mz.z()));
        }
        super.onCreate(bundle);
        setThemeMode(to1.e(this));
        l();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        ym1 ym1Var = fe1.d;
        if (mz.z().b()) {
            LayoutInflater layoutInflater = getLayoutInflater();
            xk1.z(layoutInflater, "activity.layoutInflater");
            layoutInflater.setFactory2(new vx0(this, mz.z()));
        }
        super.onCreate(bundle, persistableBundle);
        setThemeMode(to1.e(this));
        l();
    }

    @Override // a.pm, a.xm0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LinkedHashMap linkedHashMap = bt.h;
        linkedHashMap.remove(Integer.valueOf(hashCode()));
        if (!linkedHashMap.isEmpty()) {
            LruCache lruCache = bt.g;
            Collection values = linkedHashMap.values();
            xk1.z(values, "wallpaperStack.values");
            bt.f = (Bitmap) lruCache.get(ww.C2(values));
        }
        if (isTaskRoot()) {
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "basic")) {
                return;
            }
            q30.K0(q30.b(za0.b), null, new o5(this, null), 3);
        }
    }

    @Override // a.xm0, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public final void setBackArrow() {
        View findViewById = findViewById(R.id.toolbar);
        xk1.y(findViewById, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar");
        Toolbar toolbar = (Toolbar) findViewById;
        setSupportActionBar(toolbar);
        f1 supportActionBar = getSupportActionBar();
        xk1.x(supportActionBar);
        supportActionBar.n();
        f1 supportActionBar2 = getSupportActionBar();
        xk1.x(supportActionBar2);
        supportActionBar2.m(true);
        toolbar.setNavigationOnClickListener(new mw(20, this));
    }

    @Override // a.pm, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        super.setContentView(i);
        k();
    }

    @Override // a.pm, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        k();
    }

    @Override // a.pm, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        xk1.A(view, "view");
        super.setContentView(view, layoutParams);
        k();
    }

    public final void setThemeMode(so1 so1Var) {
        xk1.A(so1Var, "<set-?>");
        this.themeMode = so1Var;
    }
}
