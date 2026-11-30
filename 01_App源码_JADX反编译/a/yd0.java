package a;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes.dex */
public final class yd0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zd0 f741a;

    public yd0(zd0 zd0Var) {
        this.f741a = zd0Var;
    }

    public final void a(TextInputLayout textInputLayout) {
        zd0 zd0Var = this.f741a;
        if (zd0Var.u == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = zd0Var.u;
        xd0 xd0Var = zd0Var.x;
        if (editText != null) {
            editText.removeTextChangedListener(xd0Var);
            if (zd0Var.u.getOnFocusChangeListener() == zd0Var.b().e()) {
                zd0Var.u.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        zd0Var.u = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(xd0Var);
        }
        zd0Var.b().m(zd0Var.u);
        zd0Var.i(zd0Var.b());
    }
}
