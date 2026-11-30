package a;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hk1 {

    /* renamed from: a, reason: collision with root package name */
    public float f214a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public hk1() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f) {
        float f2 = this.e;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.c;
        float f5 = this.d;
        dk1 dk1Var = new dk1(f4, f5, f4, f5);
        dk1Var.f = this.e;
        dk1Var.g = f3;
        this.h.add(new bk1(dk1Var));
        this.e = f;
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fk1) arrayList.get(i)).a(matrix, path);
        }
    }

    public final void c(float f, float f2) {
        ek1 ek1Var = new ek1();
        ek1Var.b = f;
        ek1Var.c = f2;
        this.g.add(ek1Var);
        ck1 ck1Var = new ck1(ek1Var, this.c, this.d);
        float b = ck1Var.b() + 270.0f;
        float b2 = ck1Var.b() + 270.0f;
        a(b);
        this.h.add(ck1Var);
        this.e = b2;
        this.c = f;
        this.d = f2;
    }

    public final void d(float f, float f2, float f3) {
        this.f214a = 0.0f;
        this.b = f;
        this.c = 0.0f;
        this.d = f;
        this.e = f2;
        this.f = (f2 + f3) % 360.0f;
        this.g.clear();
        this.h.clear();
    }
}
