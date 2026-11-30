package a;

import android.app.Dialog;
import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class h80 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ k80 c;

    public h80(k80 k80Var) {
        this.c = k80Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        k80 k80Var = this.c;
        Dialog dialog = k80Var.h0;
        if (dialog != null) {
            k80Var.onCancel(dialog);
        }
    }
}
