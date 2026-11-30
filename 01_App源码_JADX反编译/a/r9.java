package a;

import android.content.Intent;
import android.net.Uri;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class r9 extends om1 implements as0 {
    public final /* synthetic */ String g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ActivityFpsSession i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(String str, String str2, ActivityFpsSession activityFpsSession, kz kzVar) {
        super(2, kzVar);
        this.g = str;
        this.h = str2;
        this.i = activityFpsSession;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r9(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityFpsSession activityFpsSession = this.i;
        String str = this.g;
        if (str != null) {
            String str2 = this.h;
            if (!xk1.g(str, str2)) {
                try {
                    activityFpsSession.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(new mh1().n(str, str2))));
                } catch (Exception unused) {
                }
                return ur1.f627a;
            }
        }
        fq fqVar = Scene.e;
        String string = activityFpsSession.getString(R.string.fps_pk_invalid_target);
        xk1.z(string, "getString(R.string.fps_pk_invalid_target)");
        nv1.Y(string, 0);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        r9 r9Var = (r9) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        r9Var.e(ur1Var);
        return ur1Var;
    }
}
