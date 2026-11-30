package a;

import android.content.Intent;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ClickableNode;
import com.omarea.krscript.model.KrScriptActionHandler;
import com.omarea.krscript.model.NodeInfoBase;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TabBarView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityCpuControl;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class bz0 implements View.OnLongClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bz0(int i, Object obj) {
        this.f64a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f64a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                cz0 cz0Var = (cz0) obj;
                xk1.A(cz0Var, "this$0");
                s61 s61Var = cz0Var.h;
                if (s61Var != null) {
                    String index = cz0Var.b.getIndex();
                    pn pnVar = s61Var.f539a;
                    NodeInfoBase d = pn.d(index, (ArrayList) pnVar.b);
                    if (d instanceof ClickableNode) {
                        ClickableNode clickableNode = (ClickableNode) d;
                        c2 c2Var = (c2) ((r61) pnVar.c);
                        c2Var.getClass();
                        xk1.A(clickableNode, "clickableNode");
                        if (clickableNode.getKey().length() != 0) {
                            KrScriptActionHandler krScriptActionHandler = c2Var.Y;
                            if (krScriptActionHandler != null) {
                                krScriptActionHandler.addToFavorites(clickableNode, new z1(c2Var));
                                break;
                            }
                        } else {
                            int i2 = w80.f674a;
                            xm0 L = c2Var.L();
                            String m = c2Var.m(R.string.kr_shortcut_create_fail);
                            xk1.z(m, "getString(R.string.kr_shortcut_create_fail)");
                            String m2 = c2Var.m(R.string.kr_ushortcut_nsupported);
                            xk1.z(m2, "getString(R.string.kr_ushortcut_nsupported)");
                            nv1.a(L, m, m2, null);
                            break;
                        }
                    }
                }
                break;
            case 1:
                TabBarView tabBarView = (TabBarView) obj;
                int i3 = TabBarView.o;
                xk1.A(tabBarView, "this$0");
                lr0 lr0Var = tabBarView.f;
                if (lr0Var != null) {
                    lr0Var.b();
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                do0 do0Var = (do0) obj;
                ex0[] ex0VarArr = do0.X0;
                xk1.A(do0Var, "this$0");
                ((TextView) do0Var.H0.a(do0.X0[37])).setText(do0Var.j().getText(R.string.please_wait));
                fq fqVar = Scene.e;
                nv1.d(new sn0(do0Var, null));
                break;
            default:
                CompoundButton compoundButton = (CompoundButton) obj;
                WindowManager windowManager = uj0.e;
                compoundButton.getContext().startActivity(new Intent(compoundButton.getContext(), (Class<?>) ActivityCpuControl.class));
                break;
        }
        return true;
    }
}
