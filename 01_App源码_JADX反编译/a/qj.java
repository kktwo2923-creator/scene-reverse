package a;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.files.BreadcrumbView;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final /* synthetic */ class qj implements View.OnLongClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f490a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qj(Object obj, int i, Object obj2) {
        this.f490a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f490a;
        Object obj = this.c;
        Object obj2 = this.b;
        int i2 = 1;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                wj wjVar = (wj) obj2;
                rj rjVar = (rj) obj;
                xk1.A(wjVar, "this$0");
                xk1.A(rjVar, "this$1");
                int d = rjVar.d();
                if (d != -1 && (!wjVar.l || d != 0)) {
                    File p = wjVar.p(d);
                    xk1.y(p, "null cannot be cast to non-null type java.io.File");
                    boolean exists = p.exists();
                    View view2 = rjVar.f642a;
                    if (!exists) {
                        Toast.makeText(view2.getContext(), view2.getContext().getString(R.string.file_not_found), 0).show();
                    } else if (wjVar.o && p.isDirectory()) {
                        int i3 = w80.f674a;
                        Context context = view2.getContext();
                        xk1.z(context, "holder.itemView.context");
                        String string = view2.getContext().getString(R.string.folder_select);
                        xk1.z(string, "holder.itemView.context.…g(R.string.folder_select)");
                        String absolutePath = p.getAbsolutePath();
                        xk1.z(absolutePath, "file.absolutePath");
                        nv1.j(context, string, absolutePath, new pj(p, rjVar, wjVar, i2), new nt(4));
                    }
                }
                return true;
            case 1:
                al alVar = (al) obj2;
                wk wkVar = (wk) obj;
                int i4 = wk.y;
                xk1.A(alVar, "this$0");
                xk1.A(wkVar, "this$1");
                int d2 = wkVar.d();
                if (d2 != -1 && (!alVar.t || d2 != 0)) {
                    ff1 s = alVar.s(d2);
                    String str = s.f;
                    if (str != null && str.length() != 0) {
                        s = nv1.s(str);
                    }
                    boolean z = s.e;
                    View view3 = wkVar.f642a;
                    if (!z) {
                        Toast.makeText(view3.getContext(), view3.getContext().getString(R.string.file_not_found), 0).show();
                    } else if (alVar.k != null) {
                        int i5 = w80.f674a;
                        Context context2 = view3.getContext();
                        xk1.z(context2, "holder.itemView.context");
                        String string2 = view3.getContext().getString(R.string.file_delete_selected);
                        xk1.z(string2, "holder.itemView.context.…ing.file_delete_selected)");
                        nv1.j(context2, string2, s.c, new vp(alVar, 10, s), null);
                    } else {
                        wr0 wr0Var = alVar.m;
                        if (wr0Var != null) {
                            wr0Var.i(s);
                        }
                    }
                }
                return true;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                TextView textView = (TextView) obj2;
                String str2 = (String) obj;
                int i6 = BreadcrumbView.e;
                xk1.A(textView, "$this_apply");
                xk1.A(str2, "$path");
                Object systemService = textView.getContext().getSystemService("clipboard");
                xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str2, str2));
                Toast.makeText(textView.getContext(), textView.getContext().getString(R.string.apps_op_copied) + str2, 0).show();
                return true;
            case 3:
                ml mlVar = (ml) obj2;
                ll llVar = (ll) obj;
                xk1.A(mlVar, "this$0");
                xk1.A(llVar, "$this_apply");
                Context context3 = mlVar.f;
                Object systemService2 = context3.getSystemService("clipboard");
                xk1.y(systemService2, "null cannot be cast to non-null type android.content.ClipboardManager");
                ClipboardManager clipboardManager = (ClipboardManager) systemService2;
                TextView textView2 = llVar.u;
                if (textView2 == null) {
                    xk1.C1("threadName");
                    throw null;
                }
                clipboardManager.setText(textView2.getText());
                String string3 = context3.getString(R.string.apps_op_copied);
                TextView textView3 = llVar.u;
                if (textView3 == null) {
                    xk1.C1("threadName");
                    throw null;
                }
                Toast.makeText(context3, string3 + ((Object) textView3.getText()), 1).show();
                return true;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                a80 a80Var = (a80) obj2;
                ff1 ff1Var = (ff1) obj;
                xk1.A(a80Var, "this$0");
                xk1.A(ff1Var, "$file");
                a80Var.d(ff1Var.c);
                return true;
            default:
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) obj2;
                WindowManager windowManager = (WindowManager) obj;
                uh0 uh0Var = bk0.g;
                xk1.A(layoutParams, "$params");
                xk1.A(windowManager, "$mWindowManager");
                layoutParams.flags = 1080;
                View view4 = bk0.h;
                xk1.x(view4);
                view4.setBackgroundColor(Color.argb(128, 255, 255, 255));
                windowManager.updateViewLayout(bk0.h, layoutParams);
                return true;
        }
    }
}
