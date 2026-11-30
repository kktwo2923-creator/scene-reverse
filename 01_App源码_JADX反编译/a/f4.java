package a;

import android.content.SharedPreferences;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityApplications;
import com.omarea.vtools.activities.ActivityChargeControl;
import com.omarea.vtools.activities.ActivityModules;
import java.util.Locale;

/* loaded from: classes.dex */
public final class f4 implements a5, vl0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ p5 d;

    public /* synthetic */ f4(p5 p5Var, int i) {
        this.c = i;
        this.d = p5Var;
    }

    @Override // a.a5
    public void a() {
        int i = this.c;
        p5 p5Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                j40 j40Var = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new e4((ActivityAppContents) p5Var, null), 3);
                break;
            default:
                j40 j40Var2 = za0.f763a;
                q30.K0(q30.b(a11.f10a), null, new b5((ActivityApplications) p5Var, null), 3);
                break;
        }
    }

    public String b() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                SharedPreferences sharedPreferences = ((ActivityChargeControl) this.d).H;
                if (sharedPreferences != null) {
                    return dl1.d(sharedPreferences.getInt("charge_limit_ma", 3000), "mA");
                }
                xk1.C1("spf");
                throw null;
            default:
                return "";
        }
    }

    public void c(String str) {
        int i = this.c;
        p5 p5Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "value");
                String obj = am1.D2(str).toString();
                Locale locale = Locale.ENGLISH;
                String t2 = am1.t2(dl1.l(locale, "ENGLISH", obj, locale, "this as java.lang.String).toLowerCase(locale)"), "ma", "");
                try {
                    int parseInt = Integer.parseInt(t2);
                    SharedPreferences sharedPreferences = ((ActivityChargeControl) p5Var).H;
                    if (sharedPreferences == null) {
                        xk1.C1("spf");
                        throw null;
                    }
                    sharedPreferences.edit().putInt("charge_limit_ma", Integer.parseInt(t2)).apply();
                    SharedPreferences sharedPreferences2 = ((ActivityChargeControl) p5Var).H;
                    if (sharedPreferences2 == null) {
                        xk1.C1("spf");
                        throw null;
                    }
                    if (sharedPreferences2.getBoolean("qc_booster", false)) {
                        q30.K0(q30.b(za0.b), null, new y5((ActivityChargeControl) p5Var, parseInt, null), 3);
                    }
                    ((ActivityChargeControl) p5Var).q().setProgress(parseInt / 100);
                    ((ActivityChargeControl) p5Var).getClass();
                    ActivityChargeControl.s();
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                xk1.A(str, "value");
                Locale locale2 = Locale.ENGLISH;
                String l = dl1.l(locale2, "ENGLISH", str, locale2, "this as java.lang.String).toLowerCase(locale)");
                ex0[] ex0VarArr = ActivityModules.o;
                wb1 adapter = ((ActivityModules) p5Var).p().getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterModules");
                ((hk) adapter).j.filter(l);
                return;
        }
    }

    @Override // a.vl0
    public /* bridge */ /* synthetic */ Object getValue() {
        switch (this.c) {
        }
        return b();
    }

    @Override // a.vl0
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                c((String) obj);
                break;
            default:
                c((String) obj);
                break;
        }
    }
}
