package a;

import com.omarea.Scene;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class di0 extends om1 implements as0 {
    public final /* synthetic */ gi0 g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di0(gi0 gi0Var, ArrayList arrayList, long j, long j2, kz kzVar) {
        super(2, kzVar);
        this.g = gi0Var;
        this.h = arrayList;
        this.i = j;
        this.j = j2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new di0(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        double d;
        y61 o;
        xk1.B1(obj);
        uh0 uh0Var = gi0.z;
        gi0 gi0Var = this.g;
        gi0Var.getClass();
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size < 100) {
            d = 0.0d;
        } else {
            List L2 = ww.L2(arrayList, ve1.f643a);
            int max = Math.max(size / 100, 1);
            long j = 0;
            for (int i = 0; i < max; i++) {
                j += ((Number) L2.get(i)).longValue();
            }
            d = 1.0E9d / (j / max);
        }
        h81 h81Var = gi0Var.b;
        long j2 = this.i;
        h81Var.n(j2, d);
        fq fqVar = Scene.e;
        if (nv1.E().getBoolean("auto_upload", true)) {
            long j3 = this.j;
            if (j3 >= 60000 && j3 <= 2400000 && (o = new mh1().o(h81Var.c(j2))) != null) {
                h81Var.U(j2, (String) o.c);
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        di0 di0Var = (di0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        di0Var.e(ur1Var);
        return ur1Var;
    }
}
