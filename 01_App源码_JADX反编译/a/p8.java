package a;

import android.util.Base64;
import com.omarea.Scene;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFiles;
import java.io.File;

/* loaded from: classes.dex */
public final class p8 extends tx0 implements wr0 {
    public final /* synthetic */ sd1 d;
    public final /* synthetic */ ActivityFiles e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(sd1 sd1Var, ActivityFiles activityFiles, boolean z) {
        super(1);
        this.d = sd1Var;
        this.e = activityFiles;
        this.f = z;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        String str = (String) obj;
        xk1.A(str, "value");
        if (str.length() == 0) {
            return Boolean.FALSE;
        }
        boolean c = this.d.c(str);
        ActivityFiles activityFiles = this.e;
        boolean z = false;
        if (c) {
            fq fqVar = Scene.e;
            String string = activityFiles.getString(R.string.fs_invalid_file_name);
            xk1.z(string, "getString(R.string.fs_invalid_file_name)");
            nv1.Y(string, 0);
        } else if (str.length() > 256) {
            fq fqVar2 = Scene.e;
            String string2 = activityFiles.getString(R.string.fs_name_too_long);
            xk1.z(string2, "getString(R.string.fs_name_too_long)");
            nv1.Y(string2, 0);
        } else {
            ex0[] ex0VarArr = ActivityFiles.C;
            al v = activityFiles.v();
            xk1.x(v);
            String r = v.r();
            if (r == null) {
                r = "";
            }
            String f = wk1.f(r, "/", str);
            if (this.f) {
                xk1.A(f, "path");
                try {
                    new File(f).mkdirs();
                } catch (Exception unused) {
                    f30 f30Var = f30.f142a;
                    xk1.g(f30.M("path-create", f, null), "true");
                }
            } else {
                byte[] bArr = new byte[0];
                xk1.A(f, "path");
                try {
                    xk1.R1(new File(f), bArr);
                } catch (Exception unused2) {
                    String encodeToString = Base64.encodeToString(bArr, 11);
                    f30 f30Var2 = f30.f142a;
                    xk1.g(f30.M("write-bytes", wk1.f(f, ":", encodeToString), 20000L), "error");
                }
            }
            al v2 = activityFiles.v();
            xk1.x(v2);
            v2.w();
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
