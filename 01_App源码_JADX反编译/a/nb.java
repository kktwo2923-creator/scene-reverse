package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;
import java.io.File;

/* loaded from: classes.dex */
public final class nb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityInstaller h;
    public final /* synthetic */ File i;
    public final /* synthetic */ String[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(ActivityInstaller activityInstaller, File file, String[] strArr, kz kzVar) {
        super(2, kzVar);
        this.h = activityInstaller;
        this.i = file;
        this.j = strArr;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new nb(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ActivityInstaller activityInstaller = this.h;
            n1 n1Var = new n1(activityInstaller, 5);
            String absolutePath = this.i.getAbsolutePath();
            xk1.z(absolutePath, "file.absolutePath");
            ag0 f = n1Var.f(absolutePath, this.j);
            if (f.c) {
                str = null;
            } else if (xk1.g((String) f.d, "error")) {
                str = am1.D2(f.f22a).toString();
                if (str.length() == 0) {
                    str = activityInstaller.getString(R.string.file_open_install_request_failed);
                    xk1.z(str, "getString(R.string.file_…n_install_request_failed)");
                }
            } else {
                String obj2 = am1.D2(f.f22a).toString();
                if (obj2.length() == 0) {
                    obj2 = am1.D2(f.b).toString();
                }
                if (obj2.length() == 0) {
                    str = activityInstaller.getString(R.string.apks_install_failed);
                    xk1.z(str, "getString(R.string.apks_install_failed)");
                } else {
                    str = obj2;
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            mb mbVar = new mb(str, activityInstaller, null);
            this.g = 1;
            if (q30.L1(y01Var, mbVar, this) == m00Var) {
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
        return ((nb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
