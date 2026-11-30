package com.omarea.vtools;

import a.ga1;
import a.kh1;
import a.xk1;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes.dex */
public final class SceneFreezeProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        xk1.A(uri, "uri");
        return 0;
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
