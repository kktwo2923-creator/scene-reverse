package a;

import com.omarea.model.FpsWatchSession;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class f81 extends tx0 implements wr0 {
    public final /* synthetic */ ArrayList A;
    public final /* synthetic */ List B;
    public final /* synthetic */ List d;
    public final /* synthetic */ long e;
    public final /* synthetic */ h81 f;
    public final /* synthetic */ FpsWatchSession g;
    public final /* synthetic */ a81 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ float l;
    public final /* synthetic */ double m;
    public final /* synthetic */ double n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;
    public final /* synthetic */ double q;
    public final /* synthetic */ double r;
    public final /* synthetic */ double s;
    public final /* synthetic */ float t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;
    public final /* synthetic */ hw0 x;
    public final /* synthetic */ String[] y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f81(ArrayList arrayList, long j, h81 h81Var, FpsWatchSession fpsWatchSession, a81 a81Var, String str, float f, float f2, float f3, double d, double d2, int i, int i2, double d3, double d4, double d5, float f4, float f5, float f6, float f7, hw0 hw0Var, String[] strArr, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        super(1);
        this.d = arrayList;
        this.e = j;
        this.f = h81Var;
        this.g = fpsWatchSession;
        this.h = a81Var;
        this.i = str;
        this.j = f;
        this.k = f2;
        this.l = f3;
        this.m = d;
        this.n = d2;
        this.o = i;
        this.p = i2;
        this.q = d3;
        this.r = d4;
        this.s = d5;
        this.t = f4;
        this.u = f5;
        this.v = f6;
        this.w = f7;
        this.x = hw0Var;
        this.y = strArr;
        this.z = arrayList2;
        this.A = arrayList3;
        this.B = arrayList4;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        xw0 xw0Var = (xw0) obj;
        xk1.A(xw0Var, "$this$$receiver");
        d81 d81Var = new d81(this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x);
        xw0 xw0Var2 = new xw0();
        d81Var.i(xw0Var2);
        xw0Var.o(xw0Var2, "session");
        ef1 ef1Var = new ef1(this.y, 5, this.x);
        xw0 xw0Var3 = new xw0();
        ef1Var.i(xw0Var3);
        xw0Var.o(xw0Var3, "data");
        List list = this.d;
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                xk1.A1();
                throw null;
            }
            e81 e81Var = new e81(this.z, i, this.A, this.B);
            xw0 xw0Var4 = new xw0();
            e81Var.i(xw0Var4);
            arrayList.add(xw0Var4);
            i = i2;
        }
        xw0Var.v("threads", arrayList);
        return ur1.f627a;
    }
}
