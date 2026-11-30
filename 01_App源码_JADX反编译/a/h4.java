package a;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.omarea.vtools.activities.ActivityAppContents;
import java.util.List;

/* loaded from: classes.dex */
public final class h4 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityAppContents h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(ActivityAppContents activityAppContents, kz kzVar) {
        super(2, kzVar);
        this.h = activityAppContents;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new h4(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            if (f30Var.J(5000, this) == m00Var) {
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
        }
        ActivityAppContents activityAppContents = this.h;
        ql qlVar = new ql(activityAppContents, 12);
        List<PackageInfo> installedPackages = ((PackageManager) qlVar.e).getInstalledPackages(0);
        xk1.z(installedPackages, "packageManager.getInstalledPackages(0)");
        q30.r1(new kp(installedPackages, qlVar, 527, null));
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        g4 g4Var = new g4(activityAppContents, null);
        this.g = 2;
        if (q30.L1(y01Var, g4Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((h4) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
