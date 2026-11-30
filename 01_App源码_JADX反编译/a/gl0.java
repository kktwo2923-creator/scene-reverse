package a;

import android.content.Context;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class gl0 implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f191a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ rm d;
    public final /* synthetic */ int e;

    public /* synthetic */ gl0(String str, Context context, rm rmVar, int i, int i2) {
        this.f191a = i2;
        this.b = str;
        this.c = context;
        this.d = rmVar;
        this.e = i;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str = this.b;
        Context context = this.c;
        rm rmVar = this.d;
        int i = this.e;
        int i2 = this.f191a;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                switch (i2) {
                }
            default:
                switch (i2) {
                }
        }
        return jl0.a(str, context, rmVar, i);
    }
}
