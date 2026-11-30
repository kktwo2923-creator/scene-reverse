package a;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class hm0 implements TextWatcher {
    public final /* synthetic */ ad1 c;
    public final /* synthetic */ vl0 d;
    public final /* synthetic */ EditText e;

    public hm0(ad1 ad1Var, u71 u71Var, EditText editText) {
        this.c = ad1Var;
        this.d = u71Var;
        this.e = editText;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String str;
        ad1 ad1Var = this.c;
        if (editable == null || (str = editable.toString()) == null) {
            str = "";
        }
        try {
            double parseDouble = Double.parseDouble(str);
            ad1Var.c = parseDouble;
            this.d.setValue(Double.valueOf(parseDouble));
        } catch (Exception unused) {
            this.e.setText(String.valueOf(ad1Var.c));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
