package a;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class rl implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rl(Object obj, int i, Object obj2) {
        this.c = i;
        this.e = obj;
        this.d = obj2;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        int i2 = this.c;
        Object obj = this.e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                sl slVar = (sl) obj;
                DialogInterface.OnClickListener onClickListener = slVar.h;
                vl vlVar = (vl) this.d;
                onClickListener.onClick(vlVar.b, i);
                if (!slVar.i) {
                    vlVar.b.dismiss();
                    break;
                }
                break;
            default:
                ko koVar = (ko) obj;
                koVar.I.setSelection(i);
                no noVar = koVar.I;
                if (noVar.getOnItemClickListener() != null) {
                    noVar.performItemClick(view, i, koVar.F.getItemId(i));
                }
                koVar.dismiss();
                break;
        }
    }
}
