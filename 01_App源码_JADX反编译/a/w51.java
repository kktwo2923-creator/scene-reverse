package a;

import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityEditor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class w51 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f673a;
    public final String b;

    public w51(Context context, int i) {
        if (i == 2) {
            xk1.A(context, "context");
            this.f673a = context;
            this.b = context.getPackageName();
        } else if (i != 3) {
            xk1.A(context, "context");
            this.f673a = context;
            this.b = "objects/";
        } else {
            xk1.A(context, "context");
            this.f673a = context;
            this.b = context.getPackageName();
        }
    }

    public w51(Context context, String str) {
        xk1.A(context, "context");
        xk1.A(str, "activity");
        this.f673a = context;
        this.b = str;
    }

    public final void a(String str) {
        xk1.A(str, "absolutePath");
        Context context = this.f673a;
        Intent intent = new Intent(context, (Class<?>) ActivityEditor.class);
        intent.putExtra("file", str);
        intent.putExtra("rootMode", true);
        context.startActivity(intent);
    }

    public final Intent b() {
        Intent intent;
        String str = this.b;
        try {
            if (am1.d2(str, "/")) {
                intent = new Intent("android.intent.action.VIEW");
                List w2 = am1.w2(str, new String[]{"/"}, 0, 6);
                String str2 = (String) ww.w2(w2);
                String str3 = (String) ww.D2(w2);
                if (am1.z2(str3, ".")) {
                    str3 = str2 + str3;
                }
                intent.setClassName(str2, str3);
            } else {
                intent = new Intent(str);
            }
            intent.addFlags(268435456);
            return intent;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String c(String str) {
        xk1.A(str, "configFile");
        String str2 = sg0.f545a;
        return sg0.d(this.f673a, dl1.k(new StringBuilder(), this.b, str));
    }

    public final Serializable d(String str) {
        ObjectInputStream objectInputStream;
        Throwable th;
        FileInputStream fileInputStream;
        xk1.A(str, "configFile");
        File file = new File(c(str));
        if (file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    objectInputStream = new ObjectInputStream(fileInputStream);
                    try {
                        Serializable serializable = (Serializable) objectInputStream.readObject();
                        try {
                            objectInputStream.close();
                            fileInputStream.close();
                        } catch (Exception unused) {
                        }
                        return serializable;
                    } catch (Exception unused2) {
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (Exception unused4) {
                                throw th;
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (Exception unused5) {
                    objectInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    objectInputStream = null;
                }
            } catch (Exception unused6) {
                fileInputStream = null;
                objectInputStream = null;
            } catch (Throwable th4) {
                objectInputStream = null;
                th = th4;
                fileInputStream = null;
            }
        }
        return null;
    }

    public final void e(ff1 ff1Var) {
        String str;
        xk1.A(ff1Var, "file");
        String str2 = ff1Var.c;
        int i = 6;
        String str3 = (String) ww.E2(am1.w2(ff1Var.b, new String[]{"."}, 0, 6));
        if (str3 != null) {
            Locale locale = Locale.getDefault();
            xk1.z(locale, "getDefault()");
            str = str3.toLowerCase(locale);
            xk1.z(str, "this as java.lang.String).toLowerCase(locale)");
        } else {
            str = null;
        }
        if (xk1.g(str, "1") && am1.e2(str2, ".apk.1", false)) {
            str = "apk";
        }
        if (xk1.g(str, "bak") && ff1Var.b.length() > 4) {
            String str4 = ff1Var.b;
            xk1.A(str4, "<this>");
            int length = str4.length() - 4;
            if (length < 0) {
                length = 0;
            }
            String str5 = (String) ww.E2(am1.w2(bm1.G2(str4, length), new String[]{"."}, 0, 6));
            if (str5 != null) {
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                str = str5.toLowerCase(locale2);
                xk1.z(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
        }
        if (ww.v2(rg0.f509a, str)) {
            a(str2);
            return;
        }
        boolean g = xk1.g(str, "apk");
        Context context = this.f673a;
        if (g) {
            if (am1.z2(str2, "/data/app")) {
                fq fqVar = Scene.e;
                String string = context.getString(R.string.file_open_no_action);
                xk1.z(string, "context.getString(R.string.file_open_no_action)");
                nv1.Y(string, 0);
                return;
            }
            int i2 = w80.f674a;
            String string2 = context.getString(R.string.file_open_install_apk);
            xk1.z(string2, "context.getString(R.string.file_open_install_apk)");
            String string3 = context.getString(R.string.file_open_install_apk_msg, ff1Var.b);
            xk1.z(string3, "context.getString(R.stri…stall_apk_msg, file.name)");
            nv1.j(context, string2, string3, new vp(this, i, str2), null);
            return;
        }
        if (!xk1.g(str, "apks")) {
            if (ww.v2(rg0.b, str)) {
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                xk1.z(uri, "EXTERNAL_CONTENT_URI");
                h(str2, uri, "image/*");
                return;
            }
            if (ww.v2(rg0.c, str)) {
                Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                xk1.z(uri2, "EXTERNAL_CONTENT_URI");
                h(str2, uri2, "video/*");
                return;
            } else {
                if (ww.v2(rg0.d, str)) {
                    f(str2, "audio/*");
                    return;
                }
                if (ww.v2(rg0.e, str)) {
                    f(str2, "application/*");
                    return;
                } else if (ww.v2(rg0.f, str)) {
                    f(str2, "application/zip");
                    return;
                } else {
                    f(str2, "*/*");
                    return;
                }
            }
        }
        try {
            wl e = new n1(context, 5).e(str2);
            if (((ArrayList) e.e).isEmpty()) {
                fq fqVar2 = Scene.e;
                String string4 = context.getString(R.string.file_open_apks_empty);
                xk1.z(string4, "context.getString(R.string.file_open_apks_empty)");
                nv1.Y(string4, 0);
                return;
            }
            ArrayList<im> arrayList = (ArrayList) e.e;
            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
            for (im imVar : arrayList) {
                mj1 mj1Var = new mj1();
                String str6 = imVar.b;
                if (str6 == null) {
                    str6 = imVar.f248a;
                }
                mj1Var.f378a = str6;
                mj1Var.b = imVar.c;
                mj1Var.c = imVar.f248a;
                arrayList2.add(mj1Var);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            d90 d90Var = new d90(context, arrayList3, arrayList3, true);
            String string5 = context.getString(R.string.file_open_install_apks);
            xk1.z(string5, "context.getString(R.string.file_open_install_apks)");
            d90Var.j = string5;
            d90Var.e();
            String string6 = context.getString(R.string.file_open_install_apks_msg);
            xk1.z(string6, "context.getString(R.stri…le_open_install_apks_msg)");
            d90Var.k = string6;
            d90Var.d();
            d90Var.l = new kx(this, 0, str2);
            d90Var.c();
        } catch (Exception unused) {
            fq fqVar3 = Scene.e;
            String string7 = context.getString(R.string.file_open_apks_read_failed);
            xk1.z(string7, "context.getString(R.stri…le_open_apks_read_failed)");
            nv1.Y(string7, 0);
        }
    }

    public final void f(String str, String str2) {
        xk1.A(str, "absolutePath");
        boolean d2 = am1.d2(str, "/Android/data/");
        Context context = this.f673a;
        if (d2 || am1.d2(str, "/Android/data/")) {
            fq fqVar = Scene.e;
            String string = context.getString(R.string.file_open_android_data_blocked);
            xk1.z(string, "context.getString(R.stri…pen_android_data_blocked)");
            nv1.Y(string, 0);
            return;
        }
        try {
            Uri b = FileProvider.b(context, this.b + ".fileprovider", new File(str));
            xk1.z(b, "uri");
            g(b, str2);
        } catch (Exception unused) {
            dl1.r(context, R.string.file_open_no_app, context, 0);
        }
    }

    public final void g(Uri uri, String str) {
        Context context = this.f673a;
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, str);
            intent.addFlags(268435456);
            intent.addFlags(1);
            context.startActivity(intent);
        } catch (Exception unused) {
            dl1.r(context, R.string.file_open_no_app, context, 0);
        }
    }

    public final void h(String str, Uri uri, String str2) {
        Uri uri2 = null;
        try {
            Cursor query = this.f673a.getContentResolver().query(uri, new String[]{"_id"}, "_data = ?", new String[]{str}, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        Uri withAppendedId = ContentUris.withAppendedId(uri, query.getLong(0));
                        xk1.D(query, null);
                        uri2 = withAppendedId;
                    } else {
                        xk1.D(query, null);
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
        if (uri2 != null) {
            g(uri2, str2);
        } else {
            f(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0061 A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #7 {Exception -> 0x0064, blocks: (B:44:0x005c, B:39:0x0061), top: B:43:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Serializable serializable, String str) {
        FileOutputStream fileOutputStream;
        ObjectOutputStream objectOutputStream;
        xk1.A(str, "configFile");
        File file = new File(c(str));
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (serializable == null) {
            if (file.exists()) {
                file.delete();
            }
            return true;
        }
        ObjectOutputStream objectOutputStream2 = null;
        objectOutputStream2 = null;
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Exception unused) {
            objectOutputStream = null;
        } catch (Throwable th) {
            th = th;
            fileOutputStream = null;
        }
        try {
            objectOutputStream = new ObjectOutputStream(fileOutputStream);
            try {
                objectOutputStream.writeObject(serializable);
                try {
                    objectOutputStream.close();
                    fileOutputStream.close();
                } catch (Exception unused2) {
                }
                return true;
            } catch (Exception unused3) {
                fileOutputStream2 = fileOutputStream;
                try {
                    Toast.makeText(this.f673a, "存储配置失败！", 0).show();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (Exception unused4) {
                            return false;
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    objectOutputStream2 = objectOutputStream;
                    if (objectOutputStream2 != null) {
                        try {
                            objectOutputStream2.close();
                        } catch (Exception unused5) {
                            throw th;
                        }
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                }
                if (fileOutputStream != null) {
                }
                throw th;
            }
        } catch (Exception unused6) {
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            if (objectOutputStream2 != null) {
            }
            if (fileOutputStream != null) {
            }
            throw th;
        }
    }

    public final void j(String str) {
        String parent;
        xk1.A(str, "absPath");
        File file = new File(str);
        if (file.exists()) {
            String str2 = this.b;
            xk1.z(str2, "packageName");
            if (am1.d2(str, str2)) {
                file.setReadable(true, false);
                file.setExecutable(true, false);
                file.setWritable(true, false);
                if (am1.e2(str, str2, false) || (parent = file.getParent()) == null) {
                    return;
                }
                j(parent);
            }
        }
    }

    public final boolean k() {
        boolean d2;
        Context context = this.f673a;
        String str = this.b;
        if (am1.z2(str, "am ")) {
            f30 f30Var = f30.f142a;
            return am1.d2(f30.m(str), "Start");
        }
        try {
            context.startActivity(b());
            return true;
        } catch (SecurityException unused) {
            if (am1.d2(str, "/")) {
                String str2 = "am start-activity -W -n '" + str + "'";
                xk1.A(str2, "cmd");
                f30 f30Var2 = f30.f142a;
                d2 = am1.d2(f30.l(2000L, str2), "ok");
            } else {
                String str3 = "am start-activity -W -a '" + str + "'";
                xk1.A(str3, "cmd");
                f30 f30Var3 = f30.f142a;
                d2 = am1.d2(f30.l(2000L, str3), "ok");
            }
            if (d2) {
                return true;
            }
            dl1.r(context, R.string.kr_slice_activity_fail, context, 0);
            return false;
        } catch (Exception unused2) {
            dl1.r(context, R.string.kr_slice_activity_fail, context, 0);
            return false;
        }
    }
}
