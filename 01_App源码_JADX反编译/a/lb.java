package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;
import java.io.File;

/* loaded from: classes.dex */
public final class lb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityInstaller h;
    public final /* synthetic */ File i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(ActivityInstaller activityInstaller, File file, kz kzVar) {
        super(2, kzVar);
        this.h = activityInstaller;
        this.i = file;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new lb(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityInstaller activityInstaller = this.h;
            String s0 = xk1.s0(activityInstaller, R.raw.install_apk);
            String absolutePath = this.i.getAbsolutePath();
            xk1.z(absolutePath, "file.absolutePath");
            ag0 n = mz.n(am1.t2(s0, "${APK}", absolutePath));
            if (n.c) {
                str = null;
            } else if (xk1.g((String) n.d, "error")) {
                str = activityInstaller.getString(R.string.file_open_install_request_failed);
            } else if (am1.d2(n.f22a, "INSTALL_FAILED_MISSING_SPLIT")) {
                str = activityInstaller.getString(R.string.file_open_install_missing_split);
            } else {
                String obj2 = am1.D2(n.f22a).toString();
                if (obj2.length() == 0) {
                    obj2 = am1.D2(n.b).toString();
                }
                if (obj2.length() == 0) {
                    str = activityInstaller.getString(R.string.apks_install_failed);
                    xk1.z(str, "getString(R.string.apks_install_failed)");
                } else {
                    str = obj2;
                }
            }
            y01 y01Var = a11.f10a;
            kb kbVar = new kb(str, activityInstaller, null);
            this.g = 1;
            if (q30.L1(y01Var, kbVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((lb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
