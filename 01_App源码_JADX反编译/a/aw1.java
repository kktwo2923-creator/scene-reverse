package a;

import android.webkit.WebView;
import com.omarea.krscript.model.PageMenuOption;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityActionPage;

/* loaded from: classes.dex */
public final class aw1 implements j71 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public aw1(dw1 dw1Var, String str) {
        this.c = dw1Var;
        this.b = str;
    }

    public aw1(PageMenuOption pageMenuOption, ActivityActionPage activityActionPage) {
        this.b = activityActionPage;
        this.c = pageMenuOption;
    }

    @Override // a.j71
    public final void a(String str) {
        int i = this.f35a;
        Object obj = this.c;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                try {
                    jw0 jw0Var = new jw0();
                    if (str != null && !str.isEmpty()) {
                        jw0Var.o(str, "absPath");
                        ((WebView) ((dw1) obj).c.d).post(new i2(this, 7, jw0Var));
                        break;
                    }
                    jw0Var.o(null, "absPath");
                    ((WebView) ((dw1) obj).c.d).post(new i2(this, 7, jw0Var));
                } catch (Exception unused) {
                    return;
                }
                break;
            default:
                if (str != null) {
                    ActivityActionPage activityActionPage = (ActivityActionPage) this.b;
                    activityActionPage.g.post(new yc0(activityActionPage, (PageMenuOption) obj, str, 8));
                    break;
                }
                break;
        }
    }

    @Override // a.j71
    public final String b() {
        switch (this.f35a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return "*/*";
            default:
                PageMenuOption pageMenuOption = (PageMenuOption) this.c;
                if (pageMenuOption.getMime().length() == 0) {
                    return null;
                }
                return pageMenuOption.getMime();
        }
    }

    @Override // a.j71
    public final String c() {
        switch (this.f35a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return null;
            default:
                PageMenuOption pageMenuOption = (PageMenuOption) this.c;
                if (pageMenuOption.getSuffix().length() == 0) {
                    return null;
                }
                return pageMenuOption.getSuffix();
        }
    }

    @Override // a.j71
    public final int d() {
        switch (this.f35a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                String type = ((PageMenuOption) this.c).getType();
                if (!xk1.g(type, "folder")) {
                    xk1.g(type, "file");
                    break;
                }
                break;
        }
        return 0;
    }
}
