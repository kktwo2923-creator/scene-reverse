package a;

import com.omarea.Scene;
import com.omarea.model.PowerStatAVG;
import com.omarea.vtools.activities.ActivityPowerStat;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ue extends om1 implements as0 {
    public final /* synthetic */ ArrayList g;
    public final /* synthetic */ q01 h;
    public final /* synthetic */ ActivityPowerStat i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ue(ArrayList arrayList, q01 q01Var, ActivityPowerStat activityPowerStat, kz kzVar) {
        super(2, kzVar);
        this.g = arrayList;
        this.h = q01Var;
        this.i = activityPowerStat;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ue(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ArrayList arrayList = this.g;
        xk1.z(arrayList, "data");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = ((PowerStatAVG) it.next()).packageName;
            xk1.z(str, "it.packageName");
            this.h.b2(str);
        }
        fq fqVar = Scene.e;
        nv1.M(new z9(4, this.i));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ue ueVar = (ue) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ueVar.e(ur1Var);
        return ur1Var;
    }
}
