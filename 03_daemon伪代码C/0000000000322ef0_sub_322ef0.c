// sub_322ef0 at 0x322ef0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_322ef0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_322f78:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_322f1c:
    w4 = *(void*)(x0 + 4);
    if (w2 != w4) {
        *(void*)(x0 + 2) = w3;
        *(void*)(x0 + 4) = w2;
    }
    w2 = *(void*)(x0);
    x1 = x2 + x1;
    *(void*)(x0) = w1;
    __asm("ubfx x1, x1, #0x0, #0x10");
    if (w1 == 0x200) {
        w1 = *(void*)(x0 + 8);
        x1 &= -2;
        *(void*)(x0 + 8) = w1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    w3 = *(void*)(x0);
    x4 = x3;
    x4 += x1;
    if (x4 > 0x200 /* unsigned */) {
        sub_365130("ated in chunk?mspan.ensureSwept: m is not lockedruntime: netpollBreak write failedforEachP: sched.safePointWait != 0sche...", 0x22);
        goto label_322f78;
    }
    goto label_322f1c;
}

