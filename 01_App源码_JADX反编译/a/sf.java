package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public abstract class sf {
    public final void a(Object obj) {
        tf tfVar = (tf) this;
        int i = tfVar.f583a;
        pf pfVar = tfVar.c;
        String str = tfVar.b;
        androidx.activity.result.a aVar = tfVar.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Integer num = (Integer) aVar.c.get(str);
                if (num != null) {
                    aVar.e.add(str);
                    try {
                        aVar.b(num.intValue(), pfVar, obj);
                        return;
                    } catch (Exception e) {
                        aVar.e.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + pfVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            default:
                Integer num2 = (Integer) aVar.c.get(str);
                if (num2 != null) {
                    aVar.e.add(str);
                    try {
                        aVar.b(num2.intValue(), pfVar, obj);
                        return;
                    } catch (Exception e2) {
                        aVar.e.remove(str);
                        throw e2;
                    }
                }
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + pfVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }
    }
}
