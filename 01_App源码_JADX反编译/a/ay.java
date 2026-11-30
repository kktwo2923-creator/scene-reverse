package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ay {
    public final py b;
    public final int c;
    public ay d;
    public el1 g;

    /* renamed from: a, reason: collision with root package name */
    public HashSet f36a = null;
    public int e = 0;
    public int f = -1;

    public ay(py pyVar, int i) {
        this.b = pyVar;
        this.c = i;
    }

    public final void a(ay ayVar, int i) {
        b(ayVar, i, -1, false);
    }

    public final boolean b(ay ayVar, int i, int i2, boolean z) {
        if (ayVar == null) {
            h();
            return true;
        }
        if (!z && !g(ayVar)) {
            return false;
        }
        this.d = ayVar;
        if (ayVar.f36a == null) {
            ayVar.f36a = new HashSet();
        }
        this.d.f36a.add(this);
        if (i > 0) {
            this.e = i;
        } else {
            this.e = 0;
        }
        this.f = i2;
        return true;
    }

    public final int c() {
        ay ayVar;
        if (this.b.V == 8) {
            return 0;
        }
        int i = this.f;
        return (i <= -1 || (ayVar = this.d) == null || ayVar.b.V != 8) ? this.e : i;
    }

    public final ay d() {
        int i = this.c;
        int C = dl1.C(i);
        py pyVar = this.b;
        switch (C) {
            case ShellHandlerBase.EVENT_START /* 0 */:
            case 5:
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
            case 7:
            case 8:
                return null;
            case 1:
                return pyVar.z;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return pyVar.A;
            case 3:
                return pyVar.x;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                return pyVar.y;
            default:
                throw new AssertionError(dl1.z(i));
        }
    }

    public final boolean e() {
        HashSet hashSet = this.f36a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ay) it.next()).d().f()) {
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.d != null;
    }

    public final boolean g(ay ayVar) {
        if (ayVar == null) {
            return false;
        }
        int i = this.c;
        py pyVar = ayVar.b;
        int i2 = ayVar.c;
        if (i2 == i) {
            return i != 6 || (pyVar.w && this.b.w);
        }
        switch (dl1.C(i)) {
            case ShellHandlerBase.EVENT_START /* 0 */:
            case 5:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z = i2 == 2 || i2 == 4;
                if (pyVar instanceof wt0) {
                    return z || i2 == 8;
                }
                return z;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                boolean z2 = i2 == 3 || i2 == 5;
                if (pyVar instanceof wt0) {
                    return z2 || i2 == 9;
                }
                return z2;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                return (i2 == 6 || i2 == 8 || i2 == 9) ? false : true;
            default:
                throw new AssertionError(dl1.z(i));
        }
    }

    public final void h() {
        HashSet hashSet;
        ay ayVar = this.d;
        if (ayVar != null && (hashSet = ayVar.f36a) != null) {
            hashSet.remove(this);
        }
        this.d = null;
        this.e = 0;
        this.f = -1;
    }

    public final void i() {
        el1 el1Var = this.g;
        if (el1Var == null) {
            this.g = new el1(1);
        } else {
            el1Var.c();
        }
    }

    public final String toString() {
        return this.b.W + ":" + dl1.z(this.c);
    }
}
