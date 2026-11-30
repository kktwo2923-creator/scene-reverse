package a;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public final class xc0 {
    public static final Object i = new Object();
    public static volatile xc0 j;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantReadWriteLock f707a;
    public final qq b;
    public volatile int c;
    public final Handler d;
    public final sc0 e;
    public final wc0 f;
    public final int g;
    public final y30 h;

    public xc0(fl0 fl0Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f707a = reentrantReadWriteLock;
        this.c = 3;
        this.f = fl0Var.f581a;
        int i2 = fl0Var.b;
        this.g = i2;
        this.h = fl0Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new qq(0);
        sc0 sc0Var = new sc0(21, this);
        this.e = sc0Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i2 == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.f707a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            sc0Var.E();
        }
    }

    public static xc0 a() {
        xc0 xc0Var;
        synchronized (i) {
            try {
                xc0Var = j;
                if (!(xc0Var != null)) {
                    throw new IllegalStateException("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
                }
            } finally {
            }
        }
        return xc0Var;
    }

    public final int b() {
        this.f707a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.f707a.readLock().unlock();
        }
    }

    public final void c() {
        if (!(this.g == 1)) {
            throw new IllegalStateException("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        }
        if (b() == 1) {
            return;
        }
        this.f707a.writeLock().lock();
        try {
            if (this.c == 0) {
                return;
            }
            this.c = 0;
            this.f707a.writeLock().unlock();
            this.e.E();
        } finally {
            this.f707a.writeLock().unlock();
        }
    }

    public final void d(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.f707a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f707a.writeLock().unlock();
            this.d.post(new ox(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.f707a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e() {
        ArrayList arrayList = new ArrayList();
        this.f707a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.f707a.writeLock().unlock();
            this.d.post(new ox(this.c, arrayList));
        } catch (Throwable th) {
            this.f707a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence f(int i2, int i3, CharSequence charSequence) {
        if (!(b() == 1)) {
            throw new IllegalStateException("Not initialized yet");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i3 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        q30.l("start should be <= than end", i2 <= i3);
        if (charSequence == null) {
            return null;
        }
        q30.l("start should be < than charSequence length", i2 <= charSequence.length());
        q30.l("end should be < than charSequence length", i3 <= charSequence.length());
        return (charSequence.length() == 0 || i2 == i3) ? charSequence : this.e.F(charSequence, i2, i3, false);
    }

    public final void g(vc0 vc0Var) {
        if (vc0Var == null) {
            throw new NullPointerException("initCallback cannot be null");
        }
        this.f707a.writeLock().lock();
        try {
            if (this.c != 1 && this.c != 2) {
                this.b.add(vc0Var);
                this.f707a.writeLock().unlock();
            }
            this.d.post(new ox(vc0Var, this.c));
            this.f707a.writeLock().unlock();
        } catch (Throwable th) {
            this.f707a.writeLock().unlock();
            throw th;
        }
    }
}
