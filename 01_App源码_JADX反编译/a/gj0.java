package a;

import com.omarea.Scene;
import com.omarea.common.ui.CapsuleToggle;

/* loaded from: classes.dex */
public final class gj0 implements uu1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CapsuleToggle f188a;

    public gj0(CapsuleToggle capsuleToggle) {
        this.f188a = capsuleToggle;
    }

    @Override // a.uu1
    public final /* bridge */ /* synthetic */ void a(int i) {
    }

    @Override // a.uu1
    public final void b(int i) {
        this.f188a.c(i == 1 ? 1 : 0, true);
        Integer valueOf = Integer.valueOf(i);
        if (valueOf == null) {
            fq fqVar = Scene.e;
            nv1.E().edit().remove("quick_panel_page").apply();
        } else {
            fq fqVar2 = Scene.e;
            nv1.E().edit().putInt("quick_panel_page", valueOf.intValue()).apply();
        }
    }

    @Override // a.uu1
    public final /* bridge */ /* synthetic */ void c(float f, int i) {
    }
}
