package a;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* loaded from: classes.dex */
public abstract class mt {
    public static final void a(Bundle bundle, String str, Size size) {
        xk1.A(bundle, "bundle");
        xk1.A(str, "key");
        bundle.putSize(str, size);
    }

    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        xk1.A(bundle, "bundle");
        xk1.A(str, "key");
        bundle.putSizeF(str, sizeF);
    }
}
