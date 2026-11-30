package a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class j70 extends om1 implements as0 {
    public Object g;
    public ArrayList h;
    public Iterator i;
    public y61 j;
    public int k;
    public final /* synthetic */ a80 l;
    public final /* synthetic */ List m;
    public final /* synthetic */ String n;
    public final /* synthetic */ v80 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j70(a80 a80Var, List list, String str, v80 v80Var, kz kzVar) {
        super(2, kzVar);
        this.l = a80Var;
        this.m = list;
        this.n = str;
        this.o = v80Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new j70(this.l, this.m, this.n, this.o, kzVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00d0 -> B:14:0x00d6). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Object a2;
        f70 f70Var;
        Object L1;
        xe1 xe1Var;
        xe1 xe1Var2;
        ArrayList arrayList;
        Iterator it;
        j70 j70Var;
        m00 m00Var = m00.c;
        int i = this.k;
        ur1 ur1Var = ur1.f627a;
        a80 a80Var = this.l;
        if (i == 0) {
            xk1.B1(obj);
            this.k = 1;
            a2 = a80.a(a80Var, this.m, this.n, this);
            if (a2 == m00Var) {
                return m00Var;
            }
        } else if (i == 1) {
            xk1.B1(obj);
            a2 = obj;
        } else {
            if (i == 2) {
                xk1.B1(obj);
            }
            if (i == 3) {
                f70Var = (f70) this.g;
                xk1.B1(obj);
                L1 = obj;
                xe1Var = (xe1) L1;
                if (xe1Var != null) {
                    return ur1Var;
                }
                xe1Var2 = xe1Var;
                arrayList = new ArrayList();
                it = f70Var.b.iterator();
                j70Var = this;
                if (it.hasNext()) {
                }
            } else {
                if (i != 4) {
                    if (i == 5) {
                        xk1.B1(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y61 y61Var = this.j;
                Iterator it2 = this.i;
                ArrayList arrayList2 = this.h;
                xe1Var2 = (xe1) this.g;
                xk1.B1(obj);
                Object g = obj;
                arrayList = arrayList2;
                Iterator it3 = it2;
                j70 j70Var2 = this;
                if (!((Boolean) g).booleanValue()) {
                    arrayList.add(y61Var.c);
                }
                j70Var = j70Var2;
                it = it3;
                if (it.hasNext()) {
                    y61 y61Var2 = (y61) it.next();
                    String str = (String) y61Var2.c;
                    String str2 = (String) y61Var2.d;
                    j70Var.g = xe1Var2;
                    j70Var.h = arrayList;
                    j70Var.i = it;
                    j70Var.j = y61Var2;
                    j70Var.k = 4;
                    g = mz.g(str, str2, xe1Var2, j70Var, 8);
                    if (g == m00Var) {
                        return m00Var;
                    }
                    Iterator it4 = it;
                    j70Var2 = j70Var;
                    y61Var = y61Var2;
                    it3 = it4;
                    if (!((Boolean) g).booleanValue()) {
                    }
                    j70Var = j70Var2;
                    it = it3;
                    if (it.hasNext()) {
                        j40 j40Var = za0.f763a;
                        y01 y01Var = a11.f10a;
                        h70 h70Var = new h70(j70Var.o, j70Var.l, j70Var.n, arrayList, null);
                        j70Var.g = null;
                        j70Var.h = null;
                        j70Var.i = null;
                        j70Var.j = null;
                        j70Var.k = 5;
                        return q30.L1(y01Var, h70Var, j70Var) == m00Var ? m00Var : ur1Var;
                    }
                }
            }
        }
        f70Var = (f70) a2;
        if (true ^ f70Var.f146a.isEmpty()) {
            j40 j40Var2 = za0.f763a;
            y01 y01Var2 = a11.f10a;
            g70 g70Var = new g70(this.o, a80Var, f70Var, null);
            this.k = 2;
            return q30.L1(y01Var2, g70Var, this) == m00Var ? m00Var : ur1Var;
        }
        j40 j40Var3 = za0.f763a;
        y01 y01Var3 = a11.f10a;
        i70 i70Var = new i70(a80Var, null);
        this.g = f70Var;
        this.k = 3;
        L1 = q30.L1(y01Var3, i70Var, this);
        if (L1 == m00Var) {
            return m00Var;
        }
        xe1Var = (xe1) L1;
        if (xe1Var != null) {
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((j70) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
