package a;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class jn1 implements uu1 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f286a;
    public int b;
    public int c;

    public jn1(TabLayout tabLayout) {
        this.f286a = new WeakReference(tabLayout);
    }

    @Override // a.uu1
    public final void a(int i) {
        this.b = this.c;
        this.c = i;
        TabLayout tabLayout = (TabLayout) this.f286a.get();
        if (tabLayout != null) {
            tabLayout.W = this.c;
        }
    }

    @Override // a.uu1
    public final void b(int i) {
        TabLayout tabLayout = (TabLayout) this.f286a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
            return;
        }
        int i2 = this.c;
        tabLayout.h(tabLayout.f(i), i2 == 0 || (i2 == 2 && this.b == 0));
    }

    @Override // a.uu1
    public final void c(float f, int i) {
        TabLayout tabLayout = (TabLayout) this.f286a.get();
        if (tabLayout != null) {
            int i2 = this.c;
            tabLayout.j(i, f, i2 != 2 || this.b == 1, (i2 == 2 && this.b == 0) ? false : true, false);
        }
    }
}
