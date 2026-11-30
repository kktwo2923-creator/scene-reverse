package a;

import android.os.Build;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class kt {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f328a = 0;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            int i2 = jt.f291a;
        }
        if (i >= 30) {
            int i3 = jt.f291a;
        }
        if (i >= 30) {
            int i4 = jt.f291a;
        }
        if (i >= 30) {
            int i5 = jt.f291a;
        }
    }

    public static boolean a() {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (i >= 32) {
                String str = Build.VERSION.CODENAME;
                if (!"REL".equals(str)) {
                    Locale locale = Locale.ROOT;
                    if (str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
