package a;

import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.omarea.krscript.model.ActionParamInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class o71 {

    /* renamed from: a, reason: collision with root package name */
    public final ActionParamInfo f434a;
    public final xm0 b;
    public final boolean c;
    public final ArrayList d;
    public int e;

    public o71(ActionParamInfo actionParamInfo, xm0 xm0Var) {
        View decorView;
        xk1.A(xm0Var, "context");
        this.f434a = actionParamInfo;
        this.b = xm0Var;
        Window window = xm0Var.getWindow();
        Integer valueOf = (window == null || (decorView = window.getDecorView()) == null) ? null : Integer.valueOf(decorView.getSystemUiVisibility());
        this.c = valueOf != null && (valueOf.intValue() & 8192) == 0;
        ArrayList<mj1> optionsFromShell = actionParamInfo.getOptionsFromShell();
        xk1.x(optionsFromShell);
        this.d = optionsFromShell;
        this.e = nv1.A(actionParamInfo, optionsFromShell);
    }

    public final void a(TextView textView, TextView textView2) {
        int i = this.e;
        if (i > -1) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                textView.setText(((mj1) arrayList.get(this.e)).c);
                textView2.setText(((mj1) arrayList.get(this.e)).f378a);
                return;
            }
        }
        textView.setText("");
        textView2.setText("");
    }
}
