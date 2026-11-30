package a;

import android.os.Bundle;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class lt {
    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        xk1.A(bundle, "bundle");
        xk1.A(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
