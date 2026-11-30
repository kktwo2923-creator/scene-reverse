package a;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class k30 {
    public static boolean c;

    /* renamed from: a, reason: collision with root package name */
    public final Context f300a;
    public final w51 b;

    public k30(Context context) {
        xk1.A(context, "context");
        this.f300a = context;
        this.b = new w51(context, 3);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:79|(4:88|89|90|91)|94|95|96|97|98) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x022d, code lost:
    
        r0.printStackTrace();
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0237, code lost:
    
        if ((!a.xk1.g(r5, r0)) != false) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a() {
        String F;
        Object R;
        String str;
        InputStream open;
        w51 w51Var = this.b;
        boolean z = c;
        Context context = this.f300a;
        if (z) {
            return sg0.d(context, "up.sh");
        }
        if (Build.VERSION.SDK_INT >= 30) {
            sg0.k(context, "daemon", xk1.r0(context, R.raw.daemon));
            byte[] bytes = xk1.s0(context, R.raw.up_adb_android12).getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            sg0.k(context, "up.sh", bytes);
            try {
                if (am1.z2("toolkit/busybox", "file:///android_asset/")) {
                    AssetManager assets = context.getAssets();
                    String substring = "toolkit/busybox".substring(22);
                    xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                    open = assets.open(substring);
                } else {
                    open = context.getAssets().open("toolkit/busybox");
                }
                xk1.z(open, "if (file.startsWith(\"fil….open(file)\n            }");
                String e = sg0.e(context, "toolkit/busybox");
                FileOutputStream fileOutputStream = new FileOutputStream(e);
                byte[] bArr = new byte[20480];
                while (true) {
                    int read = open.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                open.close();
                File file = new File(e);
                file.setWritable(true, false);
                file.setExecutable(true, false);
                file.setReadable(true, false);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            String s0 = xk1.s0(context, R.raw.rish);
            String str2 = sg0.f545a;
            byte[] bytes2 = s0.getBytes(gv.f197a);
            xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
            sg0.k(context, "rish.sh", bytes2);
            sg0.k(context, "rish_shizuku.dex", xk1.r0(context, R.raw.rish_shizuku));
        }
        try {
            String s02 = xk1.s0(context, R.raw.rish);
            String str3 = sg0.f545a;
            byte[] bytes3 = s02.getBytes(gv.f197a);
            xk1.z(bytes3, "this as java.lang.String).getBytes(charset)");
            sg0.i(context, "rish.sh", bytes3);
            w51Var.j(sg0.d(context, "rish.sh"));
            sg0.i(context, "rish_shizuku.dex", xk1.r0(context, R.raw.rish_shizuku));
            w51Var.j(sg0.d(context, "rish_shizuku.dex"));
        } catch (Exception unused) {
        }
        sg0.h(context, "categories.json", "categories.json");
        new ze0();
        if (!new File(sg0.d(context, "features/fas_whitelist.conf")).exists()) {
            sg0.j(context, "fas_whitelist.txt", "features/fas_whitelist.conf");
        }
        if (!new File(sg0.d(context, "features/fas_blacklist.conf")).exists()) {
            sg0.j(context, "fas_blacklist.txt", "features/fas_blacklist.conf");
        }
        if (!new File(sg0.d(context, "features/fas_fps_offset.conf")).exists()) {
            sg0.j(context, "fas_fps_offset.txt", "features/fas_fps_offset.conf");
        }
        if (!new File(sg0.d(context, "features/fas_idle_fps.conf")).exists()) {
            sg0.j(context, "fas_idle_fps.txt", "features/fas_idle_fps.conf");
        }
        try {
            int i = Build.VERSION.SDK_INT;
            if (i > 30) {
                String str4 = "binder-sdk" + i + ".so";
                try {
                    AssetManager assets2 = context.getAssets();
                    String str5 = "binder12.bin";
                    switch (i) {
                        case 31:
                        case 32:
                            break;
                        case 33:
                            str5 = "binder13.bin";
                            break;
                        case 34:
                            str5 = "binder14.bin";
                            break;
                        default:
                            str5 = "binder15.bin";
                            break;
                    }
                    InputStream open2 = assets2.open("toolkit/".concat(str5));
                    xk1.z(open2, "context.assets.open(\"too…n\"\n                    })");
                    R = xk1.Y0(open2);
                } catch (Throwable th) {
                    R = xk1.R(th);
                }
                if (R instanceof se1) {
                    R = null;
                }
                byte[] bArr2 = (byte[]) R;
                if (bArr2 != null) {
                    File file2 = new File(sg0.d(context, str4));
                    if (file2.exists()) {
                        String y = nv1.y(file2);
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            messageDigest.update(bArr2);
                            str = nv1.e(messageDigest.digest());
                        } catch (Exception e4) {
                            e4.printStackTrace();
                            str = null;
                        }
                        if (xk1.g(y, str)) {
                            sg0.k(context, "binder.so", bArr2);
                        }
                    }
                    sg0.i(context, str4, bArr2);
                    sg0.k(context, "binder.so", bArr2);
                }
            }
            String d = sg0.d(context, "scene-daemon");
            byte[] r0 = xk1.r0(context, R.raw.daemon);
            File file3 = new File(d);
            boolean exists = file3.exists();
            if (exists) {
                fq fqVar = Scene.e;
                String F2 = nv1.F("daemon_version_name", "");
                ym1 ym1Var = ls1.b;
                if (xk1.g(F2, nv1.w().b) && (F = nv1.F("daemon_build_time", "")) != null && F.length() != 0 && F.compareTo(nv1.w().c) >= 0) {
                    sg0.i(context, "bpf_arm64_bpfel.o", xk1.r0(context, R.raw.bpf_arm64_bpfel));
                    sg0.i(context, "kprobe_sys_execve.o", xk1.r0(context, R.raw.kprobe_sys_execve));
                    sg0.i(context, "sched_ext.o", xk1.r0(context, R.raw.sched_ext));
                    sg0.i(context, "tracepoint_thread.o", xk1.r0(context, R.raw.tracepoint_thread));
                    w51Var.j(d);
                    byte[] bytes4 = xk1.s0(context, R.raw.up).getBytes(gv.f197a);
                    xk1.z(bytes4, "this as java.lang.String).getBytes(charset)");
                    sg0.i(context, "up.sh", bytes4);
                    w51Var.j(sg0.d(context, "up.sh"));
                    c = true;
                    return sg0.d(context, "up.sh");
                }
                String y2 = nv1.y(file3);
                MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
                messageDigest2.update(r0);
                String str6 = nv1.e(messageDigest2.digest());
            }
            if (sg0.i(context, "scene-daemon-bak", r0)) {
                fq fqVar2 = Scene.e;
                ym1 ym1Var2 = ls1.b;
                nv1.P("daemon_version_name", nv1.w().b);
                nv1.P("daemon_build_time", nv1.w().c);
            }
            if (!exists) {
                sg0.i(context, "scene-daemon", r0);
            }
            sg0.i(context, "bpf_arm64_bpfel.o", xk1.r0(context, R.raw.bpf_arm64_bpfel));
            sg0.i(context, "kprobe_sys_execve.o", xk1.r0(context, R.raw.kprobe_sys_execve));
            sg0.i(context, "sched_ext.o", xk1.r0(context, R.raw.sched_ext));
            sg0.i(context, "tracepoint_thread.o", xk1.r0(context, R.raw.tracepoint_thread));
            w51Var.j(d);
            byte[] bytes42 = xk1.s0(context, R.raw.up).getBytes(gv.f197a);
            xk1.z(bytes42, "this as java.lang.String).getBytes(charset)");
            sg0.i(context, "up.sh", bytes42);
            w51Var.j(sg0.d(context, "up.sh"));
            c = true;
            return sg0.d(context, "up.sh");
        } catch (Exception unused2) {
            return null;
        }
    }
}
