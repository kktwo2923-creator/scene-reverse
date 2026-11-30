package a;

import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qa extends om1 implements as0 {
    public final /* synthetic */ ActivityFreezeApps g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(ActivityFreezeApps activityFreezeApps, ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.g = activityFreezeApps;
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qa(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ta1 ta1Var;
        ActivityFreezeApps activityFreezeApps = this.g;
        xk1.B1(obj);
        try {
            ta1Var = activityFreezeApps.processBarDialog;
        } catch (Exception unused) {
        }
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        p50 p50Var = new p50(activityFreezeApps.getThemeMode().f553a, this.h, true, new os0(activityFreezeApps, 1));
        String packageName = activityFreezeApps.getContext().getPackageName();
        xk1.z(packageName, "context.packageName");
        p50Var.s0 = new String[]{packageName, "com.topjohnwu.magisk", "eu.chainfire.supersu", "com.android.settings", "me.weishu.kernelsu"};
        if (p50Var.H != null) {
            Log.e("@DialogAppChooser", "Unable to set the exclusion list, The list has been loaded");
        }
        p50Var.r0 = false;
        View view = p50Var.H;
        CompoundButton compoundButton = view != null ? (CompoundButton) view.findViewById(R.id.select_all) : null;
        if (compoundButton != null) {
            compoundButton.setVisibility(8);
        }
        p50Var.W(activityFreezeApps.getSupportFragmentManager(), "freeze-app-add");
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qa qaVar = (qa) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qaVar.e(ur1Var);
        return ur1Var;
    }
}
