package a;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ak1 extends gk1 {
    public final /* synthetic */ List c;
    public final /* synthetic */ Matrix d;

    public ak1(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.d = matrix;
    }

    @Override // a.gk1
    public final void a(Matrix matrix, vj1 vj1Var, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((gk1) it.next()).a(this.d, vj1Var, i, canvas);
        }
    }
}
