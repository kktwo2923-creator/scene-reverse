package a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;
import com.omarea.Scene;
import com.omarea.model.FpsWatchSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class h81 extends SQLiteOpenHelper {
    public static final /* synthetic */ int d = 0;
    public final ym1 c;

    public h81(Context context) {
        super(context, "perf_monitor", (SQLiteDatabase.CursorFactory) null, 13);
        this.c = new ym1(new wf1(5, this));
    }

    public static String e(Integer[] numArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (Integer num : numArr) {
            arrayList.add(Integer.valueOf(num.intValue()));
        }
        try {
            ql qlVar = new ql(6, 0);
            kw0 kw0Var = kw0.c;
            qlVar.I(kw0Var, "[");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlVar.X(it.next());
            }
            qlVar.d(kw0Var, kw0.d, "]");
            str = qlVar.toString();
        } catch (iw0 unused) {
            str = null;
        }
        xk1.z(str, "jsonObject.toString()");
        return str;
    }

    public static String f(Double[] dArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (Double d2 : dArr) {
            double doubleValue = d2.doubleValue();
            xk1.w(doubleValue);
            arrayList.add(Double.valueOf(doubleValue));
        }
        try {
            ql qlVar = new ql(6, 0);
            kw0 kw0Var = kw0.c;
            qlVar.I(kw0Var, "[");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                qlVar.X(it.next());
            }
            qlVar.d(kw0Var, kw0.d, "]");
            str = qlVar.toString();
        } catch (iw0 unused) {
            str = null;
        }
        xk1.z(str, "jsonObject.toString()");
        return str;
    }

    public static ArrayList i(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA table_info(fps_record)", null);
            xk1.z(rawQuery, "db.rawQuery(\"PRAGMA table_info($table)\", null)");
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(1));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static ArrayList l(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            hw0 hw0Var = new hw0(str);
            int size = hw0Var.f227a.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(Integer.valueOf(hw0Var.b(i) / 1000));
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            hw0 hw0Var = new hw0(str);
            int size = hw0Var.f227a.size();
            for (int i = 0; i < size; i++) {
                Object a2 = hw0Var.a(i);
                Double E1 = xk1.E1(a2);
                if (E1 == null) {
                    xk1.M1(Integer.valueOf(i), a2, "double");
                    throw null;
                }
                arrayList.add(Float.valueOf((float) E1.doubleValue()));
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList A(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select ddr_freq from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Integer.valueOf(rawQuery.getInt(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final float B(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select avg(fps) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }

    public final double C(long j) {
        Float[] fArr = (Float[]) D(j).toArray(new Float[0]);
        double d2 = 0.0d;
        double d3 = 0.0d;
        for (Float f : fArr) {
            d3 += f.floatValue();
        }
        double length = d3 / fArr.length;
        for (Float f2 : fArr) {
            double floatValue = f2.floatValue() - length;
            d2 += floatValue * floatValue;
        }
        return (Math.sqrt(d2 / fArr.length) / B(j)) * 100;
    }

    public final ArrayList D(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select fps from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Float.valueOf(rawQuery.getFloat(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final float E(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select max(fps) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception e) {
            Log.e("@Scene", "sessionMaxFps " + e.getMessage());
        }
        return f;
    }

    public final float F(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select min(fps) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }

    public final double G(long j) {
        Float[] fArr = (Float[]) D(j).toArray(new Float[0]);
        double d2 = 0.0d;
        double d3 = 0.0d;
        for (Float f : fArr) {
            d3 += f.floatValue();
        }
        double length = d3 / fArr.length;
        for (Float f2 : fArr) {
            double floatValue = f2.floatValue() - length;
            d2 += floatValue * floatValue;
        }
        return d2 / fArr.length;
    }

    public final ArrayList H(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select gpu_frequency from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Integer.valueOf(rawQuery.getInt(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList I(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select gpu_load from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Float.valueOf(rawQuery.getFloat(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final int J(long j) {
        int i = 0;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select sum(jank) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            int i2 = 0;
            while (rawQuery.moveToNext()) {
                try {
                    i2 = rawQuery.getInt(0);
                } catch (Exception unused) {
                    i = i2;
                    return i;
                }
            }
            rawQuery.close();
            return i2;
        } catch (Exception unused2) {
        }
    }

    public final long K(long j) {
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select modified_from from session where id = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            r0 = rawQuery.moveToNext() ? rawQuery.getLong(0) : 0L;
            rawQuery.close();
        } catch (Exception unused) {
        }
        return r0;
    }

    public final double L(long j) {
        double d2 = 0.0d;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select avg(bat_current * voltage) / 1000 from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                d2 = rawQuery.getDouble(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return d2;
    }

    public final double M(long j) {
        double d2 = 0.0d;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select max(bat_current * voltage) / 1000 from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                d2 = rawQuery.getDouble(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return d2;
    }

    public final double N(long j) {
        double d2 = 0.0d;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select min(bat_current * voltage) / 1000 from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                d2 = rawQuery.getDouble(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return d2;
    }

    public final int O(long j) {
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select count(fps) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            r0 = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
            rawQuery.close();
        } catch (Exception unused) {
        }
        return r0;
    }

    public final ArrayList P(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select id from fps_record where session = ? order by id", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Long.valueOf(rawQuery.getLong(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final b81 Q(long j) {
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select duration, fps_avg, fps_min, fps_max, fps_variance, fps_cv, fps_low, jank, big_jank, power_avg, power_min, power_max, bat_temp_max, cpu_temp_max, cpu_temp_min, cpu_temp_avg from session_summary where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            if (!rawQuery.moveToNext()) {
                rawQuery.close();
                return null;
            }
            b81 b81Var = new b81();
            rawQuery.getInt(0);
            b81Var.f41a = rawQuery.getFloat(1);
            b81Var.b = rawQuery.getFloat(2);
            b81Var.c = rawQuery.getFloat(3);
            b81Var.d = rawQuery.getDouble(4);
            b81Var.e = rawQuery.getDouble(5);
            rawQuery.getDouble(6);
            b81Var.f = rawQuery.getInt(7);
            b81Var.g = rawQuery.getInt(8);
            b81Var.h = rawQuery.getDouble(9);
            b81Var.i = rawQuery.getDouble(10);
            b81Var.j = rawQuery.getDouble(11);
            b81Var.k = rawQuery.getFloat(12);
            b81Var.l = rawQuery.getFloat(13);
            b81Var.m = rawQuery.getFloat(14);
            b81Var.n = rawQuery.getFloat(15);
            rawQuery.close();
            return b81Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public final int R(long j, String str, float f) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f);
            Cursor rawQuery = g().rawQuery("select count(*) from fps_record where session = ? and " + str + " > ?", new String[]{sb.toString(), sb2.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … threshold)\n            )");
            r1 = rawQuery.moveToNext() ? rawQuery.getInt(0) : 0;
            rawQuery.close();
        } catch (Exception unused) {
        }
        return r1;
    }

    public final ArrayList S(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select temperature from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Float.valueOf(rawQuery.getFloat(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList T() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor rawQuery = g().rawQuery("SELECT s.id, s.time, s.package_name, s.remark, ss.duration, ss.fps_avg as fps, ss.power_avg as power, s.mode, s.cloud_id, s.modified_from FROM session s INNER JOIN session_summary ss ON ss.session = s.id WHERE ss.duration > 0 ORDER BY s.time DESC, s.id DESC", new String[0]);
            xk1.z(rawQuery, "database.rawQuery(\n     …  arrayOf()\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(new g81(rawQuery, 1));
            }
            rawQuery.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    public final void U(long j, String str) {
        xk1.A(str, "cloudID");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("cloud_id", str);
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            g.update("session", contentValues, "id = ?", new String[]{sb.toString()});
        } catch (Exception unused) {
        }
    }

    public final void V(long j, String str, String str2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("surface_view", str);
            contentValues.put("view_size", str2);
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            g.update("session", contentValues, "id = ?", new String[]{sb.toString()});
        } catch (Exception unused) {
        }
    }

    public final long a(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        xk1.A(str, "packageName");
        xk1.A(str9, "mode");
        xk1.A(str10, "workingMode");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("app_name", str2);
            contentValues.put("package_name", str);
            contentValues.put("version", str3);
            contentValues.put("sdk_int", Integer.valueOf(i));
            contentValues.put("manufacturer", Build.MANUFACTURER);
            contentValues.put("platform", str4);
            contentValues.put("machine", str5);
            contentValues.put("scheme", str6);
            contentValues.put("model", str7);
            contentValues.put("market_model", str8);
            contentValues.put("mode", str9);
            contentValues.put("working_mode", str10);
            return g().insert("session", "", contentValues);
        } catch (Exception unused) {
            return -1L;
        }
    }

    public final void b(long j) {
        try {
            SQLiteDatabase g = g();
            Object[] objArr = {Long.valueOf(j)};
            g.execSQL("delete from session where id = ?", objArr);
            g.execSQL("delete from fps_record where session = ?", objArr);
            g.execSQL("delete from perf_event where session = ?", objArr);
            g.execSQL("delete from threads where session = ?", objArr);
            g.execSQL("delete from session_summary where session = ?", objArr);
        } catch (Exception unused) {
        }
        String str = sg0.f545a;
        fq fqVar = Scene.e;
        mz.j(sg0.d(nv1.u(), "/perf_monitor/" + j));
    }

    public final String c(long j) {
        int i;
        int i2;
        SQLiteDatabase g = g();
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        Cursor rawQuery = g.rawQuery("select a.id, a.fps, a.jank, a.big_jank, a.max_ftime, a.cpu_loads, a.cpu_frequencies, b.cycles, a.cpu_temperature, a.ddr_freq, a.gpu_load, a.gpu_frequency, a.capacity, a.temperature, a.bat_current, a.voltage from fps_record as a left join perf_event as b on a.id = b.id where a.session = ?", new String[]{sb.toString()});
        xk1.z(rawQuery, "database.rawQuery(\n     …d\n            )\n        )");
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"id", "fps", "jank", "big_jank", "max_ftime", "cpu_loads", "cpu_frequencies", "cycles", "cpu_temperature", "ddr_freq", "gpu_load", "gpu_frequency", "capacity", "temperature", "bat_current", "voltage"};
        hw0 hw0Var = new hw0();
        while (true) {
            i2 = 10;
            if (!rawQuery.moveToNext()) {
                break;
            }
            long j2 = rawQuery.getLong(0);
            Long valueOf = Long.valueOf(j2);
            Integer valueOf2 = Integer.valueOf(rawQuery.getInt(1));
            Integer valueOf3 = Integer.valueOf(rawQuery.getInt(2));
            Integer valueOf4 = Integer.valueOf(rawQuery.getInt(3));
            Integer valueOf5 = Integer.valueOf(rawQuery.getInt(4));
            String string = rawQuery.getString(5);
            xk1.z(string, "cursor.getString(5)");
            String string2 = rawQuery.getString(6);
            xk1.z(string2, "cursor.getString(6)");
            String string3 = rawQuery.getString(7);
            xk1.z(string3, "cursor.getString(7)");
            ww0 ww0Var = new ww0(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, string, string2, string3, Float.valueOf(rawQuery.getFloat(8)), Integer.valueOf(rawQuery.getInt(9)), Float.valueOf(rawQuery.getFloat(10)), Integer.valueOf(rawQuery.getInt(11)), Integer.valueOf(rawQuery.getInt(12)), Float.valueOf(rawQuery.getFloat(13)), Integer.valueOf(rawQuery.getInt(14)), Float.valueOf(rawQuery.getFloat(15)));
            arrayList.add(Long.valueOf(j2));
            hw0Var.e(ww0Var);
        }
        rawQuery.close();
        a81 h = h(j);
        FpsWatchSession o = o(j);
        Long valueOf6 = Long.valueOf(K(j));
        if (valueOf6.longValue() <= 0) {
            valueOf6 = null;
        }
        String str = "";
        if (valueOf6 != null) {
            FpsWatchSession o2 = o(valueOf6.longValue());
            String str2 = o2 != null ? o2.cloudId : null;
            if (str2 != null) {
                str = str2;
            }
        }
        String str3 = str;
        ArrayList k = k(j);
        ArrayList arrayList2 = new ArrayList();
        for (i = 0; i < 5 && i < k.size(); i++) {
            arrayList2.add(j(((fp1) k.get(i)).f159a, j, ((fp1) k.get(i)).a()));
        }
        ArrayList arrayList3 = new ArrayList(sq.Y1(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            List<ep1> list = (List) it.next();
            int G0 = xk1.G0(sq.Y1(list, i2));
            if (G0 < 16) {
                G0 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
            for (ep1 ep1Var : list) {
                linkedHashMap.put(Long.valueOf(ep1Var.b), Double.valueOf(ep1Var.i));
                h = h;
            }
            arrayList3.add(linkedHashMap);
            i2 = 10;
        }
        a81 a81Var = h;
        b81 Q = Q(j);
        f81 f81Var = new f81(arrayList2, j, this, o, a81Var, str3, Q != null ? Q.c : E(j), Q != null ? Q.b : F(j), Q != null ? Q.f41a : B(j), Q != null ? Q.d : G(j), Q != null ? Q.e : C(j), Q != null ? Q.g : q(j), Q != null ? Q.f : J(j), Q != null ? Q.h : L(j), Q != null ? Q.i : N(j), Q != null ? Q.j : M(j), Q != null ? Q.k : p(j), Q != null ? Q.l : y(j), Q != null ? Q.m : z(j), Q != null ? Q.n : w(j), hw0Var, strArr, k, arrayList, arrayList3);
        xw0 xw0Var = new xw0();
        f81Var.i(xw0Var);
        String jw0Var = xw0Var.toString();
        xk1.z(jw0Var, "fun exportJSON(sessionId…     return jsonStr\n    }");
        return jw0Var;
    }

    public final String d(long j, List list) {
        xk1.A(list, "threads");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fp1 fp1Var = (fp1) it.next();
            arrayList.add(new y61(Integer.valueOf(fp1Var.f159a), fp1Var.a()));
        }
        int G0 = xk1.G0(sq.Y1(arrayList, 10));
        if (G0 < 16) {
            G0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            linkedHashMap.put(next, new HashMap());
        }
        try {
            Cursor rawQuery = g().rawQuery("select rid, tid, comm, load from threads where session = ?", new String[]{String.valueOf(j)});
            xk1.z(rawQuery, "database.rawQuery(\n     …toString())\n            )");
            while (rawQuery.moveToNext()) {
                HashMap hashMap = (HashMap) linkedHashMap.get(new y61(Integer.valueOf(rawQuery.getInt(1)), rawQuery.getString(2)));
                if (hashMap != null) {
                }
            }
            rawQuery.close();
            sb.append(ww.B2(arrayList, ",", null, null, new p20(5, this), 30));
            Iterator it3 = P(j).iterator();
            while (it3.hasNext()) {
                long longValue = ((Number) it3.next()).longValue();
                sb.append('\n');
                Iterator it4 = arrayList.iterator();
                int i = 0;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        xk1.A1();
                        throw null;
                    }
                    y61 y61Var = (y61) next2;
                    if (i > 0) {
                        sb.append(',');
                    }
                    HashMap hashMap2 = (HashMap) linkedHashMap.get(y61Var);
                    Object obj = hashMap2 != null ? (Double) hashMap2.get(Long.valueOf(longValue)) : null;
                    if (obj == null) {
                        obj = 0;
                    }
                    sb.append(obj);
                    i = i2;
                }
            }
            return sb.toString();
        } catch (Exception e) {
            Log.e("@Scene", "exportThreadLoadsCSV " + e.getMessage());
            return null;
        }
    }

    public final SQLiteDatabase g() {
        return (SQLiteDatabase) this.c.a();
    }

    public final a81 h(long j) {
        a81 a81Var = new a81();
        a81Var.i = "";
        a81Var.j = "";
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select sdk_int, platform, machine, manufacturer, model, market_model, mode, working_mode, version, cloud_id from session where id = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                a81Var.f18a = rawQuery.getInt(0);
                String string = rawQuery.getString(1);
                xk1.z(string, "cursor.getString(1)");
                a81Var.b = string;
                String string2 = rawQuery.getString(2);
                xk1.z(string2, "cursor.getString(2)");
                a81Var.c = string2;
                String string3 = rawQuery.getString(3);
                xk1.z(string3, "cursor.getString(3)");
                a81Var.d = string3;
                String string4 = rawQuery.getString(4);
                xk1.z(string4, "cursor.getString(4)");
                a81Var.e = string4;
                a81Var.f = rawQuery.getString(5);
                String string5 = rawQuery.getString(6);
                xk1.z(string5, "cursor.getString(6)");
                a81Var.h = string5;
                String string6 = rawQuery.getString(7);
                xk1.z(string6, "cursor.getString(7)");
                a81Var.g = string6;
                String string7 = rawQuery.getString(8);
                xk1.z(string7, "cursor.getString(8)");
                a81Var.i = string7;
                String string8 = rawQuery.getString(9);
                xk1.z(string8, "cursor.getString(9)");
                a81Var.j = string8;
            }
            rawQuery.close();
        } catch (Exception e) {
            e.getMessage();
        }
        return a81Var;
    }

    public final ArrayList j(int i, long j, String str) {
        xk1.A(str, "comm");
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            Cursor rawQuery = g.rawQuery("select id, rid, duration, wait, interval, load, cpus, cpu, pcount from threads where session = ? and tid = ? and comm = ?", new String[]{sb.toString(), sb2.toString(), str});
            xk1.z(rawQuery, "database.rawQuery(\n     …          )\n            )");
            while (rawQuery.moveToNext()) {
                ep1 ep1Var = new ep1();
                rawQuery.getLong(0);
                ep1Var.b = rawQuery.getLong(1);
                ep1Var.f135a = i;
                ep1Var.f = rawQuery.getLong(2);
                ep1Var.g = rawQuery.getLong(3);
                ep1Var.e = rawQuery.getLong(4);
                ep1Var.i = rawQuery.getDouble(5);
                ep1Var.j = str;
                String string = rawQuery.getString(6);
                xk1.z(string, "cursor.getString(6)");
                ep1Var.c = string;
                ep1Var.d = rawQuery.getInt(7);
                ep1Var.h = rawQuery.getLong(8);
                arrayList.add(ep1Var);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList k(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select tid, sum(duration), sum(load), max(load), comm, min(rid), max(rid), sum(wait * 100.0 / interval), max(wait * 100.0 / interval) from threads where session = ? group by tid, comm", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                fp1 fp1Var = new fp1();
                fp1Var.f159a = rawQuery.getInt(0);
                fp1Var.b = rawQuery.getLong(1);
                fp1Var.d = rawQuery.getDouble(2);
                fp1Var.e = rawQuery.getDouble(3);
                String string = rawQuery.getString(4);
                xk1.z(string, "cursor.getString(4)");
                fp1Var.h = string;
                double d2 = (rawQuery.getLong(6) - rawQuery.getLong(5)) + 2;
                fp1Var.c = fp1Var.d / d2;
                fp1Var.f = rawQuery.getDouble(7) / d2;
                fp1Var.g = rawQuery.getDouble(8);
                arrayList.add(fp1Var);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            fp1 fp1Var2 = (fp1) next;
            if (fp1Var2.c >= 0.1d && fp1Var2.e >= 1.0d) {
                arrayList2.add(next);
            }
        }
        ArrayList Q2 = ww.Q2(arrayList2);
        if (Q2.size() > 1) {
            uw.q2(Q2, new vz(9));
        }
        return Q2;
    }

    public final void n(long j, double d2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("session", Long.valueOf(j));
            contentValues.put("duration", Integer.valueOf(O(j)));
            contentValues.put("fps_avg", Float.valueOf(B(j)));
            contentValues.put("fps_min", Float.valueOf(F(j)));
            contentValues.put("fps_max", Float.valueOf(E(j)));
            contentValues.put("fps_variance", Double.valueOf(G(j)));
            contentValues.put("fps_cv", Double.valueOf(C(j)));
            contentValues.put("fps_low", Double.valueOf(d2));
            contentValues.put("jank", Integer.valueOf(J(j)));
            contentValues.put("big_jank", Integer.valueOf(q(j)));
            contentValues.put("power_avg", Double.valueOf(L(j)));
            contentValues.put("power_min", Double.valueOf(N(j)));
            contentValues.put("power_max", Double.valueOf(M(j)));
            contentValues.put("bat_temp_max", Float.valueOf(p(j)));
            contentValues.put("cpu_temp_max", Float.valueOf(y(j)));
            contentValues.put("cpu_temp_min", Float.valueOf(z(j)));
            contentValues.put("cpu_temp_avg", Float.valueOf(w(j)));
            g().insert("session_summary", "", contentValues);
        } catch (Exception e) {
            Log.e("@Scene", "saveSummary " + e.getMessage());
        }
    }

    public final FpsWatchSession o(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select id, cloud_id, time, app_name, package_name, version, view_size, remark from session where id = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(new g81(rawQuery, 0));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        if (arrayList.size() > 0) {
            return (FpsWatchSession) arrayList.get(0);
        }
        return null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        xk1.A(sQLiteDatabase, "db");
        try {
            sQLiteDatabase.execSQL("create table session(id INTEGER primary key, cloud_id text,time long,app_name text,package_name text,version text,sdk_int INTEGER,manufacturer text,platform text,machine text,scheme text,model text,market_model text,mode text,surface_view text,view_size text,remark text,working_mode text,modified_from INTEGER default(0))");
            sQLiteDatabase.execSQL("create table fps_record(id INTEGER primary key AUTOINCREMENT,session INTEGER,fps REAL,jank REAL,big_jank REAL,discard INTEGER default(0),max_ftime REAL,cpu_load REAL,cpu_loads text,cpu_frequencies text,cpu_temperature REAL,gpu_load REAL,gpu_frequency INTEGER,ddr_freq INTEGER,capacity INTEGER,temperature REAL,bat_current INTEGER, voltage REAL default(3.85),power_mode text)");
            sQLiteDatabase.execSQL("create table perf_event(id INTEGER primary key AUTOINCREMENT,session INTEGER,cycles text,instructions text,ddr_freq INTEGER default(0),mem_available INTEGER default(0))");
            sQLiteDatabase.execSQL("create table threads(id INTEGER primary key AUTOINCREMENT,rid INTEGER,session INTEGER,tid INTEGER,duration long default(0),wait long default(0),interval long default(0),load REAL default(0),comm text,cpus text,cpu INTEGER default(-1),pcount long default(0))");
            sQLiteDatabase.execSQL("create table session_summary(id INTEGER primary key AUTOINCREMENT,session INTEGER,duration INTEGER default(0),fps_avg REAL default(0),fps_min REAL default(0),fps_max REAL default(0),fps_variance REAL default(0),fps_cv REAL default(0),fps_low REAL default(0),jank INTEGER default(0),big_jank INTEGER default(0),power_avg REAL default(0),power_min REAL default(0),power_max REAL default(0),bat_temp_max REAL default(0),cpu_temp_max REAL default(0),cpu_temp_min REAL default(0),cpu_temp_avg REAL default(0))");
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        xk1.A(sQLiteDatabase, "db");
        if (i < 3) {
            sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN manufacturer TEXT DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN machine TEXT DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN working_mode TEXT DEFAULT ''");
            String w = mz.w();
            String B = mz.B();
            sQLiteDatabase.execSQL("UPDATE session SET manufacturer = ? where machine = ?", new String[]{Build.MANUFACTURER, w});
            sQLiteDatabase.execSQL("UPDATE session SET machine = ? where platform = ?", new String[]{w, w});
            sQLiteDatabase.execSQL("UPDATE session SET platform = ? where machine = ?", new String[]{B, w});
        }
        if (i < 4) {
            sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN market_model TEXT DEFAULT ''");
            sQLiteDatabase.execSQL("UPDATE session SET market_model = ? where model = ?", new String[]{mz.y(), Build.MODEL});
            sQLiteDatabase.execSQL("UPDATE session SET cloud_id = ''");
        }
        if (i < 7) {
            sQLiteDatabase.execSQL("alter table threads add column cpu INTEGER default(-1)");
        }
        if (i < 8) {
            sQLiteDatabase.execSQL("create table session_summary(id INTEGER primary key AUTOINCREMENT,session INTEGER,duration INTEGER default(0),fps_avg REAL default(0),fps_min REAL default(0),fps_max REAL default(0),fps_variance REAL default(0),fps_cv REAL default(0),fps_low REAL default(0),jank INTEGER default(0),big_jank INTEGER default(0),power_avg REAL default(0),power_min REAL default(0),power_max REAL default(0),bat_temp_max REAL default(0),cpu_temp_max REAL default(0),cpu_temp_min REAL default(0),cpu_temp_avg REAL default(0))");
            try {
                sQLiteDatabase.execSQL("insert into session_summary(session, duration, fps_avg, fps_min, fps_max, fps_variance, jank, big_jank, power_avg, power_min, power_max, bat_temp_max, cpu_temp_max, cpu_temp_min, cpu_temp_avg) select session, count(*), avg(fps), min(fps), max(fps), max(avg(fps * fps) - avg(fps) * avg(fps), 0), sum(jank), sum(big_jank), avg(bat_current * voltage) / 1000, min(bat_current * voltage) / 1000, max(bat_current * voltage) / 1000, max(temperature), max(cpu_temperature), min(cpu_temperature), avg(cpu_temperature) from fps_record group by session");
                Cursor rawQuery = sQLiteDatabase.rawQuery("select session, fps_variance, fps_avg from session_summary", null);
                xk1.z(rawQuery, "db.rawQuery(\n           …mary\", null\n            )");
                while (rawQuery.moveToNext()) {
                    long j = rawQuery.getLong(0);
                    double d2 = rawQuery.getDouble(1);
                    double d3 = rawQuery.getDouble(2);
                    double d4 = 0.0d;
                    if (d3 > 0.0d) {
                        d4 = (Math.sqrt(d2) / d3) * 100;
                    }
                    sQLiteDatabase.execSQL("update session_summary set fps_cv = ? where session = ?", new Object[]{Double.valueOf(d4), Long.valueOf(j)});
                }
                rawQuery.close();
            } catch (Exception e) {
                Log.e("@Scene", "backfillSummary " + e.getMessage());
            }
        }
        if (i < 9) {
            sQLiteDatabase.execSQL("ALTER TABLE session ADD COLUMN modified_from INTEGER DEFAULT 0");
        }
        if (i < 10) {
            sQLiteDatabase.execSQL("alter table threads add column wait long default(0)");
            sQLiteDatabase.execSQL("alter table threads add column interval long default(0)");
        }
        if (i < 11) {
            sQLiteDatabase.execSQL("alter table threads add column pcount long default(0)");
        }
        if (i < 12) {
            sQLiteDatabase.execSQL("alter table perf_event add column instructions text");
        }
        if (i < 13) {
            sQLiteDatabase.execSQL("alter table fps_record add column discard INTEGER default(0)");
        }
    }

    public final float p(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select max(temperature) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }

    public final int q(long j) {
        int i = 0;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select sum(big_jank) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            int i2 = 0;
            while (rawQuery.moveToNext()) {
                try {
                    i2 = rawQuery.getInt(0);
                } catch (Exception unused) {
                    i = i2;
                    return i;
                }
            }
            rawQuery.close();
            return i2;
        } catch (Exception unused2) {
        }
    }

    public final ArrayList r(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select capacity from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Float.valueOf(rawQuery.getFloat(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList s(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select cycles from perf_event where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                ArrayList arrayList2 = new ArrayList();
                hw0 hw0Var = new hw0(rawQuery.getString(0));
                int size = hw0Var.f227a.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(Integer.valueOf(hw0Var.b(i) / 1000));
                }
                arrayList.add(arrayList2);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList t(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select cpu_frequencies from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                String string = rawQuery.getString(0);
                xk1.z(string, "cursor.getString(0)");
                arrayList.add(l(string));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList u(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select instructions from perf_event where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                ArrayList arrayList2 = new ArrayList();
                hw0 hw0Var = new hw0(rawQuery.getString(0));
                int size = hw0Var.f227a.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(Integer.valueOf(hw0Var.b(i) / 1000));
                }
                arrayList.add(arrayList2);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final ArrayList v(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select cpu_loads from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                String string = rawQuery.getString(0);
                xk1.z(string, "cursor.getString(0)");
                arrayList.add(m(string));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final float w(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select avg(cpu_temperature) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }

    public final ArrayList x(long j) {
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select cpu_temperature from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                arrayList.add(Double.valueOf(rawQuery.getDouble(0)));
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final float y(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select max(cpu_temperature) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }

    public final float z(long j) {
        float f = 0.0f;
        try {
            SQLiteDatabase g = g();
            StringBuilder sb = new StringBuilder();
            sb.append(j);
            Cursor rawQuery = g.rawQuery("select min(cpu_temperature) from fps_record where session = ?", new String[]{sb.toString()});
            xk1.z(rawQuery, "database.rawQuery(\n     … sessionId)\n            )");
            while (rawQuery.moveToNext()) {
                f = rawQuery.getFloat(0);
            }
            rawQuery.close();
        } catch (Exception unused) {
        }
        return f;
    }
}
