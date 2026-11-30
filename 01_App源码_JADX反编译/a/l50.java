package a;

import android.view.View;
import android.widget.EditText;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final /* synthetic */ class l50 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ EditText d;

    public /* synthetic */ l50(EditText editText, int i) {
        this.c = i;
        this.d = editText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.c;
        EditText editText = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                editText.setText((CharSequence) null);
                break;
            case 1:
                int i2 = a90.y0;
                editText.setText((CharSequence) null);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                editText.setText((CharSequence) null);
                break;
            default:
                int i3 = f90.u0;
                editText.setText((CharSequence) null);
                break;
        }
    }
}
