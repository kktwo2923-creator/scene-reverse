package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class jl1 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ kl1 d;
    public final /* synthetic */ ll1 e;

    public /* synthetic */ jl1(ll1 ll1Var, kl1 kl1Var, int i) {
        this.c = i;
        this.e = ll1Var;
        this.d = kl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        kl1 kl1Var = this.d;
        ll1 ll1Var = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (ll1Var.b.contains(kl1Var)) {
                    wk1.a(kl1Var.f319a, kl1Var.c.H);
                    break;
                }
                break;
            default:
                ll1Var.b.remove(kl1Var);
                ll1Var.c.remove(kl1Var);
                break;
        }
    }
}
