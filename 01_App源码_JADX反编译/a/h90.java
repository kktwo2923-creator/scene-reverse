package a;

import android.text.SpannableString;
import android.view.ViewParent;
import android.widget.ScrollView;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class h90 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ j90 d;
    public final /* synthetic */ SpannableString e;

    public /* synthetic */ h90(j90 j90Var, SpannableString spannableString, int i) {
        this.c = i;
        this.d = j90Var;
        this.e = spannableString;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        SpannableString spannableString = this.e;
        j90 j90Var = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(j90Var, "this$0");
                TextView textView = j90Var.b;
                textView.append(spannableString);
                ViewParent parent = textView.getParent();
                xk1.y(parent, "null cannot be cast to non-null type android.widget.ScrollView");
                ((ScrollView) parent).fullScroll(130);
                break;
            default:
                xk1.A(j90Var, "this$0");
                xk1.A(spannableString, "$spannableString");
                TextView textView2 = j90Var.b;
                textView2.append(spannableString);
                ViewParent parent2 = textView2.getParent();
                xk1.y(parent2, "null cannot be cast to non-null type android.widget.ScrollView");
                ((ScrollView) parent2).fullScroll(130);
                break;
        }
    }
}
