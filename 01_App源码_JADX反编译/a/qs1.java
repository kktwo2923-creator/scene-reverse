package a;

import android.app.Activity;
import android.view.View;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityOtherSettings;

/* loaded from: classes.dex */
public final class qs1 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qs1(int i, int i2, Object obj) {
        super(0);
        this.d = i2;
        this.f = obj;
        this.e = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs1(int i, ActivityOtherSettings activityOtherSettings) {
        super(0);
        this.d = 3;
        this.e = i;
        this.f = activityOtherSettings;
    }

    public final View a() {
        int i = this.d;
        int i2 = this.e;
        Object obj = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                View findViewById = ((Activity) obj).findViewById(i2);
                xk1.z(findViewById, "findViewById(id)");
                return findViewById;
            case 1:
                View findViewById2 = ((tm0) obj).N().findViewById(i2);
                xk1.z(findViewById2, "requireView().findViewById(id)");
                return findViewById2;
            default:
                View findViewById3 = ((View) obj).findViewById(i2);
                xk1.z(findViewById3, "findViewById(id)");
                return findViewById3;
        }
    }

    @Override // a.lr0
    public final Object b() {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a();
            case 1:
                return a();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return a();
            default:
                fq fqVar = Scene.e;
                nv1.E().edit().putInt("app_theme5", this.e).apply();
                ActivityOtherSettings activityOtherSettings = (ActivityOtherSettings) this.f;
                ex0[] ex0VarArr = ActivityOtherSettings.t;
                activityOtherSettings.q();
                return ur1.f627a;
        }
    }
}
