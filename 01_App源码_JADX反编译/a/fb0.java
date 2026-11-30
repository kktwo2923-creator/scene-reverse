package a;

import android.app.DownloadManager;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Environment;
import android.webkit.URLUtil;
import android.widget.Toast;
import com.omarea.vtools.R;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Locale;

/* loaded from: classes.dex */
public final class fb0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f147a;

    public fb0(Context context) {
        xk1.A(context, "context");
        this.f147a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0051 A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:3:0x000c, B:5:0x0027, B:8:0x0034, B:10:0x0051, B:11:0x0076, B:13:0x008c, B:14:0x00a2, B:18:0x0030), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008c A[Catch: Exception -> 0x002e, TryCatch #0 {Exception -> 0x002e, blocks: (B:3:0x000c, B:5:0x0027, B:8:0x0034, B:10:0x0051, B:11:0x0076, B:13:0x008c, B:14:0x00a2, B:18:0x0030), top: B:2:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Long a(String str, String str2, String str3, String str4, String str5) {
        Context context = this.f147a;
        xk1.A(str, "url");
        xk1.A(str4, "taskAliasId");
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setAllowedOverMetered(true);
            request.setVisibleInDownloadsUi(true);
            request.setAllowedOverRoaming(true);
            if (str5 != null) {
                if (str5.length() == 0) {
                }
                request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str5);
                Object systemService = context.getSystemService("download");
                xk1.y(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                long enqueue = ((DownloadManager) systemService).enqueue(request);
                if (str4.length() > 0) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("kr_downloader", 0);
                    jw0 jw0Var = new jw0();
                    jw0Var.o(str, "url");
                    jw0Var.o(str4, "taskAliasId");
                    sharedPreferences.edit().putString(String.valueOf(enqueue), jw0Var.r(2)).apply();
                }
                Toast.makeText(context, context.getString(R.string.kr_download_create_success), 0).show();
                Context applicationContext = context.getApplicationContext();
                if (gb0.f176a == null) {
                    gb0.f176a = new gb0();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.DOWNLOAD_COMPLETE");
                    applicationContext.registerReceiver(gb0.f176a, intentFilter);
                }
                return Long.valueOf(enqueue);
            }
            str5 = URLUtil.guessFileName(str, str2, str3);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, str5);
            Object systemService2 = context.getSystemService("download");
            xk1.y(systemService2, "null cannot be cast to non-null type android.app.DownloadManager");
            long enqueue2 = ((DownloadManager) systemService2).enqueue(request);
            if (str4.length() > 0) {
            }
            Toast.makeText(context, context.getString(R.string.kr_download_create_success), 0).show();
            Context applicationContext2 = context.getApplicationContext();
            if (gb0.f176a == null) {
            }
            return Long.valueOf(enqueue2);
        } catch (Exception e) {
            int i = w80.f674a;
            Context context2 = this.f147a;
            String string = context2.getString(R.string.kr_download_create_fail);
            xk1.z(string, "context.getString(R.stri….kr_download_create_fail)");
            nv1.G(context2, string, e.getMessage(), null);
            return null;
        }
    }

    public final void b(long j, String str) {
        String str2;
        xk1.A(str, "absPath");
        Context context = this.f147a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("kr_downloader", 0);
        String string = sharedPreferences.getString(String.valueOf(j), null);
        if (string != null) {
            jw0 jw0Var = new jw0(string);
            jw0Var.o(str, "absPath");
            sharedPreferences.edit().putString(String.valueOf(j), jw0Var.r(2)).apply();
            str2 = jw0Var.h("taskAliasId");
        } else {
            str2 = "";
        }
        try {
            File file = new File(str);
            if (file.exists() && file.canRead()) {
                String y = nv1.y(file);
                xk1.z(y, "FileMD5().getFileMD5(file)");
                String lowerCase = y.toLowerCase(Locale.ROOT);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                String str3 = sg0.f545a;
                Charset defaultCharset = Charset.defaultCharset();
                xk1.z(defaultCharset, "defaultCharset()");
                byte[] bytes = str.getBytes(defaultCharset);
                xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
                sg0.i(context, "downloader/path/".concat(lowerCase), bytes);
                Charset defaultCharset2 = Charset.defaultCharset();
                xk1.z(defaultCharset2, "defaultCharset()");
                byte[] bytes2 = str.getBytes(defaultCharset2);
                xk1.z(bytes2, "this as java.lang.String).getBytes(charset)");
                sg0.i(context, "downloader/result/" + ((Object) str2), bytes2);
            }
        } catch (Exception unused) {
        }
    }

    public final void c(String str, int i) {
        String str2 = sg0.f545a;
        String valueOf = String.valueOf(i);
        Charset defaultCharset = Charset.defaultCharset();
        xk1.z(defaultCharset, "defaultCharset()");
        byte[] bytes = valueOf.getBytes(defaultCharset);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        sg0.i(this.f147a, "downloader/status/".concat(str), bytes);
    }
}
