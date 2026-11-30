package a;

import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final class zc0 extends xk1 {
    public final /* synthetic */ xk1 E;
    public final /* synthetic */ ThreadPoolExecutor F;

    public zc0(xk1 xk1Var, ThreadPoolExecutor threadPoolExecutor) {
        this.E = xk1Var;
        this.F = threadPoolExecutor;
    }

    @Override // a.xk1
    public final void N0(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.F;
        try {
            this.E.N0(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // a.xk1
    public final void R0(hm1 hm1Var) {
        ThreadPoolExecutor threadPoolExecutor = this.F;
        try {
            this.E.R0(hm1Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
