package a;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class w40 implements sj1 {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f672a;
    public final int b;
    public final int c;
    public final as0 d;

    public w40(CharSequence charSequence, int i, int i2, zl1 zl1Var) {
        xk1.A(charSequence, "input");
        this.f672a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = zl1Var;
    }

    @Override // a.sj1
    public final Iterator iterator() {
        return new v40(this);
    }
}
