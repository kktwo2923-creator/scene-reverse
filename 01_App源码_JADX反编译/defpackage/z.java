package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import rikka.shizuku.shell.ShizukuShellLoader;

/* loaded from: res/8L.dex */
public final /* synthetic */ class z implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f818a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z(int i, Object obj) {
        this.f818a = i;
        this.b = obj;
    }

    public /* synthetic */ z(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f818a = 0;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        Object obj = this.b;
        switch (this.f818a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                (Build.VERSION.SDK_INT >= 28 ? D.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new z(i, (Context) obj), new Random().nextInt(Math.max(1000, 1)) + 5000);
                break;
            case 1:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new z(2, (Context) obj));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                t.A((Context) obj, new v(), t.c, false);
                break;
            default:
                String[] strArr = ShizukuShellLoader.f814a;
                System.err.println(String.format("Request timeout. The connection between the current app (%1$s) and Shizuku app may be blocked by your system. Please disable all battery optimization features for both current app (%1$s) and Shizuku app.", (String) obj));
                System.err.flush();
                System.exit(1);
                break;
        }
    }
}
