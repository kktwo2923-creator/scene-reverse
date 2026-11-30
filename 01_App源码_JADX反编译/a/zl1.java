package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public final class zl1 extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl1(Object obj, boolean z, int i) {
        super(2);
        this.d = i;
        this.f = obj;
        this.e = z;
    }

    public final y61 a(int i, CharSequence charSequence) {
        Object obj;
        y61 y61Var;
        Object obj2;
        int i2 = this.d;
        Object obj3 = this.f;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(charSequence, "$this$$receiver");
                int k2 = am1.k2(i, charSequence, this.e, (char[]) obj3);
                if (k2 < 0) {
                    return null;
                }
                return new y61(Integer.valueOf(k2), 1);
            default:
                xk1.A(charSequence, "$this$$receiver");
                List list = (List) obj3;
                boolean z = this.e;
                if (z || list.size() != 1) {
                    if (i < 0) {
                        i = 0;
                    }
                    qv0 qv0Var = new qv0(i, charSequence.length(), 1);
                    boolean z2 = charSequence instanceof String;
                    int i3 = qv0Var.e;
                    int i4 = qv0Var.d;
                    if (z2) {
                        if ((i3 > 0 && i <= i4) || (i3 < 0 && i4 <= i)) {
                            while (true) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj2 = it.next();
                                        String str = (String) obj2;
                                        if (am1.r2(0, i, str.length(), str, (String) charSequence, z)) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                String str2 = (String) obj2;
                                if (str2 != null) {
                                    y61Var = new y61(Integer.valueOf(i), str2);
                                } else if (i != i4) {
                                    i += i3;
                                }
                            }
                        }
                        y61Var = null;
                    } else {
                        if ((i3 > 0 && i <= i4) || (i3 < 0 && i4 <= i)) {
                            while (true) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj = it2.next();
                                        String str3 = (String) obj;
                                        if (am1.s2(str3, 0, charSequence, i, str3.length(), z)) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                String str4 = (String) obj;
                                if (str4 != null) {
                                    y61Var = new y61(Integer.valueOf(i), str4);
                                } else if (i != i4) {
                                    i += i3;
                                }
                            }
                        }
                        y61Var = null;
                    }
                } else {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        throw new IllegalArgumentException("List has more than one element.");
                    }
                    String str5 = (String) list.get(0);
                    int j2 = am1.j2(charSequence, str5, i, false, 4);
                    if (j2 >= 0) {
                        y61Var = new y61(Integer.valueOf(j2), str5);
                    }
                    y61Var = null;
                }
                if (y61Var == null) {
                    return null;
                }
                return new y61(y61Var.c, Integer.valueOf(((String) y61Var.d).length()));
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return a(((Number) obj2).intValue(), (CharSequence) obj);
            case 1:
                return a(((Number) obj2).intValue(), (CharSequence) obj);
            default:
                return ((c00) obj).c((a00) obj2);
        }
    }
}
