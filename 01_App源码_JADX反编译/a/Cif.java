package a;

import android.content.Intent;
import android.widget.Toast;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityQuickStart;

/* renamed from: a.if, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cif extends om1 implements as0 {
    public final /* synthetic */ ActivityQuickStart g;
    public final /* synthetic */ Intent h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Cif(Intent intent, ActivityQuickStart activityQuickStart, kz kzVar) {
        super(2, kzVar);
        this.g = activityQuickStart;
        this.h = intent;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new Cif(this.h, this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ActivityQuickStart activityQuickStart = this.g;
        xk1.B1(obj);
        try {
            activityQuickStart.startActivity(this.h);
        } catch (SecurityException unused) {
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "basic")) {
                Toast.makeText(activityQuickStart.getApplicationContext(), activityQuickStart.getString(R.string.fps_adb_root_require), 1).show();
            } else {
                String j = dl1.j("am start -n '", activityQuickStart.a(), "/", activityQuickStart.e, "'");
                xk1.A(j, "shell");
                f30.m(j);
            }
        } catch (Exception unused2) {
            String j2 = dl1.j("am start -n '", activityQuickStart.a(), "/", activityQuickStart.e, "'");
            xk1.A(j2, "shell");
            f30 f30Var2 = f30.f142a;
            f30.m(j2);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        Cif cif = (Cif) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        cif.e(ur1Var);
        return ur1Var;
    }
}
