package a;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* loaded from: classes.dex */
public abstract class au0 {
    private static volatile Choreographer choreographer;

    static {
        Object R;
        try {
            R = new zt0(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            R = xk1.R(th);
        }
        if (R instanceof se1) {
            R = null;
        }
    }

    public static final Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        xk1.y(invoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) invoke;
    }
}
