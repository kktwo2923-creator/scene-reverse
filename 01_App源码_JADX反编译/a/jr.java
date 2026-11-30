package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class jr extends Drawable implements ao1 {
    public final WeakReference c;
    public final f21 d;
    public final bo1 e;
    public final Rect f;
    public final lr g;
    public float h;
    public float i;
    public final int j;
    public float k;
    public float l;
    public float m;
    public WeakReference n;
    public WeakReference o;

    public jr(Context context) {
        vn1 vn1Var;
        WeakReference weakReference = new WeakReference(context);
        this.c = weakReference;
        q30.s(context, q30.C, "Theme.MaterialComponents");
        this.f = new Rect();
        bo1 bo1Var = new bo1(this);
        this.e = bo1Var;
        TextPaint textPaint = bo1Var.f53a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        lr lrVar = new lr(context);
        this.g = lrVar;
        boolean a2 = lrVar.a();
        kr krVar = lrVar.b;
        f21 f21Var = new f21(xj1.a(context, a2 ? krVar.i.intValue() : krVar.g.intValue(), lrVar.a() ? krVar.j.intValue() : krVar.h.intValue(), new d(0)).a());
        this.d = f21Var;
        d();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && bo1Var.f != (vn1Var = new vn1(context2, krVar.f.intValue()))) {
            bo1Var.b(vn1Var, context2);
            textPaint.setColor(krVar.e.intValue());
            invalidateSelf();
            f();
            invalidateSelf();
        }
        this.j = ((int) Math.pow(10.0d, krVar.m - 1.0d)) - 1;
        bo1Var.d = true;
        f();
        invalidateSelf();
        bo1Var.d = true;
        d();
        f();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList valueOf = ColorStateList.valueOf(krVar.d.intValue());
        if (f21Var.c.c != valueOf) {
            f21Var.l(valueOf);
            invalidateSelf();
        }
        textPaint.setColor(krVar.e.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.n;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.n.get();
            WeakReference weakReference3 = this.o;
            e(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        f();
        setVisible(krVar.s.booleanValue(), false);
    }

    @Override // a.ao1
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        int c = c();
        int i = this.j;
        lr lrVar = this.g;
        if (c <= i) {
            return NumberFormat.getInstance(lrVar.b.n).format(c());
        }
        Context context = (Context) this.c.get();
        return context == null ? "" : String.format(lrVar.b.n, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.j), "+");
    }

    public final int c() {
        lr lrVar = this.g;
        if (lrVar.a()) {
            return lrVar.b.l;
        }
        return 0;
    }

    public final void d() {
        Context context = (Context) this.c.get();
        if (context == null) {
            return;
        }
        lr lrVar = this.g;
        boolean a2 = lrVar.a();
        kr krVar = lrVar.b;
        this.d.setShapeAppearanceModel(xj1.a(context, a2 ? krVar.i.intValue() : krVar.g.intValue(), lrVar.a() ? krVar.j.intValue() : krVar.h.intValue(), new d(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.d.draw(canvas);
        if (this.g.a()) {
            Rect rect = new Rect();
            String b = b();
            bo1 bo1Var = this.e;
            bo1Var.f53a.getTextBounds(b, 0, b.length(), rect);
            canvas.drawText(b, this.h, this.i + (rect.height() / 2), bo1Var.f53a);
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.n = new WeakReference(view);
        this.o = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        Context context = (Context) this.c.get();
        WeakReference weakReference = this.n;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.o;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        lr lrVar = this.g;
        float f = !lrVar.a() ? lrVar.c : lrVar.d;
        this.k = f;
        if (f != -1.0f) {
            this.m = f;
            this.l = f;
        } else {
            this.m = Math.round((!lrVar.a() ? lrVar.f : lrVar.h) / 2.0f);
            this.l = Math.round((!lrVar.a() ? lrVar.e : lrVar.g) / 2.0f);
        }
        if (c() > 9) {
            this.l = Math.max(this.l, (this.e.a(b()) / 2.0f) + lrVar.i);
        }
        boolean a2 = lrVar.a();
        kr krVar = lrVar.b;
        int intValue = a2 ? krVar.w.intValue() : krVar.u.intValue();
        int i = lrVar.l;
        if (i == 0) {
            intValue -= Math.round(this.m);
        }
        int intValue2 = krVar.y.intValue() + intValue;
        int intValue3 = krVar.r.intValue();
        if (intValue3 == 8388691 || intValue3 == 8388693) {
            this.i = rect3.bottom - intValue2;
        } else {
            this.i = rect3.top + intValue2;
        }
        int intValue4 = lrVar.a() ? krVar.v.intValue() : krVar.t.intValue();
        if (i == 1) {
            intValue4 += lrVar.a() ? lrVar.k : lrVar.j;
        }
        int intValue5 = krVar.x.intValue() + intValue4;
        int intValue6 = krVar.r.intValue();
        if (intValue6 == 8388659 || intValue6 == 8388691) {
            WeakHashMap weakHashMap = qt1.f501a;
            this.h = zs1.d(view) == 0 ? (rect3.left - this.l) + intValue5 : (rect3.right + this.l) - intValue5;
        } else {
            WeakHashMap weakHashMap2 = qt1.f501a;
            this.h = zs1.d(view) == 0 ? (rect3.right + this.l) - intValue5 : (rect3.left - this.l) + intValue5;
        }
        float f2 = this.h;
        float f3 = this.i;
        float f4 = this.l;
        float f5 = this.m;
        rect2.set((int) (f2 - f4), (int) (f3 - f5), (int) (f2 + f4), (int) (f3 + f5));
        float f6 = this.k;
        f21 f21Var = this.d;
        if (f6 != -1.0f) {
            wj1 e = f21Var.c.f124a.e();
            e.e = new d(f6);
            e.f = new d(f6);
            e.g = new d(f6);
            e.h = new d(f6);
            f21Var.setShapeAppearanceModel(e.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        f21Var.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.g.b.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, a.ao1
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        lr lrVar = this.g;
        lrVar.f355a.k = i;
        lrVar.b.k = i;
        this.e.f53a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
