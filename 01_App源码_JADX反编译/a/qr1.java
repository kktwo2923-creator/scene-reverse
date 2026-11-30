package a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public final class qr1 extends ReplacementSpan {
    public final id0 b;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f499a = new Paint.FontMetricsInt();
    public float c = 1.0f;

    public qr1(id0 id0Var) {
        if (id0Var == null) {
            throw new NullPointerException("metadata cannot be null");
        }
        this.b = id0Var;
    }

    @Override // android.text.style.ReplacementSpan
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f499a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        id0 id0Var = this.b;
        this.c = abs / (id0Var.c().a(14) != 0 ? r8.b.getShort(r1 + r8.f416a) : (short) 0);
        s31 c = id0Var.c();
        int a2 = c.a(14);
        if (a2 != 0) {
            c.b.getShort(a2 + c.f416a);
        }
        short s = (short) ((id0Var.c().a(12) != 0 ? r5.b.getShort(r7 + r5.f416a) : (short) 0) * this.c);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        xc0.a().getClass();
        id0 id0Var = this.b;
        hm1 hm1Var = id0Var.b;
        Typeface typeface = (Typeface) hm1Var.f;
        Typeface typeface2 = paint.getTypeface();
        paint.setTypeface(typeface);
        canvas.drawText((char[]) hm1Var.d, id0Var.f243a * 2, 2, f, i4, paint);
        paint.setTypeface(typeface2);
    }
}
