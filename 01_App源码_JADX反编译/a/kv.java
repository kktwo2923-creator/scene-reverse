package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kv {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f331a = new ArrayList();

    public final void a(gq1 gq1Var) {
        xk1.A(gq1Var, "chart");
        ArrayList arrayList = this.f331a;
        if (arrayList.contains(gq1Var)) {
            return;
        }
        arrayList.add(gq1Var);
    }

    public final void b(gq1 gq1Var) {
        xk1.A(gq1Var, "chart");
        this.f331a.remove(gq1Var);
    }

    public final void c(gq1 gq1Var, Float f) {
        xk1.A(gq1Var, "source");
        for (gq1 gq1Var2 : this.f331a) {
            if (gq1Var2 != gq1Var) {
                gq1Var2.setTooltipPosition(f);
            }
        }
    }
}
