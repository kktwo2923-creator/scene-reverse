package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* loaded from: classes.dex */
public class f21 extends Drawable implements ik1 {
    public static final Paint y;
    public e21 c;
    public final gk1[] d;
    public final gk1[] e;
    public final BitSet f;
    public boolean g;
    public final Matrix h;
    public final Path i;
    public final Path j;
    public final RectF k;
    public final RectF l;
    public final Region m;
    public final Region n;
    public xj1 o;
    public final Paint p;
    public final Paint q;
    public final vj1 r;
    public final of s;
    public final zj1 t;
    public PorterDuffColorFilter u;
    public PorterDuffColorFilter v;
    public final RectF w;
    public final boolean x;

    static {
        Paint paint = new Paint(1);
        y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public f21() {
        this(new xj1());
    }

    public f21(e21 e21Var) {
        this.d = new gk1[4];
        this.e = new gk1[4];
        this.f = new BitSet(8);
        this.h = new Matrix();
        this.i = new Path();
        this.j = new Path();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new Region();
        this.n = new Region();
        Paint paint = new Paint(1);
        this.p = paint;
        Paint paint2 = new Paint(1);
        this.q = paint2;
        this.r = new vj1();
        this.t = Looper.getMainLooper().getThread() == Thread.currentThread() ? yj1.f744a : new zj1();
        this.w = new RectF();
        this.x = true;
        this.c = e21Var;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        n();
        m(getState());
        this.s = new of(this);
    }

    public f21(xj1 xj1Var) {
        this(new e21(xj1Var));
    }

    public f21(Context context, AttributeSet attributeSet, int i, int i2) {
        this(xj1.b(context, attributeSet, i, i2).a());
    }

    public final void b(RectF rectF, Path path) {
        zj1 zj1Var = this.t;
        e21 e21Var = this.c;
        zj1Var.a(e21Var.f124a, e21Var.j, rectF, this.s, path);
        if (this.c.i != 1.0f) {
            Matrix matrix = this.h;
            matrix.reset();
            float f = this.c.i;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.w, true);
    }

    public final PorterDuffColorFilter c(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int d;
        if (colorStateList == null || mode == null) {
            return (!z || (d = d((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(d, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = d(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int d(int i) {
        int i2;
        e21 e21Var = this.c;
        float f = e21Var.n + e21Var.o + e21Var.m;
        qc0 qc0Var = e21Var.b;
        if (qc0Var == null || !qc0Var.f485a || yw.d(i, 255) != qc0Var.d) {
            return i;
        }
        float min = (qc0Var.e <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int alpha = Color.alpha(i);
        int L0 = q30.L0(min, yw.d(i, 255), qc0Var.b);
        if (min > 0.0f && (i2 = qc0Var.c) != 0) {
            L0 = yw.b(yw.d(i2, qc0.f), L0);
        }
        return yw.d(L0, alpha);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f1, code lost:
    
        if (r1 < 29) goto L40;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        Paint paint = this.p;
        paint.setColorFilter(this.u);
        int alpha = paint.getAlpha();
        int i = this.c.l;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.q;
        paint2.setColorFilter(this.v);
        paint2.setStrokeWidth(this.c.k);
        int alpha2 = paint2.getAlpha();
        int i2 = this.c.l;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.g;
        Path path = this.i;
        if (z) {
            float f = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            xj1 xj1Var = this.c.f124a;
            wj1 e = xj1Var.e();
            zz zzVar = xj1Var.e;
            if (!(zzVar instanceof td1)) {
                zzVar = new ol(f, zzVar);
            }
            e.e = zzVar;
            zz zzVar2 = xj1Var.f;
            if (!(zzVar2 instanceof td1)) {
                zzVar2 = new ol(f, zzVar2);
            }
            e.f = zzVar2;
            zz zzVar3 = xj1Var.h;
            if (!(zzVar3 instanceof td1)) {
                zzVar3 = new ol(f, zzVar3);
            }
            e.h = zzVar3;
            zz zzVar4 = xj1Var.g;
            if (!(zzVar4 instanceof td1)) {
                zzVar4 = new ol(f, zzVar4);
            }
            e.g = zzVar4;
            xj1 a2 = e.a();
            this.o = a2;
            zj1 zj1Var = this.t;
            float f2 = this.c.j;
            RectF rectF = this.l;
            rectF.set(h());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            zj1Var.a(a2, f2, rectF, null, this.j);
            b(h(), path);
            this.g = false;
        }
        e21 e21Var = this.c;
        int i3 = e21Var.p;
        if (i3 != 1 && e21Var.q > 0) {
            if (i3 != 2) {
                int i4 = Build.VERSION.SDK_INT;
                if (!e21Var.f124a.d(h())) {
                    if (!path.isConvex()) {
                    }
                }
            }
            canvas.save();
            e21 e21Var2 = this.c;
            int sin = (int) (Math.sin(Math.toRadians(e21Var2.s)) * e21Var2.r);
            e21 e21Var3 = this.c;
            canvas.translate(sin, (int) (Math.cos(Math.toRadians(e21Var3.s)) * e21Var3.r));
            if (this.x) {
                RectF rectF2 = this.w;
                int width = (int) (rectF2.width() - getBounds().width());
                int height = (int) (rectF2.height() - getBounds().height());
                if (width < 0 || height < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap createBitmap = Bitmap.createBitmap((this.c.q * 2) + ((int) rectF2.width()) + width, (this.c.q * 2) + ((int) rectF2.height()) + height, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f3 = (getBounds().left - this.c.q) - width;
                float f4 = (getBounds().top - this.c.q) - height;
                canvas2.translate(-f3, -f4);
                e(canvas2);
                canvas.drawBitmap(createBitmap, f3, f4, (Paint) null);
                createBitmap.recycle();
                canvas.restore();
            } else {
                e(canvas);
                canvas.restore();
            }
        }
        e21 e21Var4 = this.c;
        Paint.Style style = e21Var4.u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            f(canvas, paint, path, e21Var4.f124a, h());
        }
        if (i()) {
            g(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas) {
        if (this.f.cardinality() > 0) {
            Log.w("f21", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.c.r;
        Path path = this.i;
        vj1 vj1Var = this.r;
        if (i != 0) {
            canvas.drawPath(path, vj1Var.f648a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            gk1 gk1Var = this.d[i2];
            int i3 = this.c.q;
            Matrix matrix = gk1.b;
            gk1Var.a(matrix, vj1Var, i3, canvas);
            this.e[i2].a(matrix, vj1Var, this.c.q, canvas);
        }
        if (this.x) {
            e21 e21Var = this.c;
            int sin = (int) (Math.sin(Math.toRadians(e21Var.s)) * e21Var.r);
            e21 e21Var2 = this.c;
            int cos = (int) (Math.cos(Math.toRadians(e21Var2.s)) * e21Var2.r);
            canvas.translate(-sin, -cos);
            canvas.drawPath(path, y);
            canvas.translate(sin, cos);
        }
    }

    public final void f(Canvas canvas, Paint paint, Path path, xj1 xj1Var, RectF rectF) {
        if (!xj1Var.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float a2 = xj1Var.f.a(rectF) * this.c.j;
            canvas.drawRoundRect(rectF, a2, a2, paint);
        }
    }

    public void g(Canvas canvas) {
        Paint paint = this.q;
        Path path = this.j;
        xj1 xj1Var = this.o;
        RectF rectF = this.l;
        rectF.set(h());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        f(canvas, paint, path, xj1Var, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.c.l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        e21 e21Var = this.c;
        if (e21Var.p == 2) {
            return;
        }
        if (e21Var.f124a.d(h())) {
            outline.setRoundRect(getBounds(), this.c.f124a.e.a(h()) * this.c.j);
        } else {
            RectF h = h();
            Path path = this.i;
            b(h, path);
            q30.v1(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.c.h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.m;
        region.set(bounds);
        RectF h = h();
        Path path = this.i;
        b(h, path);
        Region region2 = this.n;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final RectF h() {
        RectF rectF = this.k;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean i() {
        Paint.Style style = this.c.u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.q.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.c.f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.c.e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.c.d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.c.c) != null && colorStateList4.isStateful())));
    }

    public final void j(Context context) {
        this.c.b = new qc0(context);
        o();
    }

    public final void k(float f) {
        e21 e21Var = this.c;
        if (e21Var.n != f) {
            e21Var.n = f;
            o();
        }
    }

    public final void l(ColorStateList colorStateList) {
        e21 e21Var = this.c;
        if (e21Var.c != colorStateList) {
            e21Var.c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean m(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.c.c == null || color2 == (colorForState2 = this.c.c.getColorForState(iArr, (color2 = (paint2 = this.p).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.c.d == null || color == (colorForState = this.c.d.getColorForState(iArr, (color = (paint = this.q).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.c = new e21(this.c);
        return this;
    }

    public final boolean n() {
        PorterDuffColorFilter porterDuffColorFilter = this.u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.v;
        e21 e21Var = this.c;
        this.u = c(e21Var.f, e21Var.g, this.p, true);
        e21 e21Var2 = this.c;
        this.v = c(e21Var2.e, e21Var2.g, this.q, false);
        e21 e21Var3 = this.c;
        if (e21Var3.t) {
            this.r.a(e21Var3.f.getColorForState(getState(), 0));
        }
        return (x51.a(porterDuffColorFilter, this.u) && x51.a(porterDuffColorFilter2, this.v)) ? false : true;
    }

    public final void o() {
        e21 e21Var = this.c;
        float f = e21Var.n + e21Var.o;
        e21Var.q = (int) Math.ceil(0.75f * f);
        this.c.r = (int) Math.ceil(f * 0.25f);
        n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = m(iArr) || n();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        e21 e21Var = this.c;
        if (e21Var.l != i) {
            e21Var.l = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.c.getClass();
        super.invalidateSelf();
    }

    @Override // a.ik1
    public final void setShapeAppearanceModel(xj1 xj1Var) {
        this.c.f124a = xj1Var;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.c.f = colorStateList;
        n();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        e21 e21Var = this.c;
        if (e21Var.g != mode) {
            e21Var.g = mode;
            n();
            super.invalidateSelf();
        }
    }
}
