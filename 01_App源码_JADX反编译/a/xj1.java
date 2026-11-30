package a;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* loaded from: classes.dex */
public final class xj1 {
    public static final td1 m = new td1(0.5f);

    /* renamed from: a, reason: collision with root package name */
    public xk1 f716a = new jf1();
    public xk1 b = new jf1();
    public xk1 c = new jf1();
    public xk1 d = new jf1();
    public zz e = new d(0.0f);
    public zz f = new d(0.0f);
    public zz g = new d(0.0f);
    public zz h = new d(0.0f);
    public fc0 i = xk1.Q();
    public fc0 j = xk1.Q();
    public fc0 k = xk1.Q();
    public fc0 l = xk1.Q();

    public static wj1 a(Context context, int i, int i2, zz zzVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray obtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(lb1.y);
        try {
            int i3 = obtainStyledAttributes.getInt(0, 0);
            int i4 = obtainStyledAttributes.getInt(3, i3);
            int i5 = obtainStyledAttributes.getInt(4, i3);
            int i6 = obtainStyledAttributes.getInt(2, i3);
            int i7 = obtainStyledAttributes.getInt(1, i3);
            zz c = c(obtainStyledAttributes, 5, zzVar);
            zz c2 = c(obtainStyledAttributes, 8, c);
            zz c3 = c(obtainStyledAttributes, 9, c);
            zz c4 = c(obtainStyledAttributes, 7, c);
            zz c5 = c(obtainStyledAttributes, 6, c);
            wj1 wj1Var = new wj1();
            xk1 O = xk1.O(i4);
            wj1Var.f679a = O;
            wj1.b(O);
            wj1Var.e = c2;
            xk1 O2 = xk1.O(i5);
            wj1Var.b = O2;
            wj1.b(O2);
            wj1Var.f = c3;
            xk1 O3 = xk1.O(i6);
            wj1Var.c = O3;
            wj1.b(O3);
            wj1Var.g = c4;
            xk1 O4 = xk1.O(i7);
            wj1Var.d = O4;
            wj1.b(O4);
            wj1Var.h = c5;
            return wj1Var;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static wj1 b(Context context, AttributeSet attributeSet, int i, int i2) {
        d dVar = new d(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lb1.s, i, i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, dVar);
    }

    public static zz c(TypedArray typedArray, int i, zz zzVar) {
        TypedValue peekValue = typedArray.peekValue(i);
        if (peekValue == null) {
            return zzVar;
        }
        int i2 = peekValue.type;
        return i2 == 5 ? new d(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i2 == 6 ? new td1(peekValue.getFraction(1.0f, 1.0f)) : zzVar;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(fc0.class) && this.j.getClass().equals(fc0.class) && this.i.getClass().equals(fc0.class) && this.k.getClass().equals(fc0.class);
        float a2 = this.e.a(rectF);
        return z && ((this.f.a(rectF) > a2 ? 1 : (this.f.a(rectF) == a2 ? 0 : -1)) == 0 && (this.h.a(rectF) > a2 ? 1 : (this.h.a(rectF) == a2 ? 0 : -1)) == 0 && (this.g.a(rectF) > a2 ? 1 : (this.g.a(rectF) == a2 ? 0 : -1)) == 0) && ((this.b instanceof jf1) && (this.f716a instanceof jf1) && (this.c instanceof jf1) && (this.d instanceof jf1));
    }

    public final wj1 e() {
        wj1 wj1Var = new wj1();
        wj1Var.f679a = new jf1();
        wj1Var.b = new jf1();
        wj1Var.c = new jf1();
        wj1Var.d = new jf1();
        wj1Var.e = new d(0.0f);
        wj1Var.f = new d(0.0f);
        wj1Var.g = new d(0.0f);
        wj1Var.h = new d(0.0f);
        wj1Var.i = xk1.Q();
        wj1Var.j = xk1.Q();
        wj1Var.k = xk1.Q();
        wj1Var.f679a = this.f716a;
        wj1Var.b = this.b;
        wj1Var.c = this.c;
        wj1Var.d = this.d;
        wj1Var.e = this.e;
        wj1Var.f = this.f;
        wj1Var.g = this.g;
        wj1Var.h = this.h;
        wj1Var.i = this.i;
        wj1Var.j = this.j;
        wj1Var.k = this.k;
        wj1Var.l = this.l;
        return wj1Var;
    }
}
