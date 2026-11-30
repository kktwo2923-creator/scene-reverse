package a;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class e21 extends Drawable.ConstantState {

    /* renamed from: a, reason: collision with root package name */
    public xj1 f124a;
    public qc0 b;
    public ColorStateList c;
    public ColorStateList d;
    public final ColorStateList e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public Rect h;
    public final float i;
    public float j;
    public float k;
    public int l;
    public float m;
    public float n;
    public final float o;
    public final int p;
    public int q;
    public int r;
    public final int s;
    public final boolean t;
    public final Paint.Style u;

    public e21(e21 e21Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.f124a = e21Var.f124a;
        this.b = e21Var.b;
        this.k = e21Var.k;
        this.c = e21Var.c;
        this.d = e21Var.d;
        this.g = e21Var.g;
        this.f = e21Var.f;
        this.l = e21Var.l;
        this.i = e21Var.i;
        this.r = e21Var.r;
        this.p = e21Var.p;
        this.t = e21Var.t;
        this.j = e21Var.j;
        this.m = e21Var.m;
        this.n = e21Var.n;
        this.o = e21Var.o;
        this.q = e21Var.q;
        this.s = e21Var.s;
        this.e = e21Var.e;
        this.u = e21Var.u;
        if (e21Var.h != null) {
            this.h = new Rect(e21Var.h);
        }
    }

    public e21(xj1 xj1Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = PorterDuff.Mode.SRC_IN;
        this.h = null;
        this.i = 1.0f;
        this.j = 1.0f;
        this.l = 255;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = false;
        this.u = Paint.Style.FILL_AND_STROKE;
        this.f124a = xj1Var;
        this.b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        f21 f21Var = new f21(this);
        f21Var.g = true;
        return f21Var;
    }
}
