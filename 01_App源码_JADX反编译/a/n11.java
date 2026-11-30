package a;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.omarea.vtools.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class n11 {

    /* renamed from: a, reason: collision with root package name */
    public final MaterialButton f397a;
    public xj1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public f21 m;
    public boolean q;
    public RippleDrawable s;
    public int t;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean r = true;

    public n11(MaterialButton materialButton, xj1 xj1Var) {
        this.f397a = materialButton;
        this.b = xj1Var;
    }

    public final ik1 a() {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.s.getNumberOfLayers() > 2 ? (ik1) this.s.getDrawable(2) : (ik1) this.s.getDrawable(1);
    }

    public final f21 b(boolean z) {
        RippleDrawable rippleDrawable = this.s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (f21) ((LayerDrawable) ((InsetDrawable) this.s.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(xj1 xj1Var) {
        this.b = xj1Var;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(xj1Var);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(xj1Var);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(xj1Var);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = qt1.f501a;
        MaterialButton materialButton = this.f397a;
        int f = zs1.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int e = zs1.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.e;
        int i4 = this.f;
        this.f = i2;
        this.e = i;
        if (!this.o) {
            e();
        }
        zs1.k(materialButton, f, (paddingTop + i) - i3, e, (paddingBottom + i2) - i4);
    }

    public final void e() {
        f21 f21Var = new f21(this.b);
        MaterialButton materialButton = this.f397a;
        f21Var.j(materialButton.getContext());
        ib0.h(f21Var, this.j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            ib0.i(f21Var, mode);
        }
        float f = this.h;
        ColorStateList colorStateList = this.k;
        f21Var.c.k = f;
        f21Var.invalidateSelf();
        e21 e21Var = f21Var.c;
        if (e21Var.d != colorStateList) {
            e21Var.d = colorStateList;
            f21Var.onStateChange(f21Var.getState());
        }
        f21 f21Var2 = new f21(this.b);
        f21Var2.setTint(0);
        float f2 = this.h;
        int Q = this.n ? q30.Q(materialButton, R.attr.colorSurface) : 0;
        f21Var2.c.k = f2;
        f21Var2.invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(Q);
        e21 e21Var2 = f21Var2.c;
        if (e21Var2.d != valueOf) {
            e21Var2.d = valueOf;
            f21Var2.onStateChange(f21Var2.getState());
        }
        f21 f21Var3 = new f21(this.b);
        this.m = f21Var3;
        ib0.g(f21Var3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(we1.b(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{f21Var2, f21Var}), this.c, this.e, this.d, this.f), this.m);
        this.s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        f21 b = b(false);
        if (b != null) {
            b.k(this.t);
            b.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        f21 b = b(false);
        f21 b2 = b(true);
        if (b != null) {
            float f = this.h;
            ColorStateList colorStateList = this.k;
            b.c.k = f;
            b.invalidateSelf();
            e21 e21Var = b.c;
            if (e21Var.d != colorStateList) {
                e21Var.d = colorStateList;
                b.onStateChange(b.getState());
            }
            if (b2 != null) {
                float f2 = this.h;
                int Q = this.n ? q30.Q(this.f397a, R.attr.colorSurface) : 0;
                b2.c.k = f2;
                b2.invalidateSelf();
                ColorStateList valueOf = ColorStateList.valueOf(Q);
                e21 e21Var2 = b2.c;
                if (e21Var2.d != valueOf) {
                    e21Var2.d = valueOf;
                    b2.onStateChange(b2.getState());
                }
            }
        }
    }
}
