package a;

import android.app.Activity;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class gn {
    public static OnBackInvokedDispatcher a(Activity activity) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
        return onBackInvokedDispatcher;
    }

    public static OnBackInvokedCallback b(Object obj, nn nnVar) {
        Objects.requireNonNull(nnVar);
        c61 c61Var = new c61(2, nnVar);
        c0.e(obj).registerOnBackInvokedCallback(1000000, c61Var);
        return c61Var;
    }

    public static void c(Object obj, Object obj2) {
        c0.e(obj).unregisterOnBackInvokedCallback(c0.b(obj2));
    }
}
