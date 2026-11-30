package a;

import android.text.Editable;

/* loaded from: classes.dex */
public final class dd0 extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f104a = new Object();
    public static volatile dd0 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new hl1(cls, charSequence) : super.newEditable(charSequence);
    }
}
