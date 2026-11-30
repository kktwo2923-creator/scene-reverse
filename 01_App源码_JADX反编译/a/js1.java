package a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class js1 extends as1 {
    public static final PorterDuff.Mode l = PorterDuff.Mode.SRC_IN;
    public hs1 d;
    public PorterDuffColorFilter e;
    public ColorFilter f;
    public boolean g;
    public boolean h;
    public final float[] i;
    public final Matrix j;
    public final Rect k;

    public js1() {
        this.h = true;
        this.i = new float[9];
        this.j = new Matrix();
        this.k = new Rect();
        hs1 hs1Var = new hs1();
        hs1Var.c = null;
        hs1Var.d = l;
        hs1Var.b = new gs1();
        this.d = hs1Var;
    }

    public js1(hs1 hs1Var) {
        this.h = true;
        this.i = new float[9];
        this.j = new Matrix();
        this.k = new Rect();
        this.d = hs1Var;
        this.e = a(hs1Var.c, hs1Var.d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.c;
        if (drawable == null) {
            return false;
        }
        ib0.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.k;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f;
        if (colorFilter == null) {
            colorFilter = this.e;
        }
        Matrix matrix = this.j;
        canvas.getMatrix(matrix);
        float[] fArr = this.i;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && jb0.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        hs1 hs1Var = this.d;
        Bitmap bitmap = hs1Var.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != hs1Var.f.getHeight()) {
            hs1Var.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            hs1Var.k = true;
        }
        if (this.h) {
            hs1 hs1Var2 = this.d;
            if (hs1Var2.k || hs1Var2.g != hs1Var2.c || hs1Var2.h != hs1Var2.d || hs1Var2.j != hs1Var2.e || hs1Var2.i != hs1Var2.b.getRootAlpha()) {
                hs1 hs1Var3 = this.d;
                hs1Var3.f.eraseColor(0);
                Canvas canvas2 = new Canvas(hs1Var3.f);
                gs1 gs1Var = hs1Var3.b;
                gs1Var.a(gs1Var.g, gs1.p, canvas2, min, min2);
                hs1 hs1Var4 = this.d;
                hs1Var4.g = hs1Var4.c;
                hs1Var4.h = hs1Var4.d;
                hs1Var4.i = hs1Var4.b.getRootAlpha();
                hs1Var4.j = hs1Var4.e;
                hs1Var4.k = false;
            }
        } else {
            hs1 hs1Var5 = this.d;
            hs1Var5.f.eraseColor(0);
            Canvas canvas3 = new Canvas(hs1Var5.f);
            gs1 gs1Var2 = hs1Var5.b;
            gs1Var2.a(gs1Var2.g, gs1.p, canvas3, min, min2);
        }
        hs1 hs1Var6 = this.d;
        if (hs1Var6.b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (hs1Var6.l == null) {
                Paint paint2 = new Paint();
                hs1Var6.l = paint2;
                paint2.setFilterBitmap(true);
            }
            hs1Var6.l.setAlpha(hs1Var6.b.getRootAlpha());
            hs1Var6.l.setColorFilter(colorFilter);
            paint = hs1Var6.l;
        }
        canvas.drawBitmap(hs1Var6.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.c;
        return drawable != null ? hb0.a(drawable) : this.d.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.d.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.c;
        return drawable != null ? ib0.c(drawable) : this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.c != null) {
            return new is1(this.c.getConstantState());
        }
        this.d.f220a = getChangingConfigurations();
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.d.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.c;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.d.b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        gs1 gs1Var;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        Paint.Join join;
        Paint.Cap cap;
        Drawable drawable = this.c;
        if (drawable != null) {
            ib0.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        hs1 hs1Var = this.d;
        hs1Var.b = new gs1();
        TypedArray S0 = q30.S0(resources, theme, attributeSet, q30.c);
        hs1 hs1Var2 = this.d;
        gs1 gs1Var2 = hs1Var2.b;
        int i4 = !q30.t0(xmlPullParser, "tintMode") ? -1 : S0.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i5 = 3;
        if (i4 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i4 != 5) {
            if (i4 != 9) {
                switch (i4) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        hs1Var2.d = mode;
        int i6 = 1;
        ColorStateList colorStateList = null;
        boolean z3 = false;
        if (q30.t0(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            S0.getValue(1, typedValue);
            int i7 = typedValue.type;
            if (i7 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i7 < 28 || i7 > 31) {
                Resources resources2 = S0.getResources();
                int resourceId = S0.getResourceId(1, 0);
                ThreadLocal threadLocal = xw.f729a;
                try {
                    colorStateList = xw.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            hs1Var2.c = colorStateList2;
        }
        boolean z4 = hs1Var2.e;
        if (q30.t0(xmlPullParser, "autoMirrored")) {
            z4 = S0.getBoolean(5, z4);
        }
        hs1Var2.e = z4;
        float f = gs1Var2.j;
        if (q30.t0(xmlPullParser, "viewportWidth")) {
            f = S0.getFloat(7, f);
        }
        gs1Var2.j = f;
        float f2 = gs1Var2.k;
        if (q30.t0(xmlPullParser, "viewportHeight")) {
            f2 = S0.getFloat(8, f2);
        }
        gs1Var2.k = f2;
        if (gs1Var2.j <= 0.0f) {
            throw new XmlPullParserException(S0.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(S0.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gs1Var2.h = S0.getDimension(3, gs1Var2.h);
        float dimension = S0.getDimension(2, gs1Var2.i);
        gs1Var2.i = dimension;
        if (gs1Var2.h <= 0.0f) {
            throw new XmlPullParserException(S0.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(S0.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = gs1Var2.getAlpha();
        if (q30.t0(xmlPullParser, "alpha")) {
            alpha = S0.getFloat(4, alpha);
        }
        gs1Var2.setAlpha(alpha);
        String string = S0.getString(0);
        if (string != null) {
            gs1Var2.m = string;
            gs1Var2.o.put(string, gs1Var2);
        }
        S0.recycle();
        hs1Var.f220a = getChangingConfigurations();
        hs1Var.k = true;
        hs1 hs1Var3 = this.d;
        gs1 gs1Var3 = hs1Var3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gs1Var3.g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z5 = true;
        while (eventType != i6 && (xmlPullParser.getDepth() >= depth || eventType != i5)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                ds1 ds1Var = (ds1) arrayDeque.peek();
                boolean equals = "path".equals(name);
                i = depth;
                nq nqVar = gs1Var3.o;
                if (equals) {
                    cs1 cs1Var = new cs1();
                    cs1Var.f = 0.0f;
                    cs1Var.h = 1.0f;
                    cs1Var.i = 1.0f;
                    cs1Var.j = 0.0f;
                    cs1Var.k = 1.0f;
                    cs1Var.l = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    cs1Var.m = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    cs1Var.n = join2;
                    gs1Var = gs1Var3;
                    cs1Var.o = 4.0f;
                    TypedArray S02 = q30.S0(resources, theme, attributeSet, q30.e);
                    if (q30.t0(xmlPullParser, "pathData")) {
                        String string2 = S02.getString(0);
                        if (string2 != null) {
                            cs1Var.b = string2;
                        }
                        String string3 = S02.getString(2);
                        if (string3 != null) {
                            cs1Var.f162a = q30.E(string3);
                        }
                        cs1Var.g = q30.d0(S02, xmlPullParser, theme, "fillColor", 1);
                        float f3 = cs1Var.i;
                        if (q30.t0(xmlPullParser, "fillAlpha")) {
                            f3 = S02.getFloat(12, f3);
                        }
                        cs1Var.i = f3;
                        int i8 = !q30.t0(xmlPullParser, "strokeLineCap") ? -1 : S02.getInt(8, -1);
                        Paint.Cap cap3 = cs1Var.m;
                        if (i8 != 0) {
                            join = join2;
                            cap = i8 != 1 ? i8 != 2 ? cap3 : Paint.Cap.SQUARE : Paint.Cap.ROUND;
                        } else {
                            join = join2;
                            cap = cap2;
                        }
                        cs1Var.m = cap;
                        int i9 = !q30.t0(xmlPullParser, "strokeLineJoin") ? -1 : S02.getInt(9, -1);
                        cs1Var.n = i9 != 0 ? i9 != 1 ? i9 != 2 ? cs1Var.n : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = cs1Var.o;
                        if (q30.t0(xmlPullParser, "strokeMiterLimit")) {
                            f4 = S02.getFloat(10, f4);
                        }
                        cs1Var.o = f4;
                        cs1Var.e = q30.d0(S02, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = cs1Var.h;
                        if (q30.t0(xmlPullParser, "strokeAlpha")) {
                            f5 = S02.getFloat(11, f5);
                        }
                        cs1Var.h = f5;
                        float f6 = cs1Var.f;
                        if (q30.t0(xmlPullParser, "strokeWidth")) {
                            f6 = S02.getFloat(4, f6);
                        }
                        cs1Var.f = f6;
                        float f7 = cs1Var.k;
                        if (q30.t0(xmlPullParser, "trimPathEnd")) {
                            f7 = S02.getFloat(6, f7);
                        }
                        cs1Var.k = f7;
                        float f8 = cs1Var.l;
                        if (q30.t0(xmlPullParser, "trimPathOffset")) {
                            f8 = S02.getFloat(7, f8);
                        }
                        cs1Var.l = f8;
                        float f9 = cs1Var.j;
                        if (q30.t0(xmlPullParser, "trimPathStart")) {
                            f9 = S02.getFloat(5, f9);
                        }
                        cs1Var.j = f9;
                        int i10 = cs1Var.c;
                        if (q30.t0(xmlPullParser, "fillType")) {
                            i10 = S02.getInt(13, i10);
                        }
                        cs1Var.c = i10;
                    }
                    S02.recycle();
                    ds1Var.b.add(cs1Var);
                    if (cs1Var.getPathName() != null) {
                        nqVar.put(cs1Var.getPathName(), cs1Var);
                    }
                    hs1Var3.f220a |= cs1Var.d;
                    z2 = false;
                    i2 = 1;
                    z5 = false;
                } else {
                    gs1Var = gs1Var3;
                    if ("clip-path".equals(name)) {
                        bs1 bs1Var = new bs1();
                        if (q30.t0(xmlPullParser, "pathData")) {
                            TypedArray S03 = q30.S0(resources, theme, attributeSet, q30.f);
                            String string4 = S03.getString(0);
                            if (string4 != null) {
                                bs1Var.b = string4;
                            }
                            String string5 = S03.getString(1);
                            if (string5 != null) {
                                bs1Var.f162a = q30.E(string5);
                            }
                            bs1Var.c = !q30.t0(xmlPullParser, "fillType") ? 0 : S03.getInt(2, 0);
                            S03.recycle();
                        }
                        ds1Var.b.add(bs1Var);
                        if (bs1Var.getPathName() != null) {
                            nqVar.put(bs1Var.getPathName(), bs1Var);
                        }
                        hs1Var3.f220a = bs1Var.d | hs1Var3.f220a;
                    } else if ("group".equals(name)) {
                        ds1 ds1Var2 = new ds1();
                        TypedArray S04 = q30.S0(resources, theme, attributeSet, q30.d);
                        float f10 = ds1Var2.c;
                        if (q30.t0(xmlPullParser, "rotation")) {
                            f10 = S04.getFloat(5, f10);
                        }
                        ds1Var2.c = f10;
                        i2 = 1;
                        ds1Var2.d = S04.getFloat(1, ds1Var2.d);
                        ds1Var2.e = S04.getFloat(2, ds1Var2.e);
                        float f11 = ds1Var2.f;
                        if (q30.t0(xmlPullParser, "scaleX")) {
                            f11 = S04.getFloat(3, f11);
                        }
                        ds1Var2.f = f11;
                        float f12 = ds1Var2.g;
                        if (q30.t0(xmlPullParser, "scaleY")) {
                            f12 = S04.getFloat(4, f12);
                        }
                        ds1Var2.g = f12;
                        float f13 = ds1Var2.h;
                        if (q30.t0(xmlPullParser, "translateX")) {
                            f13 = S04.getFloat(6, f13);
                        }
                        ds1Var2.h = f13;
                        float f14 = ds1Var2.i;
                        if (q30.t0(xmlPullParser, "translateY")) {
                            f14 = S04.getFloat(7, f14);
                        }
                        ds1Var2.i = f14;
                        z2 = false;
                        String string6 = S04.getString(0);
                        if (string6 != null) {
                            ds1Var2.l = string6;
                        }
                        ds1Var2.c();
                        S04.recycle();
                        ds1Var.b.add(ds1Var2);
                        arrayDeque.push(ds1Var2);
                        if (ds1Var2.getGroupName() != null) {
                            nqVar.put(ds1Var2.getGroupName(), ds1Var2);
                        }
                        hs1Var3.f220a = ds1Var2.k | hs1Var3.f220a;
                    }
                    z2 = false;
                    i2 = 1;
                }
                z = z2;
                i3 = 3;
            } else {
                gs1Var = gs1Var3;
                i = depth;
                i2 = i6;
                z = z3;
                i3 = 3;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i5 = i3;
            z3 = z;
            i6 = i2;
            depth = i;
            gs1Var3 = gs1Var;
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
        this.e = a(hs1Var.c, hs1Var.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.c;
        return drawable != null ? hb0.d(drawable) : this.d.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            hs1 hs1Var = this.d;
            if (hs1Var != null) {
                gs1 gs1Var = hs1Var.b;
                if (gs1Var.n == null) {
                    gs1Var.n = Boolean.valueOf(gs1Var.g.a());
                }
                if (gs1Var.n.booleanValue() || ((colorStateList = this.d.c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.g && super.mutate() == this) {
            hs1 hs1Var = this.d;
            hs1 hs1Var2 = new hs1();
            hs1Var2.c = null;
            hs1Var2.d = l;
            if (hs1Var != null) {
                hs1Var2.f220a = hs1Var.f220a;
                gs1 gs1Var = new gs1(hs1Var.b);
                hs1Var2.b = gs1Var;
                if (hs1Var.b.e != null) {
                    gs1Var.e = new Paint(hs1Var.b.e);
                }
                if (hs1Var.b.d != null) {
                    hs1Var2.b.d = new Paint(hs1Var.b.d);
                }
                hs1Var2.c = hs1Var.c;
                hs1Var2.d = hs1Var.d;
                hs1Var2.e = hs1Var.e;
            }
            this.d = hs1Var2;
            this.g = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        hs1 hs1Var = this.d;
        ColorStateList colorStateList = hs1Var.c;
        if (colorStateList == null || (mode = hs1Var.d) == null) {
            z = false;
        } else {
            this.e = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        gs1 gs1Var = hs1Var.b;
        if (gs1Var.n == null) {
            gs1Var.n = Boolean.valueOf(gs1Var.g.a());
        }
        if (gs1Var.n.booleanValue()) {
            boolean b = hs1Var.b.g.b(iArr);
            hs1Var.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.d.b.getRootAlpha() != i) {
            this.d.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.c;
        if (drawable != null) {
            hb0.e(drawable, z);
        } else {
            this.d.e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.c;
        if (drawable != null) {
            q30.x1(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            ib0.h(drawable, colorStateList);
            return;
        }
        hs1 hs1Var = this.d;
        if (hs1Var.c != colorStateList) {
            hs1Var.c = colorStateList;
            this.e = a(colorStateList, hs1Var.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.c;
        if (drawable != null) {
            ib0.i(drawable, mode);
            return;
        }
        hs1 hs1Var = this.d;
        if (hs1Var.d != mode) {
            hs1Var.d = mode;
            this.e = a(hs1Var.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.c;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
