package a;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public abstract class a61 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f15a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public sy c;

    public a61(boolean z) {
        this.f15a = z;
    }

    public abstract void a();

    public final void b(boolean z) {
        this.f15a = z;
        sy syVar = this.c;
        if (syVar != null) {
            syVar.a(Boolean.valueOf(z));
        }
    }
}
