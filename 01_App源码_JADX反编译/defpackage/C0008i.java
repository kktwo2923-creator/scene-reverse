package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: i, reason: case insensitive filesystem */
/* loaded from: res/8L.dex */
public final class C0008i extends AbstractSet {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0013n f805a;

    public C0008i(C0013n c0013n) {
        this.f805a = c0013n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0011l(this.f805a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f805a.c;
    }
}
