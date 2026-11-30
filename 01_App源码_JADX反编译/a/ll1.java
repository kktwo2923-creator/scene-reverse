package a;

import android.util.Log;
import android.view.ViewGroup;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class ll1 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f351a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public boolean d = false;
    public boolean e = false;

    public ll1(ViewGroup viewGroup) {
        this.f351a = viewGroup;
    }

    public static ll1 f(ViewGroup viewGroup, go0 go0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof ll1) {
            return (ll1) tag;
        }
        go0Var.getClass();
        p40 p40Var = new p40(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, p40Var);
        return p40Var;
    }

    public final void a(int i, int i2, androidx.fragment.app.a aVar) {
        synchronized (this.b) {
            try {
                iu iuVar = new iu();
                kl1 d = d(aVar.c);
                if (d != null) {
                    d.c(i, i2);
                    return;
                }
                kl1 kl1Var = new kl1(i, i2, aVar, iuVar);
                this.b.add(kl1Var);
                kl1Var.d.add(new jl1(this, kl1Var, 0));
                kl1Var.d.add(new jl1(this, kl1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(ArrayList arrayList, boolean z);

    public final void c() {
        if (this.e) {
            return;
        }
        ViewGroup viewGroup = this.f351a;
        WeakHashMap weakHashMap = qt1.f501a;
        if (!bt1.b(viewGroup)) {
            e();
            this.d = false;
            return;
        }
        synchronized (this.b) {
            try {
                if (!this.b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.c);
                    this.c.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        kl1 kl1Var = (kl1) it.next();
                        if (Log.isLoggable("FragmentManager", 2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + kl1Var);
                        }
                        kl1Var.a();
                        if (!kl1Var.g) {
                            this.c.add(kl1Var);
                        }
                    }
                    h();
                    ArrayList arrayList2 = new ArrayList(this.b);
                    this.b.clear();
                    this.c.addAll(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((kl1) it2.next()).d();
                    }
                    b(arrayList2, this.d);
                    this.d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final kl1 d(tm0 tm0Var) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            kl1 kl1Var = (kl1) it.next();
            if (kl1Var.c.equals(tm0Var) && !kl1Var.f) {
                return kl1Var;
            }
        }
        return null;
    }

    public final void e() {
        String str;
        String str2;
        ViewGroup viewGroup = this.f351a;
        WeakHashMap weakHashMap = qt1.f501a;
        boolean b = bt1.b(viewGroup);
        synchronized (this.b) {
            try {
                h();
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((kl1) it.next()).d();
                }
                Iterator it2 = new ArrayList(this.c).iterator();
                while (it2.hasNext()) {
                    kl1 kl1Var = (kl1) it2.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (b) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f351a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(kl1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    kl1Var.a();
                }
                Iterator it3 = new ArrayList(this.b).iterator();
                while (it3.hasNext()) {
                    kl1 kl1Var2 = (kl1) it3.next();
                    if (Log.isLoggable("FragmentManager", 2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (b) {
                            str = "";
                        } else {
                            str = "Container " + this.f351a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(kl1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    kl1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g() {
        synchronized (this.b) {
            try {
                h();
                this.e = false;
                int size = this.b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    kl1 kl1Var = (kl1) this.b.get(size);
                    int c = wk1.c(kl1Var.c.H);
                    if (kl1Var.f319a == 2 && c != 2) {
                        kl1Var.c.getClass();
                        this.e = false;
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            kl1 kl1Var = (kl1) it.next();
            if (kl1Var.b == 2) {
                kl1Var.c(wk1.b(kl1Var.c.N().getVisibility()), 1);
            }
        }
    }
}
