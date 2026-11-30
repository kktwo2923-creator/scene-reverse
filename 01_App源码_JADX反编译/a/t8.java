package a;

import com.omarea.vtools.activities.ActivityFiles;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t8 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ v80 i;
    public final /* synthetic */ ActivityFiles j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ArrayList arrayList, v80 v80Var, ActivityFiles activityFiles, kz kzVar) {
        super(2, kzVar);
        this.h = arrayList;
        this.i = v80Var;
        this.j = activityFiles;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new t8(this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : this.h) {
                if (!mz.j((String) obj2)) {
                    arrayList.add(obj2);
                }
            }
            j40 j40Var = za0.f763a;
            y01 y01Var = a11.f10a;
            s8 s8Var = new s8(this.i, arrayList, this.j, null);
            this.g = 1;
            if (q30.L1(y01Var, s8Var, this) == m00Var) {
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
        return ((t8) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
