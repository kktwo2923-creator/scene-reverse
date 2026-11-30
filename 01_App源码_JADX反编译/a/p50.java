package a;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.AbsListView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ListAdapter;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class p50 extends l80 {
    public static final /* synthetic */ int t0 = 0;
    public final ArrayList o0;
    public final boolean p0;
    public final m50 q0;
    public boolean r0;
    public String[] s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p50(boolean z, ArrayList arrayList, boolean z2, m50 m50Var) {
        super(R.layout.dialog_app_chooser, z);
        xk1.A(arrayList, "packages");
        this.o0 = arrayList;
        this.p0 = z2;
        this.q0 = m50Var;
        this.r0 = true;
        this.s0 = new String[0];
    }

    @Override // a.l80, a.tm0
    public final void D(View view, Bundle bundle) {
        char c;
        xk1.A(view, "view");
        super.D(view, bundle);
        AbsListView absListView = (AbsListView) view.findViewById(R.id.app_list);
        xk1.z(absListView, "absListView");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.o0;
        Iterator it = arrayList2.iterator();
        while (true) {
            c = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ sq.Z1(this.s0, ((wh) next).getPackageName())) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        Context context = absListView.getContext();
        xk1.z(context, "listVIew.context");
        boolean z = this.p0;
        absListView.setAdapter((ListAdapter) new ai(context, arrayList3, z));
        view.findViewById(R.id.btn_cancel).setOnClickListener(new mw(4, this));
        view.findViewById(R.id.btn_confirm).setOnClickListener(new zj(this, c == true ? 1 : 0, absListView));
        CompoundButton compoundButton = (CompoundButton) view.findViewById(R.id.select_all);
        int i = 8;
        int i2 = 0;
        if (compoundButton != null) {
            if (z) {
                ai aiVar = (ai) absListView.getAdapter();
                compoundButton.setVisibility(0);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList2) {
                    if (((wh) obj).getSelected()) {
                        arrayList4.add(obj);
                    }
                }
                compoundButton.setChecked(arrayList4.size() == arrayList2.size());
                compoundButton.setOnClickListener(new mw(5, aiVar));
                if (aiVar != null) {
                    aiVar.f = new n50(compoundButton, this);
                }
                if (!this.r0) {
                    compoundButton.setVisibility(8);
                }
            } else {
                compoundButton.setVisibility(8);
            }
        }
        View findViewById = view.findViewById(R.id.search_box_clear);
        EditText editText = (EditText) view.findViewById(R.id.search_box);
        editText.addTextChangedListener(new o50(findViewById, i2, absListView));
        Editable text = editText.getText();
        if (text != null && text.length() != 0) {
            i = 0;
        }
        findViewById.setVisibility(i);
        findViewById.setOnClickListener(new l50(editText, 0));
    }
}
