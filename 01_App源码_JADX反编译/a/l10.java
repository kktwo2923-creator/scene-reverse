package a;

import java.io.File;
import java.io.FilenameFilter;

/* loaded from: classes.dex */
public final class l10 implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str != null && am1.e2(str, ".sh", false);
    }
}
