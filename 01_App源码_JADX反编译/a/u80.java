package a;

import android.app.AlertDialog;
import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u80 {

    /* renamed from: a, reason: collision with root package name */
    public final AlertDialog f609a;
    public final ArrayList b;
    public final Context c;
    public boolean d;

    public u80(AlertDialog alertDialog) {
        xk1.A(alertDialog, "d");
        this.f609a = alertDialog;
        this.b = new ArrayList();
        int i = w80.f674a;
        alertDialog.setOnDismissListener(new o80(1, this));
        Context context = alertDialog.getContext();
        xk1.z(context, "dialog.context");
        this.c = context;
        this.d = true;
    }

    public final void a() {
        try {
            this.f609a.dismiss();
        } catch (Exception unused) {
        }
    }

    public final void b(boolean z) {
        this.d = z;
        this.f609a.setCancelable(z);
    }
}
