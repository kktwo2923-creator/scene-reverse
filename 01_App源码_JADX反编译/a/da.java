package a;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class da extends om1 implements as0 {
    public int g;
    public final /* synthetic */ AppInfo h;
    public final /* synthetic */ ActivityFpsSessions i;
    public final /* synthetic */ ta1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(AppInfo appInfo, ActivityFpsSessions activityFpsSessions, ta1 ta1Var, kz kzVar) {
        super(2, kzVar);
        this.h = appInfo;
        this.i = activityFpsSessions;
        this.j = ta1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new da(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        y61 y61Var;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            q30.K0(q30.b(za0.b), null, new ba(2, null), 3);
            AppInfo appInfo = this.h;
            boolean g = xk1.g(appInfo.getPackageName(), "android");
            ActivityFpsSessions activityFpsSessions = this.i;
            if (g) {
                h81 h81Var = activityFpsSessions.p;
                if (h81Var == null) {
                    xk1.C1("fpsWatchStore");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                try {
                    Cursor rawQuery = h81Var.g().rawQuery("select id, cloud_id from session", new String[0]);
                    xk1.z(rawQuery, "database.rawQuery(\n     …  arrayOf()\n            )");
                    while (rawQuery.moveToNext()) {
                        arrayList.add(Long.valueOf(rawQuery.getLong(0)));
                        String string = rawQuery.getString(1);
                        if (string != null && string.length() != 0) {
                            arrayList2.add(string);
                        }
                    }
                    rawQuery.close();
                } catch (Exception unused) {
                }
                try {
                    SQLiteDatabase g2 = h81Var.g();
                    g2.execSQL("delete from session", new String[0]);
                    g2.execSQL("delete from fps_record", new String[0]);
                    g2.execSQL("delete from perf_event", new String[0]);
                    g2.execSQL("delete from threads", new String[0]);
                    g2.execSQL("delete from session_summary", new String[0]);
                } catch (Exception unused2) {
                }
                y61Var = new y61(arrayList, arrayList2);
            } else {
                h81 h81Var2 = activityFpsSessions.p;
                if (h81Var2 == null) {
                    xk1.C1("fpsWatchStore");
                    throw null;
                }
                String packageName = appInfo.getPackageName();
                xk1.A(packageName, "packageName");
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    Cursor rawQuery2 = h81Var2.g().rawQuery("select id, cloud_id from session where package_name = ?", new String[]{packageName});
                    xk1.z(rawQuery2, "database.rawQuery(\n     …ackageName)\n            )");
                    while (rawQuery2.moveToNext()) {
                        arrayList3.add(Long.valueOf(rawQuery2.getLong(0)));
                        String string2 = rawQuery2.getString(1);
                        if (string2 != null && string2.length() != 0) {
                            arrayList4.add(string2);
                        }
                    }
                    rawQuery2.close();
                } catch (Exception unused3) {
                }
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    xk1.z(l, "session");
                    h81Var2.b(l.longValue());
                }
                y61Var = new y61(arrayList3, arrayList4);
            }
            List list = (List) y61Var.d;
            ex0[] ex0VarArr = ActivityFpsSessions.t;
            if (!activityFpsSessions.isDestroyed()) {
                q30.K0(q30.b(za0.b), null, new ga(activityFpsSessions, false, null), 3);
            }
            y01 y01Var = a11.f10a;
            ca caVar = new ca(list, activityFpsSessions, this.j, null);
            this.g = 1;
            if (q30.L1(y01Var, caVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((da) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
