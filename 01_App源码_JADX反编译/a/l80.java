package a;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public abstract class l80 extends k80 {
    public final int m0;
    public final int n0;

    public l80(int i, boolean z) {
        this.m0 = i;
        this.n0 = z ? R.style.dialog_full_screen_dark : R.style.dialog_full_screen_light;
    }

    @Override // a.tm0
    public void D(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        xk1.A(view, "view");
        xm0 d = d();
        if (d != null && (dialog = this.h0) != null && (window = dialog.getWindow()) != null) {
            int i = w80.f674a;
            nv1.R(window, d);
        }
        int i2 = w80.f674a;
        nv1.c(view);
    }

    @Override // a.k80
    public final Dialog U() {
        xm0 L = L();
        int i = this.n0;
        if (i == 0) {
            i = R.style.dialog_full_screen_light;
        }
        return new Dialog(L, i);
    }

    @Override // a.k80, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        xk1.A(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        if (d() != null) {
            int i = w80.f674a;
        }
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(this.m0, viewGroup);
        xk1.z(inflate, "inflater.inflate(layout, container)");
        return inflate;
    }
}
