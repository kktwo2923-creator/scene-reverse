package a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public final class hv {

    /* renamed from: a, reason: collision with root package name */
    public final Paint f223a = new Paint(1);
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public final Paint e;
    public final kx f;
    public final kx g;
    public final float[] h;
    public final float[] i;
    public final Canvas j;
    public long k;
    public int l;
    public float m;
    public float n;
    public float o;
    public float p;
    public double q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;

    public hv() {
        Paint paint = new Paint(1);
        paint.setTypeface(Typeface.MONOSPACE);
        this.b = paint;
        this.c = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setStrokeWidth(1.25f);
        this.d = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(-256);
        paint3.setAlpha(180);
        this.e = paint3;
        this.f = new kx(1);
        this.g = new kx(1);
        this.h = new float[20];
        this.i = new float[24];
        this.j = new Canvas();
        this.k = -1L;
        this.l = -1;
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = 1.0f;
    }

    public final void a(Canvas canvas, br0 br0Var, float f, float f2, boolean z, float f3) {
        int[] iArr;
        long[] jArr;
        float f4;
        int[] iArr2;
        double max;
        float f5;
        float f6;
        char c;
        char c2;
        String format;
        float[] fArr;
        float[] fArr2;
        Paint paint;
        Object obj;
        long j;
        double d;
        float f7;
        long j2;
        long[] jArr2;
        long j3;
        int i;
        long j4;
        float f8;
        double d2;
        long j5;
        float f9;
        int i2;
        Paint paint2;
        float f10;
        Canvas canvas2;
        hv hvVar = this;
        Canvas canvas3 = canvas;
        float f11 = hvVar.v;
        float f12 = 12.0f * f11;
        float f13 = f3 - f12;
        float f14 = (19.0f * f11) + f;
        float f15 = (f + f2) - (15.0f * f11);
        if (f13 <= f12 || f15 <= f14) {
            return;
        }
        int i3 = z ? br0Var.d : br0Var.f55a;
        double d3 = Double.MAX_VALUE;
        double d4 = 0.0d;
        int i4 = 0;
        while (true) {
            iArr = br0Var.f;
            jArr = br0Var.c;
            if (i4 >= i3) {
                break;
            }
            double d5 = z ? iArr[i4] : jArr[i4] / 1000000.0d;
            d3 = Math.min(d3, d5);
            d4 = Math.max(d4, d5);
            i4++;
        }
        if (z) {
            f4 = f12;
            double d6 = 30;
            iArr2 = iArr;
            max = Math.max(60.0d, d6 * Math.ceil(d4 / d6));
        } else {
            f4 = f12;
            iArr2 = iArr;
            double d7 = 5;
            max = Math.max(20.0d, d7 * Math.ceil(d4 / d7));
        }
        double d8 = max;
        Locale locale = Locale.US;
        String format2 = String.format(locale, "%.0f", Arrays.copyOf(new Object[]{Double.valueOf(d8)}, 1));
        xk1.z(format2, "format(locale, format, *args)");
        Paint paint3 = hvVar.b;
        paint3.setTextSize(hvVar.v * 9.0f);
        float max2 = (hvVar.v * 5.0f) + Math.max(paint3.measureText("000"), paint3.measureText(format2)) + f4;
        if (f13 <= max2) {
            return;
        }
        double d9 = d3;
        double d10 = br0Var.h;
        if (i3 == 0) {
            format = z ? "FPS (1s samples): waiting" : "Frametime (ms): waiting";
            f5 = f14;
            f6 = f15;
            c2 = 3;
            c = 4;
        } else if (z) {
            f5 = f14;
            f6 = f15;
            c = 4;
            format = String.format(locale, "FPS (1s, %ds) avg %.1f  min %.0f  max %.0f", Arrays.copyOf(new Object[]{Integer.valueOf(i3), Double.valueOf(br0Var.i), Double.valueOf(d9), Double.valueOf(d4)}, 4));
            xk1.z(format, "format(locale, format, *args)");
            c2 = 3;
        } else {
            f5 = f14;
            f6 = f15;
            c = 4;
            Object[] objArr = {Double.valueOf(d10), Double.valueOf(d9), Double.valueOf(d4)};
            c2 = 3;
            format = String.format(locale, "Frametime (ms) avg %.2f  min %.2f  max %.2f", Arrays.copyOf(objArr, 3));
            xk1.z(format, "format(locale, format, *args)");
        }
        paint3.setColor(z ? -16711681 : -16711936);
        paint3.setTextSize(hvVar.v * 10.0f);
        float measureText = paint3.measureText(format);
        float f16 = f13 - f4;
        if (measureText > f16) {
            paint3.setTextSize(((10.0f * hvVar.v) * f16) / measureText);
        }
        canvas3.drawText(format, f4, (11.0f * hvVar.v) + f, paint3);
        paint3.setColor(-3355444);
        paint3.setTextSize(hvVar.v * 9.0f);
        Paint paint4 = hvVar.f223a;
        paint4.setColor(-12303292);
        paint4.setStrokeWidth(1.0f * hvVar.v);
        int i5 = 5;
        float f17 = f6;
        canvas.drawLine(max2, f6, f13, f17, paint4);
        canvas.drawLine(max2, f5, max2, f17, paint4);
        paint4.setColor(-7829368);
        float f18 = f6 - f5;
        boolean z2 = f18 >= 60.0f * hvVar.v;
        int i6 = 0;
        while (true) {
            fArr = hvVar.i;
            if (i6 >= 6) {
                break;
            }
            float f19 = f6 - ((i6 * f18) / i5);
            int i7 = i6 * 4;
            fArr[i7] = max2 - (hvVar.v * 3.0f);
            fArr[i7 + 1] = f19;
            fArr[i7 + 2] = max2;
            fArr[i7 + 3] = f19;
            if (z2 || i6 == 0) {
                i2 = 5;
            } else {
                i2 = 5;
                if (i6 != 5) {
                    paint2 = paint4;
                    f10 = f6;
                    canvas2 = canvas3;
                    i6++;
                    f6 = f10;
                    canvas3 = canvas2;
                    paint4 = paint2;
                    i5 = 5;
                }
            }
            paint2 = paint4;
            String valueOf = String.valueOf(Math.round((i6 * d8) / i2));
            float f20 = hvVar.v;
            float max3 = Math.max((7.0f * f20) + f5, (f20 * 3.0f) + f19);
            f10 = f6;
            canvas2 = canvas;
            canvas2.drawText(valueOf, (max2 - (hvVar.v * 5.0f)) - paint3.measureText(valueOf), Math.min(f10, max3), paint3);
            i6++;
            f6 = f10;
            canvas3 = canvas2;
            paint4 = paint2;
            i5 = 5;
        }
        Paint paint5 = paint4;
        float f21 = f6;
        Canvas canvas4 = canvas3;
        canvas4.drawLines(fArr, paint5);
        int i8 = 0;
        while (true) {
            fArr2 = hvVar.h;
            if (i8 >= 5) {
                break;
            }
            float f22 = (((f13 - max2) * i8) / 4) + max2;
            int i9 = i8 * 4;
            fArr2[i9] = f22;
            fArr2[i9 + 1] = f21;
            fArr2[i9 + 2] = f22;
            fArr2[i9 + 3] = ((i8 % 2 == 0 ? 4.0f : 2.5f) * hvVar.v) + f21;
            i8++;
        }
        canvas4.drawLines(fArr2, paint5);
        String str = z ? "-120s" : "-1s";
        String str2 = z ? "-60s" : "-0.5s";
        float f23 = (13.0f * hvVar.v) + f21;
        float measureText2 = f13 - paint3.measureText("now");
        float measureText3 = paint3.measureText(str2);
        float f24 = ((max2 + f13) - measureText3) / 2;
        float measureText4 = paint3.measureText(str) + max2;
        canvas4.drawText(str, max2, f23, paint3);
        if (measureText2 >= (hvVar.v * 4.0f) + measureText4) {
            canvas4.drawText("now", measureText2, f23, paint3);
        }
        float f25 = hvVar.v * 4.0f;
        if (f24 >= f25 + measureText4 && f24 + measureText3 + f25 <= measureText2) {
            canvas4.drawText(str2, f24, f23, paint3);
        }
        long j6 = z ? 120000000000L : 1000000000L;
        if (i3 == 0) {
            if (z) {
                hvVar.l = -1;
                return;
            }
            return;
        }
        long j7 = br0Var.g;
        long[] jArr3 = br0Var.e;
        long j8 = z ? jArr3[i3 - 1] : j7;
        kx kxVar = z ? hvVar.g : hvVar.f;
        if (z && hvVar.k == j8 && hvVar.l == i3 && hvVar.m == max2 && hvVar.n == f13 && hvVar.o == f5 && hvVar.p == f21 && hvVar.q == d8) {
            j = j6;
            j2 = j8;
            paint = paint3;
            d = d8;
            f7 = f5;
        } else {
            long j9 = j8 - j6;
            long j10 = j8;
            ((Path) kxVar.b).rewind();
            kxVar.f334a = 0;
            float f26 = f21;
            paint = paint3;
            float f27 = max2;
            float f28 = f27;
            int i10 = 0;
            boolean z3 = false;
            while (true) {
                obj = kxVar.b;
                if (i10 >= i3) {
                    break;
                }
                if (z) {
                    j4 = jArr3[i10];
                    jArr2 = jArr3;
                    j3 = j10;
                    i = i3;
                } else {
                    jArr2 = jArr3;
                    j3 = j10;
                    i = i3;
                    j4 = br0Var.b[i10];
                }
                if (z) {
                    f8 = f26;
                    d2 = iArr2[i10];
                } else {
                    f8 = f26;
                    d2 = jArr[i10] / 1000000.0d;
                }
                if (z) {
                    f9 = f27;
                    j5 = 1000000000;
                } else {
                    j5 = jArr[i10];
                    f9 = f27;
                }
                double max4 = Math.max(j9, j4 - j5) - j9;
                int i11 = i10;
                boolean z4 = z3;
                double d11 = j6;
                long j11 = j6;
                double d12 = f13 - max2;
                float f29 = ((float) ((max4 / d11) * d12)) + max2;
                float f30 = f18;
                float f31 = ((float) (((j4 - j9) / d11) * d12)) + max2;
                if (f31 > f29) {
                    f18 = f30;
                    f26 = f21 - ((float) ((d2 / d8) * f18));
                    if (!z4) {
                        ((Path) obj).moveTo(f29, f21);
                        z4 = true;
                    } else if (f29 > f9) {
                        Path path = (Path) obj;
                        path.lineTo(f9, f21);
                        path.lineTo(f29, f21);
                    } else {
                        float f32 = f9;
                        if (f29 == f32 && f32 - f28 >= 2.0f && f31 - f29 >= 2.0f) {
                            float max5 = Math.max(f8, f26);
                            if (max5 < f21) {
                                int i12 = kxVar.f334a + 4;
                                float[] fArr3 = (float[]) kxVar.c;
                                if (i12 > fArr3.length) {
                                    float[] copyOf = Arrays.copyOf(fArr3, fArr3.length * 2);
                                    xk1.z(copyOf, "copyOf(this, newSize)");
                                    kxVar.c = copyOf;
                                }
                                float[] fArr4 = (float[]) kxVar.c;
                                int i13 = kxVar.f334a;
                                fArr4[i13] = f29;
                                fArr4[i13 + 1] = max5;
                                fArr4[i13 + 2] = f29;
                                kxVar.f334a = i13 + 4;
                                fArr4[i13 + 3] = f21;
                            }
                        }
                    }
                    Path path2 = (Path) obj;
                    path2.lineTo(f29, f26);
                    path2.lineTo(f31, f26);
                    f27 = f31;
                    f28 = f29;
                } else {
                    f18 = f30;
                    f26 = f8;
                    f27 = f9;
                }
                i10 = i11 + 1;
                i3 = i;
                jArr3 = jArr2;
                j10 = j3;
                z3 = z4;
                j6 = j11;
            }
            j = j6;
            float f33 = f27;
            long j12 = j10;
            int i14 = i3;
            if (z3) {
                Path path3 = (Path) obj;
                path3.lineTo(f33, f21);
                path3.close();
            }
            hvVar = this;
            if (z) {
                j2 = j12;
                hvVar.k = j2;
                hvVar.l = i14;
                hvVar.m = max2;
                hvVar.n = f13;
                f7 = f5;
                hvVar.o = f7;
                hvVar.p = f21;
                d = d8;
                hvVar.q = d;
            } else {
                d = d8;
                f7 = f5;
                j2 = j12;
            }
        }
        Paint paint6 = hvVar.c;
        paint6.setColor(z ? Color.rgb(0, 210, 210) : Color.rgb(0, 210, 0));
        Paint paint7 = hvVar.d;
        paint7.setColor(z ? Color.rgb(0, 175, 175) : Color.rgb(0, 175, 0));
        canvas.save();
        canvas.clipRect(max2, f7, f13, f21);
        if (z) {
            canvas.translate(-((float) (((j7 - j2) / j) * (f13 - max2))), 0.0f);
        }
        canvas.drawPath((Path) kxVar.b, paint6);
        int i15 = kxVar.f334a;
        if (i15 > 0) {
            canvas.drawLines((float[]) kxVar.c, 0, i15, paint7);
        }
        canvas.restore();
        if (z) {
            return;
        }
        float f34 = f21 - ((float) ((d10 / d) * f18));
        Paint paint8 = hvVar.e;
        paint8.setStrokeWidth(0.75f * hvVar.v);
        canvas.drawLine(max2 - (hvVar.v * 3.0f), f34, f13, f34, paint8);
        Paint paint9 = paint;
        paint9.setColor(-256);
        float f35 = hvVar.v;
        canvas.drawText("avg", (f13 - paint9.measureText("avg")) - (2.0f * hvVar.v), Math.max((8.0f * f35) + f7, f34 - (f35 * 2.0f)), paint9);
    }
}
