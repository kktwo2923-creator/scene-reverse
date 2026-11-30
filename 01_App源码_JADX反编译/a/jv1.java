package a;

import android.graphics.Matrix;
import android.view.View;

/* loaded from: classes.dex */
public abstract class jv1 extends iv1 {
    public static boolean e = true;
    public static boolean f = true;

    public void d0(View view, Matrix matrix) {
        if (e) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                e = false;
            }
        }
    }

    public void e0(View view, Matrix matrix) {
        if (f) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f = false;
            }
        }
    }
}
