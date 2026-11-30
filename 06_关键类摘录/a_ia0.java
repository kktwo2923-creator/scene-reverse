package a;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPerfOptions;

/* loaded from: classes.dex */
public final /* synthetic */ class ia0 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public /* synthetic */ ia0(View view, int i) {
        this.c = i;
        this.d = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        View view2 = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fc0 fc0Var = ActivityPerfOptions.f;
                Context context = view2.getContext();
                xk1.z(context, "context");
                Context context2 = view2.getContext();
                xk1.z(context2, "context");
                ww0 d = new n1(context2, 10).d();
                String string = view2.getContext().getString(R.string.fas_adjust);
                xk1.z(string, "context.getString(R.string.fas_adjust)");
                fc0Var.getClass();
                fc0.s(context, d, "features/fas.conf", string);
                break;
            case 1:
                WindowManager windowManager = uj0.e;
                if (!xk1.g(qh0.c.j(), Boolean.TRUE)) {
                    Context context3 = view2.getContext();
                    xk1.z(context3, "context");
                    new qh0(context3).b();
                    view.setSelected(true);
                    break;
                } else {
                    Context context4 = view2.getContext();
                    xk1.z(context4, "context");
                    new qh0(context4);
                    qh0.a(true);
                    view.setSelected(false);
                    break;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                WindowManager windowManager2 = uj0.e;
                if (!bk0.g.h()) {
                    Context context5 = view2.getContext();
                    xk1.z(context5, "context");
                    bk0 bk0Var = new bk0(context5);
                    bk0Var.c.getClass();
                    bk0Var.b();
                    view.setSelected(true);
                    break;
                } else {
                    Context context6 = view2.getContext();
                    xk1.z(context6, "context");
                    new bk0(context6).a(true);
                    view.setSelected(false);
                    break;
                }
            case 3:
                WindowManager windowManager3 = uj0.e;
                if (!wi0.v.h()) {
                    Context context7 = view2.getContext();
                    xk1.z(context7, "context");
                    wi0 wi0Var = new wi0(context7);
                    wi0Var.i.getClass();
                    wi0Var.c("", 0);
                    view.setSelected(true);
                    break;
                } else {
                    Context context8 = view2.getContext();
                    xk1.z(context8, "context");
                    new wi0(context8).b();
                    view.setSelected(false);
                    break;
                }
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                WindowManager windowManager4 = uj0.e;
                if (!xk1.g(gi0.z.g(), Boolean.TRUE)) {
                    Context context9 = view2.getContext();
                    xk1.z(context9, "context");
                    new gi0(context9).c();
                    view.setSelected(true);
                    break;
                } else {
                    Context context10 = view2.getContext();
                    xk1.z(context10, "context");
                    new gi0(context10).b(true);
                    view.setSelected(false);
                    break;
                }
            default:
                WindowManager windowManager5 = uj0.e;
                Context context11 = view2.getContext();
                xk1.z(context11, "context");
                li0 li0Var = new li0(context11);
                if (!xk1.g(li0.z.g(), Boolean.TRUE)) {
                    li0Var.b();
                    view.setSelected(true);
                    break;
                } else {
                    li0.a(true);
                    view.setSelected(false);
                    break;
                }
        }
    }
}
