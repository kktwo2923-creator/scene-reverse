package a;

import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ha implements el {
    public final /* synthetic */ ActivityFpsSessions c;

    @Override // a.el
    public void a(int i) {
        ex0[] ex0VarArr = ActivityFpsSessions.t;
        ActivityFpsSessions activityFpsSessions = this.c;
        wb1 adapter = activityFpsSessions.t().getAdapter();
        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.fps.AdapterSessions");
        gl glVar = (gl) adapter;
        Object obj = glVar.j.get(i);
        xk1.z(obj, "filterResult[position]");
        FpsWatchSession fpsWatchSession = (FpsWatchSession) obj;
        h81 h81Var = activityFpsSessions.p;
        if (h81Var == null) {
            xk1.C1("fpsWatchStore");
            throw null;
        }
        Long l = fpsWatchSession.sessionId;
        xk1.z(l, "item.sessionId");
        h81Var.b(l.longValue());
        String str = fpsWatchSession.cloudId;
        if (str != null && str.length() != 0) {
            activityFpsSessions.p(xk1.D0(fpsWatchSession.cloudId));
        }
        Object obj2 = glVar.j.get(i);
        xk1.z(obj2, "this.filterResult.get(position)");
        FpsWatchSession fpsWatchSession2 = (FpsWatchSession) obj2;
        glVar.j.remove(i);
        ArrayList arrayList = glVar.g;
        if (arrayList.contains(fpsWatchSession2)) {
            arrayList.remove(fpsWatchSession2);
        }
        glVar.f();
        activityFpsSessions.s = glVar.j.size();
    }
}
