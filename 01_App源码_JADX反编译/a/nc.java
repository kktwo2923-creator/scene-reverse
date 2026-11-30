package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityModuleDetail;

/* loaded from: classes.dex */
public final class nc extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ ActivityModuleDetail h;
    public final /* synthetic */ int i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nc(String str, ActivityModuleDetail activityModuleDetail, int i, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = activityModuleDetail;
        this.i = i;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nc(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        ActivityModuleDetail activityModuleDetail = this.h;
        xk1.B1(obj);
        try {
            boolean p = new xg1().p(this.g, activityModuleDetail.s, this.i);
            fq fqVar = Scene.e;
            if (p) {
                activityModuleDetail.setResult(-1);
                str = "感谢参与评价";
            } else {
                str = "评分失败";
            }
            nv1.Y(str, 0);
        } catch (Exception unused) {
            fq fqVar2 = Scene.e;
            nv1.Y("评分失败", 0);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        nc ncVar = (nc) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ncVar.e(ur1Var);
        return ur1Var;
    }
}
