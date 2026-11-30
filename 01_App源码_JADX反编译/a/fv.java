package a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ChargeStatSession;
import com.omarea.model.PowerStatSession;
import com.omarea.model.SceneConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class fv extends SQLiteOpenHelper {
    public static fv e;
    public static fv f;
    public final /* synthetic */ int c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(Context context, int i) {
        super(context, "charge8", (SQLiteDatabase.CursorFactory) null, 2);
        this.c = i;
        if (i == 1) {
            super(context, "power8", (SQLiteDatabase.CursorFactory) null, 2);
        } else if (i != 2) {
        } else {
            super(context, "scene3_config", (SQLiteDatabase.CursorFactory) null, 6);
            this.d = context;
        }
    }

    public static SceneConfigInfo c(Cursor cursor) {
        SceneConfigInfo sceneConfigInfo = new SceneConfigInfo();
        sceneConfigInfo.packageName = cursor.getString(cursor.getColumnIndex("id"));
        sceneConfigInfo.aloneLight = cursor.getInt(cursor.getColumnIndex("alone_light")) == 1;
        sceneConfigInfo.aloneLightValue = cursor.getInt(cursor.getColumnIndex("light"));
        sceneConfigInfo.disNotice = cursor.getInt(cursor.getColumnIndex("dis_notice")) == 1;
        sceneConfigInfo.disButton = cursor.getInt(cursor.getColumnIndex("dis_button")) == 1;
        sceneConfigInfo.gpsOn = cursor.getInt(cursor.getColumnIndex("gps_on")) == 1;
        sceneConfigInfo.freeze = cursor.getInt(cursor.getColumnIndex("freeze")) == 1;
        sceneConfigInfo.screenOrientation = cursor.getInt(cursor.getColumnIndex("screen_orientation"));
        sceneConfigInfo.showMonitor = cursor.getInt(cursor.getColumnIndex("show_monitor")) == 1;
        return sceneConfigInfo;
    }

    public static fv f() {
        if (e == null) {
            e = new fv(Scene.h, 0);
        }
        return e;
    }

    public static fv g() {
        if (f == null) {
            f = new fv(Scene.h, 1);
        }
        return f;
    }

    public final void a() {
        Cursor rawQuery;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                ArrayList arrayList = new ArrayList();
                try {
                    rawQuery = ((SQLiteDatabase) this.d).rawQuery("select session from records where session < (select max(session) from records) and session not in (select session from summary) group by session", new String[0]);
                    while (rawQuery.moveToNext()) {
                        try {
                            arrayList.add(Integer.valueOf(rawQuery.getInt(0)));
                        } finally {
                            if (rawQuery != null) {
                                try {
                                    rawQuery.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        }
                    }
                    rawQuery.close();
                } catch (Exception unused) {
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ev j = j(((Integer) it.next()).intValue());
                    if (j != null) {
                        try {
                            ((SQLiteDatabase) this.d).execSQL("insert or replace into summary(session, begin_time, end_time, capacity_ratio) values (?, ?, ?, ?)", new Object[]{Integer.valueOf(j.session), Long.valueOf(j.beginTime), Long.valueOf(j.endTime), Integer.valueOf(j.capacityRatio)});
                        } catch (Exception unused2) {
                        }
                    }
                }
                return;
            default:
                n();
                ArrayList arrayList2 = new ArrayList();
                try {
                    rawQuery = ((SQLiteDatabase) this.d).rawQuery("select session from records where session < (select max(session) from records) and session not in (select session from summary) group by session", new String[0]);
                    while (rawQuery.moveToNext()) {
                        try {
                            arrayList2.add(Integer.valueOf(rawQuery.getInt(0)));
                        } finally {
                        }
                    }
                    rawQuery.close();
                } catch (Exception unused3) {
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    c91 k = k(((Integer) it2.next()).intValue());
                    if (k != null) {
                        try {
                            ((SQLiteDatabase) this.d).execSQL("insert or replace into summary(session, begin_time, end_time, avg_power, used) values (?, ?, ?, ?, ?)", new Object[]{Integer.valueOf(k.session), Long.valueOf(k.beginTime), Long.valueOf(k.endTime), Double.valueOf(k.avgPower), Integer.valueOf(k.used)});
                        } catch (Exception unused4) {
                        }
                    }
                }
                return;
        }
    }

    public final void b() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                try {
                    ((SQLiteDatabase) this.d).execSQL("delete from records", new String[0]);
                    ((SQLiteDatabase) this.d).execSQL("delete from summary", new String[0]);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    SQLiteDatabase writableDatabase = getWritableDatabase();
                    writableDatabase.delete("records", " 1 = 1", new String[0]);
                    writableDatabase.delete("summary", " 1 = 1", new String[0]);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    public final SceneConfigInfo d(String str) {
        if (!str.equals("standby")) {
            try {
                SQLiteDatabase readableDatabase = getReadableDatabase();
                Cursor rawQuery = readableDatabase.rawQuery("select * from scene_config3 where id = ?", new String[]{str});
                r1 = rawQuery.moveToNext() ? c(rawQuery) : null;
                rawQuery.close();
                readableDatabase.close();
            } catch (Exception unused) {
                if (r1 == null) {
                    r1 = new SceneConfigInfo();
                }
            } catch (Throwable th) {
                if (r1 == null) {
                    new SceneConfigInfo().packageName = str;
                }
                throw th;
            }
            if (r1 == null) {
                r1 = new SceneConfigInfo();
                r1.packageName = str;
            }
        }
        return r1;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            Cursor rawQuery = readableDatabase.rawQuery("select * from scene_config3 where freeze == 1", null);
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(0));
            }
            rawQuery.close();
            readableDatabase.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (((SQLiteDatabase) this.d) == null) {
                    this.d = getWritableDatabase();
                }
                return (SQLiteDatabase) this.d;
            default:
                return super.getReadableDatabase();
        }
    }

    public final int h() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                try {
                    Cursor rawQuery = ((SQLiteDatabase) this.d).rawQuery("select capacity from records order by time desc limit 1", new String[0]);
                    try {
                        if (!rawQuery.moveToNext()) {
                            rawQuery.close();
                            return 0;
                        }
                        int i = rawQuery.getInt(0);
                        rawQuery.close();
                        return i;
                    } finally {
                    }
                } catch (Exception unused) {
                    return 0;
                }
            default:
                n();
                Cursor rawQuery2 = ((SQLiteDatabase) this.d).rawQuery("select capacity from records order by time desc", new String[0]);
                try {
                    int i2 = rawQuery2.moveToNext() ? rawQuery2.getInt(0) : 0;
                    rawQuery2.close();
                    return i2;
                } catch (Throwable th) {
                    if (rawQuery2 != null) {
                        try {
                            rawQuery2.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
        }
    }

    public final int i() {
        Cursor rawQuery;
        int i;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                rawQuery = ((SQLiteDatabase) this.d).rawQuery("select session from records order by time desc limit 1", new String[0]);
                try {
                    i = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
                    rawQuery.close();
                    return i;
                } finally {
                }
            default:
                n();
                rawQuery = ((SQLiteDatabase) this.d).rawQuery("select session from records order by time desc limit 1", new String[0]);
                try {
                    i = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
                    rawQuery.close();
                    return i;
                } finally {
                }
        }
    }

    public final ev j(int i) {
        n();
        Cursor rawQuery = ((SQLiteDatabase) this.d).rawQuery("select min(time), max(time), (avg(current) * avg(voltage) * count(current) / 3600) from records where session = ?", new String[]{wk1.d("", i)});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            ev evVar = new ev(i, rawQuery);
            try {
                rawQuery = ((SQLiteDatabase) this.d).rawQuery("SELECT capacity FROM records WHERE time = (SELECT MIN(time) FROM records WHERE session = ?) OR time = (SELECT MAX(time) FROM records WHERE session = ?) ORDER BY time ASC", new String[]{"" + i, "" + i});
            } catch (Exception unused) {
            }
            try {
                int i2 = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
                int i3 = i2;
                if (rawQuery.moveToNext()) {
                    i3 = rawQuery.getInt(0);
                }
                evVar.capacityRatio = i3 - i2;
                rawQuery.close();
                rawQuery.close();
                return evVar;
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            if (rawQuery != null) {
                try {
                    rawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        }
    }

    public final c91 k(int i) {
        n();
        Cursor rawQuery = ((SQLiteDatabase) this.d).rawQuery("select a.*, b.p, b.used from (select session as s, min(time), max(time) from records where session = ? group by session) as a left join (select session as s, avg(current * voltage) as p, count(1) as used from records where session = ? and screen_on = 1 and status in (?, ?) group by session) as b on a.s = b.s", new String[]{wk1.d("", i), wk1.d("", i), "3", "4"});
        try {
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            c91 c91Var = new c91(1, rawQuery);
            rawQuery.close();
            return c91Var;
        } catch (Throwable th) {
            if (rawQuery != null) {
                try {
                    rawQuery.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final ArrayList l() {
        ev j;
        c91 k;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                a();
                ArrayList arrayList = new ArrayList();
                Cursor rawQuery = ((SQLiteDatabase) this.d).rawQuery("select session, begin_time, end_time, capacity_ratio from summary order by session asc", new String[0]);
                while (rawQuery.moveToNext()) {
                    try {
                        arrayList.add(new ev(rawQuery));
                    } finally {
                        if (rawQuery != null) {
                            try {
                                rawQuery.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                    }
                }
                rawQuery.close();
                int i = i();
                if (i > 0 && (j = j(i)) != null) {
                    arrayList.add(j);
                }
                return arrayList;
            default:
                n();
                a();
                ArrayList arrayList2 = new ArrayList();
                Cursor rawQuery2 = ((SQLiteDatabase) this.d).rawQuery("select session, begin_time, end_time, avg_power, used from summary order by session asc", new String[0]);
                while (rawQuery2.moveToNext()) {
                    try {
                        arrayList2.add(new c91(0, rawQuery2));
                    } finally {
                    }
                }
                rawQuery2.close();
                rawQuery2 = ((SQLiteDatabase) this.d).rawQuery("select max(session) from records", new String[0]);
                try {
                    Integer valueOf = (!rawQuery2.moveToNext() || rawQuery2.isNull(0)) ? null : Integer.valueOf(rawQuery2.getInt(0));
                    rawQuery2.close();
                    if (valueOf != null && (k = k(valueOf.intValue())) != null) {
                        arrayList2.add(k);
                    }
                    return arrayList2;
                } finally {
                }
        }
    }

    public final int m() {
        c91 k;
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ArrayList l = l();
                if (l.size() > 99) {
                    o(((ChargeStatSession) l.get(0)).session);
                    int[] iArr = {5, 10, 20};
                    int i = 1;
                    for (int i2 = 0; i2 < 3; i2++) {
                        int i3 = iArr[i2];
                        Iterator it = l.iterator();
                        while (it.hasNext()) {
                            if (((ChargeStatSession) it.next()).capacityRatio < i3) {
                                o(((ChargeStatSession) l.get(0)).session);
                                i++;
                            }
                        }
                        if (i <= 10) {
                        }
                    }
                }
                ChargeStatSession chargeStatSession = l.isEmpty() ? null : (ChargeStatSession) l.get(l.size() - 1);
                if (chargeStatSession != null && chargeStatSession.endTime - chargeStatSession.beginTime < 30000 && chargeStatSession.capacityRatio < 5) {
                    o(chargeStatSession.session);
                }
                if (l.isEmpty()) {
                    return 1;
                }
                return 1 + chargeStatSession.session;
            default:
                ArrayList l2 = l();
                if (l2.size() > 99) {
                    o(((PowerStatSession) l2.get(0)).session);
                    int[] iArr2 = {100, 300, 600};
                    int i4 = 1;
                    for (int i5 = 0; i5 < 3; i5++) {
                        int i6 = iArr2[i5];
                        Iterator it2 = l2.iterator();
                        while (it2.hasNext()) {
                            if (((PowerStatSession) it2.next()).used < i6) {
                                o(((PowerStatSession) l2.get(0)).session);
                                i4++;
                            }
                        }
                        if (i4 <= 10) {
                        }
                    }
                }
                PowerStatSession powerStatSession = l2.isEmpty() ? null : (PowerStatSession) l2.get(l2.size() - 1);
                if (powerStatSession != null && (k = k(powerStatSession.session)) != null && (k.used * 3000) / 60000 < 3) {
                    o(k.session);
                }
                if (l2.isEmpty()) {
                    return 0;
                }
                return ((PowerStatSession) l2.get(l2.size() - 1)).session + 1;
        }
    }

    public final void n() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (((SQLiteDatabase) this.d) == null) {
                    this.d = getWritableDatabase();
                    break;
                }
                break;
            default:
                if (((SQLiteDatabase) this.d) == null) {
                    this.d = getWritableDatabase();
                    break;
                }
                break;
        }
    }

    public final void o(int i) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                n();
                try {
                    ((SQLiteDatabase) this.d).execSQL("delete from records where session = ?", new String[]{"" + i});
                    ((SQLiteDatabase) this.d).execSQL("delete from summary where session = ?", new String[]{"" + i});
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                n();
                try {
                    ((SQLiteDatabase) this.d).delete("records", " session = ?", new String[]{"" + i});
                    ((SQLiteDatabase) this.d).delete("summary", " session = ?", new String[]{"" + i});
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    sQLiteDatabase.execSQL("create table records(time text primary key, session int, current INTEGER, voltage REAL,capacity INTEGER, temperature REAL)");
                    sQLiteDatabase.execSQL("create table summary(session int primary key, begin_time INTEGER, end_time INTEGER, capacity_ratio INTEGER)");
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                try {
                    sQLiteDatabase.execSQL("create table records(time text primary key, session int, temperature REAL default(-1), status int default(-1),mode text,current int default(-1),voltage int,package text,screen_on INTEGER,capacity INTEGER)");
                    sQLiteDatabase.execSQL("create table summary(session int primary key, begin_time INTEGER, end_time INTEGER, avg_power REAL, used INTEGER)");
                    break;
                } catch (Exception unused2) {
                    return;
                }
            default:
                try {
                    sQLiteDatabase.execSQL("create table scene_config3(id text primary key, alone_light int default(0), light int default(-1), dis_notice int default(0),dis_button int default(0),gps_on int default(0),freeze int default(0),screen_orientation int default(-1),fg_cgroup_mem text default(''),bg_cgroup_mem text default(''),dynamic_boost_mem int default(0),show_monitor int default(0))");
                    break;
                } catch (Exception unused3) {
                    return;
                }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (i < 2) {
                    try {
                        sQLiteDatabase.execSQL("create table summary(session int primary key, begin_time INTEGER, end_time INTEGER, capacity_ratio INTEGER)");
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 1:
                if (i < 2) {
                    try {
                        sQLiteDatabase.execSQL("create table summary(session int primary key, begin_time INTEGER, end_time INTEGER, avg_power REAL, used INTEGER)");
                        break;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
            default:
                if (i < 3) {
                    try {
                        sQLiteDatabase.execSQL("alter table scene_config3 add column screen_orientation int default(-1)");
                    } catch (Exception unused3) {
                    }
                }
                if (i < 4) {
                    try {
                        sQLiteDatabase.execSQL("alter table scene_config3 add column fg_cgroup_mem text default('')");
                        sQLiteDatabase.execSQL("alter table scene_config3 add column bg_cgroup_mem text default('')");
                    } catch (Exception unused4) {
                    }
                }
                if (i < 5) {
                    try {
                        sQLiteDatabase.execSQL("alter table scene_config3 add column dynamic_boost_mem text default(0)");
                    } catch (Exception unused5) {
                    }
                }
                if (i < 6) {
                    try {
                        sQLiteDatabase.execSQL("alter table scene_config3 add column show_monitor text default(0)");
                        break;
                    } catch (Exception unused6) {
                        return;
                    }
                }
                break;
        }
    }

    public final boolean p(SceneConfigInfo sceneConfigInfo) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        getWritableDatabase().beginTransaction();
        try {
            writableDatabase.execSQL("delete from scene_config3 where id = ?", new String[]{sceneConfigInfo.packageName});
            writableDatabase.execSQL("insert into scene_config3(id, alone_light, light, dis_notice, dis_button, gps_on, freeze, screen_orientation, show_monitor) values (?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{sceneConfigInfo.packageName, Integer.valueOf(sceneConfigInfo.aloneLight ? 1 : 0), Integer.valueOf(sceneConfigInfo.aloneLightValue), Integer.valueOf(sceneConfigInfo.disNotice ? 1 : 0), Integer.valueOf(sceneConfigInfo.disButton ? 1 : 0), Integer.valueOf(sceneConfigInfo.gpsOn ? 1 : 0), Integer.valueOf(sceneConfigInfo.freeze ? 1 : 0), Integer.valueOf(sceneConfigInfo.screenOrientation), Integer.valueOf(sceneConfigInfo.showMonitor ? 1 : 0)});
            writableDatabase.setTransactionSuccessful();
            return true;
        } catch (Exception unused) {
            return false;
        } finally {
            writableDatabase.endTransaction();
        }
    }
}
