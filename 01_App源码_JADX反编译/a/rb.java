package a;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.format.Formatter;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;
import java.io.File;
import java.util.Locale;

/* loaded from: classes.dex */
public final class rb extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ActivityInstaller h;
    public final /* synthetic */ Uri i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(ActivityInstaller activityInstaller, Uri uri, kz kzVar) {
        super(2, kzVar);
        this.h = activityInstaller;
        this.i = uri;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new rb(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        hm1 hm1Var;
        Uri uri = this.i;
        m00 m00Var = m00.c;
        int i = this.g;
        ActivityInstaller activityInstaller = this.h;
        try {
            if (i == 0) {
                xk1.B1(obj);
                String c = ActivityInstaller.c(activityInstaller, uri);
                Locale locale = Locale.ROOT;
                xk1.z(locale, "ROOT");
                String lowerCase = c.toLowerCase(locale);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                activityInstaller.e = am1.e2(lowerCase, ".apks", false);
                if (!am1.e2(lowerCase, ".apk", false) && !am1.e2(lowerCase, ".apk.1", false) && !activityInstaller.e) {
                    String string = activityInstaller.getString(R.string.installer_unsupported_type);
                    xk1.z(string, "getString(R.string.installer_unsupported_type)");
                    throw new jb(string);
                }
                File d = ActivityInstaller.d(activityInstaller, uri, activityInstaller.e);
                activityInstaller.c = d;
                if (activityInstaller.e) {
                    hm1Var = ActivityInstaller.b(activityInstaller, d, c);
                } else {
                    hm1 e = activityInstaller.e(d);
                    if (e == null) {
                        String formatFileSize = Formatter.formatFileSize(activityInstaller, d.length());
                        xk1.z(formatFileSize, "formatFileSize(this@Acti…Installer, file.length())");
                        e = new hm1((Drawable) null, c, (String) null, formatFileSize);
                    }
                    hm1Var = e;
                }
                activityInstaller.j = (String) hm1Var.e;
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                ob obVar = new ob(activityInstaller, hm1Var, null);
                this.g = 1;
                if (q30.L1(y01Var, obVar, this) == m00Var) {
                    return m00Var;
                }
            } else if (i == 1) {
                xk1.B1(obj);
            } else {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (jb e2) {
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            pb pbVar = new pb(e2, activityInstaller, null);
            this.g = 2;
            if (q30.L1(y01Var2, pbVar, this) == m00Var) {
                return m00Var;
            }
        } catch (Exception unused) {
            j40 j40Var3 = za0.f763a;
            y01 y01Var3 = a11.f10a;
            qb qbVar = new qb(activityInstaller, null);
            this.g = 3;
            if (q30.L1(y01Var3, qbVar, this) == m00Var) {
                return m00Var;
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((rb) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
