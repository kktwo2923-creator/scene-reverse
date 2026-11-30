package a;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ge0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f180a = new ArrayList();

    public static void a(ne0 ne0Var, HashMap hashMap) {
        ArrayList arrayList = f180a;
        if (arrayList.size() > 0) {
            Iterator it = new ArrayList(arrayList).iterator();
            while (it.hasNext()) {
                tu0 tu0Var = (tu0) it.next();
                try {
                    if (tu0Var.eventFilter(ne0Var)) {
                        if (tu0Var.isAsync()) {
                            new pa(tu0Var, ne0Var, hashMap).start();
                        } else {
                            tu0Var.onReceive(ne0Var, hashMap);
                        }
                    }
                } catch (Exception e) {
                    Log.e("SceneEventBus", e.getMessage());
                }
            }
        }
    }

    public static void c(tu0 tu0Var) {
        xk1.A(tu0Var, "eventReceiver");
        ArrayList arrayList = f180a;
        if (arrayList.contains(tu0Var)) {
            return;
        }
        arrayList.add(tu0Var);
        tu0Var.onSubscribe();
    }

    public static void d(tu0 tu0Var) {
        xk1.A(tu0Var, "eventReceiver");
        ArrayList arrayList = f180a;
        if (arrayList.contains(tu0Var)) {
            arrayList.remove(tu0Var);
            tu0Var.onUnsubscribe();
        }
    }
}
