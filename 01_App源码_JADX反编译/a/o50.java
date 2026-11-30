package a;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.Filterable;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class o50 implements TextWatcher {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o50(Object obj, int i, Object obj2) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String str;
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (editable != null) {
                    ((View) obj).setVisibility(editable.length() > 0 ? 0 : 8);
                    break;
                }
                break;
            default:
                if (editable == null || (str = editable.toString()) == null) {
                    str = "";
                }
                ed1 ed1Var = (ed1) obj;
                if (!xk1.g(str, ed1Var.c)) {
                    ed1Var.c = str;
                    ((vl0) this.e).setValue(str);
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Adapter adapter = ((AbsListView) this.e).getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type android.widget.Filterable");
                ((Filterable) adapter).getFilter().filter(charSequence == null ? "" : charSequence.toString());
                break;
        }
    }
}
