package a;

import java.io.Closeable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class mu1 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f388a = new LinkedHashMap();

    public final void a() {
        for (hu1 hu1Var : this.f388a.values()) {
            hu1Var.c = true;
            HashMap hashMap = hu1Var.f222a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        Iterator it = hu1Var.f222a.values().iterator();
                        while (it.hasNext()) {
                            hu1.a(it.next());
                        }
                    } finally {
                    }
                }
            }
            LinkedHashSet linkedHashSet = hu1Var.b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        Iterator it2 = hu1Var.b.iterator();
                        while (it2.hasNext()) {
                            hu1.a((Closeable) it2.next());
                        }
                    } finally {
                    }
                }
            }
            hu1Var.b();
        }
        this.f388a.clear();
    }
}
