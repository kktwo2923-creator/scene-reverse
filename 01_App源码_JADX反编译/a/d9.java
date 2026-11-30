package a;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.view.MenuItem;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityFpsSession;

/* loaded from: classes.dex */
public final class d9 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFpsSession e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d9(ActivityFpsSession activityFpsSession, long j, int i) {
        super(1);
        this.d = i;
        this.e = activityFpsSession;
        this.f = j;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        int i = this.d;
        ActivityFpsSession activityFpsSession = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A((MenuItem) obj, "<anonymous parameter 0>");
                int i2 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new c9(this.e, this.f, nv1.K(activityFpsSession, null), null), 3);
                return Boolean.TRUE;
            default:
                String str = (String) obj;
                long j = this.f;
                xk1.A(str, "remark");
                h81 h81Var = activityFpsSession.M0;
                h81Var.getClass();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("remark", str);
                    SQLiteDatabase g = h81Var.g();
                    StringBuilder sb = new StringBuilder();
                    sb.append(j);
                    g.update("session", contentValues, "id = ?", new String[]{sb.toString()});
                } catch (Exception unused) {
                }
                a81 h = activityFpsSession.M0.h(j);
                if (h.j.length() > 0) {
                    q30.K0(q30.b(za0.b), null, new e9(h, str, null), 3);
                }
                return ur1.f627a;
        }
    }
}
