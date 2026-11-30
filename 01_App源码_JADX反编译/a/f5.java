package a;

import android.os.Process;
import android.os.UserManager;
import com.omarea.vtools.activities.ActivityApplications;
import java.util.List;

/* loaded from: classes.dex */
public final class f5 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityApplications h;
    public final /* synthetic */ List i;
    public final /* synthetic */ v80 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(ActivityApplications activityApplications, List list, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.h = activityApplications;
        this.i = list;
        this.j = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new f5(this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bb A[RETURN] */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        y01 y01Var;
        e5 e5Var;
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
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                    return ur1.f627a;
                }
                xk1.B1(obj);
                j40 j40Var = za0.f763a;
                y01Var = a11.f10a;
                e5Var = new e5(this.j, null);
                this.g = 3;
                if (q30.L1(y01Var, e5Var, this) == m00Var) {
                    return m00Var;
                }
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        StringBuilder sb = new StringBuilder();
        UserManager userManager = (UserManager) this.h.getSystemService("user");
        Long l = userManager != null ? new Long(userManager.getSerialNumberForUser(Process.myUserHandle())) : null;
        for (String str : this.i) {
            dl1.u("pm uninstall ", str, "\n", sb);
            if (l != null) {
                sb.append("pm uninstall --user " + l + " " + str + "\n");
            }
        }
        f30 f30Var2 = f30.f142a;
        String sb2 = sb.toString();
        xk1.z(sb2, "builder.toString()");
        this.g = 2;
        if (f30.L(f30Var2, "exec-shell", sb2, null, this, 12) == m00Var) {
            return m00Var;
        }
        j40 j40Var2 = za0.f763a;
        y01Var = a11.f10a;
        e5Var = new e5(this.j, null);
        this.g = 3;
        if (q30.L1(y01Var, e5Var, this) == m00Var) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((f5) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
