package a;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class sg0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f545a;
    public static final String b;

    static {
        String str;
        String str2;
        try {
            str = Environment.getExternalStorageDirectory().getAbsolutePath();
            xk1.z(str, "{\n        Environment.ge…tory().absolutePath\n    }");
        } catch (Exception unused) {
            str = "/data/media/0";
        }
        f545a = str;
        try {
            str2 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
        } catch (Exception unused2) {
            str2 = "/data/media/0/Downloads";
        }
        b = str2;
    }

    public static byte[] a(Context context, String str) {
        xk1.A(context, "context");
        xk1.A(str, "fileName");
        try {
            InputStream open = context.getAssets().open(str);
            xk1.z(open, "assetManager.open(fileName)");
            byte[] bArr = new byte[open.available()];
            int read = open.read(bArr);
            if (read < 0) {
                read = 0;
            }
            Charset charset = gv.f197a;
            String str2 = new String(bArr, 0, read, charset);
            Pattern compile = Pattern.compile("\r\n");
            xk1.z(compile, "compile(pattern)");
            String replaceAll = compile.matcher(str2).replaceAll("\n");
            xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
            Pattern compile2 = Pattern.compile("\r\t");
            xk1.z(compile2, "compile(pattern)");
            String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
            xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
            byte[] bytes = replaceAll2.getBytes(charset);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        } catch (Exception e) {
            Log.e("script-parse", e.getMessage());
            byte[] bytes2 = "".getBytes(gv.f197a);
            xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
            return bytes2;
        }
    }

    public static byte[] b(byte[] bArr) {
        xk1.A(bArr, "bytes");
        try {
            Charset charset = gv.f197a;
            String str = new String(bArr, charset);
            Pattern compile = Pattern.compile("\r\n");
            xk1.z(compile, "compile(pattern)");
            String replaceAll = compile.matcher(str).replaceAll("\n");
            xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
            Pattern compile2 = Pattern.compile("\r\t");
            xk1.z(compile2, "compile(pattern)");
            String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
            xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
            byte[] bytes = replaceAll2.getBytes(charset);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        } catch (Exception e) {
            Log.e("script-parse", e.getMessage());
            byte[] bytes2 = "".getBytes(gv.f197a);
            xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
            return bytes2;
        }
    }

    public static String c(Context context) {
        xk1.A(context, "context");
        return wk1.e(context.getFilesDir().getAbsolutePath(), "/");
    }

    public static String d(Context context, String str) {
        xk1.A(context, "context");
        xk1.A(str, "outName");
        String c = c(context);
        if (am1.z2(str, "/")) {
            str = str.substring(1, str.length());
            xk1.z(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        return wk1.e(c, str);
    }

    public static String e(Context context, String str) {
        xk1.A(context, "context");
        File externalFilesDir = context.getExternalFilesDir(null);
        File parentFile = externalFilesDir != null ? externalFilesDir.getParentFile() : null;
        if (parentFile == null) {
            parentFile = new File(f545a + "/Android/data/" + context.getPackageName());
        }
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        String f = wk1.f(parentFile.getAbsolutePath(), "/", str);
        File parentFile2 = new File(f).getParentFile();
        if (!parentFile2.exists()) {
            parentFile2.mkdirs();
        }
        return f;
    }

    public static void f(File file, byte[] bArr) {
        xk1.A(bArr, "bytes");
        file.getParentFile().mkdirs();
        xk1.R1(file, bArr);
    }

    public static String g(AssetManager assetManager, String str, String str2, Context context) {
        InputStream open;
        xk1.A(assetManager, "assetManager");
        xk1.A(str2, "outName");
        xk1.A(context, "context");
        try {
            if (am1.z2(str, "file:///android_asset/")) {
                String substring = str.substring(22);
                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                open = assetManager.open(substring);
            } else {
                open = assetManager.open(str);
            }
            xk1.z(open, "if (file.startsWith(\"fil….open(file)\n            }");
            File file = new File(c(context));
            if (!file.exists()) {
                file.mkdirs();
            }
            String d = d(context, str2);
            File parentFile = new File(d).getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(d);
            byte[] bArr = new byte[20480];
            while (true) {
                int read = open.read(bArr);
                if (read <= 0) {
                    fileOutputStream.close();
                    open.close();
                    File file2 = new File(d);
                    file2.setWritable(true, false);
                    file2.setExecutable(true, false);
                    file2.setReadable(true, false);
                    return d;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException e) {
            Log.e("writePrivateFile", e.getMessage(), e.getCause());
            e.printStackTrace();
            return null;
        }
    }

    public static void h(Context context, String str, String str2) {
        xk1.A(context, "context");
        AssetManager assets = context.getAssets();
        xk1.z(assets, "context.assets");
        g(assets, str, str2, context);
    }

    public static boolean i(Context context, String str, byte[] bArr) {
        xk1.A(bArr, "bytes");
        xk1.A(str, "outName");
        xk1.A(context, "context");
        try {
            File file = new File(c(context));
            if (!file.exists()) {
                file.mkdirs();
            }
            String d = d(context, str);
            File parentFile = new File(d).getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(d);
            fileOutputStream.write(bArr, 0, bArr.length);
            fileOutputStream.close();
            new File(d).setExecutable(true, false);
            File file2 = new File(d);
            file2.setWritable(true, false);
            file2.setExecutable(true, false);
            file2.setReadable(true, false);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String j(Context context, String str, String str2) {
        xk1.A(str, "file");
        xk1.A(str2, "outName");
        xk1.A(context, "context");
        byte[] a2 = a(context, str);
        if (a2.length <= 0 || !i(context, str2, a2)) {
            return null;
        }
        return d(context, str2);
    }

    public static String k(Context context, String str, byte[] bArr) {
        xk1.A(context, "context");
        try {
            String e = e(context, str);
            FileOutputStream fileOutputStream = new FileOutputStream(e);
            fileOutputStream.write(bArr, 0, bArr.length);
            fileOutputStream.close();
            File file = new File(e);
            file.setWritable(true, false);
            file.setExecutable(true, false);
            file.setReadable(true, false);
            return e;
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        } catch (IOException e3) {
            e3.printStackTrace();
            return null;
        }
    }
}
