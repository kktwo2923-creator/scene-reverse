package a;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.Serializable;

/* loaded from: classes.dex */
public final /* synthetic */ class rl0 implements TextView.OnEditorActionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f511a;
    public final /* synthetic */ vl0 b;
    public final /* synthetic */ im0 c;
    public final /* synthetic */ EditText d;
    public final /* synthetic */ Serializable e;

    public /* synthetic */ rl0(Serializable serializable, vl0 vl0Var, im0 im0Var, EditText editText, int i) {
        this.f511a = i;
        this.e = serializable;
        this.b = vl0Var;
        this.c = im0Var;
        this.d = editText;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        CharSequence text;
        String obj;
        CharSequence text2;
        String obj2;
        int i2 = this.f511a;
        String str = "";
        EditText editText = this.d;
        im0 im0Var = this.c;
        vl0 vl0Var = this.b;
        Serializable serializable = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ad1 ad1Var = (ad1) serializable;
                xk1.A(ad1Var, "$currentValue");
                xk1.A(vl0Var, "$inputHandler");
                xk1.A(im0Var, "this$0");
                xk1.A(editText, "$editText");
                if (i == 3 || i == 5 || i == 6) {
                    if (textView != null && (text = textView.getText()) != null && (obj = text.toString()) != null) {
                        str = obj;
                    }
                    try {
                        double parseDouble = Double.parseDouble(str);
                        ad1Var.c = parseDouble;
                        vl0Var.setValue(Double.valueOf(parseDouble));
                        if (i != 3) {
                            Object systemService = editText.getContext().getSystemService("input_method");
                            xk1.y(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                            editText.clearFocus();
                            break;
                        }
                    } catch (Exception unused) {
                        editText.setText(String.valueOf(ad1Var.c));
                        break;
                    }
                }
                break;
            default:
                ed1 ed1Var = (ed1) serializable;
                xk1.A(ed1Var, "$currentValue");
                xk1.A(vl0Var, "$inputHandler");
                xk1.A(im0Var, "this$0");
                xk1.A(editText, "$editText");
                if (i == 3 || i == 5 || i == 6) {
                    if (textView != null && (text2 = textView.getText()) != null && (obj2 = text2.toString()) != null) {
                        str = obj2;
                    }
                    ed1Var.c = str;
                    vl0Var.setValue(str);
                    if (i != 3) {
                        Object systemService2 = editText.getContext().getSystemService("input_method");
                        xk1.y(systemService2, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService2).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                        editText.clearFocus();
                        break;
                    }
                }
                break;
        }
        return true;
        return true;
    }
}
