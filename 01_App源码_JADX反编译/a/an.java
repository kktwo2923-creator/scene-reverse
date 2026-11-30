package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class an {
    public static final wp c = new wp(new xp());
    public static int d = -100;
    public static g01 e = null;
    public static g01 f = null;
    public static Boolean g = null;
    public static boolean h = false;
    public static final qq i = new qq(0);
    public static final Object j = new Object();
    public static final Object k = new Object();

    public static boolean c(Context context) {
        if (g == null) {
            try {
                int i2 = up.c;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) up.class), tp.a() | 128).metaData;
                if (bundle != null) {
                    g = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                g = Boolean.FALSE;
            }
        }
        return g.booleanValue();
    }

    public static void h(an anVar) {
        synchronized (j) {
            try {
                Iterator it = i.iterator();
                while (it.hasNext()) {
                    an anVar2 = (an) ((WeakReference) it.next()).get();
                    if (anVar2 == anVar || anVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(int i2) {
        if (i2 != -1 && i2 != 0 && i2 != 1 && i2 != 2 && i2 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
            return;
        }
        if (d != i2) {
            d = i2;
            synchronized (j) {
                try {
                    Iterator it = i.iterator();
                    while (it.hasNext()) {
                        an anVar = (an) ((WeakReference) it.next()).get();
                        if (anVar != null) {
                            ((nn) anVar).p(true, true);
                        }
                    }
                } finally {
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract boolean i(int i2);

    public abstract void j(int i2);

    public abstract void k(View view);

    public abstract void l(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void n(CharSequence charSequence);

    public abstract q2 o(p2 p2Var);
}
