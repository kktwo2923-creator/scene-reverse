package a;

import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.EditText;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.activities.ActivityStartSplash;

/* loaded from: classes.dex */
public final /* synthetic */ class ag implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ag(View view, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.c = i;
        this.d = view;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
        this.i = obj5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2 = this.c;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        View view2 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                cd1 cd1Var = (cd1) obj5;
                cd1 cd1Var2 = (cd1) obj4;
                u80 u80Var = (u80) obj3;
                String str = (String) obj2;
                ActivityStartSplash activityStartSplash = (ActivityStartSplash) obj;
                fc0 fc0Var = ActivityStartSplash.q;
                xk1.A(cd1Var, "$timeout");
                xk1.A(cd1Var2, "$clickItems");
                xk1.A(u80Var, "$dialog");
                xk1.A(str, "$mode");
                xk1.A(activityStartSplash, "this$0");
                if (((SwitchOptionItemView) view2).i) {
                    if (cd1Var.c > 0 && (i = cd1Var2.c) < 10) {
                        cd1Var2.c = i + 1;
                        break;
                    } else {
                        u80Var.a();
                        fq fqVar = Scene.e;
                        nv1.P("scene1_contract", str);
                        if (!xk1.g(str, "root")) {
                            if (!xk1.g(str, "adb")) {
                                activityStartSplash.u();
                                break;
                            } else {
                                activityStartSplash.k();
                                break;
                            }
                        } else {
                            c00 c00Var = za0.b;
                            og ogVar = new og(activityStartSplash, null);
                            int i3 = 2 & 1;
                            c00 c00Var2 = sd0.c;
                            if (i3 != 0) {
                                c00Var = c00Var2;
                            }
                            int i4 = (2 & 2) != 0 ? 1 : 0;
                            c00 O = q30.O(c00Var2, c00Var, true);
                            j40 j40Var = za0.f763a;
                            if (O != j40Var && O.g(mz.c) == null) {
                                O = O.c(j40Var);
                            }
                            f zx0Var = i4 == 2 ? new zx0(O, ogVar) : new sl1(O, true);
                            zx0Var.S(i4, zx0Var, ogVar);
                            break;
                        }
                    }
                }
                break;
            default:
                EditText editText = (EditText) view2;
                k50 k50Var = (k50) obj5;
                EditText editText2 = (EditText) obj4;
                EditText editText3 = (EditText) obj3;
                xk1.A(editText, "$widthInput");
                xk1.A(k50Var, "this$0");
                xk1.A(editText2, "$heightInput");
                xk1.A(editText3, "$dpiInput");
                xk1.A((DisplayMetrics) obj2, "$dm");
                xk1.A((Point) obj, "$point");
                editText.setText(String.valueOf(720));
                editText2.setText(String.valueOf(k50Var.c(720)));
                editText3.setText(String.valueOf((int) ((r2.densityDpi * 720) / r1.x)));
                break;
        }
    }
}
