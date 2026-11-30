package a;

import android.os.Build;
import com.omarea.Scene;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ch1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ List h;
    public final /* synthetic */ kh1 i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch1(List list, kh1 kh1Var, long j, kz kzVar) {
        super(2, kzVar);
        this.h = list;
        this.i = kh1Var;
        this.j = j;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ch1(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ga1 ga1Var = kh1.m;
            this.g = 1;
            obj = ga1.a(ga1Var, this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        ArrayList arrayList = (ArrayList) obj;
        for (ah1 ah1Var : this.h) {
            if (arrayList.contains(ah1Var.b)) {
                ah1Var.f23a = this.j;
            } else {
                ga1 ga1Var2 = kh1.m;
                kh1 kh1Var = this.i;
                kh1Var.getClass();
                if (kh1Var.b.d(ah1Var.b).freeze) {
                    fq fqVar = Scene.e;
                    boolean t = nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28);
                    ga1 ga1Var3 = kh1.m;
                    if (t) {
                        ga1.s(ah1Var.b);
                    } else {
                        ga1.e(ah1Var.b);
                    }
                }
                kh1Var.e.remove(ah1Var);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ch1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
