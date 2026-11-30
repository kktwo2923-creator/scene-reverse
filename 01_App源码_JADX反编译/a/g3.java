package a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class g3 extends SQLiteOpenHelper {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(Context context, int i) {
        super(context, "scene_app_contents", (SQLiteDatabase.CursorFactory) null, 2);
        this.c = i;
        if (i == 1) {
            super(context, "auto_skip_config", (SQLiteDatabase.CursorFactory) null, 1);
        } else if (i != 2) {
        } else {
            super(context, "magisk_modules", (SQLiteDatabase.CursorFactory) null, 1);
        }
    }

    public static String a(String str) {
        str.getClass();
        switch (str) {
            case "provider":
                return "providers";
            case "receiver":
                return "receivers";
            case "service":
                return "services";
            default:
                return "activities";
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    sQLiteDatabase.execSQL("create table apps(id INTEGER primary key AUTOINCREMENT, package_name text COLLATE NOCASE, version bigint)");
                    sQLiteDatabase.execSQL("create table activities(id INTEGER primary key AUTOINCREMENT, package_name text COLLATE NOCASE, name text COLLATE NOCASE, exported REAL,enabled REAL,label text COLLATE NOCASE)");
                    sQLiteDatabase.execSQL("create table services(id INTEGER primary key AUTOINCREMENT, package_name text COLLATE NOCASE, name text COLLATE NOCASE, exported REAL,enabled REAL)");
                    sQLiteDatabase.execSQL("create table providers(id INTEGER primary key AUTOINCREMENT, package_name text COLLATE NOCASE, name text COLLATE NOCASE, exported REAL,enabled REAL,authority text COLLATE NOCASE)");
                    sQLiteDatabase.execSQL("create table receivers(id INTEGER primary key AUTOINCREMENT, package_name text COLLATE NOCASE, name text COLLATE NOCASE, exported REAL,enabled REAL)");
                    break;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                try {
                    sQLiteDatabase.execSQL("create table auto_skip_ids(activity text primary key, viewId text)");
                    break;
                } catch (Exception unused2) {
                    return;
                }
            default:
                xk1.A(sQLiteDatabase, "db");
                try {
                    sQLiteDatabase.execSQL("create table modules(id text primary key, last_update REAL default(-1), prop_url int default(-1),zip_url text,notes_url text,name text,version_name text,version_code text,author text,description text,support text,donate text,template text)");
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
                sQLiteDatabase.execSQL("alter table apps add column version bigint");
                break;
            case 1:
                break;
            default:
                xk1.A(sQLiteDatabase, "db");
                break;
        }
    }
}
