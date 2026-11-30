package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class ih1 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ Set h;
    public final /* synthetic */ String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih1(Set set, String str, kz kzVar) {
        super(2, kzVar);
        this.h = set;
        this.i = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ih1(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            Set set = this.h;
            boolean z = !set.isEmpty();
            String str = this.i;
            if (z) {
                f30 f30Var = f30.f142a;
                int hashCode = str.hashCode();
                ArrayList arrayList = new ArrayList(sq.Y1(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add("'" + ((String) it.next()) + "'");
                }
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                this.g = 1;
                if (f30.f142a.I(hashCode, strArr, "", this) == m00Var) {
                    return m00Var;
                }
            } else {
                f30 f30Var2 = f30.f142a;
                int hashCode2 = str.hashCode();
                this.g = 2;
                if (Boolean.valueOf(!xk1.g(f30.M("shell-bg-cancel", String.valueOf(hashCode2), null), "error")) == m00Var) {
                    return m00Var;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ih1) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
