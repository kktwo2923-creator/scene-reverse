package a;

/* loaded from: classes.dex */
public final class c81 extends tx0 implements wr0 {
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ double g;
    public final /* synthetic */ double h;
    public final /* synthetic */ int i;
    public final /* synthetic */ int j;
    public final /* synthetic */ double k;
    public final /* synthetic */ double l;
    public final /* synthetic */ double m;
    public final /* synthetic */ float n;
    public final /* synthetic */ float o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ hw0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c81(float f, float f2, float f3, double d, double d2, int i, int i2, double d3, double d4, double d5, float f4, float f5, float f6, float f7, hw0 hw0Var) {
        super(1);
        this.d = f;
        this.e = f2;
        this.f = f3;
        this.g = d;
        this.h = d2;
        this.i = i;
        this.j = i2;
        this.k = d3;
        this.l = d4;
        this.m = d5;
        this.n = f4;
        this.o = f5;
        this.p = f6;
        this.q = f7;
        this.r = hw0Var;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        xw0Var.o(Float.valueOf(this.d), "fpsMax");
        xw0Var.o(Float.valueOf(this.e), "fpsMin");
        xw0Var.o(Float.valueOf(this.f), "fpsAvg");
        xw0Var.o(Double.valueOf(this.g), "fpsVariance");
        xw0Var.o(Double.valueOf(this.h), "fpsCV");
        xw0Var.o(Integer.valueOf(this.i), "bigJank");
        xw0Var.o(Integer.valueOf(this.j), "jank");
        xw0Var.o(Double.valueOf(this.k), "powerAvg");
        xw0Var.o(Double.valueOf(this.l), "powerMin");
        xw0Var.o(Double.valueOf(this.m), "powerMax");
        xw0Var.o(Float.valueOf(this.n), "batTempMax");
        xw0Var.o(Float.valueOf(this.o), "cpuTempMax");
        xw0Var.o(Float.valueOf(this.p), "cpuTempMin");
        xw0Var.o(Float.valueOf(this.q), "cpuTempAvg");
        xw0Var.o(Integer.valueOf(this.r.f227a.size() + 1), "duration");
        return ur1.f627a;
    }
}
