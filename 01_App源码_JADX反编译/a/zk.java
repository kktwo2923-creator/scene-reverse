package a;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class zk extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ff1 h;
    public final /* synthetic */ al i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(ff1 ff1Var, al alVar, kz kzVar) {
        super(2, kzVar);
        this.h = ff1Var;
        this.i = alVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new zk(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ff1 ff1Var = this.h;
            ff1 s = nv1.s(ff1Var.a());
            String str = s.c;
            boolean z = s.e;
            al alVar = this.i;
            alVar.t = z && (alVar.v || !am1.z2(alVar.u, str) || alVar.u.length() <= str.length());
            if (ff1Var.e) {
                t01 t01Var = alVar.z;
                ArrayList arrayList = (ArrayList) t01Var.a(ff1Var.c);
                if (arrayList == null) {
                    String str2 = alVar.p;
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList = ff1Var.b(str2, alVar.f == 2);
                }
                alVar.A(arrayList);
                alVar.g = arrayList;
                if (alVar.f == 2) {
                    t01Var.b(ff1Var.c, arrayList);
                }
            }
            alVar.n = ff1Var;
            alVar.p();
            y01 y01Var = a11.f10a;
            yk ykVar = new yk(ff1Var, alVar, null);
            this.g = 1;
            if (q30.L1(y01Var, ykVar, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((zk) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
