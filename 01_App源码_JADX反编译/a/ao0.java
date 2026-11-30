package a;

/* loaded from: classes.dex */
public final class ao0 extends tx0 implements lr0 {
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;
    public final /* synthetic */ do0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(long j, long j2, long j3, long j4, do0 do0Var) {
        super(0);
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = do0Var;
    }

    @Override // a.lr0
    public final Object b() {
        long j = this.d;
        long j2 = this.e;
        long j3 = this.f;
        long j4 = this.g;
        int i = w80.f674a;
        nv1.G(this.h.M(), "Memory Stat", xk1.L1("\n                                    |Used(Actual) =\n                                    |(\n                                    |   MemTotal + MemCompress.Original\n                                    |    - MemAvailable\n                                    |    - MemCompress.MemUsed\n                                    |) / MemTotal\n                                    |\n                                    |(\n                                    |   " + j + " + " + j2 + "\n                                    |    - " + j3 + "\n                                    |    - " + j4 + "\n                                    |) / " + j + " = " + (((((j + j2) - j3) - j4) * 100) / j) + "%\n                                    |"), null);
        return ur1.f627a;
    }
}
