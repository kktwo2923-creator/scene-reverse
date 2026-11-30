package a;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

/* loaded from: classes.dex */
public final class z81 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f762a;
    public final String b;

    public z81(Context context, String str) {
        this.f762a = context;
        this.b = str;
    }

    public static void b(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", str);
        contentValues.put("value", str2);
        long insert = sQLiteDatabase.insert("misc", null, contentValues);
        if (insert == -1) {
            Log.e("Database", "插入失败: ".concat(str));
            return;
        }
        Log.d("Database", "成功插入: " + str + ", ID: " + insert);
    }

    public final SQLiteDatabase a() {
        SQLiteDatabase openOrCreateDatabase = this.f762a.openOrCreateDatabase(this.b, 0, null);
        xk1.z(openOrCreateDatabase, "context.openOrCreateData…ntext.MODE_PRIVATE, null)");
        return openOrCreateDatabase;
    }
}
