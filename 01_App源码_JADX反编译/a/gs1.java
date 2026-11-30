package a;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gs1 {
    public static final Matrix p = new Matrix();

    /* renamed from: a, reason: collision with root package name */
    public final Path f195a;
    public final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final ds1 g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final nq o;

    public gs1() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new nq();
        this.g = new ds1();
        this.f195a = new Path();
        this.b = new Path();
    }

    public gs1(gs1 gs1Var) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        nq nqVar = new nq();
        this.o = nqVar;
        this.g = new ds1(gs1Var.g, nqVar);
        this.f195a = new Path(gs1Var.f195a);
        this.b = new Path(gs1Var.b);
        this.h = gs1Var.h;
        this.i = gs1Var.i;
        this.j = gs1Var.j;
        this.k = gs1Var.k;
        this.l = gs1Var.l;
        this.m = gs1Var.m;
        String str = gs1Var.m;
        if (str != null) {
            nqVar.put(str, this);
        }
        this.n = gs1Var.n;
    }

    public final void a(ds1 ds1Var, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        float f;
        ds1Var.f115a.set(matrix);
        Matrix matrix2 = ds1Var.f115a;
        matrix2.preConcat(ds1Var.j);
        canvas.save();
        char c = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = ds1Var.b;
            if (i4 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            es1 es1Var = (es1) arrayList.get(i4);
            if (es1Var instanceof ds1) {
                a((ds1) es1Var, matrix2, canvas, i, i2);
            } else if (es1Var instanceof fs1) {
                fs1 fs1Var = (fs1) es1Var;
                float f2 = i / this.j;
                float f3 = i2 / this.k;
                float min = Math.min(f2, f3);
                Matrix matrix3 = this.c;
                matrix3.set(matrix2);
                matrix3.postScale(f2, f3);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                i3 = i4;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f4 = (fArr[0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f4) / max : 0.0f;
                if (abs != 0.0f) {
                    fs1Var.getClass();
                    Path path = this.f195a;
                    path.reset();
                    s71[] s71VarArr = fs1Var.f162a;
                    if (s71VarArr != null) {
                        s71.b(s71VarArr, path);
                    }
                    Path path2 = this.b;
                    path2.reset();
                    if (fs1Var instanceof bs1) {
                        path2.setFillType(fs1Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix3);
                        canvas.clipPath(path2);
                    } else {
                        cs1 cs1Var = (cs1) fs1Var;
                        float f5 = cs1Var.j;
                        if (f5 != 0.0f || cs1Var.k != 1.0f) {
                            float f6 = cs1Var.l;
                            float f7 = (f5 + f6) % 1.0f;
                            float f8 = (cs1Var.k + f6) % 1.0f;
                            if (this.f == null) {
                                this.f = new PathMeasure();
                            }
                            this.f.setPath(path, false);
                            float length = this.f.getLength();
                            float f9 = f7 * length;
                            float f10 = f8 * length;
                            path.reset();
                            if (f9 > f10) {
                                this.f.getSegment(f9, length, path, true);
                                f = 0.0f;
                                this.f.getSegment(0.0f, f10, path, true);
                            } else {
                                f = 0.0f;
                                this.f.getSegment(f9, f10, path, true);
                            }
                            path.rLineTo(f, f);
                        }
                        path2.addPath(path, matrix3);
                        kx kxVar = cs1Var.g;
                        if ((((Shader) kxVar.b) == null && kxVar.f334a == 0) ? false : true) {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Object obj = kxVar.b;
                            if (((Shader) obj) != null) {
                                Shader shader = (Shader) obj;
                                shader.setLocalMatrix(matrix3);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(cs1Var.i * 255.0f));
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i5 = kxVar.f334a;
                                float f11 = cs1Var.i;
                                PorterDuff.Mode mode = js1.l;
                                paint2.setColor((i5 & 16777215) | (((int) (Color.alpha(i5) * f11)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(cs1Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        kx kxVar2 = cs1Var.e;
                        if (((Shader) kxVar2.b) != null || kxVar2.f334a != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = cs1Var.n;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = cs1Var.m;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(cs1Var.o);
                            Object obj2 = kxVar2.b;
                            if (((Shader) obj2) != null) {
                                Shader shader2 = (Shader) obj2;
                                shader2.setLocalMatrix(matrix3);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(cs1Var.h * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i6 = kxVar2.f334a;
                                float f12 = cs1Var.h;
                                PorterDuff.Mode mode2 = js1.l;
                                paint4.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f12)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(cs1Var.f * abs * min);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i4 = i3 + 1;
                c = 0;
            }
            i3 = i4;
            i4 = i3 + 1;
            c = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }
}
