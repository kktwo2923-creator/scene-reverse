package a;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;

/* loaded from: classes.dex */
public final class zj1 {

    /* renamed from: a, reason: collision with root package name */
    public final hk1[] f769a = new hk1[4];
    public final Matrix[] b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];
    public final PointF d = new PointF();
    public final Path e = new Path();
    public final Path f = new Path();
    public final hk1 g = new hk1();
    public final float[] h = new float[2];
    public final float[] i = new float[2];
    public final Path j = new Path();
    public final Path k = new Path();
    public final boolean l = true;

    public zj1() {
        for (int i = 0; i < 4; i++) {
            this.f769a[i] = new hk1();
            this.b[i] = new Matrix();
            this.c[i] = new Matrix();
        }
    }

    public final void a(xj1 xj1Var, float f, RectF rectF, of ofVar, Path path) {
        int i;
        Matrix[] matrixArr;
        float[] fArr;
        Matrix[] matrixArr2;
        hk1[] hk1VarArr;
        Path path2;
        of ofVar2;
        int i2;
        zj1 zj1Var = this;
        of ofVar3 = ofVar;
        Path path3 = path;
        path.rewind();
        Path path4 = zj1Var.e;
        path4.rewind();
        Path path5 = zj1Var.f;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            i = 4;
            matrixArr = zj1Var.c;
            fArr = zj1Var.h;
            matrixArr2 = zj1Var.b;
            hk1VarArr = zj1Var.f769a;
            if (i3 >= 4) {
                break;
            }
            zz zzVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? xj1Var.f : xj1Var.e : xj1Var.h : xj1Var.g;
            xk1 xk1Var = i3 != 1 ? i3 != 2 ? i3 != 3 ? xj1Var.b : xj1Var.f716a : xj1Var.d : xj1Var.c;
            hk1 hk1Var = hk1VarArr[i3];
            xk1Var.getClass();
            xk1Var.g0(f, zzVar.a(rectF), hk1Var);
            int i4 = i3 + 1;
            float f2 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            PointF pointF = zj1Var.d;
            if (i3 == 1) {
                i2 = i4;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                i2 = i4;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                i2 = i4;
                pointF.set(rectF.right, rectF.top);
            } else {
                i2 = i4;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i3].setTranslate(pointF.x, pointF.y);
            matrixArr2[i3].preRotate(f2);
            hk1 hk1Var2 = hk1VarArr[i3];
            fArr[0] = hk1Var2.c;
            fArr[1] = hk1Var2.d;
            matrixArr2[i3].mapPoints(fArr);
            matrixArr[i3].reset();
            matrixArr[i3].setTranslate(fArr[0], fArr[1]);
            matrixArr[i3].preRotate(f2);
            i3 = i2;
        }
        int i5 = 0;
        while (i5 < i) {
            hk1 hk1Var3 = hk1VarArr[i5];
            fArr[0] = hk1Var3.f214a;
            fArr[1] = hk1Var3.b;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 0) {
                path3.moveTo(fArr[0], fArr[1]);
            } else {
                path3.lineTo(fArr[0], fArr[1]);
            }
            hk1VarArr[i5].b(matrixArr2[i5], path3);
            if (ofVar3 != null) {
                hk1 hk1Var4 = hk1VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                BitSet bitSet = ((f21) ofVar3.c).f;
                hk1Var4.getClass();
                bitSet.set(i5, false);
                gk1[] gk1VarArr = ((f21) ofVar3.c).d;
                hk1Var4.a(hk1Var4.f);
                gk1VarArr[i5] = new ak1(new ArrayList(hk1Var4.h), new Matrix(matrix));
            }
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            hk1 hk1Var5 = hk1VarArr[i5];
            fArr[0] = hk1Var5.c;
            fArr[1] = hk1Var5.d;
            matrixArr2[i5].mapPoints(fArr);
            hk1 hk1Var6 = hk1VarArr[i7];
            float f3 = hk1Var6.f214a;
            float[] fArr2 = zj1Var.i;
            fArr2[0] = f3;
            fArr2[1] = hk1Var6.b;
            matrixArr2[i7].mapPoints(fArr2);
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            hk1 hk1Var7 = hk1VarArr[i5];
            fArr[0] = hk1Var7.c;
            fArr[1] = hk1Var7.d;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 1 || i5 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            hk1 hk1Var8 = zj1Var.g;
            hk1Var8.d(0.0f, 270.0f, 0.0f);
            (i5 != 1 ? i5 != 2 ? i5 != 3 ? xj1Var.j : xj1Var.i : xj1Var.l : xj1Var.k).getClass();
            hk1Var8.c(max, 0.0f);
            Path path6 = zj1Var.j;
            path6.reset();
            hk1Var8.b(matrixArr[i5], path6);
            if (zj1Var.l && (zj1Var.b(path6, i5) || zj1Var.b(path6, i7))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = hk1Var8.f214a;
                fArr[1] = hk1Var8.b;
                matrixArr[i5].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                hk1Var8.b(matrixArr[i5], path4);
                ofVar2 = ofVar;
                path2 = path;
            } else {
                path2 = path;
                hk1Var8.b(matrixArr[i5], path2);
                ofVar2 = ofVar;
            }
            if (ofVar2 != null) {
                Matrix matrix2 = matrixArr[i5];
                ((f21) ofVar2.c).f.set(i5 + 4, false);
                gk1[] gk1VarArr2 = ((f21) ofVar2.c).e;
                hk1Var8.a(hk1Var8.f);
                gk1VarArr2[i5] = new ak1(new ArrayList(hk1Var8.h), new Matrix(matrix2));
            }
            zj1Var = this;
            path3 = path2;
            i5 = i6;
            i = 4;
            ofVar3 = ofVar2;
        }
        Path path7 = path3;
        path.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public final boolean b(Path path, int i) {
        Path path2 = this.k;
        path2.reset();
        this.f769a[i].b(this.b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
