package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class dq0 extends sq1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f114a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ eq0 g;

    public dq0(eq0 eq0Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.g = eq0Var;
        this.f114a = obj;
        this.b = arrayList;
        this.c = obj2;
        this.d = arrayList2;
        this.e = obj3;
        this.f = arrayList3;
    }

    @Override // a.sq1, a.qq1
    public final void b() {
        eq0 eq0Var = this.g;
        Object obj = this.f114a;
        if (obj != null) {
            eq0Var.u(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            eq0Var.u(obj2, this.d, null);
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            eq0Var.u(obj3, this.f, null);
        }
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        rq1Var.v(this);
    }
}
