package com.omarea.vtools;

import a.fv;
import a.ga1;
import a.kh1;
import a.xk1;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.omarea.model.SceneConfigInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class SceneUnfreezeProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        xk1.A(uri, "uri");
        int i = 0;
        if (str != null) {
            fv fvVar = new fv(getContext(), 2);
            ArrayList arrayList = new ArrayList();
            try {
                SQLiteDatabase readableDatabase = fvVar.getReadableDatabase();
                Cursor query = readableDatabase.query("scene_config3", new String[]{"*"}, str, strArr, null, null, null);
                while (query.moveToNext()) {
                    arrayList.add(fv.c(query));
                }
                query.close();
                readableDatabase.close();
            } catch (Exception unused) {
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SceneConfigInfo sceneConfigInfo = (SceneConfigInfo) it.next();
                if (sceneConfigInfo.freeze) {
                    ga1 ga1Var = kh1.m;
                    String str2 = sceneConfigInfo.packageName;
                    xk1.z(str2, "app.packageName");
                    ga1.e(str2);
                    i++;
                }
            }
            fvVar.close();
        }
        return i;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        xk1.A(uri, "uri");
        return "application/json";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        xk1.A(uri, "uri");
        if (contentValues == null || !contentValues.containsKey("packageName")) {
            return null;
        }
        String obj = contentValues.get("packageName").toString();
        ga1 ga1Var = kh1.m;
        ga1.v(obj);
        return uri;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        xk1.A(uri, "uri");
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        xk1.A(uri, "uri");
        return 0;
    }
}
