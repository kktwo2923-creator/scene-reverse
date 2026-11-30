package a;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class i80 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ k80 c;

    public i80(k80 k80Var) {
        this.c = k80Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        k80 k80Var = this.c;
        Dialog dialog = k80Var.h0;
        if (dialog != null) {
            k80Var.onDismiss(dialog);
        }
    }
}
