package a;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class v40 implements Iterator, bx0 {
    public int c = -1;
    public int d;
    public int e;
    public qv0 f;
    public int g;
    public final /* synthetic */ w40 h;

    public v40(w40 w40Var) {
        this.h = w40Var;
        int F = xk1.F(w40Var.b, 0, w40Var.f672a.length());
        this.d = F;
        this.e = F;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r7 < r3) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i = this.e;
        if (i < 0) {
            this.c = 0;
            this.f = null;
            return;
        }
        w40 w40Var = this.h;
        int i2 = w40Var.c;
        CharSequence charSequence = w40Var.f672a;
        if (i2 > 0) {
            int i3 = this.g + 1;
            this.g = i3;
        }
        if (i <= charSequence.length()) {
            y61 y61Var = (y61) w40Var.d.g(charSequence, Integer.valueOf(this.e));
            if (y61Var == null) {
                this.f = new qv0(this.d, am1.f2(charSequence), 1);
                this.e = -1;
            } else {
                int intValue = ((Number) y61Var.c).intValue();
                int intValue2 = ((Number) y61Var.d).intValue();
                this.f = intValue <= Integer.MIN_VALUE ? qv0.f : new qv0(this.d, intValue - 1, 1);
                int i4 = intValue + intValue2;
                this.d = i4;
                this.e = i4 + (intValue2 == 0 ? 1 : 0);
            }
            this.c = 1;
        }
        this.f = new qv0(this.d, am1.f2(charSequence), 1);
        this.e = -1;
        this.c = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c == -1) {
            a();
        }
        return this.c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.c == -1) {
            a();
        }
        if (this.c == 0) {
            throw new NoSuchElementException();
        }
        qv0 qv0Var = this.f;
        xk1.y(qv0Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f = null;
        this.c = -1;
        return qv0Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
