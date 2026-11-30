// sub_303d60 at 0x303d60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_303d60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_303f98:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_303d90:
    stack_48 = x0;
    x2 = 1;
    stack_27 = w2;
    w2 = stack_27;
    *(void*)(x0 + 0x62) = w2;
    x2 = *(void*)(x0 + 0x18)[0]; x3 = *(void*)(x0 + 0x18)[1];
    x4 = xzr - (x3 << 13);
    w5 = *(uint64_t*)0x6e55b0;
    if (((w5 >> 0) & 1) == 0) {
        x5 += 0xa98;
        while (true) {
            __asm("ldaxr x6, [x5]");
            x6 += x4;
            __asm("stlxr w27, x6, [x5]");
            if (x27 == 0) break;
        }
    } else {
        x5 += 0xa98;
        __asm("ldaddal x4, x6, [x5]");
        x6 += x4;
    }
    __asm("lsl x1, x3, #0xd");
    sub_313350(x2);
    x2 = stack_48;
    x2 = *(void*)(x2 + 0x20);
    x0 += 0xa70;
    sub_330740(x0, xzr - (x2 << 13));
    x2 = stack_48;
    x3 = *(void*)(x2 + 0x68);
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        x1 += 0xa90;
        while (true) {
            __asm("ldaxr x4, [x1]");
            x4 += x3;
            __asm("stlxr w27, x4, [x1]");
            if (x27 == 0) break;
        }
    } else {
        x1 += 0xa90;
        __asm("ldaddal x3, x4, [x1]");
        x4 += x3;
    }
    x0 += 0xdc0;
    x0 = sub_3307c0();
    x27 = *(void*)(x0);
    x1 = stack_48;
    x2 = *(void*)(x1 + 0x20);
    x2 = xzr - (x2 << 13);
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x3, [x0]");
            x3 += x2;
            __asm("stlxr w27, x3, [x0]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x2, x3, [x0]");
        x3 += x2;
    }
    x2 = *(void*)(x1 + 0x20);
    x3 = x0 + 16;
    x2 = xzr - (x2 << 13);
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x4, [x3]");
            x4 += x2;
            __asm("stlxr w27, x4, [x3]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x2, x4, [x3]");
        x4 += x2;
    }
    x2 = x0 + 0x268;
    w3 = *(uint64_t*)0x6e55b0;
    if (((w3 >> 0) & 1) == 0) {
        x3 = 1;
        while (true) {
            __asm("ldaxr x4, [x2]");
            x4 += x3;
            __asm("stlxr w27, x4, [x2]");
            if (x27 == 0) break;
        }
    } else {
        x3 = 1;
        __asm("ldaddal x3, x4, [x2]");
        x4 += x3;
    }
    x2 = x0 + 0x260;
    x3 = *(void*)(x1 + 0x68);
    w4 = *(uint64_t*)0x6e55b0;
    if (((w4 >> 0) & 1) == 0) {
        while (true) {
            __asm("ldaxr x4, [x2]");
            x4 += x3;
            __asm("stlxr w27, x4, [x2]");
            if (x27 == 0) break;
        }
    } else {
        __asm("ldaddal x3, x4, [x2]");
        x4 += x3;
    }
    x0 += 0xdc0;
    sub_330890();
    x1 = stack_48;
    x1 = *(void*)(x1 + 0x68);
    x0 += 0x960;
    sub_320c20(x0, xzr - x1, xzr);
    x1 = &sub_303fb0;
    x2 = stack_48;
    stack_28[0] = x1; stack_28[1] = x2;
    x1 = sp + 0x28;
    sub_3699f0(x0, x1);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    w2 = *(void*)(x0 + 0x65);
    if (((w2 >> 0) & 1) == 0) {
label_303f84:
        sub_365130("", 0x28);
        goto label_303f98;
    }
    x2 = *(void*)(x0 + 0x20);
    __asm("lsl x2, x2, #0xd");
    if (x2 != 0x800000) {
        sub_365130("", 0x2c);
        goto label_303f84;
    }
    goto label_303d90;
}

