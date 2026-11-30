package a;

import android.content.pm.PackageManager;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityOtherSettings;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes.dex */
public final class md extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityOtherSettings e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md(int i, ActivityOtherSettings activityOtherSettings) {
        super(0);
        this.d = i;
        this.e = activityOtherSettings;
    }

    @Override // a.lr0
    public final Object b() {
        int i = this.d;
        ActivityOtherSettings activityOtherSettings = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                PackageManager packageManager = activityOtherSettings.getPackageManager();
                fq fqVar = Scene.e;
                String str = packageManager.getPackageInfo(nv1.u().getPackageName(), 0).versionName;
                String str2 = sg0.f545a + "/scene_" + str + "_strings_%s.xml";
                mj1 mj1Var = new mj1();
                mj1Var.f378a = Locale.SIMPLIFIED_CHINESE.getDisplayName();
                String m = dl1.m(new Object[]{"zh"}, 1, str2, "format(this, *args)");
                mj1Var.c = m;
                mj1Var.b = m;
                mj1 mj1Var2 = new mj1();
                Locale locale = Locale.ENGLISH;
                mj1Var2.f378a = locale.getDisplayName(locale);
                String m2 = dl1.m(new Object[]{"en"}, 1, str2, "format(this, *args)");
                mj1Var2.c = m2;
                mj1Var2.b = m2;
                ArrayList h = xk1.h(mj1Var, mj1Var2);
                ym1 ym1Var = fe1.d;
                if (mz.z().b()) {
                    mj1 mj1Var3 = new mj1();
                    mj1Var3.f378a = activityOtherSettings.getString(R.string.settings_language_package);
                    String m3 = dl1.m(new Object[]{"override"}, 1, str2, "format(this, *args)");
                    mj1Var3.c = m3;
                    mj1Var3.b = m3;
                    h.add(mj1Var3);
                }
                d90 T = nv1.T(activityOtherSettings, h, 0, new ef1(activityOtherSettings, h, 8));
                String string = activityOtherSettings.getString(R.string.settings_language_package_export);
                xk1.z(string, "getString(R.string.setti…_language_package_export)");
                T.j = string;
                T.e();
                T.c();
                return ur1.f627a;
            default:
                return new vh1(activityOtherSettings);
        }
    }
}
