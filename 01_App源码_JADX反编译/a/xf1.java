package a;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes.dex */
public final class xf1 implements bg1 {

    /* renamed from: a, reason: collision with root package name */
    public final cg1 f710a;
    public boolean b;
    public Bundle c;
    public final ym1 d;

    public xf1(cg1 cg1Var, nu1 nu1Var) {
        xk1.A(cg1Var, "savedStateRegistry");
        xk1.A(nu1Var, "viewModelStoreOwner");
        this.f710a = cg1Var;
        this.d = new ym1(new wf1(0, nu1Var));
    }

    @Override // a.bg1
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((yf1) this.d.a()).d.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a2 = ((uf1) entry.getValue()).e.a();
            if (!xk1.g(a2, Bundle.EMPTY)) {
                bundle.putBundle(str, a2);
            }
        }
        this.b = false;
        return bundle;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        this.c = this.f710a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        this.b = true;
    }
}
