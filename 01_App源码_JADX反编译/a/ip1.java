package a;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class ip1 {
    public String b;

    /* renamed from: a, reason: collision with root package name */
    public int f254a = 1;
    public final HashMap c = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable a(int i, kz kzVar) {
        gp1 gp1Var;
        int i2;
        ip1 ip1Var;
        String str;
        if (kzVar instanceof gp1) {
            gp1Var = (gp1) kzVar;
            int i3 = gp1Var.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gp1Var.j = i3 - Integer.MIN_VALUE;
                Object obj = gp1Var.h;
                m00 m00Var = m00.c;
                i2 = gp1Var.j;
                if (i2 != 0) {
                    xk1.B1(obj);
                    String str2 = this.b;
                    if (str2 != null) {
                        f30 f30Var = f30.f142a;
                        gp1Var.f = this;
                        gp1Var.g = i;
                        gp1Var.j = 1;
                        obj = f30.s(2000L, "get-threads", "pkg:".concat(str2));
                        if (obj == null) {
                            obj = "";
                        }
                        if (obj == m00Var) {
                            return m00Var;
                        }
                        ip1Var = this;
                        str = (String) obj;
                    } else {
                        f30 f30Var2 = f30.f142a;
                        int i4 = this.f254a;
                        gp1Var.f = this;
                        gp1Var.g = i;
                        gp1Var.j = 2;
                        obj = f30.s(2000L, "get-threads", String.valueOf(i4));
                        if (obj == null) {
                            obj = "";
                        }
                        if (obj == m00Var) {
                            return m00Var;
                        }
                        ip1Var = this;
                        str = (String) obj;
                    }
                } else if (i2 == 1) {
                    i = gp1Var.g;
                    ip1Var = gp1Var.f;
                    xk1.B1(obj);
                    str = (String) obj;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = gp1Var.g;
                    ip1Var = gp1Var.f;
                    xk1.B1(obj);
                    str = (String) obj;
                }
                return ip1Var.b(str, i);
            }
        }
        gp1Var = new gp1(this, kzVar);
        Object obj2 = gp1Var.h;
        m00 m00Var2 = m00.c;
        i2 = gp1Var.j;
        if (i2 != 0) {
        }
        return ip1Var.b(str, i);
    }

    public final ArrayList b(String str, int i) {
        xk1.A(str, "threadsArr");
        ArrayList arrayList = new ArrayList();
        List w2 = am1.w2(str, new String[]{"\n"}, 0, 6);
        int size = w2.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = (String) w2.get(i2);
            if (str2.length() == 0) {
                break;
            }
            List w22 = am1.w2(str2, new String[]{"|"}, 0, 6);
            if (w22.size() == 10) {
                double parseDouble = ((int) (Double.parseDouble((String) w22.get(4)) * 10)) / 10.0d;
                if (i2 > i || (i2 > 14 && parseDouble < 0.1d)) {
                    break;
                }
                ep1 ep1Var = new ep1();
                ep1Var.f135a = Integer.parseInt((String) w22.get(0));
                String str3 = (String) w22.get(1);
                xk1.A(str3, "<set-?>");
                ep1Var.j = str3;
                String str4 = (String) w22.get(2);
                xk1.A(str4, "<set-?>");
                ep1Var.c = str4;
                ep1Var.d = Integer.parseInt((String) w22.get(3));
                ep1Var.i = parseDouble;
                ep1Var.e = Long.parseLong((String) w22.get(5));
                ep1Var.f = Long.parseLong((String) w22.get(6));
                ep1Var.g = Long.parseLong((String) w22.get(7));
                ep1Var.h = Long.parseLong((String) w22.get(8));
                ep1Var.k = Long.parseLong((String) w22.get(9));
                HashMap hashMap = this.c;
                ep1 ep1Var2 = (ep1) hashMap.get(Integer.valueOf(ep1Var.f135a));
                if (ep1Var2 != null && ep1Var2.k == ep1Var.k) {
                    String str5 = ep1Var2.j;
                    if (str5 == null) {
                        xk1.C1("comm");
                        throw null;
                    }
                    ep1Var.j = str5;
                }
                hashMap.put(Integer.valueOf(ep1Var.f135a), ep1Var);
                arrayList.add(ep1Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(kz kzVar) {
        hp1 hp1Var;
        int i;
        ip1 ip1Var;
        if (kzVar instanceof hp1) {
            hp1Var = (hp1) kzVar;
            int i2 = hp1Var.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hp1Var.i = i2 - Integer.MIN_VALUE;
                Object obj = hp1Var.g;
                m00 m00Var = m00.c;
                i = hp1Var.i;
                if (i != 0) {
                    xk1.B1(obj);
                    f30 f30Var = f30.f142a;
                    hp1Var.f = this;
                    hp1Var.i = 1;
                    String s = f30.s(2000L, "get-threads", String.valueOf(65536));
                    if (s == null) {
                        s = "";
                    }
                    if (s == m00Var) {
                        return m00Var;
                    }
                    ip1Var = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ip1Var = hp1Var.f;
                    xk1.B1(obj);
                }
                ip1Var.c.clear();
                return ur1.f627a;
            }
        }
        hp1Var = new hp1(this, kzVar);
        Object obj2 = hp1Var.g;
        m00 m00Var2 = m00.c;
        i = hp1Var.i;
        if (i != 0) {
        }
        ip1Var.c.clear();
        return ur1.f627a;
    }
}
