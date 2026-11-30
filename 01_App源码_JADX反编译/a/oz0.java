package a;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class oz0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oz0(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        yb0 yb0Var;
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (i != -1 && (yb0Var = ((uz0) obj).e) != null) {
                    yb0Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).q(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
