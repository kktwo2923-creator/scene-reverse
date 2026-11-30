// sub_31ea60 at 0x31ea60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_31ea60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31eb3c:
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            continue;
        }
    }
label_31eae8:
    x4 = stack_30;
    *(void*)(x4 + 0x28) = w1;
    __asm("ubfiz x0, x1, #0x3, #0x20");
    x1 += 0xba0;
    w0 = sub_312ca0(x0, x1, "", 13);
    x4 = stack_30;
    x5 = x4 + 0x30;
    *(void*)(x5) = x0;
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = w0;
    x0 += 0xa70;
    sub_30b8d0();
    x0 += 0x888;
    w0 = sub_316400();
    stack_30 = x0;
    x0 += 0xa78;
    sub_30b130(x0, x0);
    x0 += 0xa70;
    sub_30bda0();
    x1 = *(uint64_t*)0x6e5748;
    __asm("lsr x1, x1, #0x3");
    w2 = stack_48;
    __asm("csel x1, x1, x2, lo");
    x2 = x1 - 1;
    if ((w1 & w2) != 0) {
        sub_365130("e a power of 2too many pages allocated in chunk?mspan.ensureSwept: m is not lockedruntime: netpollBreak write failedforE...", 0x22);
        goto label_31eb3c;
    }
    goto label_31eae8;
}

