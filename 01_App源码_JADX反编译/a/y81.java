package a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class y81 extends SQLiteOpenHelper {
    public final ym1 c;

    public y81(Context context) {
        super(context, "power_bench", (SQLiteDatabase.CursorFactory) null, 4);
        this.c = new ym1(new wf1(6, this));
    }

    public static x81 c(Cursor cursor) {
        x81 x81Var = new x81();
        x81Var.e = "int";
        x81Var.f703a = cursor.getLong(cursor.getColumnIndexOrThrow("id"));
        x81Var.b = cursor.getInt(cursor.getColumnIndexOrThrow("thread_count"));
        x81Var.c = cursor.getInt(cursor.getColumnIndexOrThrow("target_load"));
        cursor.getInt(cursor.getColumnIndexOrThrow("load_period_ms"));
        cursor.getInt(cursor.getColumnIndexOrThrow("step_duration"));
        List w2 = am1.w2(xk1.v0(cursor, "cpus"), new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(sq.Y1(w2, 10));
        Iterator it = w2.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(xk1.g((String) it.next(), "1")));
        }
        x81Var.f = ww.N2(arrayList);
        cursor.getInt(cursor.getColumnIndexOrThrow("cpu_max_freq"));
        cursor.getInt(cursor.getColumnIndexOrThrow("cpu_max_freq"));
        x81Var.d = cursor.getInt(cursor.getColumnIndexOrThrow("ddr_min_freq"));
        x81Var.e = xk1.v0(cursor, "method");
        x81Var.g = cursor.getInt(cursor.getColumnIndexOrThrow("idle_power"));
        cursor.getInt(cursor.getColumnIndexOrThrow("charging"));
        return x81Var;
    }

    public final SQLiteDatabase a() {
        return (SQLiteDatabase) this.c.a();
    }

    public final ArrayList b(long j) {
        ArrayList arrayList = new ArrayList();
        Cursor query = a().query("records", null, "session=?", new String[]{String.valueOf(j)}, null, null, null);
        while (query.moveToNext()) {
            try {
                boolean z = true;
                if (query.getInt(query.getColumnIndexOrThrow("pass")) != 1) {
                    z = false;
                }
                List w2 = am1.w2(xk1.v0(query, "frequencies"), new String[]{","}, 0, 6);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = w2.iterator();
                while (it.hasNext()) {
                    Integer Z1 = yl1.Z1((String) it.next());
                    if (Z1 != null) {
                        arrayList2.add(Z1);
                    }
                }
                List w22 = am1.w2(xk1.v0(query, "cycles"), new String[]{","}, 0, 6);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = w22.iterator();
                while (it2.hasNext()) {
                    Integer Z12 = yl1.Z1((String) it2.next());
                    if (Z12 != null) {
                        arrayList3.add(Z12);
                    }
                }
                w81 w81Var = new w81();
                w81Var.b = arrayList2;
                w81Var.f675a = arrayList3;
                w81Var.c = query.getInt(query.getColumnIndexOrThrow("power_total"));
                w81Var.d = query.getInt(query.getColumnIndexOrThrow("power_dynamic"));
                w81Var.e = query.getInt(query.getColumnIndexOrThrow("temperature_avg"));
                w81Var.f = query.getInt(query.getColumnIndexOrThrow("total_score"));
                w81Var.g = z;
                w81Var.h = xk1.v0(query, "perf_stat");
                arrayList.add(w81Var);
            } finally {
            }
        }
        xk1.D(query, null);
        return arrayList;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        xk1.A(sQLiteDatabase, "db");
        try {
            sQLiteDatabase.execSQL("create table session(id INTEGER primary key, cloud_id text,time long,method varchar(10),thread_count INTEGER,target_load integer,load_period_ms integer,step_duration integer,cpus varchar(32),cpu_min_freq integer,cpu_max_freq integer,ddr_min_freq integer,idle_power integer,charging real,ram_access integer,remark text)");
            sQLiteDatabase.execSQL("create table records(id INTEGER primary key AUTOINCREMENT,session INTEGER,pass real,frequencies text,cycles string,power_total integer,power_dynamic integer,temperature_avg integer,temperature_max integer,total_score integer,perf_stat text,scores text)");
        } catch (Exception unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        xk1.A(sQLiteDatabase, "db");
        if (i < 2) {
            sQLiteDatabase.execSQL("alter table session add column ram_access integer default 10", new Object[0]);
        }
        if (i < 4) {
            sQLiteDatabase.execSQL("alter table records add column perf_stat text default null", new Object[0]);
        }
    }
}
