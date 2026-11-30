package a;

import java.io.File;
import java.io.FileFilter;
import java.util.Locale;

/* loaded from: classes.dex */
public final /* synthetic */ class rp implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        xk1.z(file, "name");
        String name = file.getName();
        xk1.z(name, "name");
        String lowerCase = am1.B2(name, '.', "").toLowerCase(Locale.ROOT);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return xk1.g(lowerCase, "apk");
    }
}
