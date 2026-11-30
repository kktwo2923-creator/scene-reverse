package a;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class yx {
    public static Handler a(Looper looper) {
        Handler createAsync;
        createAsync = Handler.createAsync(looper);
        return createAsync;
    }
}
