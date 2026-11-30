package a;

import java.io.File;

/* loaded from: classes.dex */
public final class lg0 extends kg0 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ og0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg0(og0 og0Var, File file) {
        super(file);
        xk1.A(file, "rootDir");
        this.f = og0Var;
    }

    @Override // a.pg0
    public final File a() {
        boolean z = this.e;
        File file = this.f463a;
        og0 og0Var = this.f;
        if (!z && this.c == null) {
            og0Var.f.getClass();
            File[] listFiles = file.listFiles();
            this.c = listFiles;
            if (listFiles == null) {
                og0Var.f.getClass();
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr != null) {
            int i = this.d;
            xk1.x(fileArr);
            if (i < fileArr.length) {
                File[] fileArr2 = this.c;
                xk1.x(fileArr2);
                int i2 = this.d;
                this.d = i2 + 1;
                return fileArr2[i2];
            }
        }
        if (this.b) {
            og0Var.f.getClass();
            return null;
        }
        this.b = true;
        return file;
    }
}
