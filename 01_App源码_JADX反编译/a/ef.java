package a;

import com.omarea.model.ProcessInfo;

/* loaded from: classes.dex */
public final class ef extends om1 implements as0 {
    public final /* synthetic */ ProcessInfo g;
    public final /* synthetic */ v80 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(ProcessInfo processInfo, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.g = processInfo;
        this.h = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ef(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        lx0 lx0Var = lx0.f363a;
        lx0.k(dl1.f("/proc/", this.g.pid, "/reclaim"), "all", new Long(15000L));
        this.h.a();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ef efVar = (ef) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        efVar.e(ur1Var);
        return ur1Var;
    }
}
