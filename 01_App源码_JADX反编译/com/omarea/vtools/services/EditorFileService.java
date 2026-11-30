package com.omarea.vtools.services;

import a.am1;
import a.gc0;
import a.hc0;
import a.ic0;
import a.jc0;
import a.kc0;
import a.mz;
import a.q30;
import a.xk1;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class EditorFileService extends Service {
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final Object e = new Object();
    public final ic0 f = new ic0(this);

    public static final void a(EditorFileService editorFileService, String str, byte[] bArr) {
        hc0 hc0Var;
        synchronized (editorFileService.e) {
            hc0Var = (hc0) editorFileService.d.get(str);
        }
        if (hc0Var == null) {
            throw new IOException("写入会话不存在或已关闭：".concat(str));
        }
        if (hc0Var.c + bArr.length > hc0Var.b) {
            throw new IOException("写入数据超出声明的总大小（" + hc0Var.b + " 字节）");
        }
        FileOutputStream fileOutputStream = new FileOutputStream(hc0Var.f209a, true);
        try {
            fileOutputStream.write(bArr);
            xk1.D(fileOutputStream, null);
            hc0Var.c += bArr.length;
        } finally {
        }
    }

    public static final void b(EditorFileService editorFileService, String str, long j) {
        File file;
        editorFileService.getClass();
        File file2 = new File(editorFileService.getCacheDir(), "epw_" + System.nanoTime() + ".tmp");
        synchronized (editorFileService.e) {
            try {
                hc0 hc0Var = (hc0) editorFileService.d.remove(str);
                if (hc0Var != null && (file = hc0Var.f209a) != null) {
                    file.delete();
                }
                editorFileService.d.put(str, new hc0(file2, j));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void c(EditorFileService editorFileService, String str) {
        hc0 hc0Var;
        FileInputStream fileInputStream;
        synchronized (editorFileService.e) {
            hc0Var = (hc0) editorFileService.d.remove(str);
        }
        if (hc0Var == null) {
            throw new IOException("写入会话不存在或已关闭：".concat(str));
        }
        try {
            if (hc0Var.c != hc0Var.b) {
                throw new IOException("写入不完整：已收到 " + hc0Var.c + " 字节，声明 " + hc0Var.b + " 字节");
            }
            try {
                fileInputStream = new FileInputStream(hc0Var.f209a);
            } catch (Exception unused) {
                if (!((Boolean) q30.r1(new jc0(hc0Var, str, null))).booleanValue()) {
                    throw new IOException("Scene 守护进程不可用或无 root 权限，写入 " + str + " 失败");
                }
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
                try {
                    xk1.M(fileInputStream, fileOutputStream);
                    xk1.D(fileOutputStream, null);
                    xk1.D(fileInputStream, null);
                    File file = new File(str);
                    file.setWritable(true, false);
                    file.setReadable(true, false);
                    file.setExecutable(true, false);
                } finally {
                }
            } finally {
            }
        } finally {
            hc0Var.f209a.delete();
        }
    }

    public static final void d(EditorFileService editorFileService, String str) {
        File file;
        synchronized (editorFileService.e) {
            hc0 hc0Var = (hc0) editorFileService.d.remove(str);
            if (hc0Var != null && (file = hc0Var.f209a) != null) {
                file.delete();
            }
        }
    }

    public static final void e(EditorFileService editorFileService, String str) {
        synchronized (editorFileService.e) {
            gc0 gc0Var = (gc0) editorFileService.c.remove(str);
            if (gc0Var != null && gc0Var.b) {
                gc0Var.f178a.delete();
            }
        }
    }

    public static final gc0 f(EditorFileService editorFileService, String str) {
        gc0 gc0Var;
        editorFileService.getClass();
        File file = new File(str);
        if (am1.z2(str, "/data") || !g(file)) {
            File file2 = new File(editorFileService.getCacheDir(), "epr_" + System.nanoTime() + ".tmp");
            if (!((Boolean) q30.r1(new kc0(str, file2, null))).booleanValue()) {
                file2.delete();
                throw new IOException("Scene 守护进程不可用或无 root 权限，无法读取 ".concat(str));
            }
            if (!g(file2)) {
                mz.n("chmod 0644 '" + file2.getAbsolutePath() + "'");
            }
            gc0Var = new gc0(file2, true);
        } else {
            gc0Var = new gc0(file, false);
        }
        synchronized (editorFileService.e) {
            try {
                gc0 gc0Var2 = (gc0) editorFileService.c.remove(str);
                if (gc0Var2 != null && gc0Var2.b) {
                    gc0Var2.f178a.delete();
                }
                editorFileService.c.put(str, gc0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gc0Var;
    }

    public static boolean g(File file) {
        if (!file.isFile()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                randomAccessFile.read();
                xk1.D(randomAccessFile, null);
                return true;
            } finally {
            }
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f;
    }

    @Override // android.app.Service
    public final void onCreate() {
        File[] listFiles;
        super.onCreate();
        File cacheDir = getCacheDir();
        if (cacheDir == null || (listFiles = cacheDir.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            String name = file.getName();
            xk1.z(name, "it.name");
            if (am1.z2(name, "editor_proxy_")) {
                file.delete();
            }
        }
    }
}
