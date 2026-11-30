package a;

import com.omarea.Scene;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ia extends om1 implements as0 {
    public final /* synthetic */ ActivityFpsSessions g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(ActivityFpsSessions activityFpsSessions, kz kzVar) {
        super(2, kzVar);
        this.g = activityFpsSessions;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ia(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        String str;
        xk1.B1(obj);
        mh1 mh1Var = new mh1();
        ActivityFpsSessions activityFpsSessions = this.g;
        h81 h81Var = activityFpsSessions.p;
        if (h81Var == null) {
            xk1.C1("fpsWatchStore");
            throw null;
        }
        Iterator it = h81Var.T().iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            FpsWatchSession fpsWatchSession = (FpsWatchSession) it.next();
            Long l = fpsWatchSession.sessionId;
            if (fpsWatchSession.modifiedFrom == 0) {
                Long l2 = fpsWatchSession.beginTime;
                xk1.z(l2, "it.beginTime");
                if (l2.longValue() > 1774972800000L && ((str = fpsWatchSession.cloudId) == null || str.length() == 0)) {
                    int i3 = fpsWatchSession.duration;
                    if (i3 > 60 && i3 <= 2400) {
                        h81 h81Var2 = activityFpsSessions.p;
                        if (h81Var2 == null) {
                            xk1.C1("fpsWatchStore");
                            throw null;
                        }
                        xk1.z(l, "sessionId");
                        y61 o = mh1Var.o(h81Var2.c(l.longValue()));
                        if (o != null) {
                            i2++;
                            h81 h81Var3 = activityFpsSessions.p;
                            if (h81Var3 == null) {
                                xk1.C1("fpsWatchStore");
                                throw null;
                            }
                            h81Var3.U(l.longValue(), (String) o.c);
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        if (i > 0 && i2 == 0) {
            fq fqVar = Scene.e;
            nv1.Y("数据上传失败，功能暂未开放", 0);
        } else if (!activityFpsSessions.isDestroyed()) {
            q30.K0(q30.b(za0.b), null, new ga(activityFpsSessions, true, null), 3);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ia iaVar = (ia) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        iaVar.e(ur1Var);
        return ur1Var;
    }
}
