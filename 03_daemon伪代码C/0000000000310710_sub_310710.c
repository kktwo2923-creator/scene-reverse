// sub_310710 at 0x310710, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_310710()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_310900:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, w2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            w2 = stack_18;
            continue;
        }
    }
label_310878:
    x2 += 0x40;
    x2 += (x3 << 8);
    w3 = *(uint64_t*)0x6d8ea0;
    x2 += 0x58;
    __asm("ubfx x3, x3, #0x1, #0x1");
    x3 = 0x28;
    __asm("csel x3, x3, xzr, ne");
    sub_3300e0(x2 + x3, stack_30);
    x0 = stack_30;
    x2 = *(void*)(x0 + 0x18);
    x3 = stack_60;
    x2 = x3 + x2;
    sub_30f480(x0, x1, x2);
    x0 = stack_30;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x3 = x1 + 0x2000;
    if (x1 > x3 /* unsigned */) {
label_3108ec:
        sub_365130("", 13);
        goto label_310900;
    }
    stack_60 = x1;
    stack_68 = w2;
    __asm("lsr x2, x1, #0xd");
    x3 = x1 & 0x1fff;
    __asm("cinc x1, x2, ne");
    stack_38 = x1;
    __asm("lsl x0, x1, #0xd");
    sub_3251a0(x0);
    w2 = stack_68;
    stack_2e = w2;
    w2 = stack_2e;
    x0 += 0xd60;
    x0 = sub_327020(x0, stack_38, w2);
    if (x0 == 0) {
label_3108dc:
        sub_365130("", 13);
        goto label_3108ec;
    }
    stack_30 = x0;
    x0 += 0xdc0;
    x0 = sub_3307c0();
    x27 = *(void*)(x0);
    x1 = x0 + 0x30;
    w2 = *(uint64_t*)0x6e55b0;
    if (((w2 >> 0) & 1) == 0) {
        x2 = stack_40;
        while (true) {
            __asm("ldaxr x3, [x1]");
            x3 += x2;
            __asm("stlxr w27, x3, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x2 = stack_40;
        __asm("ldaddal x2, x3, [x1]");
        x3 += x2;
    }
    x1 = x0 + 0x38;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        while (true) {
            __asm("ldaxr x4, [x1]");
            x4 += x3;
            __asm("stlxr w27, x4, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x3 = 1;
        __asm("ldaddal x3, x4, [x1]");
        x4 += x3;
    }
    x0 += 0xdc0;
    sub_330890();
    w1 = *(uint64_t*)0x6e55b0;
    if (((w1 >> 0) & 1) == 0) {
        x3 = stack_40;
        x4 += 0xa88;
        while (true) {
            __asm("ldaxr x5, [x4]");
            x5 += x3;
            __asm("stlxr w27, x5, [x4]");
            if (x27 == 0) break;
        }
    } else {
        x3 = stack_40;
        x4 += 0xa88;
        __asm("ldaddal x3, x5, [x4]");
        x5 += x3;
    }
    x3 = stack_30;
    x3 = *(void*)(x3 + 0x20);
    __asm("lsl x1, x3, #0xd");
    x0 += 0x960;
    sub_320c20(x0, x1, xzr);
    w3 = stack_2f;
    if (x3 >= 0x88 /* unsigned */) {
        sub_36bea0(0x88);
        goto label_3108dc;
    }
    goto label_310878;
}

