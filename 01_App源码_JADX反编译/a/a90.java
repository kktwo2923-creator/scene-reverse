package a;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a90 extends l80 {
    public static final /* synthetic */ int y0 = 0;
    public final List o0;
    public final boolean p0;
    public final x80 q0;
    public final int r0;
    public View s0;
    public String t0;
    public String u0;
    public boolean v0;
    public Integer w0;
    public wr0 x0;

    public a90() {
        this(false, ud0.c, false, null, 7);
    }

    public /* synthetic */ a90(boolean z, List list, boolean z2, x80 x80Var) {
        this(z, list, z2, x80Var, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a90(boolean z, List list, boolean z2, x80 x80Var, int i) {
        super(list.size() > i ? R.layout.dialog_item_chooser : R.layout.dialog_item_chooser_small, z);
        xk1.A(list, "items");
        this.o0 = list;
        this.p0 = z2;
        this.q0 = x80Var;
        this.r0 = i;
        this.t0 = "";
        this.u0 = "";
        this.v0 = true;
    }

    @Override // a.l80, a.tm0
    public final void D(View view, Bundle bundle) {
        xk1.A(view, "view");
        super.D(view, bundle);
        List list = this.o0;
        if (list.isEmpty()) {
            T(false, false);
            return;
        }
        View findViewById = view.findViewById(R.id.item_list);
        this.s0 = findViewById;
        xk1.z(findViewById, "absListView");
        Context context = findViewById.getContext();
        xk1.z(context, "gridView.context");
        ArrayList arrayList = new ArrayList(list);
        boolean z = this.p0;
        dk dkVar = new dk(context, arrayList, z);
        dkVar.j = new ef1(this, 1, findViewById);
        dkVar.k = this.x0;
        xk1.q1(findViewById, dkVar);
        view.findViewById(R.id.btn_cancel).setOnClickListener(new mw(6, this));
        view.findViewById(R.id.btn_confirm).setOnClickListener(new zj(this, 2, findViewById));
        CompoundButton compoundButton = (CompoundButton) view.findViewById(R.id.select_all);
        int i = 8;
        if (compoundButton != null) {
            if (z) {
                dk dkVar2 = (dk) xk1.f0(findViewById);
                compoundButton.setVisibility(0);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((mj1) obj).d) {
                        arrayList2.add(obj);
                    }
                }
                compoundButton.setChecked(arrayList2.size() == list.size());
                compoundButton.setOnClickListener(new mw(7, dkVar2));
                if (dkVar2 != null) {
                    dkVar2.f = new y80(compoundButton, this);
                }
            } else {
                compoundButton.setVisibility(8);
            }
        }
        if (list.size() <= this.r0 || list.size() <= 10) {
            view.findViewById(R.id.search_bar).setVisibility(8);
        } else {
            View findViewById2 = view.findViewById(R.id.search_box_clear);
            EditText editText = (EditText) view.findViewById(R.id.search_box);
            editText.addTextChangedListener(new z80(findViewById2, findViewById, r1));
            Editable text = editText.getText();
            if (text != null && text.length() != 0) {
                i = 0;
            }
            findViewById2.setVisibility(i);
            findViewById2.setOnClickListener(new l50(editText, 1));
            View findViewById3 = view.findViewById(R.id.search_bar);
            Integer num = this.w0;
            findViewById3.setVisibility(num != null ? num.intValue() : 0);
        }
        View view2 = this.H;
        if (view2 != null) {
            view2.post(new lx(11, this));
        }
        Z();
        Y();
    }

    public final void X(View view) {
        ListAdapter f0 = xk1.f0(view);
        xk1.y(f0, "null cannot be cast to non-null type com.omarea.common.ui.AdapterItemChooser");
        dk dkVar = (dk) f0;
        ArrayList a2 = dkVar.a();
        ArrayList arrayList = dkVar.d;
        ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Boolean.valueOf(((mj1) it.next()).d));
        }
        boolean[] N2 = ww.N2(arrayList2);
        x80 x80Var = this.q0;
        if (x80Var != null) {
            x80Var.a(a2, N2);
        }
        T(false, false);
    }

    public final void Y() {
        TextView textView;
        View view = this.H;
        if (view == null || (textView = (TextView) view.findViewById(R.id.dialog_desc)) == null) {
            return;
        }
        textView.setText(this.u0);
        textView.setVisibility(this.u0.length() > 0 ? 0 : 8);
    }

    public final void Z() {
        TextView textView;
        View view = this.H;
        if (view == null || (textView = (TextView) view.findViewById(R.id.dialog_title)) == null) {
            return;
        }
        textView.setText(this.t0);
        textView.setVisibility(this.t0.length() > 0 ? 0 : 8);
    }
}
