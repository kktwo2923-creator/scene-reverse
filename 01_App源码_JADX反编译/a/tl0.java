package a;

import android.view.View;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class tl0 implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f589a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tl0(Object obj, int i, Object obj2) {
        this.f589a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        int i = this.f589a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ed1 ed1Var = (ed1) obj2;
                vl0 vl0Var = (vl0) obj;
                xk1.A(ed1Var, "$currentValue");
                xk1.A(vl0Var, "$inputHandler");
                xk1.y(view, "null cannot be cast to non-null type android.widget.TextView");
                CharSequence text = ((TextView) view).getText();
                if (text == null || (str = text.toString()) == null) {
                    str = "";
                }
                if (!xk1.g(str, ed1Var.c)) {
                    ed1Var.c = str;
                    vl0Var.setValue(str);
                    break;
                }
                break;
            default:
                hm1 hm1Var = (hm1) obj2;
                TextView textView = (TextView) obj;
                xk1.A(hm1Var, "this$0");
                if (!z) {
                    hm1Var.j(textView.getText().toString());
                    break;
                }
                break;
        }
    }
}
