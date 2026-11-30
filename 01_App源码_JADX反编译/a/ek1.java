package a;

import android.graphics.Matrix;
import android.graphics.Path;

/* loaded from: classes.dex */
public final class ek1 extends fk1 {
    public float b;
    public float c;

    @Override // a.fk1
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f155a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.b, this.c);
        path.transform(matrix);
    }
}
