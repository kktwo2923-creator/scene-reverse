package a;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public abstract class ux extends Dialog implements ly0, f61 {
    public androidx.lifecycle.a c;
    public final androidx.activity.a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux(Context context, int i) {
        super(context, i);
        xk1.A(context, "context");
        this.d = new androidx.activity.a(new lx(1, this));
    }

    public static void a(ux uxVar) {
        xk1.A(uxVar, "this$0");
        super.onBackPressed();
    }

    public final androidx.lifecycle.a b() {
        androidx.lifecycle.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        androidx.lifecycle.a aVar2 = new androidx.lifecycle.a(this);
        this.c = aVar2;
        return aVar2;
    }

    @Override // a.ly0
    public final fy0 getLifecycle() {
        return b();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.d.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            androidx.activity.a aVar = this.d;
            aVar.e = onBackInvokedDispatcher;
            aVar.c();
        }
        b().e(dy0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        b().e(dy0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        b().e(dy0.ON_DESTROY);
        this.c = null;
        super.onStop();
    }
}
