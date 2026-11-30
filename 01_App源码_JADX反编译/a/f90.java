package a;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.List;

/* loaded from: classes.dex */
public final class f90 extends l80 {
    public static final /* synthetic */ int u0 = 0;
    public final List o0;
    public final List p0;
    public final boolean q0;
    public final e90 r0;
    public String s0;
    public final String t0;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f90() {
        this(false, r3, r3, false, null);
        ud0 ud0Var = ud0.c;
    }

    public f90(boolean z, List list, List list2, boolean z2, e90 e90Var) {
        super(list.size() > 7 ? R.layout.dialog_item_chooser : R.layout.dialog_item_chooser_small, z);
        this.o0 = list;
        this.p0 = list2;
        this.q0 = z2;
        this.r0 = e90Var;
        this.s0 = "";
        this.t0 = "";
    }

    @Override // a.l80, a.tm0
    public final void D(View view, Bundle bundle) {
        TextView textView;
        xk1.A(view, "view");
        super.D(view, bundle);
        List list = this.o0;
        if (list.isEmpty()) {
            T(false, false);
            return;
        }
        View findViewById = view.findViewById(R.id.item_list);
        xk1.z(findViewById, "absListView");
        Context context = findViewById.getContext();
        xk1.z(context, "gridView.context");
        xk1.q1(findViewById, new ck(context, list, this.p0, this.q0));
        view.findViewById(R.id.btn_cancel).setOnClickListener(new mw(9, this));
        view.findViewById(R.id.btn_confirm).setOnClickListener(new zj(this, 4, findViewById));
        CompoundButton compoundButton = (CompoundButton) view.findViewById(R.id.select_all);
        if (compoundButton != null) {
            compoundButton.setVisibility(8);
        }
        if (list.size() > 5) {
            View findViewById2 = view.findViewById(R.id.search_box_clear);
            EditText editText = (EditText) view.findViewById(R.id.search_box);
            editText.addTextChangedListener(new z80(findViewById2, findViewById, 2));
            Editable text = editText.getText();
            findViewById2.setVisibility((text == null || text.length() == 0) ? 8 : 0);
            findViewById2.setOnClickListener(new l50(editText, 3));
        }
        X();
        View view2 = this.H;
        if (view2 == null || (textView = (TextView) view2.findViewById(R.id.dialog_desc)) == null) {
            return;
        }
        String str = this.t0;
        textView.setText(str);
        textView.setVisibility(str.length() <= 0 ? 8 : 0);
    }

    public final void X() {
        TextView textView;
        View view = this.H;
        if (view == null || (textView = (TextView) view.findViewById(R.id.dialog_title)) == null) {
            return;
        }
        textView.setText(this.s0);
        textView.setVisibility(this.s0.length() > 0 ? 0 : 8);
    }
}
