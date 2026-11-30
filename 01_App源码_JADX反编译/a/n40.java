package a;

import android.content.Context;

/* loaded from: classes.dex */
public final class n40 extends kn {
    public boolean c;
    public boolean d;
    public an0 e;

    public final an0 h(Context context) {
        if (this.d) {
            return this.e;
        }
        kl1 kl1Var = (kl1) this.f322a;
        an0 F0 = xk1.F0(context, kl1Var.c, kl1Var.f319a == 2, this.c);
        this.e = F0;
        this.d = true;
        return F0;
    }
}
