package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class mq extends or {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ mq(int i, Object obj) {
        this.e = i;
        this.f = obj;
    }

    @Override // a.or
    public final void c() {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((nq) obj).clear();
                break;
            default:
                ((qq) obj).clear();
                break;
        }
    }

    @Override // a.or
    public final Object d(int i, int i2) {
        int i3 = this.e;
        Object obj = this.f;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((nq) obj).d[(i << 1) + i2];
            default:
                return ((qq) obj).d[i];
        }
    }

    @Override // a.or
    public final nq e() {
        switch (this.e) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return (nq) this.f;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }

    @Override // a.or
    public final int f() {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((nq) obj).e;
            default:
                return ((qq) obj).e;
        }
    }

    @Override // a.or
    public final int g(Object obj) {
        int i = this.e;
        Object obj2 = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((nq) obj2).e(obj);
            default:
                return ((qq) obj2).indexOf(obj);
        }
    }

    @Override // a.or
    public final int h(Object obj) {
        int i = this.e;
        Object obj2 = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((nq) obj2).g(obj);
            default:
                return ((qq) obj2).indexOf(obj);
        }
    }

    @Override // a.or
    public final void i(Object obj, Object obj2) {
        int i = this.e;
        Object obj3 = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((nq) obj3).put(obj, obj2);
                break;
            default:
                ((qq) obj3).add(obj);
                break;
        }
    }

    @Override // a.or
    public final void j(int i) {
        int i2 = this.e;
        Object obj = this.f;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((nq) obj).i(i);
                break;
            default:
                ((qq) obj).e(i);
                break;
        }
    }

    @Override // a.or
    public final Object k(int i, Object obj) {
        switch (this.e) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i2 = (i << 1) + 1;
                Object[] objArr = ((nq) this.f).d;
                Object obj2 = objArr[i2];
                objArr[i2] = obj;
                return obj2;
            default:
                throw new UnsupportedOperationException("not a map");
        }
    }
}
