package a;

import android.view.View;
import com.omarea.model.AppInfo;
import com.omarea.ui.apps.Games;

/* loaded from: classes.dex */
public final class ss0 implements ei {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ii f557a;
    public final /* synthetic */ Games b;

    public ss0(ii iiVar, Games games) {
        this.f557a = iiVar;
        this.b = games;
    }

    @Override // a.ei
    public final void a(View view, int i) {
        xk1.A(view, "view");
        AppInfo p = this.f557a.p(i);
        boolean g = xk1.g(p.getPackageName(), "plus");
        Games games = this.b;
        if (!g) {
            try {
                Games.f(games, p);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        ta1 ta1Var = games.k;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        q30.K0(q30.b(za0.b), null, new qs0(games, null), 3);
    }
}
