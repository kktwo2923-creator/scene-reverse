package a;

import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Insets;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* loaded from: classes.dex */
public final class hk0 {
    public static final /* synthetic */ int t = 0;

    /* renamed from: a, reason: collision with root package name */
    public final View f213a;
    public final WindowManager.LayoutParams b;
    public final WindowManager c;
    public final SharedPreferences d;
    public final String e;
    public final String f;
    public final lr0 g;
    public final lr0 h;
    public final lr0 i;
    public final int[] j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;

    public hk0(View view, WindowManager.LayoutParams layoutParams, WindowManager windowManager, SharedPreferences sharedPreferences, String str, String str2, lh0 lh0Var, lh0 lh0Var2, int i) {
        sharedPreferences = (i & 8) != 0 ? null : sharedPreferences;
        str = (i & 16) != 0 ? "float_x" : str;
        str2 = (i & 32) != 0 ? "float_y" : str2;
        lh0Var = (i & 64) != 0 ? lh0.m : lh0Var;
        lh0Var2 = (i & 128) != 0 ? null : lh0Var2;
        xk1.A(view, "view");
        xk1.A(layoutParams, "params");
        xk1.A(windowManager, "windowManager");
        xk1.A(str, "keyX");
        xk1.A(str2, "keyY");
        xk1.A(lh0Var, "canDrag");
        this.f213a = view;
        this.b = layoutParams;
        this.c = windowManager;
        this.d = sharedPreferences;
        this.e = str;
        this.f = str2;
        this.g = lh0Var;
        this.h = lh0Var2;
        this.i = null;
        this.j = new int[2];
    }

    public final void a() {
        View view = this.f213a;
        if (view.isClickable() || view.isLongClickable()) {
            return;
        }
        view.setClickable(true);
    }

    public final boolean b(MotionEvent motionEvent) {
        int dimensionPixelSize;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        int statusBars;
        Insets insets;
        xk1.A(motionEvent, "event");
        int actionMasked = motionEvent.getActionMasked();
        WindowManager windowManager = this.c;
        View view = this.f213a;
        WindowManager.LayoutParams layoutParams = this.b;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                boolean z = this.r && this.s;
                this.r = false;
                this.s = false;
                if (z) {
                    SharedPreferences sharedPreferences = this.d;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putInt(this.e, layoutParams.x).putInt(this.f, layoutParams.y).apply();
                    }
                    lr0 lr0Var = this.i;
                    if (lr0Var != null) {
                        lr0Var.b();
                    }
                }
                return z;
            }
            if (actionMasked == 2) {
                if (!this.r) {
                    return false;
                }
                int rawX = (int) (motionEvent.getRawX() - this.k);
                int rawY = (int) (motionEvent.getRawY() - this.l);
                if (!this.s && Math.abs(rawX) <= 15 && Math.abs(rawY) <= 15) {
                    return false;
                }
                this.s = true;
                int i = this.o + rawX;
                int i2 = this.q;
                int max = i2 > 0 ? Math.max(this.p + rawY, i2) : rawY + this.p;
                layoutParams.x = (i - this.o) + this.m;
                layoutParams.y = (max - this.p) + this.n;
                windowManager.updateViewLayout(view, layoutParams);
                lr0 lr0Var2 = this.h;
                if (lr0Var2 != null) {
                    lr0Var2.b();
                }
                return true;
            }
            if (actionMasked == 3 || actionMasked == 4) {
                this.r = false;
                this.s = false;
            }
        } else {
            if (!((Boolean) this.g.b()).booleanValue()) {
                return false;
            }
            this.q = 0;
            int[] iArr = this.j;
            view.getLocationOnScreen(iArr);
            if (layoutParams.type == 2032) {
                if (Build.VERSION.SDK_INT >= 30) {
                    currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                    windowInsets = currentWindowMetrics.getWindowInsets();
                    statusBars = WindowInsets.Type.statusBars();
                    insets = windowInsets.getInsets(statusBars);
                    dimensionPixelSize = insets.top;
                } else {
                    Resources resources = view.getContext().getResources();
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
                }
                this.q = dimensionPixelSize;
            }
            this.k = motionEvent.getRawX();
            this.l = motionEvent.getRawY();
            this.m = Math.min(iArr[0], layoutParams.x);
            this.n = Math.min(iArr[1], layoutParams.y);
            this.o = iArr[0];
            this.p = iArr[1];
            this.r = true;
            this.s = false;
        }
        return false;
    }

    public final void c() {
        SharedPreferences sharedPreferences = this.d;
        if (sharedPreferences == null) {
            return;
        }
        String str = this.e;
        WindowManager.LayoutParams layoutParams = this.b;
        layoutParams.x = sharedPreferences.getInt(str, layoutParams.x);
        layoutParams.y = sharedPreferences.getInt(this.f, layoutParams.y);
    }
}
