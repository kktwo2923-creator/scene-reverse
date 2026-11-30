package a;

import android.os.Build;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class bu1 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f59a = true;
    public static final /* synthetic */ int b = 0;

    public static void a(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z);
        } else if (f59a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f59a = false;
            }
        }
    }
}
