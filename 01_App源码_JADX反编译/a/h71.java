package a;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class h71 implements TextWatcher {
    public final /* synthetic */ c71 c;
    public final /* synthetic */ EditText d;
    public final /* synthetic */ ImageView e;
    public final /* synthetic */ View f;

    public h71(c71 c71Var, EditText editText, ImageView imageView, View view) {
        this.c = c71Var;
        this.d = editText;
        this.e = imageView;
        this.f = view;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        xk1.z(this.d, "textView");
        ImageView imageView = this.e;
        xk1.z(imageView, "invalidView");
        View view = this.f;
        xk1.z(view, "preview");
        xk1.x(editable);
        String obj = editable.toString();
        this.c.getClass();
        c71.d(imageView, view, obj);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
