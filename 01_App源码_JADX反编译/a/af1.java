package a;

import android.view.MenuItem;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.FpsWatchSession;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSession;
import java.util.HashMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class af1 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af1(FpsWatchSession fpsWatchSession, ActivityFpsSession activityFpsSession, String str) {
        super(1);
        this.d = 3;
        this.f = fpsWatchSession;
        this.e = str;
        this.g = activityFpsSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af1(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.d = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
    }

    public final void a(xw0 xw0Var) {
        int i = this.d;
        char c = 1;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o((String) obj3, "src");
                xw0Var.o((String) obj2, "dst");
                xe1 xe1Var = (xe1) obj;
                xw0Var.o(Boolean.valueOf(xe1Var != null ? xe1Var.b : true), "parallel");
                xw0Var.o(Boolean.valueOf(xe1Var != null ? xe1Var.f709a : true), "checkSize");
                break;
            case 1:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o((String) obj3, "fileName");
                String str = (String) obj2;
                xw0Var.o(str, "id");
                xw0Var.o(((n1) obj).o(str), "targeting");
                break;
            default:
                xk1.A(xw0Var, "$this$$receiver");
                xw0Var.o((String) obj3, "id");
                xw0Var.u("map", new p20(4, (HashMap) obj2));
                xw0 xw0Var2 = new xw0();
                xw0Var2.o(new pd1().f(), "refresh");
                xw0Var.o(xw0Var2, "fields");
                xh1 xh1Var = (xh1) obj;
                xw0Var.u("array", new wh1(xh1Var, 0));
                xw0Var.u("spf", new wh1(xh1Var, c == true ? 1 : 0));
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.wr0
    public final Object i(Object obj) {
        i11 a2;
        ur1 ur1Var = ur1.f627a;
        String str = null;
        int i = this.d;
        Object obj2 = this.f;
        boolean z = false;
        Object[] objArr = 0;
        Object obj3 = this.g;
        Object obj4 = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((xw0) obj);
                return ur1Var;
            case 1:
                a((xw0) obj);
                return ur1Var;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                a((xw0) obj);
                return ur1Var;
            case 3:
                MenuItem menuItem = (MenuItem) obj;
                xk1.A(menuItem, "menuItem");
                FpsWatchSession fpsWatchSession = (FpsWatchSession) obj2;
                String f = wk1.f(fpsWatchSession.appName, " ", (String) obj4);
                Pattern compile = Pattern.compile(":");
                xk1.z(compile, "compile(pattern)");
                xk1.A(f, "input");
                String replaceAll = compile.matcher(f).replaceAll("-");
                xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
                int itemId = menuItem.getItemId();
                if (itemId != R.id.action_export_img) {
                    if (itemId == R.id.action_export_csv) {
                        int i2 = w80.f674a;
                        ActivityFpsSession activityFpsSession = (ActivityFpsSession) obj3;
                        String string = activityFpsSession.getString(R.string.fps_export_csv);
                        xk1.z(string, "getString(R.string.fps_export_csv)");
                        String string2 = activityFpsSession.getString(R.string.fps_export_confirm);
                        xk1.z(string2, "getString(R.string.fps_export_confirm)");
                        nv1.j(activityFpsSession, string, dl1.m(new Object[]{replaceAll}, 1, string2, "format(format, *args)"), new yc0(activityFpsSession, fpsWatchSession, replaceAll, 19), null);
                    }
                    return Boolean.valueOf(z);
                }
                ActivityFpsSession activityFpsSession2 = (ActivityFpsSession) obj3;
                ActivityFpsSession.q(activityFpsSession2, new i9(activityFpsSession2, objArr == true ? 1 : 0, replaceAll));
                z = true;
                return Boolean.valueOf(z);
            default:
                FpsWatchSession fpsWatchSession2 = (FpsWatchSession) obj;
                xk1.A(fpsWatchSession2, "it");
                Long l = fpsWatchSession2.sessionId;
                xk1.z(l, "it.sessionId");
                long longValue = l.longValue();
                ex0[] ex0VarArr = ActivityFpsSession.R0;
                String B = ((ActivityFpsSession) obj4).B(longValue);
                if (B != null && (a2 = ((sd1) obj3).a(0, B)) != null) {
                    str = a2.a();
                }
                xk1.x(str);
                ((wr0) obj2).i(str);
                return ur1Var;
        }
    }
}
