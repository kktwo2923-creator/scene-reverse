package a;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes.dex */
public final class vj extends om1 implements as0 {
    public int g;
    public final /* synthetic */ File h;
    public final /* synthetic */ wj i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(File file, wj wjVar, kz kzVar) {
        super(2, kzVar);
        this.h = file;
        this.i = wjVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new vj(this.h, this.i, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (r4.m.length() > r5.length()) goto L21;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        boolean z;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            File file = this.h;
            File parentFile = file.getParentFile();
            final wj wjVar = this.i;
            if (parentFile != null) {
                String absolutePath = parentFile.getAbsolutePath();
                if (parentFile.exists() && parentFile.canRead()) {
                    if (!wjVar.n) {
                        String str = wjVar.m;
                        xk1.z(absolutePath, "parentPath");
                        if (am1.z2(str, absolutePath)) {
                        }
                    }
                    z = true;
                    wjVar.l = z;
                }
                z = false;
                wjVar.l = z;
            } else {
                wjVar.l = false;
            }
            if (file.exists() && file.canRead()) {
                File[] listFiles = file.listFiles(new FileFilter() { // from class: a.sj
                    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
                    
                        if (a.am1.e2(r4, r0, false) != false) goto L16;
                     */
                    @Override // java.io.FileFilter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final boolean accept(File file2) {
                        String str2;
                        wj wjVar2 = wj.this;
                        if (wjVar2.o) {
                            xk1.x(file2);
                            return file2.isDirectory();
                        }
                        xk1.x(file2);
                        if (file2.exists()) {
                            if (file2.isFile() && (str2 = wjVar2.k) != null && str2.length() != 0) {
                                String name = file2.getName();
                                xk1.z(name, "fileItem.name");
                                String str3 = wjVar2.k;
                                xk1.x(str3);
                            }
                            return true;
                        }
                        return false;
                    }
                });
                if (listFiles != null) {
                    sq.l2(listFiles, new uj(new vz(11), 0));
                }
                wjVar.f = listFiles;
            }
            wjVar.h = file;
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            tj tjVar = new tj(wjVar, null);
            this.g = 1;
            if (q30.L1(y01Var, tjVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((vj) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
