package a;

import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class e61 implements eu {
    public final a61 c;
    public final /* synthetic */ androidx.activity.a d;

    public e61(androidx.activity.a aVar, a61 a61Var) {
        this.d = aVar;
        this.c = a61Var;
    }

    @Override // a.eu
    public final void cancel() {
        androidx.activity.a aVar = this.d;
        ArrayDeque arrayDeque = aVar.b;
        a61 a61Var = this.c;
        arrayDeque.remove(a61Var);
        a61Var.b.remove(this);
        if (kt.a()) {
            a61Var.c = null;
            aVar.c();
        }
    }
}
