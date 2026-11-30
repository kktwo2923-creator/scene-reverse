package a;

import android.widget.Toast;
import com.omarea.vtools.activities.ActivityOplusORMS;

/* loaded from: classes.dex */
public final class gd extends om1 implements as0 {
    public final /* synthetic */ ActivityOplusORMS g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        super(2, kzVar);
        this.g = activityOplusORMS;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gd(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Toast.makeText(this.g, "orms_core_config.xml Not found!", 0).show();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        gd gdVar = (gd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        gdVar.e(ur1Var);
        return ur1Var;
    }
}
