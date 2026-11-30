package a;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import com.omarea.krscript.model.ShellHandlerBase;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class nn extends an implements m21, LayoutInflater.Factory2 {
    public static final sk1 j0 = new sk1();
    public static final int[] k0 = {R.attr.windowBackground};
    public static final boolean l0 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean m0 = true;
    public boolean B;
    public ViewGroup C;
    public TextView D;
    public View E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public mn[] N;
    public mn O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public Configuration T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public in Y;
    public in Z;
    public boolean a0;
    public int b0;
    public boolean d0;
    public Rect e0;
    public Rect f0;
    public ip g0;
    public OnBackInvokedDispatcher h0;
    public OnBackInvokedCallback i0;
    public final Object l;
    public final Context m;
    public Window n;
    public hn o;
    public final tm p;
    public f1 q;
    public mm1 r;
    public CharSequence s;
    public r30 t;
    public cn u;
    public cn v;
    public q2 w;
    public ActionBarContextView x;
    public PopupWindow y;
    public bn z;
    public av1 A = null;
    public final bn c0 = new bn(this, 0);

    public nn(Context context, Window window, tm tmVar, Object obj) {
        pm pmVar;
        this.U = -100;
        this.m = context;
        this.p = tmVar;
        this.l = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof pm)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    pmVar = (pm) context;
                    break;
                }
            }
            pmVar = null;
            if (pmVar != null) {
                this.U = ((nn) pmVar.getDelegate()).U;
            }
        }
        if (this.U == -100) {
            sk1 sk1Var = j0;
            Integer num = (Integer) sk1Var.getOrDefault(this.l.getClass().getName(), null);
            if (num != null) {
                this.U = num.intValue();
                sk1Var.remove(this.l.getClass().getName());
            }
        }
        if (window != null) {
            q(window);
        }
        qn.d();
    }

    public static g01 s(Context context) {
        g01 g01Var;
        g01 g01Var2;
        if (Build.VERSION.SDK_INT >= 33 || (g01Var = an.e) == null) {
            return null;
        }
        g01 b = fn.b(context.getApplicationContext().getResources().getConfiguration());
        h01 h01Var = g01Var.f168a;
        if (((i01) h01Var).f232a.isEmpty()) {
            g01Var2 = g01.b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < ((i01) b.f168a).f232a.size() + ((i01) h01Var).f232a.size()) {
                Locale locale = i < ((i01) h01Var).f232a.size() ? ((i01) h01Var).f232a.get(i) : ((i01) b.f168a).f232a.get(i - ((i01) h01Var).f232a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            g01Var2 = new g01(new i01(f01.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return ((i01) g01Var2.f168a).f232a.isEmpty() ? b : g01Var2;
    }

    public static Configuration w(Context context, int i, g01 g01Var, Configuration configuration, boolean z) {
        int i2 = i != 1 ? i != 2 ? z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (g01Var != null) {
            fn.d(configuration2, g01Var);
        }
        return configuration2;
    }

    public final void A() {
        if (this.n == null) {
            Object obj = this.l;
            if (obj instanceof Activity) {
                q(((Activity) obj).getWindow());
            }
        }
        if (this.n == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final kn B(Context context) {
        if (this.Y == null) {
            if (ql.g == null) {
                Context applicationContext = context.getApplicationContext();
                ql.g = new ql(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Y = new in(this, ql.g);
        }
        return this.Y;
    }

    public final mn C(int i) {
        mn[] mnVarArr = this.N;
        if (mnVarArr == null || mnVarArr.length <= i) {
            mn[] mnVarArr2 = new mn[i + 1];
            if (mnVarArr != null) {
                System.arraycopy(mnVarArr, 0, mnVarArr2, 0, mnVarArr.length);
            }
            this.N = mnVarArr2;
            mnVarArr = mnVarArr2;
        }
        mn mnVar = mnVarArr[i];
        if (mnVar != null) {
            return mnVar;
        }
        mn mnVar2 = new mn();
        mnVar2.f384a = i;
        mnVar2.n = false;
        mnVarArr[i] = mnVar2;
        return mnVar2;
    }

    public final void D() {
        z();
        if (this.H && this.q == null) {
            Object obj = this.l;
            if (obj instanceof Activity) {
                this.q = new mw1((Activity) obj, this.I);
            } else if (obj instanceof Dialog) {
                this.q = new mw1((Dialog) obj);
            }
            f1 f1Var = this.q;
            if (f1Var != null) {
                f1Var.l(this.d0);
            }
        }
    }

    public final void E(int i) {
        this.b0 = (1 << i) | this.b0;
        if (this.a0) {
            return;
        }
        View decorView = this.n.getDecorView();
        WeakHashMap weakHashMap = qt1.f501a;
        ys1.m(decorView, this.c0);
        this.a0 = true;
    }

    public final int F(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return B(context).d();
            }
            if (i != 1 && i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                }
                if (this.Z == null) {
                    this.Z = new in(this, context);
                }
                return this.Z.d();
            }
        }
        return i;
    }

    public final boolean G() {
        boolean z = this.P;
        this.P = false;
        mn C = C(0);
        if (C.m) {
            if (!z) {
                v(C, true);
            }
            return true;
        }
        q2 q2Var = this.w;
        if (q2Var != null) {
            q2Var.a();
            return true;
        }
        D();
        f1 f1Var = this.q;
        return f1Var != null && f1Var.b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0173, code lost:
    
        if (r3.h.getCount() > 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0153, code lost:
    
        if (r3 != null) goto L77;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(mn mnVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (mnVar.m || this.S) {
            return;
        }
        int i2 = mnVar.f384a;
        Context context = this.m;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.n.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, mnVar.h)) {
            v(mnVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !J(mnVar, keyEvent)) {
            return;
        }
        ln lnVar = mnVar.e;
        if (lnVar == null || mnVar.n) {
            if (lnVar == null) {
                D();
                f1 f1Var = this.q;
                Context e = f1Var != null ? f1Var.e() : null;
                if (e != null) {
                    context = e;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme newTheme = context.getResources().newTheme();
                newTheme.setTo(context.getTheme());
                newTheme.resolveAttribute(com.omarea.vtools.R.attr.actionBarPopupTheme, typedValue, true);
                int i3 = typedValue.resourceId;
                if (i3 != 0) {
                    newTheme.applyStyle(i3, true);
                }
                newTheme.resolveAttribute(com.omarea.vtools.R.attr.panelMenuListTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    newTheme.applyStyle(i4, true);
                } else {
                    newTheme.applyStyle(com.omarea.vtools.R.style.Theme_AppCompat_CompactMenu, true);
                }
                jz jzVar = new jz(context, 0);
                jzVar.getTheme().setTo(newTheme);
                mnVar.j = jzVar;
                TypedArray obtainStyledAttributes = jzVar.obtainStyledAttributes(mb1.j);
                mnVar.b = obtainStyledAttributes.getResourceId(86, 0);
                mnVar.d = obtainStyledAttributes.getResourceId(1, 0);
                obtainStyledAttributes.recycle();
                mnVar.e = new ln(this, mnVar.j);
                mnVar.c = 81;
            } else if (mnVar.n && lnVar.getChildCount() > 0) {
                mnVar.e.removeAllViews();
            }
            View view = mnVar.g;
            if (view == null) {
                if (mnVar.h != null) {
                    if (this.v == null) {
                        this.v = new cn(this, 5);
                    }
                    cn cnVar = this.v;
                    if (mnVar.i == null) {
                        mz0 mz0Var = new mz0(mnVar.j);
                        mnVar.i = mz0Var;
                        mz0Var.g = cnVar;
                        o21 o21Var = mnVar.h;
                        o21Var.b(mz0Var, o21Var.f430a);
                    }
                    mz0 mz0Var2 = mnVar.i;
                    ln lnVar2 = mnVar.e;
                    if (mz0Var2.f == null) {
                        mz0Var2.f = (ExpandedMenuView) mz0Var2.d.inflate(com.omarea.vtools.R.layout.abc_expanded_menu_layout, (ViewGroup) lnVar2, false);
                        if (mz0Var2.h == null) {
                            mz0Var2.h = new lz0(mz0Var2);
                        }
                        mz0Var2.f.setAdapter((ListAdapter) mz0Var2.h);
                        mz0Var2.f.setOnItemClickListener(mz0Var2);
                    }
                    ExpandedMenuView expandedMenuView = mz0Var2.f;
                    mnVar.f = expandedMenuView;
                }
                mnVar.n = true;
                return;
            }
            mnVar.f = view;
            if (mnVar.f != null) {
                if (mnVar.g == null) {
                    mz0 mz0Var3 = mnVar.i;
                    if (mz0Var3.h == null) {
                        mz0Var3.h = new lz0(mz0Var3);
                    }
                }
                ViewGroup.LayoutParams layoutParams2 = mnVar.f.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                mnVar.e.setBackgroundResource(mnVar.b);
                ViewParent parent = mnVar.f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(mnVar.f);
                }
                mnVar.e.addView(mnVar.f, layoutParams2);
                if (!mnVar.f.hasFocus()) {
                    mnVar.f.requestFocus();
                }
            }
            mnVar.n = true;
            return;
        }
        View view2 = mnVar.g;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null && layoutParams.width == -1) {
            i = -1;
            mnVar.l = false;
            WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams3.gravity = mnVar.c;
            layoutParams3.windowAnimations = mnVar.d;
            windowManager.addView(mnVar.e, layoutParams3);
            mnVar.m = true;
            if (i2 != 0) {
                L();
                return;
            }
            return;
        }
        i = -2;
        mnVar.l = false;
        WindowManager.LayoutParams layoutParams32 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
        layoutParams32.gravity = mnVar.c;
        layoutParams32.windowAnimations = mnVar.d;
        windowManager.addView(mnVar.e, layoutParams32);
        mnVar.m = true;
        if (i2 != 0) {
        }
    }

    public final boolean I(mn mnVar, int i, KeyEvent keyEvent) {
        o21 o21Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((mnVar.k || J(mnVar, keyEvent)) && (o21Var = mnVar.h) != null) {
            return o21Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    public final boolean J(mn mnVar, KeyEvent keyEvent) {
        r30 r30Var;
        r30 r30Var2;
        Resources.Theme theme;
        r30 r30Var3;
        r30 r30Var4;
        if (this.S) {
            return false;
        }
        if (mnVar.k) {
            return true;
        }
        mn mnVar2 = this.O;
        if (mnVar2 != null && mnVar2 != mnVar) {
            v(mnVar2, false);
        }
        Window.Callback callback = this.n.getCallback();
        int i = mnVar.f384a;
        if (callback != null) {
            mnVar.g = callback.onCreatePanelView(i);
        }
        boolean z = i == 0 || i == 108;
        if (z && (r30Var4 = this.t) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) r30Var4;
            actionBarOverlayLayout.k();
            ((fq1) actionBarOverlayLayout.g).l = true;
        }
        if (mnVar.g == null && (!z || !(this.q instanceof eq1))) {
            o21 o21Var = mnVar.h;
            if (o21Var == null || mnVar.o) {
                if (o21Var == null) {
                    Context context = this.m;
                    if ((i == 0 || i == 108) && this.t != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(com.omarea.vtools.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(com.omarea.vtools.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme2.resolveAttribute(com.omarea.vtools.R.attr.actionBarWidgetTheme, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            jz jzVar = new jz(context, 0);
                            jzVar.getTheme().setTo(theme);
                            context = jzVar;
                        }
                    }
                    o21 o21Var2 = new o21(context);
                    o21Var2.e = this;
                    o21 o21Var3 = mnVar.h;
                    if (o21Var2 != o21Var3) {
                        if (o21Var3 != null) {
                            o21Var3.r(mnVar.i);
                        }
                        mnVar.h = o21Var2;
                        mz0 mz0Var = mnVar.i;
                        if (mz0Var != null) {
                            o21Var2.b(mz0Var, o21Var2.f430a);
                        }
                    }
                    if (mnVar.h == null) {
                        return false;
                    }
                }
                if (z && (r30Var2 = this.t) != null) {
                    if (this.u == null) {
                        this.u = new cn(this, 4);
                    }
                    ((ActionBarOverlayLayout) r30Var2).l(mnVar.h, this.u);
                }
                mnVar.h.x();
                if (!callback.onCreatePanelMenu(i, mnVar.h)) {
                    o21 o21Var4 = mnVar.h;
                    if (o21Var4 != null) {
                        if (o21Var4 != null) {
                            o21Var4.r(mnVar.i);
                        }
                        mnVar.h = null;
                    }
                    if (z && (r30Var = this.t) != null) {
                        ((ActionBarOverlayLayout) r30Var).l(null, this.u);
                    }
                    return false;
                }
                mnVar.o = false;
            }
            mnVar.h.x();
            Bundle bundle = mnVar.p;
            if (bundle != null) {
                mnVar.h.s(bundle);
                mnVar.p = null;
            }
            if (!callback.onPreparePanel(0, mnVar.g, mnVar.h)) {
                if (z && (r30Var3 = this.t) != null) {
                    ((ActionBarOverlayLayout) r30Var3).l(null, this.u);
                }
                mnVar.h.w();
                return false;
            }
            mnVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            mnVar.h.w();
        }
        mnVar.k = true;
        mnVar.l = false;
        this.O = mnVar;
        return true;
    }

    public final void K() {
        if (this.B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void L() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.h0 != null && (C(0).m || this.w != null)) {
                z = true;
            }
            if (z && this.i0 == null) {
                this.i0 = gn.b(this.h0, this);
            } else {
                if (z || (onBackInvokedCallback = this.i0) == null) {
                    return;
                }
                gn.c(this.h0, onBackInvokedCallback);
            }
        }
    }

    public final int M(lx1 lx1Var, Rect rect) {
        boolean z;
        boolean z2;
        int a2;
        int d = lx1Var != null ? lx1Var.d() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.x;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.x.getLayoutParams();
            if (this.x.isShown()) {
                if (this.e0 == null) {
                    this.e0 = new Rect();
                    this.f0 = new Rect();
                }
                Rect rect2 = this.e0;
                Rect rect3 = this.f0;
                if (lx1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(lx1Var.b(), lx1Var.d(), lx1Var.c(), lx1Var.a());
                }
                ViewGroup viewGroup = this.C;
                Method method = hv1.f225a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect2, rect3);
                    } catch (Exception e) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
                    }
                }
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                ViewGroup viewGroup2 = this.C;
                WeakHashMap weakHashMap = qt1.f501a;
                lx1 a3 = ft1.a(viewGroup2);
                int b = a3 == null ? 0 : a3.b();
                int c = a3 == null ? 0 : a3.c();
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                Context context = this.m;
                if (i <= 0 || this.E != null) {
                    View view = this.E;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c;
                            this.E.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(context);
                    this.E = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c;
                    this.C.addView(this.E, -1, layoutParams);
                }
                View view3 = this.E;
                r5 = view3 != null;
                if (r5 && view3.getVisibility() != 0) {
                    View view4 = this.E;
                    if ((ys1.g(view4) & 8192) != 0) {
                        Object obj = gz.f201a;
                        a2 = fz.a(context, com.omarea.vtools.R.color.abc_decor_view_status_guard_light);
                    } else {
                        Object obj2 = gz.f201a;
                        a2 = fz.a(context, com.omarea.vtools.R.color.abc_decor_view_status_guard);
                    }
                    view4.setBackgroundColor(a2);
                }
                if (!this.J && r5) {
                    d = 0;
                }
                z = r5;
                r5 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r5 = false;
            }
            if (r5) {
                this.x.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.E;
        if (view5 != null) {
            view5.setVisibility(z ? 0 : 8);
        }
        return d;
    }

    @Override // a.an
    public final void a() {
        LayoutInflater from = LayoutInflater.from(this.m);
        if (from.getFactory() == null) {
            from.setFactory2(this);
        } else {
            if (from.getFactory2() instanceof nn) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // a.an
    public final void b() {
        if (this.q != null) {
            D();
            if (this.q.f()) {
                return;
            }
            E(0);
        }
    }

    @Override // a.an
    public final void d() {
        String str;
        this.Q = true;
        p(false, true);
        A();
        Object obj = this.l;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    str = q30.g0(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                str = null;
            }
            if (str != null) {
                f1 f1Var = this.q;
                if (f1Var == null) {
                    this.d0 = true;
                } else {
                    f1Var.l(true);
                }
            }
            synchronized (an.j) {
                an.h(this);
                an.i.add(new WeakReference(this));
            }
        }
        this.T = new Configuration(this.m.getResources().getConfiguration());
        this.R = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // a.an
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        f1 f1Var;
        in inVar;
        in inVar2;
        if (this.l instanceof Activity) {
            synchronized (an.j) {
                an.h(this);
            }
        }
        if (this.a0) {
            this.n.getDecorView().removeCallbacks(this.c0);
        }
        this.S = true;
        if (this.U != -100) {
            Object obj = this.l;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                j0.put(this.l.getClass().getName(), Integer.valueOf(this.U));
                f1Var = this.q;
                if (f1Var != null) {
                    f1Var.h();
                }
                inVar = this.Y;
                if (inVar != null) {
                    inVar.a();
                }
                inVar2 = this.Z;
                if (inVar2 == null) {
                    inVar2.a();
                    return;
                }
                return;
            }
        }
        j0.remove(this.l.getClass().getName());
        f1Var = this.q;
        if (f1Var != null) {
        }
        inVar = this.Y;
        if (inVar != null) {
        }
        inVar2 = this.Z;
        if (inVar2 == null) {
        }
    }

    @Override // a.an
    public final void f() {
        D();
        f1 f1Var = this.q;
        if (f1Var != null) {
            f1Var.o(true);
        }
    }

    @Override // a.m21
    public final boolean g(o21 o21Var, MenuItem menuItem) {
        mn mnVar;
        Window.Callback callback = this.n.getCallback();
        if (callback != null && !this.S) {
            o21 k = o21Var.k();
            mn[] mnVarArr = this.N;
            int length = mnVarArr != null ? mnVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    mnVar = mnVarArr[i];
                    if (mnVar != null && mnVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    mnVar = null;
                    break;
                }
            }
            if (mnVar != null) {
                return callback.onMenuItemSelected(mnVar.f384a, menuItem);
            }
        }
        return false;
    }

    @Override // a.an
    public final boolean i(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.L && i == 108) {
            return false;
        }
        if (this.H && i == 1) {
            this.H = false;
        }
        if (i == 1) {
            K();
            this.L = true;
            return true;
        }
        if (i == 2) {
            K();
            this.F = true;
            return true;
        }
        if (i == 5) {
            K();
            this.G = true;
            return true;
        }
        if (i == 10) {
            K();
            this.J = true;
            return true;
        }
        if (i == 108) {
            K();
            this.H = true;
            return true;
        }
        if (i != 109) {
            return this.n.requestFeature(i);
        }
        K();
        this.I = true;
        return true;
    }

    @Override // a.an
    public final void j(int i) {
        z();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.m).inflate(i, viewGroup);
        this.o.a(this.n.getCallback());
    }

    @Override // a.an
    public final void k(View view) {
        z();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.o.a(this.n.getCallback());
    }

    @Override // a.an
    public final void l(View view, ViewGroup.LayoutParams layoutParams) {
        z();
        ViewGroup viewGroup = (ViewGroup) this.C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.o.a(this.n.getCallback());
    }

    @Override // a.an
    public final void n(CharSequence charSequence) {
        this.s = charSequence;
        r30 r30Var = this.t;
        if (r30Var != null) {
            r30Var.setWindowTitle(charSequence);
            return;
        }
        f1 f1Var = this.q;
        if (f1Var != null) {
            f1Var.p(charSequence);
            return;
        }
        TextView textView = this.D;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0174  */
    @Override // a.an
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final q2 o(p2 p2Var) {
        q2 q2Var;
        boolean z;
        ViewGroup viewGroup;
        q2 q2Var2;
        if (p2Var == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        q2 q2Var3 = this.w;
        if (q2Var3 != null) {
            q2Var3.a();
        }
        en enVar = new en(this, p2Var);
        D();
        f1 f1Var = this.q;
        tm tmVar = this.p;
        if (f1Var != null) {
            q2 q = f1Var.q(enVar);
            this.w = q;
            if (q != null && tmVar != null) {
                tmVar.onSupportActionModeStarted(q);
            }
        }
        if (this.w == null) {
            av1 av1Var = this.A;
            if (av1Var != null) {
                av1Var.b();
            }
            q2 q2Var4 = this.w;
            if (q2Var4 != null) {
                q2Var4.a();
            }
            if (tmVar != null && !this.S) {
                try {
                    q2Var = tmVar.onWindowStartingSupportActionMode(enVar);
                } catch (AbstractMethodError unused) {
                }
                if (q2Var == null) {
                    this.w = q2Var;
                } else {
                    int i = 1;
                    if (this.x == null) {
                        boolean z2 = this.K;
                        Context context = this.m;
                        if (z2) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.omarea.vtools.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                Resources.Theme newTheme = context.getResources().newTheme();
                                newTheme.setTo(theme);
                                newTheme.applyStyle(typedValue.resourceId, true);
                                jz jzVar = new jz(context, 0);
                                jzVar.getTheme().setTo(newTheme);
                                context = jzVar;
                            }
                            this.x = new ActionBarContextView(context, null);
                            PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.omarea.vtools.R.attr.actionModePopupWindowStyle);
                            this.y = popupWindow;
                            v81.d(popupWindow, 2);
                            this.y.setContentView(this.x);
                            this.y.setWidth(-1);
                            context.getTheme().resolveAttribute(com.omarea.vtools.R.attr.actionBarSize, typedValue, true);
                            this.x.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                            this.y.setHeight(-2);
                            this.z = new bn(this, i);
                        } else {
                            ViewStubCompat viewStubCompat = (ViewStubCompat) this.C.findViewById(com.omarea.vtools.R.id.action_mode_bar_stub);
                            if (viewStubCompat != null) {
                                D();
                                f1 f1Var2 = this.q;
                                Context e = f1Var2 != null ? f1Var2.e() : null;
                                if (e != null) {
                                    context = e;
                                }
                                viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                                this.x = (ActionBarContextView) viewStubCompat.a();
                            }
                        }
                    }
                    if (this.x != null) {
                        av1 av1Var2 = this.A;
                        if (av1Var2 != null) {
                            av1Var2.b();
                        }
                        this.x.e();
                        Context context2 = this.x.getContext();
                        ActionBarContextView actionBarContextView = this.x;
                        rl1 rl1Var = new rl1();
                        rl1Var.e = context2;
                        rl1Var.f = actionBarContextView;
                        rl1Var.g = enVar;
                        o21 o21Var = new o21(actionBarContextView.getContext());
                        o21Var.l = 1;
                        rl1Var.j = o21Var;
                        o21Var.e = rl1Var;
                        if (enVar.c.f(rl1Var, o21Var)) {
                            rl1Var.h();
                            this.x.c(rl1Var);
                            this.w = rl1Var;
                            if (this.B && (viewGroup = this.C) != null) {
                                WeakHashMap weakHashMap = qt1.f501a;
                                if (bt1.c(viewGroup)) {
                                    z = true;
                                    if (z) {
                                        this.x.setAlpha(1.0f);
                                        this.x.setVisibility(0);
                                        if (this.x.getParent() instanceof View) {
                                            View view = (View) this.x.getParent();
                                            WeakHashMap weakHashMap2 = qt1.f501a;
                                            ct1.c(view);
                                        }
                                    } else {
                                        this.x.setAlpha(0.0f);
                                        av1 a2 = qt1.a(this.x);
                                        a2.a(1.0f);
                                        this.A = a2;
                                        a2.d(new dn(i, this));
                                    }
                                    if (this.y != null) {
                                        this.n.getDecorView().post(this.z);
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                            }
                            if (this.y != null) {
                            }
                        } else {
                            this.w = null;
                        }
                    }
                }
                q2Var2 = this.w;
                if (q2Var2 != null && tmVar != null) {
                    tmVar.onSupportActionModeStarted(q2Var2);
                }
                L();
                this.w = this.w;
            }
            q2Var = null;
            if (q2Var == null) {
            }
            q2Var2 = this.w;
            if (q2Var2 != null) {
                tmVar.onSupportActionModeStarted(q2Var2);
            }
            L();
            this.w = this.w;
        }
        L();
        return this.w;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x010d, code lost:
    
        if (r10.equals("ImageButton") == false) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View view2;
        if (this.g0 == null) {
            int[] iArr = mb1.j;
            Context context2 = this.m;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.g0 = new ip();
            } else {
                try {
                    this.g0 = (ip) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.g0 = new ip();
                }
            }
        }
        ip ipVar = this.g0;
        int i = ks1.f327a;
        ipVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mb1.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context jzVar = (resourceId == 0 || ((context instanceof jz) && ((jz) context).f298a == resourceId)) ? context : new jz(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        View view3 = null;
        switch (c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                view2 = new ao(jzVar, attributeSet);
                break;
            case 1:
                view2 = new vm(jzVar, attributeSet);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                view2 = new wn(jzVar, attributeSet);
                break;
            case 3:
                yo e = ipVar.e(jzVar, attributeSet);
                ipVar.g(e, str);
                view2 = e;
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                view2 = new un(jzVar, attributeSet, com.omarea.vtools.R.attr.imageButtonStyle);
                break;
            case 5:
                view2 = new co(jzVar, attributeSet);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                view2 = new no(jzVar, attributeSet);
                break;
            case 7:
                zn d = ipVar.d(jzVar, attributeSet);
                ipVar.g(d, str);
                view2 = d;
                break;
            case '\b':
                view2 = new gp(jzVar, attributeSet);
                break;
            case '\t':
                view2 = new AppCompatImageView(jzVar, attributeSet);
                break;
            case '\n':
                qm a2 = ipVar.a(jzVar, attributeSet);
                ipVar.g(a2, str);
                view2 = a2;
                break;
            case 11:
                um c2 = ipVar.c(jzVar, attributeSet);
                ipVar.g(c2, str);
                view2 = c2;
                break;
            case '\f':
                view2 = new AppCompatEditText(jzVar, attributeSet);
                break;
            case '\r':
                sm b = ipVar.b(jzVar, attributeSet);
                ipVar.g(b, str);
                view2 = b;
                break;
            default:
                view2 = null;
                break;
        }
        if (view2 == null && context != jzVar) {
            Object[] objArr = ipVar.f253a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = jzVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = ip.g;
                        if (i2 < 3) {
                            View f = ipVar.f(jzVar, str, strArr[i2]);
                            if (f != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view3 = f;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View f2 = ipVar.f(jzVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view3 = f2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            view2 = view3;
        }
        if (view2 != null) {
            Context context3 = view2.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = qt1.f501a;
                if (xs1.a(view2)) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, ip.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        view2.setOnClickListener(new hp(view2, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = jzVar.obtainStyledAttributes(attributeSet, ip.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = qt1.f501a;
                    new us1(com.omarea.vtools.R.id.tag_accessibility_heading, 3).b(view2, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = jzVar.obtainStyledAttributes(attributeSet, ip.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    qt1.p(view2, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = jzVar.obtainStyledAttributes(attributeSet, ip.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = qt1.f501a;
                    new us1(com.omarea.vtools.R.id.tag_screen_reader_focusable, 0).b(view2, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return view2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0168 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(boolean z, boolean z2) {
        int i;
        Configuration configuration;
        g01 b;
        int i2;
        boolean z3;
        Activity activity;
        if (this.S) {
            return false;
        }
        int i3 = this.U;
        if (i3 == -100) {
            i3 = an.d;
        }
        Context context = this.m;
        int F = F(context, i3);
        int i4 = Build.VERSION.SDK_INT;
        g01 s = i4 < 33 ? s(context) : null;
        if (!z2 && s != null) {
            s = fn.b(context.getResources().getConfiguration());
        }
        Configuration w = w(context, F, s, null, false);
        boolean z4 = this.X;
        boolean z5 = true;
        Object obj = this.l;
        if (!z4 && (obj instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i = 0;
                configuration = this.T;
                if (configuration == null) {
                    configuration = context.getResources().getConfiguration();
                }
                int i5 = configuration.uiMode & 48;
                int i6 = w.uiMode & 48;
                g01 b2 = fn.b(configuration);
                b = s != null ? null : fn.b(w);
                i2 = i5 == i6 ? 512 : 0;
                if (b != null && !b2.equals(b)) {
                    i2 |= 8196;
                }
                if (((~i) & i2) != 0 && z && this.Q && ((l0 || this.R) && (obj instanceof Activity))) {
                    activity = (Activity) obj;
                    if (!activity.isChild()) {
                        int i7 = m6.b;
                        if (Build.VERSION.SDK_INT >= 28) {
                            activity.recreate();
                        } else {
                            new Handler(activity.getMainLooper()).post(new f6(activity, r1));
                        }
                        z3 = true;
                        if (!z3 || i2 == 0) {
                            z5 = z3;
                        } else {
                            r1 = (i2 & i) == i2 ? 1 : 0;
                            Resources resources = context.getResources();
                            Configuration configuration2 = new Configuration(resources.getConfiguration());
                            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i6;
                            if (b != null) {
                                fn.d(configuration2, b);
                            }
                            resources.updateConfiguration(configuration2, null);
                            int i8 = this.V;
                            if (i8 != 0) {
                                context.setTheme(i8);
                                context.getTheme().applyStyle(this.V, true);
                            }
                            if (r1 != 0 && (obj instanceof Activity)) {
                                Activity activity2 = (Activity) obj;
                                if (activity2 instanceof ly0) {
                                    if (((androidx.lifecycle.a) ((ly0) activity2).getLifecycle()).d.compareTo(ey0.e) >= 0) {
                                        activity2.onConfigurationChanged(configuration2);
                                    }
                                } else if (this.R && !this.S) {
                                    activity2.onConfigurationChanged(configuration2);
                                }
                            }
                        }
                        if (z5 && (obj instanceof pm)) {
                            if ((i2 & 512) != 0) {
                                ((pm) obj).onNightModeChanged(F);
                            }
                            if ((i2 & 4) != 0) {
                                ((pm) obj).onLocalesChanged(s);
                            }
                        }
                        if (z5 && b != null) {
                            fn.c(fn.b(context.getResources().getConfiguration()));
                        }
                        if (i3 == 0) {
                            B(context).g();
                        } else {
                            in inVar = this.Y;
                            if (inVar != null) {
                                inVar.a();
                            }
                        }
                        if (i3 == 3) {
                            if (this.Z == null) {
                                this.Z = new in(this, context);
                            }
                            this.Z.g();
                        } else {
                            in inVar2 = this.Z;
                            if (inVar2 != null) {
                                inVar2.a();
                            }
                        }
                        return z5;
                    }
                }
                z3 = false;
                if (z3) {
                }
                z5 = z3;
                if (z5) {
                    if ((i2 & 512) != 0) {
                    }
                    if ((i2 & 4) != 0) {
                    }
                }
                if (z5) {
                    fn.c(fn.b(context.getResources().getConfiguration()));
                }
                if (i3 == 0) {
                }
                if (i3 == 3) {
                }
                return z5;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i4 >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.W = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e);
                this.W = 0;
            }
        }
        this.X = true;
        i = this.W;
        configuration = this.T;
        if (configuration == null) {
        }
        int i52 = configuration.uiMode & 48;
        int i62 = w.uiMode & 48;
        g01 b22 = fn.b(configuration);
        if (s != null) {
        }
        if (i52 == i62) {
        }
        if (b != null) {
            i2 |= 8196;
        }
        if (((~i) & i2) != 0) {
            activity = (Activity) obj;
            if (!activity.isChild()) {
            }
        }
        z3 = false;
        if (z3) {
        }
        z5 = z3;
        if (z5) {
        }
        if (z5) {
        }
        if (i3 == 0) {
        }
        if (i3 == 3) {
        }
        return z5;
    }

    public final void q(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.n != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof hn) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        hn hnVar = new hn(this, callback);
        this.o = hnVar;
        window.setCallback(hnVar);
        int[] iArr = k0;
        Context context = this.m;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            qn a2 = qn.a();
            synchronized (a2) {
                drawable = a2.f495a.e(resourceId, context, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.n = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.h0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.i0) != null) {
            gn.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.i0 = null;
        }
        Object obj = this.l;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.h0 = gn.a(activity);
                L();
            }
        }
        this.h0 = null;
        L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6.k() != false) goto L20;
     */
    @Override // a.m21
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(o21 o21Var) {
        ActionMenuView actionMenuView;
        l2 l2Var;
        r30 r30Var = this.t;
        if (r30Var != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) r30Var;
            actionBarOverlayLayout.k();
            Toolbar toolbar = ((fq1) actionBarOverlayLayout.g).f160a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.c) != null && actionMenuView.u) {
                if (ViewConfiguration.get(this.m).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.t;
                    actionBarOverlayLayout2.k();
                    ActionMenuView actionMenuView2 = ((fq1) actionBarOverlayLayout2.g).f160a.c;
                    if (actionMenuView2 != null) {
                        l2 l2Var2 = actionMenuView2.v;
                        if (l2Var2 != null) {
                            if (l2Var2.w == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.n.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.t;
                actionBarOverlayLayout3.k();
                if (((fq1) actionBarOverlayLayout3.g).f160a.q()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.t;
                    actionBarOverlayLayout4.k();
                    ActionMenuView actionMenuView3 = ((fq1) actionBarOverlayLayout4.g).f160a.c;
                    if (actionMenuView3 != null && (l2Var = actionMenuView3.v) != null) {
                        l2Var.f();
                    }
                    if (this.S) {
                        return;
                    }
                    callback.onPanelClosed(108, C(0).h);
                    return;
                }
                if (callback == null || this.S) {
                    return;
                }
                if (this.a0 && (1 & this.b0) != 0) {
                    View decorView = this.n.getDecorView();
                    bn bnVar = this.c0;
                    decorView.removeCallbacks(bnVar);
                    bnVar.run();
                }
                mn C = C(0);
                o21 o21Var2 = C.h;
                if (o21Var2 == null || C.o || !callback.onPreparePanel(0, C.g, o21Var2)) {
                    return;
                }
                callback.onMenuOpened(108, C.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) this.t;
                actionBarOverlayLayout5.k();
                ((fq1) actionBarOverlayLayout5.g).f160a.w();
                return;
            }
        }
        mn C2 = C(0);
        C2.n = true;
        v(C2, false);
        H(C2, null);
    }

    public final void t(int i, mn mnVar, o21 o21Var) {
        if (o21Var == null) {
            if (mnVar == null && i >= 0) {
                mn[] mnVarArr = this.N;
                if (i < mnVarArr.length) {
                    mnVar = mnVarArr[i];
                }
            }
            if (mnVar != null) {
                o21Var = mnVar.h;
            }
        }
        if ((mnVar == null || mnVar.m) && !this.S) {
            hn hnVar = this.o;
            Window.Callback callback = this.n.getCallback();
            hnVar.getClass();
            try {
                hnVar.g = true;
                callback.onPanelClosed(i, o21Var);
            } finally {
                hnVar.g = false;
            }
        }
    }

    public final void u(o21 o21Var) {
        l2 l2Var;
        if (this.M) {
            return;
        }
        this.M = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.t;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((fq1) actionBarOverlayLayout.g).f160a.c;
        if (actionMenuView != null && (l2Var = actionMenuView.v) != null) {
            l2Var.f();
            g2 g2Var = l2Var.v;
            if (g2Var != null && g2Var.b()) {
                g2Var.j.dismiss();
            }
        }
        Window.Callback callback = this.n.getCallback();
        if (callback != null && !this.S) {
            callback.onPanelClosed(108, o21Var);
        }
        this.M = false;
    }

    public final void v(mn mnVar, boolean z) {
        ln lnVar;
        r30 r30Var;
        if (z && mnVar.f384a == 0 && (r30Var = this.t) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) r30Var;
            actionBarOverlayLayout.k();
            if (((fq1) actionBarOverlayLayout.g).f160a.q()) {
                u(mnVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.m.getSystemService("window");
        if (windowManager != null && mnVar.m && (lnVar = mnVar.e) != null) {
            windowManager.removeView(lnVar);
            if (z) {
                t(mnVar.f384a, mnVar, null);
            }
        }
        mnVar.k = false;
        mnVar.l = false;
        mnVar.m = false;
        mnVar.f = null;
        mnVar.n = true;
        if (this.O == mnVar) {
            this.O = null;
        }
        if (mnVar.f384a == 0) {
            L();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        AudioManager audioManager;
        ActionMenuView actionMenuView;
        l2 l2Var;
        Object obj = this.l;
        if (((obj instanceof mx0) || (obj instanceof xl)) && (decorView = this.n.getDecorView()) != null && q30.K(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82) {
            hn hnVar = this.o;
            Window.Callback callback = this.n.getCallback();
            hnVar.getClass();
            try {
                hnVar.f = true;
                if (callback.dispatchKeyEvent(keyEvent)) {
                    return true;
                }
            } finally {
                hnVar.f = false;
            }
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.P = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                mn C = C(0);
                if (C.m) {
                    return true;
                }
                J(C, keyEvent);
                return true;
            }
        } else if (keyCode != 4) {
            if (keyCode == 82) {
                if (this.w != null) {
                    return true;
                }
                mn C2 = C(0);
                r30 r30Var = this.t;
                Context context = this.m;
                if (r30Var != null) {
                    ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) r30Var;
                    actionBarOverlayLayout.k();
                    Toolbar toolbar = ((fq1) actionBarOverlayLayout.g).f160a;
                    if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.c) != null && actionMenuView.u && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                        ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.t;
                        actionBarOverlayLayout2.k();
                        if (!((fq1) actionBarOverlayLayout2.g).f160a.q()) {
                            if (this.S || !J(C2, keyEvent)) {
                                return true;
                            }
                            ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.t;
                            actionBarOverlayLayout3.k();
                            z = ((fq1) actionBarOverlayLayout3.g).f160a.w();
                            if (!z) {
                                return true;
                            }
                            audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                            if (audioManager == null) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                            Log.w("AppCompatDelegate", "Couldn't get audio manager");
                            return true;
                        }
                        ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.t;
                        actionBarOverlayLayout4.k();
                        ActionMenuView actionMenuView2 = ((fq1) actionBarOverlayLayout4.g).f160a.c;
                        if (actionMenuView2 == null || (l2Var = actionMenuView2.v) == null || !l2Var.f()) {
                            return true;
                        }
                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                        if (audioManager == null) {
                        }
                    }
                }
                boolean z2 = C2.m;
                if (z2 || C2.l) {
                    v(C2, true);
                    z = z2;
                    if (!z) {
                    }
                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                    if (audioManager == null) {
                    }
                } else {
                    if (!C2.k) {
                        return true;
                    }
                    if (C2.o) {
                        C2.k = false;
                        if (!J(C2, keyEvent)) {
                            return true;
                        }
                    }
                    H(C2, keyEvent);
                    audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                    if (audioManager == null) {
                    }
                }
            }
        } else if (G()) {
            return true;
        }
        return false;
    }

    public final void y(int i) {
        mn C = C(i);
        if (C.h != null) {
            Bundle bundle = new Bundle();
            C.h.t(bundle);
            if (bundle.size() > 0) {
                C.p = bundle;
            }
            C.h.x();
            C.h.clear();
        }
        C.o = true;
        C.n = true;
        if ((i == 108 || i == 0) && this.t != null) {
            mn C2 = C(0);
            C2.k = false;
            J(C2, null);
        }
    }

    public final void z() {
        ViewGroup viewGroup;
        if (this.B) {
            return;
        }
        int[] iArr = mb1.j;
        Context context = this.m;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i = 0;
        if (obtainStyledAttributes.getBoolean(126, false)) {
            i(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            i(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            i(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            i(10);
        }
        this.K = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        A();
        this.n.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        int i2 = 2;
        if (this.L) {
            viewGroup = this.J ? (ViewGroup) from.inflate(com.omarea.vtools.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) from.inflate(com.omarea.vtools.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.K) {
            viewGroup = (ViewGroup) from.inflate(com.omarea.vtools.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.I = false;
            this.H = false;
        } else if (this.H) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.omarea.vtools.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new jz(context, typedValue.resourceId) : context).inflate(com.omarea.vtools.R.layout.abc_screen_toolbar, (ViewGroup) null);
            r30 r30Var = (r30) viewGroup.findViewById(com.omarea.vtools.R.id.decor_content_parent);
            this.t = r30Var;
            r30Var.setWindowCallback(this.n.getCallback());
            if (this.I) {
                ((ActionBarOverlayLayout) this.t).j(109);
            }
            if (this.F) {
                ((ActionBarOverlayLayout) this.t).j(2);
            }
            if (this.G) {
                ((ActionBarOverlayLayout) this.t).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.H + ", windowActionBarOverlay: " + this.I + ", android:windowIsFloating: " + this.K + ", windowActionModeOverlay: " + this.J + ", windowNoTitle: " + this.L + " }");
        }
        cn cnVar = new cn(this, i);
        WeakHashMap weakHashMap = qt1.f501a;
        et1.u(viewGroup, cnVar);
        if (this.t == null) {
            this.D = (TextView) viewGroup.findViewById(com.omarea.vtools.R.id.title);
        }
        Method method = hv1.f225a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.omarea.vtools.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.n.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.n.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new cn(this, i2));
        this.C = viewGroup;
        Object obj = this.l;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.s;
        if (!TextUtils.isEmpty(title)) {
            r30 r30Var2 = this.t;
            if (r30Var2 != null) {
                r30Var2.setWindowTitle(title);
            } else {
                f1 f1Var = this.q;
                if (f1Var != null) {
                    f1Var.p(title);
                } else {
                    TextView textView = this.D;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.C.findViewById(R.id.content);
        View decorView = this.n.getDecorView();
        contentFrameLayout2.i.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = qt1.f501a;
        if (bt1.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.B = true;
        mn C = C(0);
        if (this.S || C.h != null) {
            return;
        }
        E(108);
    }
}
