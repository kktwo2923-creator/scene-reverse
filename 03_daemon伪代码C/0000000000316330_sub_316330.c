// sub_316330 at 0x316330, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_316330()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3163dc:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        }
    }
label_316350:
    x5 = 8;
    __asm("csel x1, x5, x1, lo");
    *(void*)(x0) = x1;
    x5 = 0x4000;
    __asm("udiv x5, x5, x1");
    x1 = x5 * x1;
    w5 = *(uint64_t*)0x6e6aa0;
    if (w5 != 0) {
        x5 = *(void*)(x0 + 8)[0]; x6 = *(void*)(x0 + 8)[1];
        sub_36bbf0();
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x5;
        *(void*)(x25 + 16)[0] = x3; *(void*)(x25 + 16)[1] = x6;
    }
    *(void*)(x0 + 8)[0] = x2; *(void*)(x0 + 8)[1] = x3;
    *(void*)(x0 + 0x18)[0] = xzr; *(void*)(x0 + 0x18)[1] = xzr;
    *(void*)(x0 + 0x28)[0] = wzr; *(void*)(x0 + 0x28)[1] = w1;
    *(void*)(x0 + 0x30) = xzr;
    w1 = *(uint64_t*)0x6e6aa0;
    if (w1 != 0) {
        sub_36bbd0(x0, *(void*)(x0 + 0x38));
        *(void*)(x25)[0] = x4; *(void*)(x25)[1] = x1;
    }
    *(void*)(x0 + 0x38) = x4;
    x1 = 1;
    *(void*)(x0 + 0x40) = w1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    if (x1 > 0x4000 /* unsigned */) {
        sub_365130("eat sequence FSE tablesha3: invalid hash state functionscalar has high bit set illegally/dev/cpuset/system-background/cp...", 0x20);
        goto label_3163dc;
    }
    goto label_316350;
}

