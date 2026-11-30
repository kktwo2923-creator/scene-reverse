package a;

import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class fg extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityStartSplash h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg(ActivityStartSplash activityStartSplash, kz kzVar) {
        super(2, kzVar);
        this.h = activityStartSplash;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fg(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c9  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        int i2 = 2;
        ActivityStartSplash activityStartSplash = this.h;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            if (!xk1.g(f30.u(), "adb") || !f30.r()) {
                this.g = 1;
                obj = f30Var.H("adb", this);
                if (obj == m00Var) {
                    return m00Var;
                }
            }
            new nx(activityStartSplash).run();
            return ur1.f627a;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
            if (((Boolean) obj).booleanValue()) {
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                eg egVar = new eg(activityStartSplash, null);
                this.g = 3;
                if (q30.L1(y01Var, egVar, this) == m00Var) {
                    return m00Var;
                }
            } else {
                new nx(activityStartSplash).run();
            }
            return ur1.f627a;
        }
        xk1.B1(obj);
        if (!((Boolean) obj).booleanValue()) {
            fc0 fc0Var = ActivityStartSplash.q;
            activityStartSplash.getClass();
            cd1 cd1Var = new cd1();
            try {
                cd1Var.c = activityStartSplash.getPackageManager().getPackageInfo("moe.shizuku.privileged.api", 0).versionCode;
                Process h0 = q30.h0("sh");
                FutureTask futureTask = new FutureTask(new lu0(activityStartSplash, cd1Var, h0, i2));
                z30 z30Var = za0.b;
                q30.K0(q30.b(z30Var), null, new pg(futureTask, null), 3);
                q30.K0(q30.b(z30Var), null, new qg(futureTask, null), 3);
                try {
                    futureTask.get(7L, TimeUnit.SECONDS);
                } catch (Exception unused) {
                } catch (Throwable th) {
                    h0.destroy();
                    throw th;
                }
                h0.destroy();
            } catch (Exception unused2) {
            }
            f30 f30Var2 = f30.f142a;
            this.g = 2;
            obj = f30Var2.H("adb", this);
            if (obj == m00Var) {
                return m00Var;
            }
            if (((Boolean) obj).booleanValue()) {
            }
            return ur1.f627a;
        }
        new nx(activityStartSplash).run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((fg) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
