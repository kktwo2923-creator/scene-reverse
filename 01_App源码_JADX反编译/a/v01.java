package a;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.omarea.Scene;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* loaded from: classes.dex */
public final class v01 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static v01 f630a;

    public static boolean a(Context context, String str, String str2) {
        try {
            File file = new File(str2);
            if (!file.exists()) {
                return false;
            }
            ZipFile zipFile = new ZipFile(file);
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
            File cacheDir = context.getCacheDir();
            xk1.x(cacheDir);
            String absolutePath = new File(cacheDir.getAbsolutePath()).getAbsolutePath();
            String str3 = "";
            boolean z = true;
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String name = nextEntry.getName();
                xk1.z(name, "zipEntry.getName()");
                String canonicalPath = new File("/data", name).getCanonicalPath();
                xk1.z(canonicalPath, "vFile.canonicalPath");
                if (am1.z2(canonicalPath, "/data")) {
                    if (z) {
                        str3 = name.substring(0, name.length() - 1);
                        xk1.z(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                        z = false;
                    }
                    String str4 = File.separator;
                    File file2 = new File(absolutePath + str4 + name);
                    if (nextEntry.isDirectory()) {
                        new File(absolutePath + str4 + name).mkdirs();
                    } else {
                        File parentFile = file2.getParentFile();
                        if (parentFile != null && !parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        byte[] bArr = new byte[1024];
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        InputStream inputStream = zipFile.getInputStream(nextEntry);
                        xk1.z(inputStream, "zipFile.getInputStream(zipEntry)");
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, read);
                        }
                        fileOutputStream.close();
                        inputStream.close();
                    }
                } else {
                    Log.e("Scene", "Module(Zip) SecurityException EntryName: " + name);
                }
            }
            zipInputStream.close();
            String str5 = absolutePath + "/" + str3;
            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(new File(str)));
            mz.a0(new File(str5), "", zipOutputStream);
            zipOutputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        xk1.A(context, "context");
        xk1.A(intent, "intent");
        if (xk1.g("android.intent.action.DOWNLOAD_COMPLETE", intent.getAction())) {
            try {
                long longExtra = intent.getLongExtra("extra_download_id", -1L);
                Object systemService = context.getSystemService("download");
                xk1.y(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                DownloadManager downloadManager = (DownloadManager) systemService;
                TextUtils.isEmpty(downloadManager.getMimeTypeForDownloadedFile(longExtra));
                Uri uriForDownloadedFile = downloadManager.getUriForDownloadedFile(longExtra);
                String d1 = q30.d1(context, uriForDownloadedFile, "_display_name");
                InputStream openInputStream = context.getContentResolver().openInputStream(uriForDownloadedFile);
                byte[] Y0 = openInputStream != null ? xk1.Y0(openInputStream) : null;
                SharedPreferences sharedPreferences = context.getSharedPreferences("MagiskReCompress", 0);
                StringBuilder sb = new StringBuilder();
                sb.append(longExtra);
                if (!sharedPreferences.contains(sb.toString())) {
                    fq fqVar = Scene.e;
                    nv1.Y(q30.d1(context, uriForDownloadedFile, "_display_name") + ", OK!", 1);
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(longExtra);
                String string = sharedPreferences.getString(sb2.toString(), d1);
                if (string == null) {
                    string = "Scene_Download_" + longExtra;
                } else if (am1.e2(string, ".zip", false)) {
                    string = string.substring(0, am1.n2(string, ".", 6));
                    xk1.z(string, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                File cacheDir = context.getCacheDir();
                xk1.x(cacheDir);
                File file = new File(cacheDir.getAbsolutePath() + "/cache_" + longExtra + ".zip");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                fileOutputStream.write(Y0);
                fileOutputStream.flush();
                fileOutputStream.close();
                File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "/" + string + ".zip");
                String absolutePath = file2.getAbsolutePath();
                xk1.z(absolutePath, "sdcardFile.absolutePath");
                String absolutePath2 = file.getAbsolutePath();
                xk1.z(absolutePath2, "fileOut.absolutePath");
                if (a(context, absolutePath, absolutePath2)) {
                    fq fqVar2 = Scene.e;
                    nv1.Y(file2.getAbsolutePath() + ", OK!", 1);
                } else {
                    fq fqVar3 = Scene.e;
                    nv1.Y(string + ", Unable to save!", 0);
                }
                downloadManager.remove(longExtra);
            } catch (Exception unused) {
            }
        }
    }
}
