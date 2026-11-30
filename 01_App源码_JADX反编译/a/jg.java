package a;

import com.omarea.Scene;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class jg extends om1 implements as0 {
    public final /* synthetic */ ActivityStartSplash g;
    public final /* synthetic */ boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg(ActivityStartSplash activityStartSplash, kz kzVar, boolean z) {
        super(2, kzVar);
        this.g = activityStartSplash;
        this.h = z;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new jg(this.g, kzVar, this.h);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        fc0 fc0Var = ActivityStartSplash.q;
        ActivityStartSplash activityStartSplash = this.g;
        activityStartSplash.n();
        if (!this.h) {
            fq fqVar = Scene.e;
            String string = nv1.E().getString("user_name", "");
            if (string == null || string.length() == 0) {
                new hm1(activityStartSplash, (ta1) activityStartSplash.k.a(), (n90) activityStartSplash.m.a()).v();
            } else {
                ((c70) activityStartSplash.l.a()).c();
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        jg jgVar = (jg) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        jgVar.e(ur1Var);
        return ur1Var;
    }
}
