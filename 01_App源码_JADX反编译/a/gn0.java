package a;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.omarea.model.AppInfo;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gn0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ in0 h;
    public final /* synthetic */ v80 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn0(v80 v80Var, in0 in0Var, kz kzVar) {
        super(2, kzVar);
        this.h = in0Var;
        this.i = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new gn0(this.i, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        ArrayList d;
        File[] listFiles;
        ApplicationInfo applicationInfo;
        long longVersionCode;
        m00 m00Var = m00.c;
        int i = this.g;
        int i2 = 1;
        if (i == 0) {
            xk1.B1(obj);
            f30 f30Var = f30.f142a;
            this.g = 1;
            if (f30Var.J(2000, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
                return ur1.f627a;
            }
            xk1.B1(obj);
        }
        in0 in0Var = this.h;
        int C = dl1.C(in0Var.a0);
        if (C == 0) {
            sp spVar = in0Var.b0;
            if (spVar == null) {
                xk1.C1("appListHelper");
                throw null;
            }
            d = spVar.d(Boolean.FALSE, true);
        } else if (C == 1) {
            sp spVar2 = in0Var.b0;
            if (spVar2 == null) {
                xk1.C1("appListHelper");
                throw null;
            }
            d = spVar2.d(Boolean.TRUE, true);
        } else {
            if (C != 2) {
                throw new sm0();
            }
            sp spVar3 = in0Var.b0;
            if (spVar3 == null) {
                xk1.C1("appListHelper");
                throw null;
            }
            PackageManager packageManager = spVar3.c;
            String str = bx.f61a;
            d = new ArrayList();
            File file = new File(str);
            if (file.exists()) {
                if (!file.isDirectory()) {
                    file.delete();
                    file.mkdirs();
                } else if (file.canRead() && (listFiles = file.listFiles(new rp())) != null) {
                    int length = listFiles.length;
                    boolean z = false;
                    int i3 = 0;
                    while (i3 < length) {
                        String absolutePath = listFiles[i3].getAbsolutePath();
                        try {
                            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(absolutePath, i2);
                            if (packageArchiveInfo != null && (applicationInfo = packageArchiveInfo.applicationInfo) != null) {
                                applicationInfo.sourceDir = absolutePath;
                                applicationInfo.publicSourceDir = absolutePath;
                                AppInfo item = AppInfo.getItem();
                                item.setSelected(z);
                                if (Build.VERSION.SDK_INT >= 28) {
                                    longVersionCode = packageArchiveInfo.getLongVersionCode();
                                    item.versionCode = (int) longVersionCode;
                                } else {
                                    item.versionCode = packageArchiveInfo.versionCode;
                                }
                                CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                                item.setAppName(((Object) loadLabel) + "  (" + item.versionCode + ")");
                                String str2 = applicationInfo.packageName;
                                xk1.z(str2, "applicationInfo.packageName");
                                item.setPackageName(str2);
                                item.path = applicationInfo.sourceDir;
                                item.stateTags = spVar3.a(packageArchiveInfo);
                                item.versionName = packageArchiveInfo.versionName;
                                item.appType = AppInfo.AppType.BACKUPFILE;
                                d.add(item);
                            }
                        } catch (Exception unused) {
                        }
                        i3++;
                        i2 = 1;
                        z = false;
                    }
                }
            }
        }
        in0Var.c0 = d;
        j40 j40Var = za0.f763a;
        y01 y01Var = a11.f10a;
        fn0 fn0Var = new fn0(this.i, in0Var, null);
        this.g = 2;
        if (q30.L1(y01Var, fn0Var, this) == m00Var) {
            return m00Var;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((gn0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
