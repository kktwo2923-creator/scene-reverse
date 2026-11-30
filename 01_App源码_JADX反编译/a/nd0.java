package a;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class nd0 extends vc0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f409a;

    public nd0(EditText editText) {
        this.f409a = new WeakReference(editText);
    }

    @Override // a.vc0
    public final void a() {
        od0.a((EditText) this.f409a.get(), 1);
    }
}
