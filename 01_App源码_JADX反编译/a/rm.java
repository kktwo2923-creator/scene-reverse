package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class rm {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f512a;
    public int b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;

    public rm(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, xj1 xj1Var, Rect rect) {
        this.f512a = 2;
        q30.m(rect.left);
        q30.m(rect.top);
        q30.m(rect.right);
        q30.m(rect.bottom);
        this.c = rect;
        this.d = colorStateList2;
        this.e = colorStateList;
        this.f = colorStateList3;
        this.b = i;
        this.g = xj1Var;
    }

    public rm(View view) {
        this.f512a = 0;
        this.b = -1;
        this.c = view;
        this.d = qn.a();
    }

    public rm(String str, String str2, String str3, List list) {
        this.f512a = 1;
        str.getClass();
        this.c = str;
        str2.getClass();
        this.d = str2;
        this.e = str3;
        list.getClass();
        this.f = list;
        this.b = 0;
        this.g = dl1.j(str, "-", str2, "-", str3);
    }

    public static rm b(Context context, int i) {
        q30.l("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, lb1.p);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList S = q30.S(context, obtainStyledAttributes, 4);
        ColorStateList S2 = q30.S(context, obtainStyledAttributes, 9);
        ColorStateList S3 = q30.S(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        xj1 a2 = xj1.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new d(0)).a();
        obtainStyledAttributes.recycle();
        return new rm(S, S2, S3, dimensionPixelSize, a2, rect);
    }

    public final void a() {
        View view = (View) this.c;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((rp1) this.e) != null) {
                if (((rp1) this.g) == null) {
                    this.g = new rp1();
                }
                rp1 rp1Var = (rp1) this.g;
                rp1Var.f516a = null;
                rp1Var.d = false;
                rp1Var.b = null;
                rp1Var.c = false;
                WeakHashMap weakHashMap = qt1.f501a;
                ColorStateList g = et1.g(view);
                if (g != null) {
                    rp1Var.d = true;
                    rp1Var.f516a = g;
                }
                PorterDuff.Mode h = et1.h(view);
                if (h != null) {
                    rp1Var.c = true;
                    rp1Var.b = h;
                }
                if (rp1Var.d || rp1Var.c) {
                    qn.e(background, rp1Var, view.getDrawableState());
                    return;
                }
            }
            rp1 rp1Var2 = (rp1) this.f;
            if (rp1Var2 != null) {
                qn.e(background, rp1Var2, view.getDrawableState());
                return;
            }
            rp1 rp1Var3 = (rp1) this.e;
            if (rp1Var3 != null) {
                qn.e(background, rp1Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList c() {
        Object obj = this.f;
        if (((rp1) obj) != null) {
            return ((rp1) obj).f516a;
        }
        return null;
    }

    public final PorterDuff.Mode d() {
        Object obj = this.f;
        if (((rp1) obj) != null) {
            return ((rp1) obj).b;
        }
        return null;
    }

    public final void e(AttributeSet attributeSet, int i) {
        ColorStateList h;
        Object obj = this.c;
        View view = (View) obj;
        Context context = view.getContext();
        int[] iArr = mb1.z;
        ql G = ql.G(context, attributeSet, iArr, i);
        qt1.n(view, view.getContext(), iArr, attributeSet, (TypedArray) G.e, i);
        try {
            if (G.C(0)) {
                this.b = G.x(0, -1);
                qn qnVar = (qn) this.d;
                Context context2 = ((View) obj).getContext();
                int i2 = this.b;
                synchronized (qnVar) {
                    h = qnVar.f495a.h(context2, i2);
                }
                if (h != null) {
                    h(h);
                }
            }
            if (G.C(1)) {
                et1.q((View) obj, G.i(1));
            }
            if (G.C(2)) {
                et1.r((View) obj, mb0.b(G.o(2, -1), null));
            }
            G.K();
        } catch (Throwable th) {
            G.K();
            throw th;
        }
    }

    public final void f() {
        this.b = -1;
        h(null);
        a();
    }

    public final void g(int i) {
        ColorStateList colorStateList;
        this.b = i;
        qn qnVar = (qn) this.d;
        if (qnVar != null) {
            Context context = ((View) this.c).getContext();
            synchronized (qnVar) {
                colorStateList = qnVar.f495a.h(context, i);
            }
        } else {
            colorStateList = null;
        }
        h(colorStateList);
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((rp1) this.e) == null) {
                this.e = new rp1();
            }
            Object obj = this.e;
            ((rp1) obj).f516a = colorStateList;
            ((rp1) obj).d = true;
        } else {
            this.e = null;
        }
        a();
    }

    public final void i(ColorStateList colorStateList) {
        if (((rp1) this.f) == null) {
            this.f = new rp1();
        }
        rp1 rp1Var = (rp1) this.f;
        rp1Var.f516a = colorStateList;
        rp1Var.d = true;
        a();
    }

    public final void j(PorterDuff.Mode mode) {
        if (((rp1) this.f) == null) {
            this.f = new rp1();
        }
        rp1 rp1Var = (rp1) this.f;
        rp1Var.b = mode;
        rp1Var.c = true;
        a();
    }

    public final String toString() {
        switch (this.f512a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.c) + ", mProviderPackage: " + ((String) this.d) + ", mQuery: " + ((String) this.e) + ", mCertificates:");
                for (int i = 0; i < ((List) this.f).size(); i++) {
                    sb.append(" [");
                    List list = (List) ((List) this.f).get(i);
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}");
                sb.append("mCertificatesArray: " + this.b);
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
