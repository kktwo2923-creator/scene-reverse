package a;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class lm1 {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ mm1 E;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f352a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public x21 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public lm1(mm1 mm1Var, Menu menu) {
        this.E = mm1Var;
        this.f352a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        mm1 mm1Var = this.E;
        if (str != null) {
            if (mm1Var.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (mm1Var.d == null) {
                mm1Var.d = mm1.a(mm1Var.c);
            }
            Object obj = mm1Var.d;
            String str2 = this.y;
            km1 km1Var = new km1();
            km1Var.f321a = obj;
            Class<?> cls = obj.getClass();
            try {
                km1Var.b = cls.getMethod(str2, km1.c);
                menuItem.setOnMenuItemClickListener(km1Var);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str2 + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof w21) {
                w21 w21Var = (w21) menuItem;
                w21Var.x = (w21Var.x & (-5)) | 4;
            } else if (menuItem instanceof c31) {
                c31 c31Var = (c31) menuItem;
                try {
                    Method method = c31Var.f;
                    nm1 nm1Var = c31Var.e;
                    if (method == null) {
                        c31Var.f = nm1Var.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    c31Var.f.invoke(nm1Var, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, mm1.e, mm1Var.f383a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        x21 x21Var = this.z;
        if (x21Var != null) {
            if (menuItem instanceof nm1) {
                ((nm1) menuItem).b(x21Var);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof nm1;
        if (z2) {
            ((nm1) menuItem).setContentDescription(charSequence);
        } else {
            u21.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((nm1) menuItem).setTooltipText(charSequence2);
        } else {
            u21.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((nm1) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            u21.g(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((nm1) menuItem).setNumericShortcut(c2, i4);
        } else {
            u21.k(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((nm1) menuItem).setIconTintMode(mode);
            } else {
                u21.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((nm1) menuItem).setIconTintList(colorStateList);
            } else {
                u21.i(menuItem, colorStateList);
            }
        }
    }
}
