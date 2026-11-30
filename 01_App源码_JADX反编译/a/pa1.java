package a;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
public abstract class pa1 {
    public static Handler a(Looper looper) {
        Handler createAsync;
        createAsync = Handler.createAsync(looper);
        return createAsync;
    }
}
