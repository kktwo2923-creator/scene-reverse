package a;

import com.omarea.Scene;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class pq0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ zq0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq0(zq0 zq0Var, kz kzVar) {
        super(2, kzVar);
        this.h = zq0Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new pq0(this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                fq fqVar = Scene.e;
                FutureTask futureTask = new FutureTask(new bi1(new ji1(nv1.u()), 0));
                q30.K0(q30.b(za0.b), null, new ei1(futureTask, null), 3);
                String str = (String) futureTask.get(3L, TimeUnit.SECONDS);
                String obj2 = str != null ? am1.D2(str).toString() : null;
                if (obj2 != null && obj2.length() != 0) {
                    zq0 zq0Var = this.h;
                    if (!zq0Var.C) {
                        y01 y01Var = a11.f10a;
                        oq0 oq0Var = new oq0(zq0Var, obj2, null);
                        this.g = 1;
                        if (q30.L1(y01Var, oq0Var, this) == m00Var) {
                            return m00Var;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((pq0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
