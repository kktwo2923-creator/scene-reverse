package a;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.RunnableNode;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class l90 extends k80 {
    public static final mz A0;
    public static final /* synthetic */ ex0[] B0;
    public final gu1 m0 = xk1.n(R.id.btn_hide, this);
    public final gu1 n0;
    public final gu1 o0;
    public final gu1 p0;
    public final gu1 q0;
    public final gu1 r0;
    public final gu1 s0;
    public boolean t0;
    public RunnableNode u0;
    public Runnable v0;
    public String w0;
    public HashMap x0;
    public int y0;
    public Runnable z0;

    static {
        va1 va1Var = new va1(l90.class, "btn_hide", "getBtn_hide()Landroid/widget/ImageButton;");
        fd1.f150a.getClass();
        B0 = new ex0[]{va1Var, new va1(l90.class, "top_bar", "getTop_bar()Landroid/widget/LinearLayout;"), new va1(l90.class, "title", "getTitle()Landroid/widget/TextView;"), new va1(l90.class, "desc", "getDesc()Landroid/widget/TextView;"), new va1(l90.class, "shell_output", "getShell_output()Landroid/widget/TextView;"), new va1(l90.class, "bottom_actions", "getBottom_actions()Landroid/widget/LinearLayout;"), new va1(l90.class, "btn_copy", "getBtn_copy()Landroid/widget/Button;"), new va1(l90.class, "btn_exit", "getBtn_exit()Landroid/widget/Button;"), new va1(l90.class, "action_progress", "getAction_progress()Landroid/widget/ProgressBar;")};
        A0 = new mz();
    }

    public l90() {
        xk1.n(R.id.top_bar, this);
        this.n0 = xk1.n(R.id.title, this);
        this.o0 = xk1.n(R.id.desc, this);
        this.p0 = xk1.n(R.id.shell_output, this);
        xk1.n(R.id.bottom_actions, this);
        this.q0 = xk1.n(R.id.btn_copy, this);
        this.r0 = xk1.n(R.id.btn_exit, this);
        this.s0 = xk1.n(R.id.action_progress, this);
    }

    @Override // a.tm0
    public final void D(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        xk1.A(view, "view");
        xm0 d = d();
        if (d != null && (dialog = this.h0) != null && (window = dialog.getWindow()) != null) {
            int i = w80.f674a;
            nv1.R(window, d);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            Context context = view.getContext();
            xk1.z(context, "view.context");
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    @Override // a.k80
    public final Dialog U() {
        xm0 L = L();
        int i = this.y0;
        if (i == 0) {
            i = R.style.kr_full_screen_dialog_light;
        }
        return new Dialog(L, i);
    }

    public final Button X() {
        return (Button) this.r0.a(B0[7]);
    }

    public final ImageButton Y() {
        return (ImageButton) this.m0.a(B0[0]);
    }

    @Override // a.k80, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        xk1.A(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        Runnable runnable = this.z0;
        if (runnable != null) {
            runnable.run();
        }
        this.z0 = null;
        if (d() != null) {
            int i = w80.f674a;
        }
    }

    @Override // a.tm0
    public final void p() {
        final int i = 1;
        this.F = true;
        RunnableNode runnableNode = this.u0;
        final int i2 = 0;
        if (runnableNode == null) {
            T(false, false);
            return;
        }
        if (runnableNode.getReloadPage()) {
            Y().setVisibility(8);
        }
        ed1 ed1Var = new ed1();
        Y().setOnClickListener(new View.OnClickListener(this) { // from class: a.g90
            public final /* synthetic */ l90 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                l90 l90Var = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        mz mzVar = l90.A0;
                        xk1.A(l90Var, "this$0");
                        try {
                            l90Var.T(false, false);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    default:
                        mz mzVar2 = l90.A0;
                        xk1.A(l90Var, "this$0");
                        try {
                            Object systemService = l90Var.M().getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData newPlainText = ClipData.newPlainText("text", ((TextView) l90Var.p0.a(l90.B0[4])).getText().toString());
                            xk1.z(newPlainText, "newPlainText(\"text\", shell_output.text.toString())");
                            ((ClipboardManager) systemService).setPrimaryClip(newPlainText);
                            Toast.makeText(l90Var.f(), l90Var.m(R.string.copy_success), 0).show();
                            break;
                        } catch (Exception unused2) {
                            Toast.makeText(l90Var.f(), l90Var.m(R.string.copy_fail), 0).show();
                        }
                }
            }
        });
        X().setOnClickListener(new zj(this, 5, ed1Var));
        ex0[] ex0VarArr = B0;
        ((Button) this.q0.a(ex0VarArr[6])).setOnClickListener(new View.OnClickListener(this) { // from class: a.g90
            public final /* synthetic */ l90 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i;
                l90 l90Var = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        mz mzVar = l90.A0;
                        xk1.A(l90Var, "this$0");
                        try {
                            l90Var.T(false, false);
                            break;
                        } catch (Exception unused) {
                            return;
                        }
                    default:
                        mz mzVar2 = l90.A0;
                        xk1.A(l90Var, "this$0");
                        try {
                            Object systemService = l90Var.M().getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData newPlainText = ClipData.newPlainText("text", ((TextView) l90Var.p0.a(l90.B0[4])).getText().toString());
                            xk1.z(newPlainText, "newPlainText(\"text\", shell_output.text.toString())");
                            ((ClipboardManager) systemService).setPrimaryClip(newPlainText);
                            Toast.makeText(l90Var.f(), l90Var.m(R.string.copy_success), 0).show();
                            break;
                        } catch (Exception unused2) {
                            Toast.makeText(l90Var.f(), l90Var.m(R.string.copy_fail), 0).show();
                        }
                }
            }
        });
        if (runnableNode.getInterruptable()) {
            Y().setVisibility(0);
            X().setVisibility(0);
        } else {
            Y().setVisibility(8);
            X().setVisibility(8);
        }
        int length = runnableNode.getTitle().length();
        gu1 gu1Var = this.n0;
        if (length == 0) {
            ((TextView) gu1Var.a(ex0VarArr[2])).setVisibility(8);
        } else {
            ((TextView) gu1Var.a(ex0VarArr[2])).setText(runnableNode.getTitle());
        }
        int length2 = runnableNode.getDesc().length();
        gu1 gu1Var2 = this.o0;
        if (length2 == 0) {
            ((TextView) gu1Var2.a(ex0VarArr[3])).setVisibility(8);
        } else {
            ((TextView) gu1Var2.a(ex0VarArr[3])).setText(runnableNode.getDesc());
        }
        ex0 ex0Var = ex0VarArr[8];
        gu1 gu1Var3 = this.s0;
        ((ProgressBar) gu1Var3.a(ex0Var)).setIndeterminate(true);
        j90 j90Var = new j90(new k90(this, runnableNode, ed1Var), (TextView) this.p0.a(ex0VarArr[4]), (ProgressBar) gu1Var3.a(ex0VarArr[8]));
        lk1 lk1Var = new lk1();
        xm0 d = d();
        String str = this.w0;
        if (str == null) {
            xk1.C1("script");
            throw null;
        }
        Runnable runnable = this.v0;
        if (runnable != null) {
            lk1Var.a(d, runnableNode, str, runnable, this.x0, j90Var);
        } else {
            xk1.C1("onExit");
            throw null;
        }
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.kr_dialog_log, viewGroup);
        xk1.z(inflate, "inflater.inflate(R.layou…kr_dialog_log, container)");
        return inflate;
    }
}
