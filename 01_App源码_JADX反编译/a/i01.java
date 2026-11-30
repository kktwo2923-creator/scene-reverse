package a;

import android.os.LocaleList;

/* loaded from: classes.dex */
public final class i01 implements h01 {

    /* renamed from: a, reason: collision with root package name */
    public final LocaleList f232a;

    public i01(Object obj) {
        this.f232a = (LocaleList) obj;
    }

    @Override // a.h01
    public final Object a() {
        return this.f232a;
    }

    public final boolean equals(Object obj) {
        return this.f232a.equals(((h01) obj).a());
    }

    public final int hashCode() {
        return this.f232a.hashCode();
    }

    public final String toString() {
        return this.f232a.toString();
    }
}
