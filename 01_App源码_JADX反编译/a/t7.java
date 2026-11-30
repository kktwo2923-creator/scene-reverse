package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;

/* loaded from: classes.dex */
public final class t7 extends om1 implements as0 {
    public final /* synthetic */ ActivityFastShare g;
    public final /* synthetic */ String h;
    public final /* synthetic */ y51 i;
    public final /* synthetic */ String j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(ActivityFastShare activityFastShare, String str, y51 y51Var, String str2, String str3, kz kzVar) {
        super(2, kzVar);
        this.g = activityFastShare;
        this.h = str;
        this.i = y51Var;
        this.j = str2;
        this.k = str3;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t7(this.g, this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = w80.f674a;
        ActivityFastShare activityFastShare = this.g;
        String string = activityFastShare.getString(R.string.fs_confirm_title);
        xk1.z(string, "getString(R.string.fs_confirm_title)");
        y51 y51Var = this.i;
        String string2 = activityFastShare.getString(R.string.fs_confirm_msg, this.h, new Integer(y51Var.b), this.j, this.k);
        xk1.z(string2, "getString(R.string.fs_co… offer.files, size, dest)");
        u80 j = nv1.j(activityFastShare, string, string2, new vp(activityFastShare, 22, y51Var), new r7(activityFastShare, 0));
        j.b(false);
        return j;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((t7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
