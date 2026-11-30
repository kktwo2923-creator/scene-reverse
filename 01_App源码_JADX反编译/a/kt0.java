package a;

import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class kt0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f329a;
    public final String b;
    public final String c;
    public final String d;

    public kt0(GL10 gl10) {
        this.c = gl10.glGetString(7937);
        this.b = gl10.glGetString(7936);
        this.f329a = gl10.glGetString(7938);
        this.d = gl10.glGetString(7939);
    }
}
