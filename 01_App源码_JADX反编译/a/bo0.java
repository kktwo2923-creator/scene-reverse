package a;

/* loaded from: classes.dex */
public final class bo0 extends tx0 implements lr0 {
    public final /* synthetic */ long d;
    public final /* synthetic */ i21 e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Long g;
    public final /* synthetic */ do0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo0(long j, i21 i21Var, long j2, Long l, do0 do0Var) {
        super(0);
        this.d = j;
        this.e = i21Var;
        this.f = j2;
        this.g = l;
        this.h = do0Var;
    }

    @Override // a.lr0
    public final Object b() {
        i21 i21Var = this.e;
        long j = i21Var.d;
        long j2 = this.d;
        long j3 = this.f;
        Long l = this.g;
        long longValue = (((((j + j2) - j3) - (i21Var.e / 1024)) - l.longValue()) * 100) / j2;
        int i = w80.f674a;
        nv1.G(this.h.M(), "Memory Stat", xk1.L1("\n                                    |Used(Actual) =\n                                    |(\n                                    |   MemTotal + SwapTotal\n                                    |    - MemAvailable\n                                    |    - SwapFree\n                                    |    - ZramMemUsed\n                                    |) / MemTotal\n                                    |\n                                    |(\n                                    |   " + j2 + " + " + i21Var.d + "\n                                    |    - " + j3 + "\n                                    |    - " + (i21Var.e / 1024) + "\n                                    |    - " + l + "\n                                    |) / " + j2 + " = " + longValue + "%\n                                    |"), null);
        return ur1.f627a;
    }
}
