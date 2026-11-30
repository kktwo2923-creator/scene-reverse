package a;

import android.widget.CheckBox;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAppContents;
import com.omarea.vtools.activities.ActivityAppRetrieve;
import com.omarea.vtools.activities.ActivityAppXposedConfig;
import com.omarea.vtools.activities.ActivityModules;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class rj1 extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rj1(int i, Object obj) {
        super(2);
        this.d = i;
        this.e = obj;
    }

    public final void a(int i, mj1 mj1Var) {
        int i2 = this.d;
        Object obj = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(mj1Var, "item");
                SelectView selectView = (SelectView) obj;
                int i3 = SelectView.g;
                selectView.a();
                as0 onItemSelected = selectView.getOnItemSelected();
                if (onItemSelected != null) {
                    onItemSelected.g(mj1Var, Integer.valueOf(i));
                    break;
                }
                break;
            case 1:
                xk1.A(mj1Var, "item");
                ActivityAppContents activityAppContents = (ActivityAppContents) obj;
                String str = mj1Var.c;
                if (str == null) {
                    str = "";
                }
                activityAppContents.k = str;
                activityAppContents.r();
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
            default:
                xk1.A(mj1Var, "item");
                pp0 pp0Var = (pp0) obj;
                if (!xk1.g(pp0Var.v0.getString("*", a41.l), mj1Var.c)) {
                    pp0Var.v0.edit().putString("*", mj1Var.c).apply();
                    ArrayList arrayList = ge0.f180a;
                    ge0.a(ne0.v, null);
                    fq fqVar = Scene.e;
                    if (nv1.E().getBoolean("daemon_auto", false)) {
                        f30.A("custom-cache");
                        break;
                    }
                }
                break;
            case 3:
                xk1.A(mj1Var, "<anonymous parameter 0>");
                ActivityAppXposedConfig.r((ActivityAppXposedConfig) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(mj1Var, "item");
                ActivityModules activityModules = (ActivityModules) obj;
                if (!xk1.g(mj1Var.c, activityModules.m)) {
                    String str2 = mj1Var.c;
                    xk1.x(str2);
                    activityModules.m = str2;
                    activityModules.s();
                    break;
                }
                break;
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qi qiVar;
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
            case 1:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((Number) obj).intValue();
                ((Boolean) obj2).booleanValue();
                ActivityAppRetrieve activityAppRetrieve = (ActivityAppRetrieve) this.e;
                ex0[] ex0VarArr = ActivityAppRetrieve.k;
                CheckBox checkBox = (CheckBox) activityAppRetrieve.r().findViewById(R.id.select_state_all);
                if (checkBox != null) {
                    WeakReference weakReference = activityAppRetrieve.h;
                    boolean z = false;
                    if (weakReference != null && (qiVar = (qi) weakReference.get()) != null && qiVar.a()) {
                        z = true;
                    }
                    checkBox.setChecked(z);
                }
                ActivityAppRetrieve.p(activityAppRetrieve);
                break;
            case 3:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
            default:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
        }
        return ur1Var;
    }
}
