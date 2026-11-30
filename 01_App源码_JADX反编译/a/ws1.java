package a;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public abstract class ws1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f687a;
    public final Class b;
    public final int c;
    public final int d;

    public ws1(int i, Class cls, int i2, int i3) {
        this.f687a = i;
        this.b = cls;
        this.d = i2;
        this.c = i3;
    }

    public final Object a(View view) {
        if (Build.VERSION.SDK_INT < this.c) {
            Object tag = view.getTag(this.f687a);
            if (this.b.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        int i = ((us1) this).e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        return Boolean.valueOf(jt1.d(view));
                    default:
                        return Boolean.valueOf(jt1.c(view));
                }
            case 1:
                switch (i) {
                    case 1:
                        return jt1.b(view);
                    default:
                        return lt1.a(view);
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                switch (i) {
                    case 1:
                        return jt1.b(view);
                    default:
                        return lt1.a(view);
                }
            default:
                switch (i) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        return Boolean.valueOf(jt1.d(view));
                    default:
                        return Boolean.valueOf(jt1.c(view));
                }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0103, code lost:
    
        if (r0 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r0 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a3, code lost:
    
        if (r0 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x00ea, code lost:
    
        if (r0 == r1) goto L37;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0065. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, Object obj) {
        boolean z;
        boolean z2;
        boolean equals;
        boolean z3;
        boolean z4;
        boolean z5;
        if (Build.VERSION.SDK_INT >= this.c) {
            int i = ((us1) this).e;
            switch (i) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    Boolean bool = (Boolean) obj;
                    switch (i) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            jt1.i(view, bool.booleanValue());
                            break;
                        default:
                            jt1.g(view, bool.booleanValue());
                            break;
                    }
                case 1:
                    CharSequence charSequence = (CharSequence) obj;
                    switch (i) {
                        case 1:
                            jt1.h(view, charSequence);
                            break;
                        default:
                            lt1.c(view, charSequence);
                            break;
                    }
                case ShellHandlerBase.EVENT_REDE /* 2 */:
                    CharSequence charSequence2 = (CharSequence) obj;
                    switch (i) {
                        case 1:
                            jt1.h(view, charSequence2);
                            break;
                        default:
                            lt1.c(view, charSequence2);
                            break;
                    }
                default:
                    Boolean bool2 = (Boolean) obj;
                    switch (i) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            jt1.i(view, bool2.booleanValue());
                            break;
                        default:
                            jt1.g(view, bool2.booleanValue());
                            break;
                    }
            }
        }
        Object a2 = a(view);
        boolean z6 = false;
        int i2 = ((us1) this).e;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Boolean bool3 = (Boolean) a2;
                Boolean bool4 = (Boolean) obj;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        boolean z7 = bool3 != null && bool3.booleanValue();
                        if (bool4 != null && bool4.booleanValue()) {
                            z = true;
                            break;
                        } else {
                            z = false;
                            break;
                        }
                    default:
                        boolean z8 = bool3 != null && bool3.booleanValue();
                        if (bool4 != null && bool4.booleanValue()) {
                            z2 = true;
                            break;
                        } else {
                            z2 = false;
                            break;
                        }
                        break;
                }
                z3 = !z6;
                break;
            case 1:
                CharSequence charSequence3 = (CharSequence) a2;
                CharSequence charSequence4 = (CharSequence) obj;
                switch (i2) {
                    case 1:
                        equals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                    default:
                        equals = TextUtils.equals(charSequence3, charSequence4);
                        break;
                }
                z3 = !equals;
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                CharSequence charSequence5 = (CharSequence) a2;
                CharSequence charSequence6 = (CharSequence) obj;
                switch (i2) {
                    case 1:
                        equals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                    default:
                        equals = TextUtils.equals(charSequence5, charSequence6);
                        break;
                }
                z3 = !equals;
                break;
            default:
                Boolean bool5 = (Boolean) a2;
                Boolean bool6 = (Boolean) obj;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        boolean z9 = bool5 != null && bool5.booleanValue();
                        if (bool6 != null && bool6.booleanValue()) {
                            z4 = true;
                            break;
                        } else {
                            z4 = false;
                            break;
                        }
                    default:
                        boolean z10 = bool5 != null && bool5.booleanValue();
                        if (bool6 != null && bool6.booleanValue()) {
                            z5 = true;
                            break;
                        } else {
                            z5 = false;
                            break;
                        }
                        break;
                }
                z3 = !z6;
                break;
        }
        if (z3) {
            View.AccessibilityDelegate d = qt1.d(view);
            w wVar = d == null ? null : d instanceof u ? ((u) d).f602a : new w(d);
            if (wVar == null) {
                wVar = new w();
            }
            qt1.o(view, wVar);
            view.setTag(this.f687a, obj);
            qt1.i(view, this.d);
        }
    }
}
