package a;

import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class o9 extends om1 implements as0 {
    public float g;
    public float h;
    public int i;
    public final /* synthetic */ ActivityFpsSession j;
    public final /* synthetic */ Long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(ActivityFpsSession activityFpsSession, Long l, kz kzVar) {
        super(2, kzVar);
        this.j = activityFpsSession;
        this.k = l;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o9(this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        float f;
        float f2;
        m00 m00Var = m00.c;
        int i = this.i;
        Long l = this.k;
        ActivityFpsSession activityFpsSession = this.j;
        if (i == 0) {
            xk1.B1(obj);
            h81 h81Var = activityFpsSession.M0;
            xk1.z(l, "sessionId");
            b81 Q = h81Var.Q(l.longValue());
            h81 h81Var2 = activityFpsSession.M0;
            float y = Q != null ? Q.l : h81Var2.y(l.longValue());
            float z = Q != null ? Q.m : h81Var2.z(l.longValue());
            float w = Q != null ? Q.n : h81Var2.w(l.longValue());
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            l9 l9Var = new l9(this.j, y, z, w, null);
            this.g = y;
            this.h = z;
            this.i = 1;
            if (q30.L1(y01Var, l9Var, this) == m00Var) {
                return m00Var;
            }
            f = z;
            f2 = y;
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            f = this.h;
            f2 = this.g;
            xk1.B1(obj);
        }
        StringBuilder sb = new StringBuilder();
        if (f2 > 93.0f) {
            sb.append(activityFpsSession.getString(R.string.fps_warn_soc) + f2 + "℃    ");
            xk1.z(l, "sessionId");
            sb.append("    ≥90℃ " + activityFpsSession.M0.R(l.longValue(), "cpu_temperature", 93.0f) + activityFpsSession.getString(R.string.fps_warn_seconds));
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            m9 m9Var = new m9(activityFpsSession, sb, null);
            this.i = 2;
            if (q30.L1(y01Var2, m9Var, this) == m00Var) {
                return m00Var;
            }
        } else if (f2 > 0.0f && f2 == f) {
            sb.append(activityFpsSession.getString(R.string.fps_warn_soc_virtual) + " " + f2 + "℃");
            j40 j40Var3 = za0.f763a;
            y01 y01Var3 = a11.f10a;
            n9 n9Var = new n9(activityFpsSession, sb, null);
            this.i = 3;
            if (q30.L1(y01Var3, n9Var, this) == m00Var) {
                return m00Var;
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((o9) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
