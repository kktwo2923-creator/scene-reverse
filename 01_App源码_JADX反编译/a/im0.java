package a;

import android.widget.EditText;

/* loaded from: classes.dex */
public final class im0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f249a;
    public boolean b;

    public /* synthetic */ im0() {
        this("keyboard");
    }

    public im0(String str) {
        xk1.A(str, "editSyncMode");
        this.f249a = str;
    }

    public final void a(EditText editText, vl0 vl0Var) {
        xk1.A(editText, "editText");
        ed1 ed1Var = new ed1();
        ed1Var.c = "";
        q30.K0(q30.b(za0.b), null, new am0(vl0Var, ed1Var, editText, null), 3);
        editText.setOnEditorActionListener(new rl0(ed1Var, vl0Var, this, editText, 1));
        int i = 0;
        editText.setOnFocusChangeListener(new tl0(ed1Var, i, vl0Var));
        if (xk1.g(this.f249a, "change")) {
            editText.addTextChangedListener(new o50(ed1Var, 1, vl0Var));
        } else {
            editText.getViewTreeObserver().addOnGlobalLayoutListener(new ul0(editText, this, new bm0(editText, ed1Var, vl0Var, i)));
        }
    }
}
