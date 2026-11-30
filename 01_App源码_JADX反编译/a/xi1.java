package a;

import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class xi1 implements TextWatcher {
    public final Runnable c;
    public final Handler d = new Handler(Looper.getMainLooper());
    public long e;

    public xi1(Runnable runnable) {
        this.c = runnable;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (charSequence != null) {
            final long currentTimeMillis = System.currentTimeMillis();
            this.e = currentTimeMillis;
            this.d.postDelayed(new Runnable() { // from class: a.wi1
                @Override // java.lang.Runnable
                public final void run() {
                    xi1 xi1Var = xi1.this;
                    xk1.A(xi1Var, "this$0");
                    if (xi1Var.e == currentTimeMillis) {
                        xi1Var.c.run();
                    }
                }
            }, 300L);
        }
    }
}
