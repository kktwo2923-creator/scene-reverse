package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class de1 {
    public static de1 g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f105a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public pn e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final ce1 h = new ce1(6);

    public static synchronized de1 c() {
        de1 de1Var;
        synchronized (de1.class) {
            try {
                if (g == null) {
                    g = new de1();
                }
                de1Var = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return de1Var;
    }

    public static synchronized PorterDuffColorFilter g(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (de1.class) {
            ce1 ce1Var = h;
            ce1Var.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) ce1Var.a(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final synchronized void a(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                r01 r01Var = (r01) this.b.get(context);
                if (r01Var == null) {
                    r01Var = new r01();
                    this.b.put(context, r01Var);
                }
                r01Var.e(j, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable b(Context context, int i) {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable d = d(context, j);
        if (d != null) {
            return d;
        }
        LayerDrawable layerDrawable = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawable = pn.f(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = pn.f(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = pn.f(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable d(Context context, long j) {
        r01 r01Var = (r01) this.b.get(context);
        if (r01Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) r01Var.d(j, null);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int m = xk1.m(r01Var.d, r01Var.f, j);
            if (m >= 0) {
                Object[] objArr = r01Var.e;
                Object obj = objArr[m];
                Object obj2 = r01.g;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    r01Var.c = true;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        a.ib0.i(r0, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable e(int i, Context context, boolean z) {
        Drawable b;
        if (!this.d) {
            this.d = true;
            Drawable f2 = f(context, R.drawable.abc_vector_test);
            if (f2 == null || (!(f2 instanceof js1) && !"android.graphics.drawable.VectorDrawable".equals(f2.getClass().getName()))) {
                this.d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        b = b(context, i);
        if (b == null) {
            Object obj = gz.f201a;
            b = ez.b(context, i);
        }
        if (b != null) {
            ColorStateList h2 = h(context, i);
            PorterDuff.Mode mode = null;
            if (h2 != null) {
                int[] iArr = mb0.f371a;
                b = b.mutate();
                ib0.h(b, h2);
                if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            } else {
                if (this.e != null) {
                    if (i == R.drawable.abc_seekbar_track_material) {
                        LayerDrawable layerDrawable = (LayerDrawable) b;
                        Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int c = uo1.c(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode2 = qn.b;
                        pn.i(findDrawableByLayerId, c, mode2);
                        pn.i(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), uo1.c(context, R.attr.colorControlNormal), mode2);
                        pn.i(layerDrawable.findDrawableByLayerId(android.R.id.progress), uo1.c(context, R.attr.colorControlActivated), mode2);
                    } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                        LayerDrawable layerDrawable2 = (LayerDrawable) b;
                        Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                        int b2 = uo1.b(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode3 = qn.b;
                        pn.i(findDrawableByLayerId2, b2, mode3);
                        pn.i(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), uo1.c(context, R.attr.colorControlActivated), mode3);
                        pn.i(layerDrawable2.findDrawableByLayerId(android.R.id.progress), uo1.c(context, R.attr.colorControlActivated), mode3);
                    }
                }
                if (!i(context, i, b) && z) {
                    b = null;
                }
            }
        }
        if (b != null) {
            mb0.a(b);
        }
        return b;
    }

    public final synchronized Drawable f(Context context, int i) {
        return e(i, context, false);
    }

    public final synchronized ColorStateList h(Context context, int i) {
        ColorStateList colorStateList;
        il1 il1Var;
        WeakHashMap weakHashMap = this.f105a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (il1Var = (il1) weakHashMap.get(context)) == null) ? null : (ColorStateList) il1Var.c(i, null);
        if (colorStateList == null) {
            pn pnVar = this.e;
            if (pnVar != null) {
                colorStateList2 = pnVar.g(context, i);
            }
            if (colorStateList2 != null) {
                if (this.f105a == null) {
                    this.f105a = new WeakHashMap();
                }
                il1 il1Var2 = (il1) this.f105a.get(context);
                if (il1Var2 == null) {
                    il1Var2 = new il1();
                    this.f105a.put(context, il1Var2);
                }
                il1Var2.a(i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Context context, int i, Drawable drawable) {
        int i2;
        boolean z;
        int round;
        pn pnVar = this.e;
        if (pnVar == null) {
            return false;
        }
        PorterDuff.Mode mode = qn.b;
        if (pn.b((int[]) pnVar.f467a, i)) {
            i2 = R.attr.colorControlNormal;
        } else if (pn.b((int[]) pnVar.c, i)) {
            i2 = R.attr.colorControlActivated;
        } else {
            if (pn.b((int[]) pnVar.d, i)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                    z = true;
                    round = Math.round(40.8f);
                    i2 = 16842800;
                    if (!z) {
                        return false;
                    }
                    int[] iArr = mb0.f371a;
                    Drawable mutate = drawable.mutate();
                    mutate.setColorFilter(qn.c(uo1.c(context, i2), mode));
                    if (round != -1) {
                        mutate.setAlpha(round);
                    }
                    return true;
                }
                if (i != R.drawable.abc_dialog_material_background) {
                    i2 = 0;
                    z = false;
                    round = -1;
                    if (!z) {
                    }
                }
            }
            i2 = 16842801;
        }
        z = true;
        round = -1;
        if (!z) {
        }
    }
}
