package a;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class dj1 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public /* synthetic */ dj1(View view, int i) {
        this.c = i;
        this.d = view;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        int i2 = this.c;
        View view2 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((SearchView) view2).p(i);
                break;
            default:
                k11 k11Var = (k11) view2;
                if (i < 0) {
                    uz0 uz0Var = k11Var.g;
                    item = !uz0Var.B.isShowing() ? null : uz0Var.e.getSelectedItem();
                } else {
                    item = k11Var.getAdapter().getItem(i);
                }
                k11 k11Var2 = (k11) view2;
                k11.a(k11Var2, item);
                AdapterView.OnItemClickListener onItemClickListener = k11Var2.getOnItemClickListener();
                uz0 uz0Var2 = k11Var2.g;
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = uz0Var2.B.isShowing() ? uz0Var2.e.getSelectedView() : null;
                        i = !uz0Var2.B.isShowing() ? -1 : uz0Var2.e.getSelectedItemPosition();
                        j = !uz0Var2.B.isShowing() ? Long.MIN_VALUE : uz0Var2.e.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(uz0Var2.e, view, i, j);
                }
                uz0Var2.dismiss();
                break;
        }
    }
}
