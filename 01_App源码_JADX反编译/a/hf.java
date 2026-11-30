package a;

import android.content.Intent;
import com.omarea.vtools.activities.ActivityQuickStart;

/* loaded from: classes.dex */
public final class hf extends om1 implements as0 {
    public final /* synthetic */ Intent g;
    public final /* synthetic */ ActivityQuickStart h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf(Intent intent, ActivityQuickStart activityQuickStart, kz kzVar) {
        super(2, kzVar);
        this.g = intent;
        this.h = activityQuickStart;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new hf(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Intent intent = this.g;
        intent.setFlags(268500992);
        ActivityQuickStart activityQuickStart = this.h;
        activityQuickStart.startActivity(intent);
        ga1 ga1Var = kh1.m;
        kh1 kh1Var = kh1.p;
        if (kh1Var != null) {
            kh1Var.n(activityQuickStart.a());
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        hf hfVar = (hf) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        hfVar.e(ur1Var);
        return ur1Var;
    }
}
