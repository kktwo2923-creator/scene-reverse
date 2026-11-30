package a;

import android.view.View;
import android.widget.Toast;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final class xa implements ei {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurViewRecyclerView f705a;
    public final /* synthetic */ yv0 b;
    public final /* synthetic */ ii c;
    public final /* synthetic */ ActivityFreezeApps d;

    public xa(BlurViewRecyclerView blurViewRecyclerView, uk1 uk1Var, ii iiVar, ActivityFreezeApps activityFreezeApps) {
        this.f705a = blurViewRecyclerView;
        this.b = uk1Var;
        this.c = iiVar;
        this.d = activityFreezeApps;
    }

    @Override // a.ei
    public final void a(View view, int i) {
        xk1.A(view, "view");
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            Toast.makeText(this.f705a.getContext(), R.string.only_adb_or_root_mode, 0).show();
            return;
        }
        uk1 uk1Var = (uk1) this.b;
        tk1 tk1Var = uk1Var.e;
        if (tk1Var != null ? tk1Var.a() : uk1Var.f) {
            return;
        }
        this.d.showOptions(this.c.p(i));
    }
}
