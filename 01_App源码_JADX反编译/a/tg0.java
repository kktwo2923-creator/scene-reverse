package a;

import java.io.File;

/* loaded from: classes.dex */
public abstract class tg0 extends xk1 {
    public static boolean X1(File file) {
        og0 og0Var = new og0(new qg0(file));
        while (true) {
            boolean z = true;
            while (og0Var.hasNext()) {
                File file2 = (File) og0Var.next();
                if (file2.delete() || !file2.exists()) {
                    if (z) {
                        break;
                    }
                }
                z = false;
            }
            return z;
        }
    }
}
