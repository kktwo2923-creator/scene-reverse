package androidx.activity;

import a.a61;
import a.b61;
import a.d61;
import a.ey0;
import a.fy0;
import a.kt;
import a.lx;
import a.ly0;
import a.sy;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f785a;
    public final b61 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public final ArrayDeque b = new ArrayDeque();
    public boolean f = false;

    /* JADX WARN: Type inference failed for: r2v2, types: [a.b61] */
    public a(Runnable runnable) {
        this.f785a = runnable;
        if (kt.a()) {
            this.c = new sy() { // from class: a.b61
                @Override // a.sy
                public final void a(Object obj) {
                    androidx.activity.a aVar = androidx.activity.a.this;
                    aVar.getClass();
                    if (kt.a()) {
                        aVar.c();
                    }
                }
            };
            this.d = d61.a(new lx(2, this));
        }
    }

    public final void a(ly0 ly0Var, a61 a61Var) {
        fy0 lifecycle = ly0Var.getLifecycle();
        if (((androidx.lifecycle.a) lifecycle).d == ey0.c) {
            return;
        }
        a61Var.b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, a61Var));
        if (kt.a()) {
            c();
            a61Var.c = this.c;
        }
    }

    public final void b() {
        Iterator descendingIterator = this.b.descendingIterator();
        while (descendingIterator.hasNext()) {
            a61 a61Var = (a61) descendingIterator.next();
            if (a61Var.f15a) {
                a61Var.a();
                return;
            }
        }
        Runnable runnable = this.f785a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c() {
        boolean z;
        Iterator descendingIterator = this.b.descendingIterator();
        while (true) {
            if (!descendingIterator.hasNext()) {
                z = false;
                break;
            } else if (((a61) descendingIterator.next()).f15a) {
                z = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher != null) {
            OnBackInvokedCallback onBackInvokedCallback = this.d;
            if (z && !this.f) {
                d61.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
                this.f = true;
            } else {
                if (z || !this.f) {
                    return;
                }
                d61.c(onBackInvokedDispatcher, onBackInvokedCallback);
                this.f = false;
            }
        }
    }
}
