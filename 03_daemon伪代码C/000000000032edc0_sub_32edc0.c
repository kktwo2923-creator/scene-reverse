// sub_32edc0 at 0x32edc0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32edc0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x40;
        if (x17 <= x16 /* unsigned */) {
label_32ee74:
            sub_369af0(x0, x1, x2, x30);
            continue;
        }
    }
label_32ee2c:
    x5 = *(void*)(x6 + 0x18);
    x4 = x5 - 1;
    x5 = xzr - x4;
    __asm("asr x5, x5, #0x3f");
    x5 &= 8;
    x0 = sub_3571d0(sp + 0x40, stack_a0, x7 + x5, x8 - 1);
    x5 = x0 + 1;
    x6 = stack_b0;
    *(void*)(x6) = x5;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_c0 = x30;
    stack_8 = x29;
    x4 = *(void*)(x26 + 0x18)[0]; x6 = *(void*)(x26 + 0x18)[1];
    stack_b0 = x6;
    x6 = *(void*)(x26 + 0x28)[0]; x7 = *(void*)(x26 + 0x28)[1];
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    x0 = sp + 0x40;
    *(void*)(x0)[0] = xzr; *(void*)(x0)[1] = xzr;
    *(void*)(x0 + 16)[0] = xzr; *(void*)(x0 + 16)[1] = xzr;
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30)[0] = xzr; *(void*)(x0 + 0x30)[1] = xzr;
    *(void*)(x0 + 0x40)[0] = xzr; *(void*)(x0 + 0x40)[1] = xzr;
    *(void*)(x0 + 0x50)[0] = xzr; *(void*)(x0 + 0x50)[1] = xzr;
    sub_356850(x0, x1, x2, xzr, x4, 10, x6, x7);
    x6 = stack_a8;
    x7 = *(void*)(x6 + 8)[0]; x8 = *(void*)(x6 + 8)[1];
    if (x8 < 1 /* unsigned */) {
        sub_36bea0();
        goto label_32ee74;
    }
    goto label_32ee2c;
}

