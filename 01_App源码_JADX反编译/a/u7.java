package a;

import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;
import java.util.List;

/* loaded from: classes.dex */
public final class u7 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityFastShare h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(ActivityFastShare activityFastShare, kz kzVar) {
        super(2, kzVar);
        this.h = activityFastShare;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new u7(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        Object O;
        String h;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            mz mzVar = mz.e;
            this.g = 1;
            O = mzVar.O(this);
            if (O == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
            O = obj;
        }
        y51 y51Var = (y51) O;
        ActivityFastShare activityFastShare = this.h;
        if (y51Var != null) {
            ex0[] ex0VarArr = ActivityFastShare.P;
            long j = y51Var.c;
            activityFastShare.getClass();
            String t = ActivityFastShare.t(j);
            List list = y51Var.f;
            int size = list.size();
            boolean z = y51Var.e;
            if (size > 1) {
                String concat = ww.B2(ww.M2(list, 5), ", ", null, null, null, 62).concat(list.size() > 5 ? " …" : "");
                h = "🤖 " + activityFastShare.getString(R.string.fs_apps_multi, new Integer(list.size())) + "\n" + concat;
            } else {
                String str = y51Var.f738a;
                h = z ? dl1.h("🤖 ", str) : dl1.h("📂 ", str);
            }
            String str2 = y51Var.d;
            String string = (str2.length() <= 0 || z) ? "" : activityFastShare.getString(R.string.fs_save_to_dir, str2);
            xk1.z(string, "if (offer.dest.isNotEmpt…                } else \"\"");
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            t7 t7Var = new t7(this.h, h, y51Var, t, string, null);
            this.g = 2;
            if (q30.L1(y01Var, t7Var, this) == m00Var) {
                return m00Var;
            }
        } else {
            fq fqVar = Scene.e;
            String string2 = activityFastShare.getString(R.string.fs_offer_failed);
            xk1.z(string2, "getString(R.string.fs_offer_failed)");
            nv1.Y(string2, 0);
            activityFastShare.O = false;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((u7) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
