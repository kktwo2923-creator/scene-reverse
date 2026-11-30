package a;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.omarea.krscript.model.ShellHandlerBase;
import de.robv.android.xposed.XposedBridge;

/* loaded from: classes.dex */
public final class h1 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final Object d;
    public final /* synthetic */ Object e;

    public h1(fq1 fq1Var) {
        this.c = 1;
        this.e = fq1Var;
        this.d = new d2(fq1Var.f160a.getContext(), fq1Var.h);
    }

    public h1(u80 u80Var, gu guVar) {
        this.c = 2;
        this.d = u80Var;
        this.e = guVar;
    }

    public /* synthetic */ h1(Object obj, int i, Object obj2) {
        this.c = i;
        this.e = obj;
        this.d = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((q2) obj2).a();
                break;
            case 1:
                fq1 fq1Var = (fq1) obj;
                Window.Callback callback = fq1Var.k;
                if (callback != null && fq1Var.l) {
                    callback.onMenuItemSelected(0, (d2) obj2);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ((u80) obj2).a();
                ((gu) ((fu) obj)).j(null);
                break;
            default:
                bu buVar = (bu) ((sn) obj).d;
                int i2 = buVar.b;
                pv1[] pv1VarArr = buVar.f58a;
                int length = i2 > -1 ? (i2 + 1) % pv1VarArr.length : 1 % pv1VarArr.length;
                buVar.b = length;
                buVar.c = true;
                XposedBridge.log("Scene: 切换摄像头 " + length);
                ((Activity) obj2).recreate();
                break;
        }
    }
}
