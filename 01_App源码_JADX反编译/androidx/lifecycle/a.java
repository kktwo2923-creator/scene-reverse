package androidx.lifecycle;

import a.at0;
import a.by0;
import a.dl1;
import a.dy0;
import a.ey0;
import a.fy0;
import a.h40;
import a.hq;
import a.jy0;
import a.ky0;
import a.ly0;
import a.mf0;
import a.my0;
import a.nf1;
import a.ny0;
import a.of1;
import a.pf1;
import a.xk1;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a extends fy0 {
    public final boolean b;
    public mf0 c;
    public ey0 d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public final ArrayList i;

    public a(ly0 ly0Var) {
        xk1.A(ly0Var, "provider");
        this.f166a = new AtomicReference();
        this.b = true;
        this.c = new mf0();
        this.d = ey0.d;
        this.i = new ArrayList();
        this.e = new WeakReference(ly0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [a.jy0] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    @Override // a.fy0
    public final void a(ky0 ky0Var) {
        ?? r2;
        ly0 ly0Var;
        xk1.A(ky0Var, "observer");
        d("addObserver");
        ey0 ey0Var = this.d;
        ey0 ey0Var2 = ey0.c;
        if (ey0Var != ey0Var2) {
            ey0Var2 = ey0.d;
        }
        my0 my0Var = new my0();
        HashMap hashMap = ny0.f426a;
        boolean z = ky0Var instanceof jy0;
        boolean z2 = ky0Var instanceof h40;
        if (z && z2) {
            r2 = new DefaultLifecycleObserverAdapter((h40) ky0Var, (jy0) ky0Var);
        } else if (z2) {
            r2 = new DefaultLifecycleObserverAdapter((h40) ky0Var, null);
        } else if (z) {
            r2 = (jy0) ky0Var;
        } else {
            Class<?> cls = ky0Var.getClass();
            if (ny0.b(cls) == 2) {
                Object obj = ny0.b.get(cls);
                xk1.x(obj);
                List list = (List) obj;
                if (list.size() == 1) {
                    ny0.a((Constructor) list.get(0), ky0Var);
                    throw null;
                }
                int size = list.size();
                at0[] at0VarArr = new at0[size];
                if (size > 0) {
                    ny0.a((Constructor) list.get(0), ky0Var);
                    throw null;
                }
                r2 = new CompositeGeneratedAdaptersObserver(at0VarArr);
            } else {
                r2 = new ReflectiveGenericLifecycleObserver(ky0Var);
            }
        }
        my0Var.b = r2;
        my0Var.f394a = ey0Var2;
        if (((my0) this.c.c(ky0Var, my0Var)) == null && (ly0Var = (ly0) this.e.get()) != null) {
            boolean z3 = this.f != 0 || this.g;
            ey0 c = c(ky0Var);
            this.f++;
            while (my0Var.f394a.compareTo(c) < 0 && this.c.g.containsKey(ky0Var)) {
                this.i.add(my0Var.f394a);
                by0 by0Var = dy0.Companion;
                ey0 ey0Var3 = my0Var.f394a;
                by0Var.getClass();
                dy0 b = by0.b(ey0Var3);
                if (b == null) {
                    throw new IllegalStateException("no event up from " + my0Var.f394a);
                }
                my0Var.a(ly0Var, b);
                ArrayList arrayList = this.i;
                arrayList.remove(arrayList.size() - 1);
                c = c(ky0Var);
            }
            if (!z3) {
                h();
            }
            this.f--;
        }
    }

    @Override // a.fy0
    public final void b(ky0 ky0Var) {
        xk1.A(ky0Var, "observer");
        d("removeObserver");
        this.c.b(ky0Var);
    }

    public final ey0 c(ky0 ky0Var) {
        my0 my0Var;
        HashMap hashMap = this.c.g;
        of1 of1Var = hashMap.containsKey(ky0Var) ? ((of1) hashMap.get(ky0Var)).f : null;
        ey0 ey0Var = (of1Var == null || (my0Var = (my0) of1Var.d) == null) ? null : my0Var.f394a;
        ArrayList arrayList = this.i;
        ey0 ey0Var2 = arrayList.isEmpty() ^ true ? (ey0) arrayList.get(arrayList.size() - 1) : null;
        ey0 ey0Var3 = this.d;
        xk1.A(ey0Var3, "state1");
        if (ey0Var == null || ey0Var.compareTo(ey0Var3) >= 0) {
            ey0Var = ey0Var3;
        }
        return (ey0Var2 == null || ey0Var2.compareTo(ey0Var) >= 0) ? ey0Var : ey0Var2;
    }

    public final void d(String str) {
        if (this.b && !hq.X1().E.X1()) {
            throw new IllegalStateException(dl1.i("Method ", str, " must be called on the main thread").toString());
        }
    }

    public final void e(dy0 dy0Var) {
        xk1.A(dy0Var, "event");
        d("handleLifecycleEvent");
        f(dy0Var.a());
    }

    public final void f(ey0 ey0Var) {
        ey0 ey0Var2 = this.d;
        if (ey0Var2 == ey0Var) {
            return;
        }
        ey0 ey0Var3 = ey0.d;
        ey0 ey0Var4 = ey0.c;
        if (ey0Var2 == ey0Var3 && ey0Var == ey0Var4) {
            throw new IllegalStateException(("no event down from " + this.d + " in component " + this.e.get()).toString());
        }
        this.d = ey0Var;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        h();
        this.g = false;
        if (this.d == ey0Var4) {
            this.c = new mf0();
        }
    }

    public final void g() {
        ey0 ey0Var = ey0.e;
        d("setCurrentState");
        f(ey0Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r8.h = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        ly0 ly0Var = (ly0) this.e.get();
        if (ly0Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            mf0 mf0Var = this.c;
            if (mf0Var.f != 0) {
                of1 of1Var = mf0Var.c;
                xk1.x(of1Var);
                ey0 ey0Var = ((my0) of1Var.d).f394a;
                of1 of1Var2 = this.c.d;
                xk1.x(of1Var2);
                ey0 ey0Var2 = ((my0) of1Var2.d).f394a;
                if (ey0Var == ey0Var2 && this.d == ey0Var2) {
                    break;
                }
                this.h = false;
                ey0 ey0Var3 = this.d;
                of1 of1Var3 = this.c.c;
                xk1.x(of1Var3);
                if (ey0Var3.compareTo(((my0) of1Var3.d).f394a) < 0) {
                    mf0 mf0Var2 = this.c;
                    nf1 nf1Var = new nf1(mf0Var2.d, mf0Var2.c, 1);
                    mf0Var2.e.put(nf1Var, Boolean.FALSE);
                    while (nf1Var.hasNext() && !this.h) {
                        Map.Entry entry = (Map.Entry) nf1Var.next();
                        xk1.z(entry, "next()");
                        ky0 ky0Var = (ky0) entry.getKey();
                        my0 my0Var = (my0) entry.getValue();
                        while (my0Var.f394a.compareTo(this.d) > 0 && !this.h && this.c.g.containsKey(ky0Var)) {
                            by0 by0Var = dy0.Companion;
                            ey0 ey0Var4 = my0Var.f394a;
                            by0Var.getClass();
                            dy0 a2 = by0.a(ey0Var4);
                            if (a2 == null) {
                                throw new IllegalStateException("no event down from " + my0Var.f394a);
                            }
                            this.i.add(a2.a());
                            my0Var.a(ly0Var, a2);
                            ArrayList arrayList = this.i;
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                of1 of1Var4 = this.c.d;
                if (!this.h && of1Var4 != null && this.d.compareTo(((my0) of1Var4.d).f394a) > 0) {
                    mf0 mf0Var3 = this.c;
                    mf0Var3.getClass();
                    pf1 pf1Var = new pf1(mf0Var3);
                    mf0Var3.e.put(pf1Var, Boolean.FALSE);
                    while (pf1Var.hasNext() && !this.h) {
                        Map.Entry entry2 = (Map.Entry) pf1Var.next();
                        ky0 ky0Var2 = (ky0) entry2.getKey();
                        my0 my0Var2 = (my0) entry2.getValue();
                        while (my0Var2.f394a.compareTo(this.d) < 0 && !this.h && this.c.g.containsKey(ky0Var2)) {
                            this.i.add(my0Var2.f394a);
                            by0 by0Var2 = dy0.Companion;
                            ey0 ey0Var5 = my0Var2.f394a;
                            by0Var2.getClass();
                            dy0 b = by0.b(ey0Var5);
                            if (b == null) {
                                throw new IllegalStateException("no event up from " + my0Var2.f394a);
                            }
                            my0Var2.a(ly0Var, b);
                            ArrayList arrayList2 = this.i;
                            arrayList2.remove(arrayList2.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
    }
}
