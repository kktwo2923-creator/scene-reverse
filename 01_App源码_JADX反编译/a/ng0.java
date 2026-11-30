package a;

import java.io.File;

/* loaded from: classes.dex */
public final class ng0 extends kg0 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ og0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng0(og0 og0Var, File file) {
        super(file);
        xk1.A(file, "rootDir");
        this.e = og0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r0.length == 0) goto L22;
     */
    @Override // a.pg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File a() {
        boolean z = this.b;
        File file = this.f463a;
        og0 og0Var = this.e;
        if (!z) {
            og0Var.f.getClass();
            this.b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null) {
            int i = this.d;
            xk1.x(fileArr);
            if (i >= fileArr.length) {
                og0Var.f.getClass();
                return null;
            }
        }
        if (this.c == null) {
            File[] listFiles = file.listFiles();
            this.c = listFiles;
            if (listFiles == null) {
                og0Var.f.getClass();
            }
            File[] fileArr2 = this.c;
            if (fileArr2 != null) {
                xk1.x(fileArr2);
            }
            og0Var.f.getClass();
            return null;
        }
        File[] fileArr3 = this.c;
        xk1.x(fileArr3);
        int i2 = this.d;
        this.d = i2 + 1;
        return fileArr3[i2];
    }
}
