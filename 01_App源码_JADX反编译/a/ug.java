package a;

import android.widget.LinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final class ug extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityStartSplash h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug(ActivityStartSplash activityStartSplash, kz kzVar) {
        super(2, kzVar);
        this.h = activityStartSplash;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ug(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityStartSplash activityStartSplash = this.h;
        if (i == 0) {
            xk1.B1(obj);
            fc0 fc0Var = ActivityStartSplash.q;
            activityStartSplash.getClass();
            ((LinearLayout) activityStartSplash.j.a(ActivityStartSplash.r[7])).setVisibility(8);
            activityStartSplash.r().setText(activityStartSplash.getString(R.string.scene_permissions_checking));
            this.g = 1;
            if (q30.I(16L, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        new nx(activityStartSplash).run();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ug) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
