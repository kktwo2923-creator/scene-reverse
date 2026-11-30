package defpackage;

import android.os.Handler;
import android.os.Looper;

/* loaded from: res/8L.dex */
public abstract class D {
    public static Handler a(Looper looper) {
        Handler createAsync;
        createAsync = Handler.createAsync(looper);
        return createAsync;
    }
}
