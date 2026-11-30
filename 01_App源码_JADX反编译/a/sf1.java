package a;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class sf1 implements Iterable {
    public of1 c;
    public of1 d;
    public final WeakHashMap e = new WeakHashMap();
    public int f = 0;

    public of1 a(Object obj) {
        of1 of1Var = this.c;
        while (of1Var != null && !of1Var.c.equals(obj)) {
            of1Var = of1Var.e;
        }
        return of1Var;
    }

    public Object b(Object obj) {
        of1 a2 = a(obj);
        if (a2 == null) {
            return null;
        }
        this.f--;
        WeakHashMap weakHashMap = this.e;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((rf1) it.next()).a(a2);
            }
        }
        of1 of1Var = a2.f;
        if (of1Var != null) {
            of1Var.e = a2.e;
        } else {
            this.c = a2.e;
        }
        of1 of1Var2 = a2.e;
        if (of1Var2 != null) {
            of1Var2.f = of1Var;
        } else {
            this.d = of1Var;
        }
        a2.e = null;
        a2.f = null;
        return a2.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r3.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((a.qf1) r7).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0054, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sf1)) {
            return false;
        }
        sf1 sf1Var = (sf1) obj;
        if (this.f != sf1Var.f) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = sf1Var.iterator();
        while (true) {
            qf1 qf1Var = (qf1) it;
            if (!qf1Var.hasNext()) {
                break;
            }
            qf1 qf1Var2 = (qf1) it2;
            if (!qf1Var2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) qf1Var.next();
            Object next = qf1Var2.next();
            if ((entry != null || next == null) && (entry == null || entry.equals(next))) {
            }
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            qf1 qf1Var = (qf1) it;
            if (!qf1Var.hasNext()) {
                return i;
            }
            i += ((Map.Entry) qf1Var.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        nf1 nf1Var = new nf1(this.c, this.d, 0);
        this.e.put(nf1Var, Boolean.FALSE);
        return nf1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            qf1 qf1Var = (qf1) it;
            if (!qf1Var.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) qf1Var.next()).toString());
            if (qf1Var.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
