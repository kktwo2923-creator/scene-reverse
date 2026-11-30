package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* loaded from: res/8L.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f815a = new int[0];
    public static final Object[] b = new Object[0];
    public static final x c = new x(0);
    public static final byte[] d = {112, 114, 111, 0};
    public static final byte[] e = {112, 114, 109, 0};
    public static final byte[] f = {48, 49, 53, 0};
    public static final byte[] g = {48, 49, 48, 0};
    public static final byte[] h = {48, 48, 57, 0};
    public static final byte[] i = {48, 48, 53, 0};
    public static final byte[] j = {48, 48, 49, 0};
    public static final byte[] k = {48, 48, 49, 0};
    public static final byte[] l = {48, 48, 50, 0};
    public static final M m = new M();
    public static long n;
    public static Method o;

    /* JADX WARN: Can't wrap try/catch for region: R(16:48|(3:49|50|51)|52|53|(3:194|195|(4:197|198|199|200)(2:204|205))|55|(5:59|(1:63)|64|65|(3:72|73|(4:75|76|77|(1:71))(2:78|79))(3:(1:68)|69|(0)))|95|(2:99|(5:103|104|105|106|(2:108|109)(3:110|111|112))(2:101|102))|126|(1:128)(3:132|133|(8:137|138|139|140|141|142|143|(2:144|(1:146)(7:147|148|149|150|151|152|153)))(2:135|136))|(1:130)|131|(1:44)(1:41)|42|43) */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0124, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0125, code lost:
    
        r20.b(7, r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0275 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01b0  */
    /* JADX WARN: Type inference failed for: r7v4, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A(Context context, Executor executor, y yVar, boolean z) {
        FileInputStream fileInputStream;
        C0016q[] c0016qArr;
        C0016q[] c0016qArr2;
        C0016q[] c0016qArr3;
        byte[] bArr;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        int i2;
        C0015p c0015p;
        FileInputStream a2;
        boolean z6;
        boolean z7;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z7 = readLong == packageInfo.lastUpdateTime;
                            if (z7) {
                                yVar.b(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z7) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        G.c(context, false);
                        return;
                    }
                }
                z7 = false;
                if (z7) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i3 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            C0015p c0015p2 = new C0015p(assets, executor, yVar, name, file2);
            byte[] bArr3 = c0015p2.c;
            if (bArr3 == null) {
                c0015p2.b(3, Integer.valueOf(i3));
            } else if (file2.canWrite()) {
                c0015p2.f = true;
                ?? r7 = d;
                try {
                    try {
                        fileInputStream = c0015p2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e2) {
                        yVar.b(6, e2);
                        fileInputStream = null;
                        if (fileInputStream != null) {
                        }
                        c0016qArr2 = c0015p2.g;
                        if (c0016qArr2 != null) {
                        }
                        y yVar2 = c0015p2.b;
                        c0016qArr3 = c0015p2.g;
                        if (c0016qArr3 != null) {
                        }
                        bArr = c0015p2.h;
                        if (bArr == null) {
                        }
                        if (z3) {
                        }
                        z5 = z3;
                        z6 = z4;
                        G.c(context, (z5 || !z) ? false : z6);
                    } catch (IOException e3) {
                        yVar.b(7, e3);
                        fileInputStream = null;
                        if (fileInputStream != null) {
                        }
                        c0016qArr2 = c0015p2.g;
                        if (c0016qArr2 != null) {
                        }
                        y yVar22 = c0015p2.b;
                        c0016qArr3 = c0015p2.g;
                        if (c0016qArr3 != null) {
                        }
                        bArr = c0015p2.h;
                        if (bArr == null) {
                        }
                        if (z3) {
                        }
                        z5 = z3;
                        z6 = z4;
                        G.c(context, (z5 || !z) ? false : z6);
                    }
                    if (fileInputStream != null) {
                        try {
                        } catch (IOException e4) {
                            yVar.b(7, e4);
                            fileInputStream.close();
                            c0016qArr = null;
                            c0015p2.g = c0016qArr;
                            c0016qArr2 = c0015p2.g;
                            if (c0016qArr2 != null) {
                                if (i2 != 24) {
                                    switch (i2) {
                                    }
                                }
                                try {
                                    a2 = c0015p2.a(assets, "dexopt/baseline.profm");
                                    if (a2 == null) {
                                    }
                                } catch (FileNotFoundException e5) {
                                    yVar.b(9, e5);
                                } catch (IOException e6) {
                                    yVar.b(7, e6);
                                } catch (IllegalStateException e7) {
                                    c0015p2.g = null;
                                    yVar.b(8, e7);
                                }
                            }
                            y yVar222 = c0015p2.b;
                            c0016qArr3 = c0015p2.g;
                            if (c0016qArr3 != null) {
                                if (c0015p2.f) {
                                }
                            }
                            bArr = c0015p2.h;
                            if (bArr == null) {
                            }
                            if (z3) {
                            }
                            z5 = z3;
                            z6 = z4;
                            G.c(context, (z5 || !z) ? false : z6);
                        } catch (IllegalStateException e8) {
                            yVar.b(8, e8);
                            fileInputStream.close();
                            c0016qArr = null;
                            c0015p2.g = c0016qArr;
                            c0016qArr2 = c0015p2.g;
                            if (c0016qArr2 != null) {
                            }
                            y yVar2222 = c0015p2.b;
                            c0016qArr3 = c0015p2.g;
                            if (c0016qArr3 != null) {
                            }
                            bArr = c0015p2.h;
                            if (bArr == null) {
                            }
                            if (z3) {
                            }
                            z5 = z3;
                            z6 = z4;
                            G.c(context, (z5 || !z) ? false : z6);
                        }
                        if (!Arrays.equals((byte[]) r7, n(fileInputStream, 4))) {
                            throw new IllegalStateException("Invalid magic");
                        }
                        c0016qArr = t(fileInputStream, n(fileInputStream, 4), c0015p2.e);
                        try {
                            fileInputStream.close();
                        } catch (IOException e9) {
                            yVar.b(7, e9);
                        }
                        c0015p2.g = c0016qArr;
                    }
                    c0016qArr2 = c0015p2.g;
                    if (c0016qArr2 != null && (i2 = Build.VERSION.SDK_INT) <= 33) {
                        if (i2 != 24 && i2 != 25) {
                            switch (i2) {
                            }
                        }
                        a2 = c0015p2.a(assets, "dexopt/baseline.profm");
                        if (a2 == null) {
                            try {
                                if (!Arrays.equals(e, n(a2, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                c0015p2.g = q(a2, n(a2, 4), bArr3, c0016qArr2);
                                a2.close();
                                c0015p = c0015p2;
                                if (c0015p != null) {
                                    c0015p2 = c0015p;
                                }
                            } finally {
                            }
                        } else {
                            if (a2 != null) {
                                a2.close();
                            }
                            c0015p = null;
                            if (c0015p != null) {
                            }
                        }
                    }
                    y yVar22222 = c0015p2.b;
                    c0016qArr3 = c0015p2.g;
                    if (c0016qArr3 != null && (bArr2 = c0015p2.c) != null) {
                        if (c0015p2.f) {
                            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                        }
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byteArrayOutputStream.write((byte[]) r7);
                                byteArrayOutputStream.write(bArr2);
                            } finally {
                            }
                        } catch (IOException e10) {
                            yVar22222.b(7, e10);
                        } catch (IllegalStateException e11) {
                            yVar22222.b(8, e11);
                        }
                        if (w(byteArrayOutputStream, bArr2, c0016qArr3)) {
                            c0015p2.h = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            c0015p2.g = null;
                        } else {
                            yVar22222.b(5, null);
                            c0015p2.g = null;
                            byteArrayOutputStream.close();
                        }
                    }
                    bArr = c0015p2.h;
                    if (bArr == null) {
                        z3 = false;
                        z4 = true;
                    } else {
                        try {
                            if (!c0015p2.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            try {
                                try {
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(c0015p2.d);
                                        try {
                                            try {
                                                byte[] bArr4 = new byte[512];
                                                while (true) {
                                                    int read = byteArrayInputStream.read(bArr4);
                                                    if (read > 0) {
                                                        fileOutputStream.write(bArr4, 0, read);
                                                    } else {
                                                        z4 = true;
                                                        try {
                                                            c0015p2.b(1, null);
                                                            fileOutputStream.close();
                                                            byteArrayInputStream.close();
                                                            c0015p2.h = null;
                                                            c0015p2.g = null;
                                                            z3 = true;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            Throwable th2 = th;
                                                            try {
                                                                fileOutputStream.close();
                                                                throw th2;
                                                            } catch (Throwable th3) {
                                                                th2.addSuppressed(th3);
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                Throwable th5 = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th5;
                                                } catch (Throwable th6) {
                                                    th5.addSuppressed(th6);
                                                    throw th5;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                } catch (FileNotFoundException e12) {
                                    e = e12;
                                    c0015p2.b(6, e);
                                    z2 = r7;
                                    z3 = false;
                                    z4 = z2;
                                    if (z3) {
                                    }
                                    z5 = z3;
                                    z6 = z4;
                                    G.c(context, (z5 || !z) ? false : z6);
                                } catch (IOException e13) {
                                    e = e13;
                                    c0015p2.b(7, e);
                                    z2 = r7;
                                    z3 = false;
                                    z4 = z2;
                                    if (z3) {
                                    }
                                    z5 = z3;
                                    z6 = z4;
                                    G.c(context, (z5 || !z) ? false : z6);
                                }
                            } catch (FileNotFoundException e14) {
                                e = e14;
                                r7 = 1;
                                c0015p2.b(6, e);
                                z2 = r7;
                                z3 = false;
                                z4 = z2;
                                if (z3) {
                                }
                                z5 = z3;
                                z6 = z4;
                                G.c(context, (z5 || !z) ? false : z6);
                            } catch (IOException e15) {
                                e = e15;
                                r7 = 1;
                                c0015p2.b(7, e);
                                z2 = r7;
                                z3 = false;
                                z4 = z2;
                                if (z3) {
                                }
                                z5 = z3;
                                z6 = z4;
                                G.c(context, (z5 || !z) ? false : z6);
                            }
                        } finally {
                            c0015p2.h = null;
                            c0015p2.g = null;
                        }
                    }
                    if (z3) {
                        k(packageInfo, filesDir);
                    }
                    z5 = z3;
                    z6 = z4;
                    G.c(context, (z5 || !z) ? false : z6);
                } finally {
                }
            } else {
                c0015p2.b(4, null);
            }
            z5 = false;
            z6 = true;
            G.c(context, (z5 || !z) ? false : z6);
        } catch (PackageManager.NameNotFoundException e16) {
            yVar.b(7, e16);
            G.c(context, false);
        }
    }

    public static void B(ByteArrayOutputStream byteArrayOutputStream, long j2, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j2 >> (i3 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void C(ByteArrayOutputStream byteArrayOutputStream, int i2) {
        B(byteArrayOutputStream, i2, 2);
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final int b(int[] iArr, int i2, int i3) {
        int i4 = i2 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >>> 1;
            int i7 = iArr[i6];
            if (i7 < i3) {
                i5 = i6 + 1;
            } else {
                if (i7 <= i3) {
                    return i6;
                }
                i4 = i6 - 1;
            }
        }
        return ~i5;
    }

    public static void f(Serializable serializable, String str) {
        if (serializable != null) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(str.concat(" must not be null"));
        String name = t.class.getName();
        StackTraceElement[] stackTrace = nullPointerException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (name.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        nullPointerException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
        throw nullPointerException;
    }

    public static byte[] g(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static byte[] h(C0016q[] c0016qArr, byte[] bArr) {
        int i2 = 0;
        for (C0016q c0016q : c0016qArr) {
            i2 += ((((c0016q.g * 2) + 7) & (-8)) / 8) + (c0016q.e * 2) + j(c0016q.f813a, c0016q.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + c0016q.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, h)) {
            for (C0016q c0016q2 : c0016qArr) {
                x(byteArrayOutputStream, c0016q2, j(c0016q2.f813a, c0016q2.b, bArr));
                z(byteArrayOutputStream, c0016q2);
                int[] iArr = c0016q2.h;
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    int i5 = iArr[i3];
                    C(byteArrayOutputStream, i5 - i4);
                    i3++;
                    i4 = i5;
                }
                y(byteArrayOutputStream, c0016q2);
            }
        } else {
            for (C0016q c0016q3 : c0016qArr) {
                x(byteArrayOutputStream, c0016q3, j(c0016q3.f813a, c0016q3.b, bArr));
            }
            for (C0016q c0016q4 : c0016qArr) {
                z(byteArrayOutputStream, c0016q4);
                int[] iArr2 = c0016q4.h;
                int length2 = iArr2.length;
                int i6 = 0;
                int i7 = 0;
                while (i6 < length2) {
                    int i8 = iArr2[i6];
                    C(byteArrayOutputStream, i8 - i7);
                    i6++;
                    i7 = i8;
                }
                y(byteArrayOutputStream, c0016q4);
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    public static boolean i(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = i(file2) && z;
        }
        return z;
    }

    public static String j(String str, String str2, byte[] bArr) {
        byte[] bArr2 = j;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = i;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append((Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!");
                sb.append(str2);
                return sb.toString();
            }
        }
        return str2;
    }

    public static void k(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] n(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read < 0) {
                throw new IllegalStateException("Not enough bytes to read: " + i2);
            }
            i3 += read;
        }
        return bArr;
    }

    public static int[] o(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) u(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] p(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } finally {
            inflater.end();
        }
    }

    public static C0016q[] q(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C0016q[] c0016qArr) {
        byte[] bArr3 = k;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, l)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int u = (int) u(fileInputStream, 2);
            byte[] p = p(fileInputStream, (int) u(fileInputStream, 4), (int) u(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(p);
            try {
                C0016q[] s = s(byteArrayInputStream, bArr2, u, c0016qArr);
                byteArrayInputStream.close();
                return s;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int u2 = (int) u(fileInputStream, 1);
        byte[] p2 = p(fileInputStream, (int) u(fileInputStream, 4), (int) u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(p2);
        try {
            C0016q[] r = r(byteArrayInputStream2, u2, c0016qArr);
            byteArrayInputStream2.close();
            return r;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static C0016q[] r(ByteArrayInputStream byteArrayInputStream, int i2, C0016q[] c0016qArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C0016q[0];
        }
        if (i2 != c0016qArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int u = (int) u(byteArrayInputStream, 2);
            iArr[i3] = (int) u(byteArrayInputStream, 2);
            strArr[i3] = new String(n(byteArrayInputStream, u), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            C0016q c0016q = c0016qArr[i4];
            if (!c0016q.b.equals(strArr[i4])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i5 = iArr[i4];
            c0016q.e = i5;
            c0016q.h = o(byteArrayInputStream, i5);
        }
        return c0016qArr;
    }

    public static C0016q[] s(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, C0016q[] c0016qArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C0016q[0];
        }
        if (i2 != c0016qArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            u(byteArrayInputStream, 2);
            String str = new String(n(byteArrayInputStream, (int) u(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long u = u(byteArrayInputStream, 4);
            int u2 = (int) u(byteArrayInputStream, 2);
            C0016q c0016q = null;
            if (c0016qArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i4 = 0;
                while (true) {
                    if (i4 >= c0016qArr.length) {
                        break;
                    }
                    if (c0016qArr[i4].b.equals(substring)) {
                        c0016q = c0016qArr[i4];
                        break;
                    }
                    i4++;
                }
            }
            if (c0016q == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c0016q.d = u;
            int[] o2 = o(byteArrayInputStream, u2);
            if (Arrays.equals(bArr, j)) {
                c0016q.e = u2;
                c0016q.h = o2;
            }
        }
        return c0016qArr;
    }

    public static C0016q[] t(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, g)) {
            throw new IllegalStateException("Unsupported version");
        }
        int u = (int) u(fileInputStream, 1);
        byte[] p = p(fileInputStream, (int) u(fileInputStream, 4), (int) u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(p);
        try {
            C0016q[] v = v(byteArrayInputStream, str, u);
            byteArrayInputStream.close();
            return v;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long u(InputStream inputStream, int i2) {
        byte[] n2 = n(inputStream, i2);
        long j2 = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j2 += (n2[i3] & 255) << (i3 * 8);
        }
        return j2;
    }

    public static C0016q[] v(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new C0016q[0];
        }
        C0016q[] c0016qArr = new C0016q[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int u = (int) u(byteArrayInputStream, 2);
            int u2 = (int) u(byteArrayInputStream, 2);
            c0016qArr[i3] = new C0016q(str, new String(n(byteArrayInputStream, u), StandardCharsets.UTF_8), u(byteArrayInputStream, 4), u2, (int) u(byteArrayInputStream, 4), (int) u(byteArrayInputStream, 4), new int[u2], new TreeMap());
        }
        for (int i4 = 0; i4 < i2; i4++) {
            C0016q c0016q = c0016qArr[i4];
            int available = byteArrayInputStream.available() - c0016q.f;
            int i5 = 0;
            while (true) {
                int available2 = byteArrayInputStream.available();
                treeMap = c0016q.i;
                if (available2 <= available) {
                    break;
                }
                i5 += (int) u(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i5), 1);
                for (int u3 = (int) u(byteArrayInputStream, 2); u3 > 0; u3--) {
                    u(byteArrayInputStream, 2);
                    int u4 = (int) u(byteArrayInputStream, 1);
                    if (u4 != 6 && u4 != 7) {
                        while (u4 > 0) {
                            u(byteArrayInputStream, 1);
                            for (int u5 = (int) u(byteArrayInputStream, 1); u5 > 0; u5--) {
                                u(byteArrayInputStream, 2);
                            }
                            u4--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != available) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c0016q.h = o(byteArrayInputStream, c0016q.e);
            int i6 = c0016q.g;
            BitSet valueOf = BitSet.valueOf(n(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i7 = 0; i7 < i6; i7++) {
                int i8 = valueOf.get(i7) ? 2 : 0;
                if (valueOf.get(i7 + i6)) {
                    i8 |= 4;
                }
                if (i8 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i7));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i7), Integer.valueOf(i8 | num.intValue()));
                }
            }
        }
        return c0016qArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean w(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C0016q[] c0016qArr) {
        long j2;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = g;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] h2 = h(c0016qArr, bArr3);
                B(byteArrayOutputStream, c0016qArr.length, 1);
                B(byteArrayOutputStream, h2.length, 4);
                byte[] g2 = g(h2);
                B(byteArrayOutputStream, g2.length, 4);
                byteArrayOutputStream.write(g2);
                return true;
            }
            byte[] bArr4 = i;
            if (Arrays.equals(bArr, bArr4)) {
                B(byteArrayOutputStream, c0016qArr.length, 1);
                for (C0016q c0016q : c0016qArr) {
                    int size = c0016q.i.size() * 4;
                    String j3 = j(c0016q.f813a, c0016q.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    C(byteArrayOutputStream, j3.getBytes(charset).length);
                    C(byteArrayOutputStream, c0016q.h.length);
                    B(byteArrayOutputStream, size, 4);
                    B(byteArrayOutputStream, c0016q.c, 4);
                    byteArrayOutputStream.write(j3.getBytes(charset));
                    Iterator it = c0016q.i.keySet().iterator();
                    while (it.hasNext()) {
                        C(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        C(byteArrayOutputStream, 0);
                    }
                    for (int i3 : c0016q.h) {
                        C(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = h;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] h3 = h(c0016qArr, bArr5);
                B(byteArrayOutputStream, c0016qArr.length, 1);
                B(byteArrayOutputStream, h3.length, 4);
                byte[] g3 = g(h3);
                B(byteArrayOutputStream, g3.length, 4);
                byteArrayOutputStream.write(g3);
                return true;
            }
            byte[] bArr6 = j;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            C(byteArrayOutputStream, c0016qArr.length);
            for (C0016q c0016q2 : c0016qArr) {
                String j4 = j(c0016q2.f813a, c0016q2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                C(byteArrayOutputStream, j4.getBytes(charset2).length);
                TreeMap treeMap = c0016q2.i;
                C(byteArrayOutputStream, treeMap.size());
                C(byteArrayOutputStream, c0016q2.h.length);
                B(byteArrayOutputStream, c0016q2.c, 4);
                byteArrayOutputStream.write(j4.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    C(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : c0016q2.h) {
                    C(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            C(byteArrayOutputStream2, c0016qArr.length);
            int i5 = 2;
            int i6 = 2;
            for (C0016q c0016q3 : c0016qArr) {
                B(byteArrayOutputStream2, c0016q3.c, 4);
                B(byteArrayOutputStream2, c0016q3.d, 4);
                B(byteArrayOutputStream2, c0016q3.g, 4);
                String j5 = j(c0016q3.f813a, c0016q3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = j5.getBytes(charset3).length;
                C(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(j5.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            S s = new S(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(s);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < c0016qArr.length) {
                try {
                    C0016q c0016q4 = c0016qArr[i7];
                    C(byteArrayOutputStream3, i7);
                    C(byteArrayOutputStream3, c0016q4.e);
                    i8 = i8 + 4 + (c0016q4.e * i5);
                    int[] iArr = c0016q4.h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    int i10 = i5;
                    int i11 = i9;
                    while (i11 < length3) {
                        int i12 = iArr[i11];
                        C(byteArrayOutputStream3, i12 - i9);
                        i11++;
                        i9 = i12;
                    }
                    i7++;
                    i5 = i10;
                    i2 = 0;
                } catch (Throwable th) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            S s2 = new S(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(s2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i13 = 0;
            int i14 = 0;
            while (i13 < c0016qArr.length) {
                try {
                    C0016q c0016q5 = c0016qArr[i13];
                    Iterator it3 = c0016q5.i.entrySet().iterator();
                    int i15 = 0;
                    while (it3.hasNext()) {
                        i15 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        y(byteArrayOutputStream4, c0016q5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            z(byteArrayOutputStream4, c0016q5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            C(byteArrayOutputStream3, i13);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i16 = i14 + 6;
                            ArrayList arrayList4 = arrayList3;
                            B(byteArrayOutputStream3, length4, 4);
                            C(byteArrayOutputStream3, i15);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i14 = i16 + length4;
                            i13++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i14 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray5.length);
            }
            S s3 = new S(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(s3);
            long j6 = 4;
            long size2 = j6 + j6 + 4 + (arrayList2.size() * 16);
            B(byteArrayOutputStream, arrayList2.size(), 4);
            int i17 = 0;
            while (i17 < arrayList2.size()) {
                S s4 = (S) arrayList2.get(i17);
                int i18 = s4.f6a;
                if (i18 == 1) {
                    j2 = 0;
                } else if (i18 == 2) {
                    j2 = 1;
                } else if (i18 == 3) {
                    j2 = 2;
                } else if (i18 == 4) {
                    j2 = 3;
                } else {
                    if (i18 != 5) {
                        throw null;
                    }
                    j2 = 4;
                }
                B(byteArrayOutputStream, j2, 4);
                B(byteArrayOutputStream, size2, 4);
                byte[] bArr7 = s4.b;
                if (s4.c) {
                    long length5 = bArr7.length;
                    byte[] g4 = g(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(g4);
                    B(byteArrayOutputStream, g4.length, 4);
                    B(byteArrayOutputStream, length5, 4);
                    length = g4.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    B(byteArrayOutputStream, bArr7.length, 4);
                    B(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i17++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i19));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static void x(ByteArrayOutputStream byteArrayOutputStream, C0016q c0016q, String str) {
        Charset charset = StandardCharsets.UTF_8;
        C(byteArrayOutputStream, str.getBytes(charset).length);
        C(byteArrayOutputStream, c0016q.e);
        B(byteArrayOutputStream, c0016q.f, 4);
        B(byteArrayOutputStream, c0016q.c, 4);
        B(byteArrayOutputStream, c0016q.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void y(ByteArrayOutputStream byteArrayOutputStream, C0016q c0016q) {
        byte[] bArr = new byte[(((c0016q.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c0016q.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i2 = intValue / 8;
                bArr[i2] = (byte) (bArr[i2] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i3 = intValue + c0016q.g;
                int i4 = i3 / 8;
                bArr[i4] = (byte) ((1 << (i3 % 8)) | bArr[i4]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void z(ByteArrayOutputStream byteArrayOutputStream, C0016q c0016q) {
        int i2 = 0;
        for (Map.Entry entry : c0016q.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                C(byteArrayOutputStream, intValue - i2);
                C(byteArrayOutputStream, 0);
                i2 = intValue;
            }
        }
    }

    public abstract boolean c(AbstractFutureC0006g abstractFutureC0006g, C0002c c0002c);

    public abstract boolean d(AbstractFutureC0006g abstractFutureC0006g, Object obj, Object obj2);

    public abstract boolean e(AbstractFutureC0006g abstractFutureC0006g, C0005f c0005f, C0005f c0005f2);

    public abstract void l(C0005f c0005f, C0005f c0005f2);

    public abstract void m(C0005f c0005f, Thread thread);
}
