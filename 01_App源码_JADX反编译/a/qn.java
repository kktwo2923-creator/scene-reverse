package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* loaded from: classes.dex */
public final class qn {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static qn c;

    /* renamed from: a, reason: collision with root package name */
    public de1 f495a;

    public static synchronized qn a() {
        qn qnVar;
        synchronized (qn.class) {
            try {
                if (c == null) {
                    d();
                }
                qnVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return qnVar;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter g;
        synchronized (qn.class) {
            g = de1.g(i, mode);
        }
        return g;
    }

    public static synchronized void d() {
        synchronized (qn.class) {
            if (c == null) {
                qn qnVar = new qn();
                c = qnVar;
                qnVar.f495a = de1.c();
                de1 de1Var = c.f495a;
                pn pnVar = new pn();
                synchronized (de1Var) {
                    de1Var.e = pnVar;
                }
            }
        }
    }

    public static void e(Drawable drawable, rp1 rp1Var, int[] iArr) {
        PorterDuff.Mode mode = de1.f;
        int[] state = drawable.getState();
        int[] iArr2 = mb0.f371a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = rp1Var.d;
        if (!z && !rp1Var.c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z ? rp1Var.f516a : null;
        PorterDuff.Mode mode2 = rp1Var.c ? rp1Var.b : de1.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = de1.g(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.f495a.f(context, i);
    }
}
