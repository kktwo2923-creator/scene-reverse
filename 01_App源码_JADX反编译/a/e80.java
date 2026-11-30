package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e80 implements el {
    public final /* synthetic */ ed1 c;
    public final /* synthetic */ ArrayList d;

    public e80(ed1 ed1Var, ArrayList arrayList) {
        this.c = ed1Var;
        this.d = arrayList;
    }

    @Override // a.el
    public final void a(int i) {
        this.c.c = this.d.get(i);
    }
}
