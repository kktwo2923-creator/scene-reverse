package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wt0 extends py {
    public float d0 = -1.0f;
    public int e0 = -1;
    public int f0 = -1;
    public ay g0 = this.y;
    public int h0 = 0;

    public wt0() {
        this.G.clear();
        this.G.add(this.g0);
        int length = this.F.length;
        for (int i = 0; i < length; i++) {
            this.F[i] = this.g0;
        }
    }

    @Override // a.py
    public final void B(yy0 yy0Var) {
        if (this.I == null) {
            return;
        }
        ay ayVar = this.g0;
        yy0Var.getClass();
        int m = yy0.m(ayVar);
        if (this.h0 == 1) {
            this.N = m;
            this.O = 0;
            w(this.I.j());
            z(0);
            return;
        }
        this.N = 0;
        this.O = m;
        z(this.I.m());
        w(0);
    }

    public final void C(int i) {
        if (this.h0 == i) {
            return;
        }
        this.h0 = i;
        ArrayList arrayList = this.G;
        arrayList.clear();
        if (this.h0 == 1) {
            this.g0 = this.x;
        } else {
            this.g0 = this.y;
        }
        arrayList.add(this.g0);
        ay[] ayVarArr = this.F;
        int length = ayVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            ayVarArr[i2] = this.g0;
        }
    }

    @Override // a.py
    public final void b(yy0 yy0Var) {
        qy qyVar = (qy) this.I;
        if (qyVar == null) {
            return;
        }
        ay h = qyVar.h(2);
        ay h2 = qyVar.h(4);
        py pyVar = this.I;
        boolean z = pyVar != null && pyVar.c0[0] == 2;
        if (this.h0 == 0) {
            h = qyVar.h(3);
            h2 = qyVar.h(5);
            py pyVar2 = this.I;
            z = pyVar2 != null && pyVar2.c0[1] == 2;
        }
        if (this.e0 != -1) {
            el1 j = yy0Var.j(this.g0);
            yy0Var.e(j, yy0Var.j(h), this.e0, 8);
            if (z) {
                yy0Var.f(yy0Var.j(h2), j, 0, 5);
                return;
            }
            return;
        }
        if (this.f0 != -1) {
            el1 j2 = yy0Var.j(this.g0);
            el1 j3 = yy0Var.j(h2);
            yy0Var.e(j2, j3, -this.f0, 8);
            if (z) {
                yy0Var.f(j2, yy0Var.j(h), 0, 5);
                yy0Var.f(j3, j2, 0, 5);
                return;
            }
            return;
        }
        if (this.d0 != -1.0f) {
            el1 j4 = yy0Var.j(this.g0);
            el1 j5 = yy0Var.j(h2);
            float f = this.d0;
            pq k = yy0Var.k();
            k.d.c(j4, -1.0f);
            k.d.c(j5, f);
            yy0Var.c(k);
        }
    }

    @Override // a.py
    public final boolean c() {
        return true;
    }

    @Override // a.py
    public final ay h(int i) {
        if (i == 0) {
            throw null;
        }
        switch (i - 1) {
            case ShellHandlerBase.EVENT_START /* 0 */:
            case 5:
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            case 7:
            case 8:
                return null;
            case 1:
            case 3:
                if (this.h0 == 1) {
                    return this.g0;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                if (this.h0 == 0) {
                    return this.g0;
                }
                break;
        }
        throw new AssertionError(dl1.z(i));
    }
}
