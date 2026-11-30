package a;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class z80 implements TextWatcher {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;
    public final /* synthetic */ View e;

    public /* synthetic */ z80(View view, View view2, int i) {
        this.c = i;
        this.d = view;
        this.e = view2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i = this.c;
        View view = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (editable != null) {
                    view.setVisibility(editable.length() > 0 ? 0 : 8);
                    break;
                }
                break;
            case 1:
                if (editable != null) {
                    view.setVisibility(editable.length() > 0 ? 0 : 8);
                    break;
                }
                break;
            default:
                if (editable != null) {
                    view.setVisibility(editable.length() > 0 ? 0 : 8);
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
        int i4 = this.c;
        View view = this.e;
        switch (i4) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ListAdapter f0 = xk1.f0(view);
                xk1.y(f0, "null cannot be cast to non-null type android.widget.Filterable");
                ((Filterable) f0).getFilter().filter(charSequence != null ? charSequence.toString() : "");
                break;
            case 1:
                ListAdapter f02 = xk1.f0(view);
                xk1.y(f02, "null cannot be cast to non-null type android.widget.Filterable");
                ((Filterable) f02).getFilter().filter(charSequence != null ? charSequence.toString() : "");
                break;
            default:
                ListAdapter f03 = xk1.f0(view);
                xk1.y(f03, "null cannot be cast to non-null type android.widget.Filterable");
                ((Filterable) f03).getFilter().filter(charSequence != null ? charSequence.toString() : "");
                break;
        }
    }
}
