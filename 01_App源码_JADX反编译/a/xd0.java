package a;

import android.text.Editable;

/* loaded from: classes.dex */
public final class xd0 extends ro1 {
    public final /* synthetic */ zd0 c;

    public xd0(zd0 zd0Var) {
        this.c = zd0Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.c.b().a();
    }

    @Override // a.ro1, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.c.b().b();
    }
}
