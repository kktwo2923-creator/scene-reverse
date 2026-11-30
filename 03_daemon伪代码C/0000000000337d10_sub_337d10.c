// sub_337d10 at 0x337d10, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_337d10()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_337d3c:
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            stack_20 = x30;
            stack_8 = x29;
            sub_365130("pinning=trueupdateMaxProcsGoroutine: phase errorruntime: wrong goroutine in newstackaccessing a corrupted shared library...", 0x24);
            goto label_337d3c;
        }
    }
}

