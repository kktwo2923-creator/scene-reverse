package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityImg;

/* loaded from: classes.dex */
public final class gb extends om1 implements as0 {
    public final /* synthetic */ ta1 g;
    public final /* synthetic */ ActivityImg h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(ta1 ta1Var, ActivityImg activityImg, String str, kz kzVar) {
        super(2, kzVar);
        this.g = ta1Var;
        this.h = activityImg;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gb(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.a();
        int i = w80.f674a;
        boolean g = xk1.g(this.i, "0");
        ActivityImg activityImg = this.h;
        String string = g ? activityImg.getString(R.string.img_succeed) : activityImg.getString(R.string.img_fail);
        xk1.z(string, "if (r == \"0\") {\n        …ail)\n                   }");
        nv1.G(activityImg, string, "", null);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        gb gbVar = (gb) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        gbVar.e(ur1Var);
        return ur1Var;
    }
}
