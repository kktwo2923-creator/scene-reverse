package a;

import android.view.ViewGroup;
import com.omarea.vtools.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class uq1 {

    /* renamed from: a, reason: collision with root package name */
    public static final cr f626a;
    public static final ThreadLocal b;
    public static final ArrayList c;

    static {
        cr crVar = new cr();
        crVar.A = false;
        crVar.H(new hf0(2));
        crVar.H(new xu());
        crVar.H(new hf0(1));
        f626a = crVar;
        b = new ThreadLocal();
        c = new ArrayList();
    }

    public static void a(ViewGroup viewGroup, rq1 rq1Var) {
        ArrayList arrayList = c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = qt1.f501a;
        if (bt1.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (rq1Var == null) {
                rq1Var = f626a;
            }
            rq1 clone = rq1Var.clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((rq1) it.next()).u(viewGroup);
                }
            }
            if (clone != null) {
                clone.h(viewGroup, true);
            }
            dl1.t(viewGroup.getTag(R.id.transition_current_scene));
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (clone != null) {
                tq1 tq1Var = new tq1();
                tq1Var.c = clone;
                tq1Var.d = viewGroup;
                viewGroup.addOnAttachStateChangeListener(tq1Var);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(tq1Var);
            }
        }
    }

    public static nq b() {
        nq nqVar;
        ThreadLocal threadLocal = b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (nqVar = (nq) weakReference.get()) != null) {
            return nqVar;
        }
        nq nqVar2 = new nq();
        threadLocal.set(new WeakReference(nqVar2));
        return nqVar2;
    }
}
