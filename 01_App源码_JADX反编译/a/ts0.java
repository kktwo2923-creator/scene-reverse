package a;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.ui.apps.Games;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;

/* loaded from: classes.dex */
public final class ts0 implements ei {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f595a = 1;
    public final /* synthetic */ ii b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ KeyEvent.Callback d;

    public ts0(ii iiVar, BlurViewRecyclerView blurViewRecyclerView, ActivityFreezeApps activityFreezeApps) {
        this.b = iiVar;
        this.c = blurViewRecyclerView;
        this.d = activityFreezeApps;
    }

    public ts0(uk1 uk1Var, ii iiVar, Games games) {
        this.c = uk1Var;
        this.b = iiVar;
        this.d = games;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0035, code lost:
    
        if (r7.booleanValue() != false) goto L10;
     */
    @Override // a.ei
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, int i) {
        int i2 = this.f595a;
        KeyEvent.Callback callback = this.d;
        Object obj = this.c;
        ii iiVar = this.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(view, "view");
                uk1 uk1Var = (uk1) ((yv0) obj);
                tk1 tk1Var = uk1Var.e;
                if (!(tk1Var != null ? tk1Var.a() : uk1Var.f)) {
                    AppInfo p = iiVar.p(i);
                    Games games = (Games) callback;
                    ex0[] ex0VarArr = Games.l;
                    games.getClass();
                    int i3 = w80.f674a;
                    Context context = games.getContext();
                    xk1.z(context, "context");
                    String string = games.getContext().getString(R.string.perf_game_remove);
                    xk1.z(string, "context.getString(R.string.perf_game_remove)");
                    String string2 = games.getContext().getString(R.string.perf_game_remove_desc);
                    xk1.z(string2, "context.getString(R.string.perf_game_remove_desc)");
                    nv1.j(context, string, string2, new vp(games, 9, p), null);
                    break;
                }
                break;
            default:
                xk1.A(view, "view");
                AppInfo p2 = iiVar.p(i);
                f30 f30Var = f30.f142a;
                if (xk1.g(f30.u(), "basic")) {
                    if (p2.enabled.booleanValue()) {
                        Boolean bool = p2.suspended;
                        xk1.z(bool, "appInfo.suspended");
                        break;
                    }
                    Toast.makeText(((BlurViewRecyclerView) obj).getContext(), R.string.only_adb_or_root_mode, 0).show();
                    break;
                }
                if (xk1.g(p2.getPackageName(), "plus")) {
                    ((ActivityFreezeApps) callback).addFreezeAppDialog();
                    break;
                } else {
                    try {
                        ((ActivityFreezeApps) callback).startApp(p2);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
        }
    }
}
