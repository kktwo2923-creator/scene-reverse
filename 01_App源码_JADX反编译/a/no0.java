package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class no0 implements mo0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f417a;
    public final int b;
    public final /* synthetic */ oo0 c;

    public no0(oo0 oo0Var, int i, int i2) {
        this.c = oo0Var;
        this.f417a = i;
        this.b = i2;
    }

    @Override // a.mo0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        oo0 oo0Var = this.c;
        tm0 tm0Var = oo0Var.t;
        int i = this.f417a;
        if (tm0Var == null || i >= 0 || !tm0Var.e().I()) {
            return oo0Var.J(arrayList, arrayList2, i, this.b);
        }
        return false;
    }
}
