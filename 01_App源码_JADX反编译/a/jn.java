package a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class jn extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f284a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jn(int i, Object obj) {
        this.f284a = i;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Runnable runnable;
        int i = this.f284a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((kn) obj).f();
                break;
            default:
                if (intent != null && intent.hasExtra("id")) {
                    ts tsVar = (ts) obj;
                    if (intent.getIntExtra("id", 0) == tsVar.c && (runnable = tsVar.k) != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
