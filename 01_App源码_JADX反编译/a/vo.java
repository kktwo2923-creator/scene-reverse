package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class vo {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f655a;
    public rp1 b;
    public rp1 c;
    public rp1 d;
    public rp1 e;
    public rp1 f;
    public rp1 g;
    public rp1 h;
    public final fp i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public vo(TextView textView) {
        this.f655a = textView;
        this.i = new fp(textView);
    }

    public static rp1 c(Context context, qn qnVar, int i) {
        ColorStateList h;
        synchronized (qnVar) {
            h = qnVar.f495a.h(context, i);
        }
        if (h == null) {
            return null;
        }
        rp1 rp1Var = new rp1();
        rp1Var.d = true;
        rp1Var.f516a = h;
        return rp1Var;
    }

    public static void h(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i >= 30) {
            lc0.a(editorInfo, text);
            return;
        }
        text.getClass();
        if (i >= 30) {
            lc0.a(editorInfo, text);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 : i2;
        if (i2 <= i3) {
            i2 = i3;
        }
        int length = text.length();
        if (i4 < 0 || i2 > length) {
            xk1.w1(editorInfo, null, 0, 0);
            return;
        }
        int i5 = editorInfo.inputType & 4095;
        if (i5 == 129 || i5 == 225 || i5 == 18) {
            xk1.w1(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            xk1.w1(editorInfo, text, i4, i2);
            return;
        }
        int i6 = i2 - i4;
        int i7 = i6 > 1024 ? 0 : i6;
        int i8 = 2048 - i7;
        int min = Math.min(text.length() - i2, i8 - Math.min(i4, (int) (i8 * 0.8d)));
        int min2 = Math.min(i4, i8 - min);
        int i9 = i4 - min2;
        if (Character.isLowSurrogate(text.charAt(i9))) {
            i9++;
            min2--;
        }
        if (Character.isHighSurrogate(text.charAt((i2 + min) - 1))) {
            min--;
        }
        int i10 = min2 + i7;
        xk1.w1(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + min2), text.subSequence(i2, min + i2)) : text.subSequence(i9, i10 + min + i9), min2, i10);
    }

    public final void a(Drawable drawable, rp1 rp1Var) {
        if (drawable == null || rp1Var == null) {
            return;
        }
        qn.e(drawable, rp1Var, this.f655a.getDrawableState());
    }

    public final void b() {
        rp1 rp1Var = this.b;
        TextView textView = this.f655a;
        if (rp1Var != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] a2 = ro.a(textView);
        a(a2[0], this.f);
        a(a2[2], this.g);
    }

    public final ColorStateList d() {
        rp1 rp1Var = this.h;
        if (rp1Var != null) {
            return rp1Var.f516a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        rp1 rp1Var = this.h;
        if (rp1Var != null) {
            return rp1Var.b;
        }
        return null;
    }

    public final void f(AttributeSet attributeSet, int i) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        int i2;
        int i3;
        int resourceId;
        int i4;
        TextView textView = this.f655a;
        Context context = textView.getContext();
        qn a2 = qn.a();
        int[] iArr = mb1.h;
        ql G = ql.G(context, attributeSet, iArr, i);
        qt1.n(textView, textView.getContext(), iArr, attributeSet, (TypedArray) G.e, i);
        int x = G.x(0, -1);
        if (G.C(3)) {
            this.b = c(context, a2, G.x(3, 0));
        }
        if (G.C(1)) {
            this.c = c(context, a2, G.x(1, 0));
        }
        if (G.C(4)) {
            this.d = c(context, a2, G.x(4, 0));
        }
        if (G.C(2)) {
            this.e = c(context, a2, G.x(2, 0));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (G.C(5)) {
            this.f = c(context, a2, G.x(5, 0));
        }
        if (G.C(6)) {
            this.g = c(context, a2, G.x(6, 0));
        }
        G.K();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = mb1.w;
        if (x != -1) {
            ql qlVar = new ql(context, context.obtainStyledAttributes(x, iArr2));
            if (z3 || !qlVar.C(14)) {
                z = false;
                z2 = false;
            } else {
                z = qlVar.h(14, false);
                z2 = true;
            }
            n(context, qlVar);
            if (qlVar.C(15)) {
                str = qlVar.z(15);
                i4 = 13;
            } else {
                i4 = 13;
                str = null;
            }
            str2 = qlVar.C(i4) ? qlVar.z(i4) : null;
            qlVar.K();
        } else {
            z = false;
            z2 = false;
            str = null;
            str2 = null;
        }
        ql qlVar2 = new ql(context, context.obtainStyledAttributes(attributeSet, iArr2, i, 0));
        if (!z3 && qlVar2.C(14)) {
            z = qlVar2.h(14, false);
            z2 = true;
        }
        if (qlVar2.C(15)) {
            str = qlVar2.z(15);
        }
        if (qlVar2.C(13)) {
            str2 = qlVar2.z(13);
        }
        String str3 = str2;
        if (i5 >= 28 && qlVar2.C(0) && qlVar2.k(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, qlVar2);
        qlVar2.K();
        if (!z3 && z2) {
            textView.setAllCaps(z);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str3 != null) {
            to.d(textView, str3);
        }
        if (str != null) {
            so.b(textView, so.a(str));
        }
        int[] iArr3 = mb1.i;
        fp fpVar = this.i;
        Context context2 = fpVar.j;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView2 = fpVar.i;
        qt1.n(textView2, textView2.getContext(), iArr3, attributeSet, obtainStyledAttributes, i);
        if (obtainStyledAttributes.hasValue(5)) {
            fpVar.f158a = obtainStyledAttributes.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes.hasValue(4) ? obtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes.hasValue(2) ? obtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes.hasValue(1) ? obtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (obtainStyledAttributes.hasValue(3) && (resourceId = obtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i6 = 0; i6 < length; i6++) {
                    iArr4[i6] = obtainTypedArray.getDimensionPixelSize(i6, -1);
                }
                fpVar.f = fp.b(iArr4);
                fpVar.i();
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!fpVar.j()) {
            fpVar.f158a = 0;
        } else if (fpVar.f158a == 1) {
            if (!fpVar.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i3 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i3 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i3, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                fpVar.k(dimension2, dimension3, dimension);
            }
            fpVar.h();
        }
        if (hv1.b && fpVar.f158a != 0) {
            int[] iArr5 = fpVar.f;
            if (iArr5.length > 0) {
                if (to.a(textView) != -1.0f) {
                    to.b(textView, Math.round(fpVar.d), Math.round(fpVar.e), Math.round(fpVar.c), 0);
                } else {
                    to.c(textView, iArr5, 0);
                }
            }
        }
        ql qlVar3 = new ql(context, context.obtainStyledAttributes(attributeSet, iArr3));
        int x2 = qlVar3.x(8, -1);
        Drawable b = x2 != -1 ? a2.b(context, x2) : null;
        int x3 = qlVar3.x(13, -1);
        Drawable b2 = x3 != -1 ? a2.b(context, x3) : null;
        int x4 = qlVar3.x(9, -1);
        Drawable b3 = x4 != -1 ? a2.b(context, x4) : null;
        int x5 = qlVar3.x(6, -1);
        Drawable b4 = x5 != -1 ? a2.b(context, x5) : null;
        int x6 = qlVar3.x(10, -1);
        Drawable b5 = x6 != -1 ? a2.b(context, x6) : null;
        int x7 = qlVar3.x(7, -1);
        Drawable b6 = x7 != -1 ? a2.b(context, x7) : null;
        if (b5 != null || b6 != null) {
            Drawable[] a3 = ro.a(textView);
            if (b5 == null) {
                b5 = a3[0];
            }
            if (b2 == null) {
                b2 = a3[1];
            }
            if (b6 == null) {
                b6 = a3[2];
            }
            if (b4 == null) {
                b4 = a3[3];
            }
            ro.b(textView, b5, b2, b6, b4);
        } else if (b != null || b2 != null || b3 != null || b4 != null) {
            Drawable[] a4 = ro.a(textView);
            Drawable drawable = a4[0];
            if (drawable == null && a4[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (b == null) {
                    b = compoundDrawables[0];
                }
                if (b2 == null) {
                    b2 = compoundDrawables[1];
                }
                if (b3 == null) {
                    b3 = compoundDrawables[2];
                }
                if (b4 == null) {
                    b4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(b, b2, b3, b4);
            } else {
                if (b2 == null) {
                    b2 = a4[1];
                }
                Drawable drawable2 = a4[2];
                if (b4 == null) {
                    b4 = a4[3];
                }
                ro.b(textView, drawable, b2, drawable2, b4);
            }
        }
        if (qlVar3.C(11)) {
            mo1.f(textView, qlVar3.i(11));
        }
        if (qlVar3.C(12)) {
            i2 = -1;
            mo1.g(textView, mb0.b(qlVar3.o(12, -1), null));
        } else {
            i2 = -1;
        }
        int k = qlVar3.k(15, i2);
        int k2 = qlVar3.k(18, i2);
        int k3 = qlVar3.k(19, i2);
        qlVar3.K();
        if (k != i2) {
            q30.t1(textView, k);
        }
        if (k2 != i2) {
            q30.u1(textView, k2);
        }
        if (k3 != i2) {
            q30.m(k3);
            if (k3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(k3 - r1, 1.0f);
            }
        }
    }

    public final void g(Context context, int i) {
        String z;
        ql qlVar = new ql(context, context.obtainStyledAttributes(i, mb1.w));
        boolean C = qlVar.C(14);
        TextView textView = this.f655a;
        if (C) {
            textView.setAllCaps(qlVar.h(14, false));
        }
        if (qlVar.C(0) && qlVar.k(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, qlVar);
        if (qlVar.C(13) && (z = qlVar.z(13)) != null) {
            to.d(textView, z);
        }
        qlVar.K();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        fp fpVar = this.i;
        if (fpVar.j()) {
            DisplayMetrics displayMetrics = fpVar.j.getResources().getDisplayMetrics();
            fpVar.k(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (fpVar.h()) {
                fpVar.a();
            }
        }
    }

    public final void j(int[] iArr, int i) {
        fp fpVar = this.i;
        if (fpVar.j()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = fpVar.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                fpVar.f = fp.b(iArr2);
                if (!fpVar.i()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                fpVar.g = false;
            }
            if (fpVar.h()) {
                fpVar.a();
            }
        }
    }

    public final void k(int i) {
        fp fpVar = this.i;
        if (fpVar.j()) {
            if (i == 0) {
                fpVar.f158a = 0;
                fpVar.d = -1.0f;
                fpVar.e = -1.0f;
                fpVar.c = -1.0f;
                fpVar.f = new int[0];
                fpVar.b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(wk1.d("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = fpVar.j.getResources().getDisplayMetrics();
            fpVar.k(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (fpVar.h()) {
                fpVar.a();
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.h == null) {
            this.h = new rp1();
        }
        rp1 rp1Var = this.h;
        rp1Var.f516a = colorStateList;
        rp1Var.d = colorStateList != null;
        this.b = rp1Var;
        this.c = rp1Var;
        this.d = rp1Var;
        this.e = rp1Var;
        this.f = rp1Var;
        this.g = rp1Var;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.h == null) {
            this.h = new rp1();
        }
        rp1 rp1Var = this.h;
        rp1Var.b = mode;
        rp1Var.c = mode != null;
        this.b = rp1Var;
        this.c = rp1Var;
        this.d = rp1Var;
        this.e = rp1Var;
        this.f = rp1Var;
        this.g = rp1Var;
    }

    public final void n(Context context, ql qlVar) {
        String z;
        this.j = qlVar.o(2, this.j);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int o = qlVar.o(11, -1);
            this.k = o;
            if (o != -1) {
                this.j &= 2;
            }
        }
        if (!qlVar.C(10) && !qlVar.C(12)) {
            if (qlVar.C(1)) {
                this.m = false;
                int o2 = qlVar.o(1, 1);
                if (o2 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (o2 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (o2 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i2 = qlVar.C(12) ? 12 : 10;
        int i3 = this.k;
        int i4 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface n = qlVar.n(i2, this.j, new po(this, i3, i4, new WeakReference(this.f655a)));
                if (n != null) {
                    if (i < 28 || this.k == -1) {
                        this.l = n;
                    } else {
                        this.l = uo.a(Typeface.create(n, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (z = qlVar.z(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(z, this.j);
        } else {
            this.l = uo.a(Typeface.create(z, 0), this.k, (this.j & 2) != 0);
        }
    }
}
