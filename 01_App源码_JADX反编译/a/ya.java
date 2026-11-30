package a;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ya extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ StringBuilder j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(ActivityFreezeApps activityFreezeApps, ArrayList arrayList, ArrayList arrayList2, StringBuilder sb, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
        this.h = arrayList;
        this.i = arrayList2;
        this.j = sb;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ya(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        BlurViewRecyclerView freeze_apps;
        ta taVar;
        BlurViewRecyclerView freeze_apps2;
        ta1 ta1Var;
        ArrayList arrayList = this.i;
        ActivityFreezeApps activityFreezeApps = this.g;
        xk1.B1(obj);
        try {
            Context applicationContext = activityFreezeApps.getApplicationContext();
            xk1.z(applicationContext, "applicationContext");
            ii iiVar = new ii(applicationContext, this.h);
            freeze_apps = activityFreezeApps.getFreeze_apps();
            freeze_apps.getContext();
            freeze_apps.setLayoutManager(new GridLayoutManager(freeze_apps.getResources().getConfiguration().orientation == 2 ? 6 : 4));
            freeze_apps.setAdapter(iiVar);
            taVar = activityFreezeApps.editingState;
            uk1 uk1Var = new uk1(iiVar, taVar);
            aw0 aw0Var = new aw0(uk1Var);
            freeze_apps2 = activityFreezeApps.getFreeze_apps();
            aw0Var.g(freeze_apps2);
            iiVar.m = new ts0(iiVar, freeze_apps, activityFreezeApps);
            iiVar.n = new xa(freeze_apps, uk1Var, iiVar, activityFreezeApps);
            ta1Var = activityFreezeApps.processBarDialog;
        } catch (Exception unused) {
        }
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        if (arrayList.size() > 0) {
            String sb = this.j.toString();
            xk1.z(sb, "lostedShortcutsName.toString()");
            activityFreezeApps.shortcutsLostDialog(sb, arrayList);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ya yaVar = (ya) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        yaVar.e(ur1Var);
        return ur1Var;
    }
}
