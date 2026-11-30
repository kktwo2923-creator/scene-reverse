package a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class bk1 extends gk1 {
    public final dk1 c;

    public bk1(dk1 dk1Var) {
        this.c = dk1Var;
    }

    @Override // a.gk1
    public final void a(Matrix matrix, vj1 vj1Var, int i, Canvas canvas) {
        dk1 dk1Var = this.c;
        float f = dk1Var.f;
        float f2 = dk1Var.g;
        RectF rectF = new RectF(dk1Var.b, dk1Var.c, dk1Var.d, dk1Var.e);
        vj1Var.getClass();
        boolean z = f2 < 0.0f;
        Path path = vj1Var.g;
        int[] iArr = vj1.k;
        if (z) {
            iArr[0] = 0;
            iArr[1] = vj1Var.f;
            iArr[2] = vj1Var.e;
            iArr[3] = vj1Var.d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            iArr[0] = 0;
            iArr[1] = vj1Var.d;
            iArr[2] = vj1Var.e;
            iArr[3] = vj1Var.f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / width);
        float[] fArr = vj1.l;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = vj1Var.b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, vj1Var.h);
        }
        canvas.drawArc(rectF, f, f2, true, paint);
        canvas.restore();
    }
}
