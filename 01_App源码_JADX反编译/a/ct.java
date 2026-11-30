package a;

import android.os.Build;
import com.omarea.Scene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ct extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ArrayList h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct(ArrayList arrayList, kz kzVar) {
        super(2, kzVar);
        this.h = arrayList;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ct(this.h, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        List list;
        Iterator it;
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            kh1 kh1Var = kh1.p;
            if (kh1Var == null) {
                list = null;
                fq fqVar = Scene.e;
                boolean z = nv1.E().getBoolean("freeze_suspend", Build.VERSION.SDK_INT >= 28);
                it = this.h.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (list == null || !list.contains(str)) {
                        if (z) {
                            ga1 ga1Var = kh1.m;
                            xk1.z(str, "item");
                            ga1.s(str);
                        } else {
                            ga1 ga1Var2 = kh1.m;
                            xk1.z(str, "item");
                            ga1.e(str);
                        }
                    }
                }
                return ur1.f627a;
            }
            this.g = 1;
            obj = kh1Var.f(this);
            if (obj == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        list = (List) obj;
        fq fqVar2 = Scene.e;
        boolean z2 = nv1.E().getBoolean("freeze_suspend", Build.VERSION.SDK_INT >= 28);
        it = this.h.iterator();
        while (it.hasNext()) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((ct) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
