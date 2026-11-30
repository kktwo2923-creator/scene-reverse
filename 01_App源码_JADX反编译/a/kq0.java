package a;

import com.omarea.Scene;
import com.omarea.model.DeviceBindInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class kq0 extends om1 implements as0 {
    public final /* synthetic */ zq0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq0(zq0 zq0Var, kz kzVar) {
        super(2, kzVar);
        this.g = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new kq0(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fq fqVar = Scene.e;
        String string = nv1.E().getString("user_name", "");
        String str = string == null ? "" : string;
        zq0 zq0Var = this.g;
        FutureTask futureTask = new FutureTask(new ci1(new ji1(zq0Var.M()), str, 0));
        q30.K0(q30.b(za0.b), null, new hi1(futureTask, null), 3);
        ArrayList<DeviceBindInfo> arrayList = (ArrayList) futureTask.get();
        ur1 ur1Var = ur1.f627a;
        if (arrayList == null) {
            return ur1Var;
        }
        if (arrayList.size() > 1) {
            uw.q2(arrayList, new jq0(0));
        }
        xm0 d = zq0Var.d();
        xk1.y(d, "null cannot be cast to non-null type com.omarea.vtools.activities.ActivityBase");
        p5 p5Var = (p5) d;
        so1 themeMode = p5Var.getThemeMode();
        ArrayList arrayList2 = new ArrayList();
        for (DeviceBindInfo deviceBindInfo : arrayList) {
            mj1 mj1Var = new mj1();
            mj1Var.f378a = deviceBindInfo.getCurrent() ? wk1.e(deviceBindInfo.getName(), zq0Var.m(R.string.user_current)) : deviceBindInfo.getName();
            mj1Var.c = deviceBindInfo.getId();
            arrayList2.add(mj1Var);
        }
        fq fqVar2 = Scene.e;
        nv1.M(new v1(themeMode, arrayList2, this.g, p5Var, arrayList, str));
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((kq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
