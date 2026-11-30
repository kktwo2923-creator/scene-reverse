package a;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;

/* loaded from: classes.dex */
public final class ck1 extends gk1 {
    public final ek1 c;
    public final float d;
    public final float e;

    public ck1(ek1 ek1Var, float f, float f2) {
        this.c = ek1Var;
        this.d = f;
        this.e = f2;
    }

    @Override // a.gk1
    public final void a(Matrix matrix, vj1 vj1Var, int i, Canvas canvas) {
        ek1 ek1Var = this.c;
        float f = ek1Var.c;
        float f2 = this.e;
        float f3 = ek1Var.b;
        float f4 = this.d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f - f2, f3 - f4), 0.0f);
        Matrix matrix2 = this.f190a;
        matrix2.set(matrix);
        matrix2.preTranslate(f4, f2);
        matrix2.preRotate(b());
        vj1Var.getClass();
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = vj1.i;
        iArr[0] = vj1Var.f;
        iArr[1] = vj1Var.e;
        iArr[2] = vj1Var.d;
        Paint paint = vj1Var.c;
        float f5 = rectF.left;
        paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, vj1.j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        ek1 ek1Var = this.c;
        return (float) Math.toDegrees(Math.atan((ek1Var.c - this.e) / (ek1Var.b - this.d)));
    }
}
