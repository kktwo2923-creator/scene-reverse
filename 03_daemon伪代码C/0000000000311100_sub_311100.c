// sub_311100 at 0x311100, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_311100()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_3111dc:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_311120:
    w2 = *(uint64_t*)0x6d9ea0;
    w3 = *(void*)(x1 + 0x58);
    x4 = x2 + 1;
    x5 = x1 + 0x58;
    if (w3 != w4) {
        *(void*)(x5) = w2;
    } else {
        x3 = x2 - 1;
        *(void*)(x5) = w3;
    }
    if (/* Eq */ flags) {
        stack_20 = x1;
        sub_324040(sp + 0x20, xzr);
    } else {
        w3 = *(void*)(x1 + 0x32);
        w4 = *(void*)(x1 + 0x60);
        x3 -= x4;
        if (x3 <= 0) {
            x27 = *(void*)(x0);
            x3 = x0 + 0x58;
            __asm("ubfx x2, x2, #0x1, #0x1");
            x2 = 0x28;
            __asm("csel x2, x2, xzr, ne");
            sub_3300e0(x3 + x2);
        } else {
            x27 = *(void*)(x0);
            x3 = x0 + 8;
            __asm("ubfx x2, x2, #0x1, #0x1");
            x2 = 0x28;
            __asm("csel x2, x2, xzr, ne");
            sub_3300e0(x3 + x2);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(void*)(x1 + 0x60);
    if (w2 == 0) {
        sub_365130("", 0x24);
        goto label_3111dc;
    }
    goto label_311120;
}

