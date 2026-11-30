package a;

import android.os.Build;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class eg extends om1 implements as0 {
    public final /* synthetic */ ActivityStartSplash g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(ActivityStartSplash activityStartSplash, kz kzVar) {
        super(2, kzVar);
        this.g = activityStartSplash;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new eg(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        u80 G;
        xk1.B1(obj);
        fc0 fc0Var = ActivityStartSplash.q;
        ActivityStartSplash activityStartSplash = this.g;
        activityStartSplash.r().setText(activityStartSplash.getString(R.string.scene_working_mode));
        try {
            if (Build.VERSION.SDK_INT <= 30) {
                int i = w80.f674a;
                String string = activityStartSplash.getString(R.string.scene_adb_tip);
                xk1.z(string, "getString(R.string.scene_adb_tip)");
                G = nv1.G(activityStartSplash, string, "adb shell sh " + activityStartSplash.o, null);
            } else {
                int i2 = w80.f674a;
                String string2 = activityStartSplash.getString(R.string.scene_adb_tip);
                xk1.z(string2, "getString(R.string.scene_adb_tip)");
                G = nv1.G(activityStartSplash, string2, "adb shell sh " + activityStartSplash.p, null);
            }
            return G;
        } catch (Exception unused) {
            return ur1.f627a;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((eg) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
