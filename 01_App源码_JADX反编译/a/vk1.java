package a;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vk1 extends xn1 {
    public final /* synthetic */ int b;
    public final Context c;
    public final Uri d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vk1(xn1 xn1Var, Context context, Uri uri, int i) {
        super(xn1Var);
        this.b = i;
        this.c = context;
        this.d = uri;
    }

    @Override // a.xn1
    public final boolean a() {
        Uri uri = this.d;
        Context context = this.c;
        switch (this.b) {
        }
        return q30.i(context, uri);
    }

    @Override // a.xn1
    public final vk1 b(String str) {
        Uri uri;
        switch (this.b) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                Context context = this.c;
                try {
                    uri = DocumentsContract.createDocument(context.getContentResolver(), this.d, "vnd.android.document/directory", str);
                } catch (Exception unused) {
                    uri = null;
                }
                if (uri != null) {
                    return new vk1(this, context, uri, 1);
                }
                return null;
        }
    }

    @Override // a.xn1
    public final String d() {
        Uri uri = this.d;
        Context context = this.c;
        switch (this.b) {
        }
        return q30.d1(context, uri, "_display_name");
    }

    @Override // a.xn1
    public final xn1[] f() {
        switch (this.b) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                throw new UnsupportedOperationException();
            default:
                Context context = this.c;
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = this.d;
                Uri buildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
                ArrayList arrayList = new ArrayList();
                int i = 1;
                Cursor cursor = null;
                try {
                    try {
                        cursor = contentResolver.query(buildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                        while (cursor.moveToNext()) {
                            arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursor.getString(0)));
                        }
                    } catch (Exception e) {
                        Log.w("DocumentFile", "Failed query: " + e);
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (RuntimeException e2) {
                                throw e2;
                            }
                        }
                    }
                    try {
                        cursor.close();
                        Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                        xn1[] xn1VarArr = new xn1[uriArr.length];
                        for (int i2 = 0; i2 < uriArr.length; i2++) {
                            xn1VarArr[i2] = new vk1(this, context, uriArr[i2], i);
                        }
                        return xn1VarArr;
                    } catch (RuntimeException e3) {
                        throw e3;
                    }
                } catch (Throwable th) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (RuntimeException e4) {
                            throw e4;
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
        }
    }
}
