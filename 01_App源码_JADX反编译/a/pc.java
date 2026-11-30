package a;

import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class pc extends om1 implements as0 {
    public final /* synthetic */ ActivityModuleUpload g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(ActivityModuleUpload activityModuleUpload, kz kzVar) {
        super(2, kzVar);
        this.g = activityModuleUpload;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pc(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.finishAfterTransition();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        pc pcVar = (pc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        pcVar.e(ur1Var);
        return ur1Var;
    }
}
